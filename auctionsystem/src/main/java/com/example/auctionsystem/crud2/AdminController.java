package com.example.auctionsystem.crud2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/admins")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @PostMapping("/create")
    public String createAdmin(@RequestBody AdminDTO adminDTO) {
        return adminService.createAdmin(adminDTO);
    }
    @GetMapping("/get/{id}")
    public AdminDTO getAdmin(@PathVariable Long id) {
        return adminService.getAdmin(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        return adminService.deleteAdmin(id);
    }
    @PutMapping("/update/{id}")
    public String updateAdmin(@PathVariable Long id, @RequestBody AdminDTO adminDTO) {
        return adminService.updateAdmin(id, adminDTO);
    }
}
