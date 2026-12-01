
package com.company.devicemanagement.repository;

import com.company.devicemanagement.entity.BorrowRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BorrowRequestRepository extends JpaRepository<BorrowRequest, Long> {
    // Tìm kiếm theo tên người mượn
    List<BorrowRequest> findByBorrowerNameContainingIgnoreCase(String borrowerName);

    // Lấy danh sách theo thiết bị
    List<BorrowRequest> findByDevice_Id(Long deviceId);

    // Tìm kiếm theo trạng thái
    List<BorrowRequest> findByStatusIgnoreCase(String status);

}
