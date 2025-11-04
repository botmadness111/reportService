package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.model.Client;
import org.example.model.Item;
import org.example.model.Report;
import org.example.repository.ItemRepository;
import org.example.repository.ReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;
    private final ItemService itemService;
    private final ItemRepository itemRepository;

    @Transactional
    public void process() {
        var items = itemService.get();

        for (Item item: items) {
            Client client = item.getClient();
            if (client == null) {
                client = new Client("unknown");
            }
            var description = String.format(
                    "Автор %s Имеет item %s с value %s", client.getName(), item.getName(), item.getValue());
            var report = new Report(description);
            reportRepository.save(report);
            itemRepository.deleteById(item.getId());
        }

    }

}
