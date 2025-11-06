package br.com.jacto.service;

import br.com.jacto.dto.ScheduleDTO;
import br.com.jacto.model.Schedule;
import br.com.jacto.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public ScheduleDTO createSchedule(ScheduleDTO dto) {
        if (dto.getScheduleDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot schedule a visit in the past.");
        }
        Schedule schedule = toEntity(dto);
        schedule = scheduleRepository.save(schedule);
        return toDTO(schedule);
    }

    public List<ScheduleDTO> getSchedules() {
        return scheduleRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public ScheduleDTO getScheduleById(long id) {
        return scheduleRepository.findById(id).map(this::toDTO).orElse(null);
    }

    public ScheduleDTO updateSchedule(long id, ScheduleDTO dto) {
        if (dto.getScheduleDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot schedule a visit in the past.");
        }
        Schedule schedule = toEntity(dto);
        schedule.setId(id);
        schedule = scheduleRepository.save(schedule);
        return toDTO(schedule);
    }

    public void deleteSchedule(long id) {
        scheduleRepository.deleteById(id);
    }

    private Schedule toEntity(ScheduleDTO dto) {
        Schedule schedule = new Schedule();
        schedule.setScheduleDate(dto.getScheduleDate());
        schedule.setEquipment(dto.getEquipment());
        schedule.setSpareParts(dto.getSpareParts());
        schedule.setPriority(dto.getPriority());
        schedule.setServiceType(dto.getServiceType());
        return schedule;
    }

    private ScheduleDTO toDTO(Schedule schedule) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setScheduleDate(schedule.getScheduleDate());
        dto.setEquipment(schedule.getEquipment());
        dto.setSpareParts(schedule.getSpareParts());
        dto.setPriority(schedule.getPriority());
        dto.setServiceType(schedule.getServiceType());
        return dto;
    }
}
