package com.company.holiday_tab_backend.repository;




import com.company.holiday_tab_backend.model.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HolidayRepository extends JpaRepository<Holiday, Long> {
}

