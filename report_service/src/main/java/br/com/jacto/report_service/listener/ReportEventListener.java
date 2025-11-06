package br.com.jacto.report_service.listener;

import br.com.jacto.report_service.dto.GenericEventDTO;
import br.com.jacto.report_service.entity.ReportEvent;
import br.com.jacto.report_service.repository.ReportEventRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ReportEventListener {

    private final ReportEventRepository reportEventRepository;
    private final ObjectMapper objectMapper;

    public ReportEventListener(ReportEventRepository reportEventRepository, ObjectMapper objectMapper) {
        this.reportEventRepository = reportEventRepository;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "${app.kafka.topic.events}", groupId = "report-service-group")
    public void listen(String message) {
        try {
            GenericEventDTO eventDTO = objectMapper.readValue(message, GenericEventDTO.class);
            ReportEvent reportEvent = new ReportEvent();
            reportEvent.setEventType(eventDTO.getEventType());
            reportEvent.setSourceService(eventDTO.getSourceService());
            reportEvent.setTimestamp(eventDTO.getTimestamp() != null ? eventDTO.getTimestamp() : LocalDateTime.now());
            reportEvent.setEventData(objectMapper.writeValueAsString(eventDTO.getData()));
            reportEventRepository.save(reportEvent);
            System.out.println("Received event: " + message);
        } catch (Exception e) {
            System.err.println("Error processing Kafka message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
