package com.company.holiday_tab_backend.service;

import com.company.holiday_tab_backend.model.Holiday;
import com.company.holiday_tab_backend.repository.HolidayRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HolidayService {
    private final HolidayRepository holidayRepository;

    public HolidayService(HolidayRepository holidayRepository) {
        this.holidayRepository = holidayRepository;
    }

    public List<Holiday> getAllHolidays() {
        return holidayRepository.findAll();
    }

    public Holiday addHoliday(Holiday holiday) {
        return holidayRepository.save(holiday);
    }

    public void deleteHoliday(Long id) {
        holidayRepository.deleteById(id);
    }
}
