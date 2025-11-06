package br.com.jacto.report_service.controller;

import br.com.jacto.report_service.service.ReportService;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayInputStream;
import java.io.IOException;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportEventRepository reportEventRepository;
    private final ReportService reportService;

    public ReportController(ReportEventRepository reportEventRepository, ReportService reportService) {
        this.reportEventRepository = reportEventRepository;
        this.reportService = reportService;
    }

    @GetMapping("/events")
    @PreAuthorize("hasRole('ADMIN')") // Example security annotation
    public ResponseEntity<List<ReportEvent>> getAllReportEvents() {
        List<ReportEvent> events = reportEventRepository.findAll();
        return ResponseEntity.ok(events);
    }

    @GetMapping("/events/xlsx")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InputStreamResource> getReportEventsXlsx() throws IOException {
        ByteArrayOutputStream outputStream = reportService.generateReportEventsXlsx();
        ByteArrayInputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=report_events.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(inputStream));
    }
}
