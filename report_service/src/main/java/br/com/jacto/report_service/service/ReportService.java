package br.com.jacto.report_service.service;

import br.com.jacto.report_service.entity.ReportEvent;
import br.com.jacto.report_service.repository.ReportEventRepository;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ReportService {

    private final ReportEventRepository reportEventRepository;

    public ReportService(ReportEventRepository reportEventRepository) {
        this.reportEventRepository = reportEventRepository;
    }

    public ByteArrayOutputStream generateReportEventsXlsx() throws IOException {
        List<ReportEvent> events = reportEventRepository.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Report Events");

        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Event Type", "Source Service", "Timestamp", "Event Data"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }

        // Populate data rows
        int rowNum = 1;
        for (ReportEvent event : events) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(event.getId());
            row.createCell(1).setCellValue(event.getEventType());
            row.createCell(2).setCellValue(event.getSourceService());
            row.createCell(3).setCellValue(event.getTimestamp().toString());
            row.createCell(4).setCellValue(event.getEventData());
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();

        return outputStream;
    }
}
