package com.example.auctionsystem.curd4;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/bids")
public class BidsController {
    @Autowired
    private BidsService bidsService;
    @PostMapping("/place")
    public String placeBid(@RequestBody BidsDTO bidDTO) {
        return bidsService.placeBid(bidDTO);
    }
    @GetMapping("/get/{id}")
    public BidsDTO getBid(@PathVariable Long id) {
        return bidsService.getBid(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteBid(@PathVariable Long id) {
        return bidsService.deleteBid(id);
    }
    @PutMapping("/update/{id}")
    public String updateBid(@PathVariable Long id, @RequestBody BidsDTO bidDTO) {
        return bidsService.updateBid(id, bidDTO);
    }
    @GetMapping("/getByItem/{itemId}")
    public List<BidsDTO> getBidsByItem(@PathVariable Long itemId) {
        return bidsService.getBidsByItem(itemId);
    }
    @GetMapping("/getByUser/{userId}")
    public List<BidsDTO> getBidsByUser(@PathVariable Long userId) {
        return bidsService.getBidsByUser(userId);
    }
}
