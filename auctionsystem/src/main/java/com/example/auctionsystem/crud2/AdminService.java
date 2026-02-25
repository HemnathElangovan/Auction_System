package com.example.auctionsystem.crud2;
public interface AdminService {
    String createAdmin(AdminDTO adminDTO);
    AdminDTO getAdmin(Long id);
    String deleteAdmin(Long id);
    String updateAdmin(Long id, AdminDTO adminDTO);
}
