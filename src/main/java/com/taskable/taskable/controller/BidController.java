package com.taskable.taskable.controller;

import com.taskable.taskable.entity.Bid;
import com.taskable.taskable.service.BidService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bids")
@CrossOrigin
public class BidController {

    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    // 1️⃣ Helper places bid
    @PostMapping("/place")
    public Bid placeBid(@RequestParam Long taskId,
                        @RequestParam Long helperId,
                        @RequestParam double amount) {
        return bidService.placeBid(taskId, helperId, amount);
    }

    // 2️⃣ Tasker views bids
    @GetMapping("/task/{taskId}")
    public List<Bid> getBidsForTask(@PathVariable Long taskId) {
        return bidService.getBidsForTask(taskId);
    }

    // 3️⃣ Tasker accepts bid
    @PostMapping("/{bidId}/accept")
    public String acceptBid(@PathVariable Long bidId) {
        bidService.acceptBid(bidId);
        return "Bid accepted and helper assigned";
    }
}