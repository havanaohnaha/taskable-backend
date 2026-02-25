package com.taskable.taskable.repository;

import com.taskable.taskable.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BidRepository extends JpaRepository<Bid, Long> {

    List<Bid> findByTaskId(Long taskId);
}
