package com.taskable.taskable.service;

import com.taskable.taskable.entity.Bid;
import com.taskable.taskable.entity.Task;
import com.taskable.taskable.entity.User;
import com.taskable.taskable.repository.BidRepository;
import com.taskable.taskable.repository.TaskRepository;
import com.taskable.taskable.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BidService {

    private final BidRepository bidRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public BidService(BidRepository bidRepository,
                      TaskRepository taskRepository,
                      UserRepository userRepository) {
        this.bidRepository = bidRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // 1️⃣ Helper places a bid
    public Bid placeBid(Long taskId, Long helperId, double amount) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User helper = userRepository.findById(helperId)
                .orElseThrow(() -> new RuntimeException("Helper not found"));

        Bid bid = new Bid();
        bid.setTask(task);
        bid.setHelper(helper);
        bid.setAmount(amount);
        bid.setStatus("PENDING");

        return bidRepository.save(bid);
    }

    // 2️⃣ Tasker views bids for a task
    public List<Bid> getBidsForTask(Long taskId) {
        return bidRepository.findByTaskId(taskId);
    }

    // 3️⃣ Tasker accepts a bid
    @Transactional
    public void acceptBid(Long bidId) {

        Bid bid = bidRepository.findById(bidId)
                .orElseThrow(() -> new RuntimeException("Bid not found"));

        Task task = bid.getTask();

        // assign helper to task
        task.setAssignedHelper(bid.getHelper());
        task.setStatus("ASSIGNED");
        taskRepository.save(task);

        // mark this bid accepted
        bid.setStatus("ACCEPTED");
        bidRepository.save(bid);

        // reject other bids
        List<Bid> otherBids = bidRepository.findByTaskId(task.getId());
        for (Bid b : otherBids) {
            if (!b.getId().equals(bidId)) {
                b.setStatus("REJECTED");
                bidRepository.save(b);
            }
        }
    }
}