package com.example.auctionsystem.curd4;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface BidsRepository extends JpaRepository<Bids, Long> {
    List<Bids> findByItemId(Long itemId);
    List<Bids> findByUserId(Long userId);
}
