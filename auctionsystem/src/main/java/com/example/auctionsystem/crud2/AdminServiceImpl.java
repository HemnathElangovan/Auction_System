package com.example.auctionsystem.crud2;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ModelMapper modelMapper;  // ✅ Inject ModelMapper

    @Override
    public String createAdmin(AdminDTO adminDTO) {
        Admin admin = modelMapper.map(adminDTO, Admin.class);  // ✅ Use ModelMapper
        adminRepository.save(admin);
        return "Admin Created Successfully";
    }

    @Override
    public AdminDTO getAdmin(Long id) {
        Optional<Admin> adminOptional = adminRepository.findById(id);
        if (adminOptional.isPresent()) {
            return modelMapper.map(adminOptional.get(), AdminDTO.class);  // ✅ Use ModelMapper
        } else {
            throw new RuntimeException("Admin not found");
        }
    }

    @Override
    public String deleteAdmin(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
            return "Admin Deleted Successfully";
        } else {
            return "Admin Not Found";
        }
    }

    @Override
    public String updateAdmin(Long id, AdminDTO adminDTO) {
        Optional<Admin> adminOptional = adminRepository.findById(id);
        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            modelMapper.map(adminDTO, admin);  // ✅ Update existing entity using ModelMapper
            adminRepository.save(admin);
            return "Admin Updated Successfully";
        } else {
            return "Admin Not Found";
        }
    }
}
