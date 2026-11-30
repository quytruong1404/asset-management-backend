package com.company.devicemanagement.controller;

import com.company.devicemanagement.entity.Device;
import com.company.devicemanagement.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin("*")
public class DeviceController{
    @Autowired
    private DeviceRepository deviceRepository;

    @GetMapping
    public List<Device> getAllDevices(@RequestParam(required = false) String keyword) {
        String kw = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();
        return deviceRepository.searchDevices(kw);
    }
    @PostMapping
    public Device createDevice(@RequestBody Device device){
        return deviceRepository.save(device);
    }
    @DeleteMapping("/{id}")
    public void deleteDevice(@PathVariable long id){
        deviceRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Device updateDevice(@PathVariable long id, @RequestBody Device newDevice){
        Device oldDevice = deviceRepository.findById(id).orElseThrow(() -> new RuntimeException("device not found"));
        oldDevice.setName(newDevice.getName());
        oldDevice.setCode(newDevice.getCode());
        oldDevice.setCategory(newDevice.getCategory());
        oldDevice.setStatus(newDevice.getStatus());
        return deviceRepository.save(oldDevice);
    }

    @GetMapping("/laptop")
    public List<Device> getLaptop(){
        return deviceRepository.findByCategoryIgnoreCase("laptop");
    }

    @GetMapping("/M")
    public List<Device> getM(){
        return deviceRepository.LayTenBatDauBangM();
    }
}