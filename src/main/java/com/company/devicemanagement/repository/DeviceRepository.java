package com.company.devicemanagement.repository;
import com.company.devicemanagement.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DeviceRepository extends JpaRepository<Device,Long> {
    @Query("SELECT d FROM Device d WHERE " +
            "(:keyword IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(d.code) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Device> searchDevices(@Param("keyword") String keyword);

    List<Device> findByCategoryIgnoreCase(String category);

    @Query(value = "Select * from devices where name like 'M%'",nativeQuery = true)
    List<Device> LayTenBatDauBangM();
}
