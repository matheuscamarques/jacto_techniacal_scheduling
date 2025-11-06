package br.com.jacto.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ScheduleDTO {
    private long id;
    private LocalDateTime scheduleDate;
    private String equipment;
    private String spareParts;
    private String priority;
    private String serviceType;
}
