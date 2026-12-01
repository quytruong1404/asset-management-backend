package com.company.devicemanagement.controller;

import com.company.devicemanagement.entity.BorrowRequest;
import com.company.devicemanagement.entity.Device;
import com.company.devicemanagement.repository.BorrowRequestRepository;
import com.company.devicemanagement.repository.DeviceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow-requests")
@CrossOrigin("*")
public class BorrowRequestController {

    private final BorrowRequestRepository borrowRequestRepository;
    private final DeviceRepository deviceRepository;

    public BorrowRequestController(BorrowRequestRepository borrowRequestRepository,
                                   DeviceRepository deviceRepository) {
        this.borrowRequestRepository = borrowRequestRepository;
        this.deviceRepository = deviceRepository;
    }

    // 1. Xem danh sách (hỗ trợ lọc theo borrowerName, deviceId, status)
    @GetMapping
    public List<BorrowRequest> getAll() {
        return borrowRequestRepository.findAll();
    }
    // 2. Lọc theo tên người mượn: GET /api/borrow-requests/search?borrowerName=...
    @GetMapping("/search")
    public List<BorrowRequest> searchByBorrowerName(@RequestParam String borrowerName) {
        return borrowRequestRepository.findByBorrowerNameContainingIgnoreCase(borrowerName);
    }

    // 3. Lọc theo thiết bị: GET /api/borrow-requests/by-device?deviceId=...
    @GetMapping("/by-device")
    public List<BorrowRequest> getByDeviceId(@RequestParam Long deviceId) {
        return borrowRequestRepository.findByDevice_Id(deviceId);
    }

    // 4. Lọc theo trạng thái: GET /api/borrow-requests/by-status?status=...
    @GetMapping("/by-status")
    public List<BorrowRequest> getByStatus(@RequestParam String status) {
        return borrowRequestRepository.findByStatusIgnoreCase(status);
    }

    // 2. Xem chi tiết theo ID
    @GetMapping("/{id}")
    public ResponseEntity<BorrowRequest> getById(@PathVariable Long id) {
        return borrowRequestRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Tạo mới yêu cầu mượn
    @PostMapping
    public ResponseEntity<BorrowRequest> create(@RequestBody BorrowRequest request) {
        if (request.getDevice() == null || request.getDevice().getId() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Device device = deviceRepository.findById(request.getDevice().getId())
                .orElse(null);
        if (device == null) {
            return ResponseEntity.notFound().build();
        }

        request.setId(null);
        request.setDevice(device);
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("PENDING");
        }

        BorrowRequest saved = borrowRequestRepository.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 4. Cập nhật yêu cầu mượn
    @PutMapping("/{id}")
    public ResponseEntity<BorrowRequest> update(@PathVariable Long id,
                                                @RequestBody BorrowRequest updated) {
        return borrowRequestRepository.findById(id)
                .map(existing -> {
                    existing.setBorrowerName(updated.getBorrowerName());
                    existing.setBorrowDate(updated.getBorrowDate());
                    existing.setReturnDate(updated.getReturnDate());

                    if (updated.getStatus() != null && !updated.getStatus().isBlank()) {
                        existing.setStatus(updated.getStatus());
                    }

                    if (updated.getDevice() != null && updated.getDevice().getId() > 0) {
                        deviceRepository.findById(updated.getDevice().getId())
                                .ifPresent(existing::setDevice);
                    }

                    return ResponseEntity.ok(borrowRequestRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Xóa yêu cầu mượn
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!borrowRequestRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        borrowRequestRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}