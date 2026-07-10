package com.zestia.datn.zestia.config;

import com.zestia.datn.zestia.entity.KhachHang;
import com.zestia.datn.zestia.entity.NhanVien;
import com.zestia.datn.zestia.repository.KhachHangRepository;
import com.zestia.datn.zestia.repository.NhanVienRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final NhanVienRepository nhanVienRepo;
    private final KhachHangRepository khachHangRepo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        // Re-hash passwords to ensure BCrypt compatibility with Spring Security
        List<NhanVien> nhanViens = nhanVienRepo.findAll();
        for (NhanVien nv : nhanViens) {
            if (nv.getMatKhau() != null && !nv.getMatKhau().startsWith("$2a$")) {
                nv.setMatKhau(encoder.encode("123456"));
                nhanVienRepo.save(nv);
                log.info("Re-hashed password for NhanVien: {}", nv.getTenNguoiDung());
            }
        }

        List<KhachHang> khachHangs = khachHangRepo.findAll();
        for (KhachHang kh : khachHangs) {
            if (kh.getMatKhau() != null && !kh.getMatKhau().startsWith("$2a$")) {
                kh.setMatKhau(encoder.encode("123456"));
                khachHangRepo.save(kh);
                log.info("Re-hashed password for KhachHang: {}", kh.getEmail());
            }
        }

        // Thêm danh sách email khách hàng mới do người dùng yêu cầu
        String[][] newCustomers = {
            {"khach20@example.com", "Khách hàng 05", "KH005", "0900001005"},
            {"khach17@example.com", "Khách hàng 06", "KH006", "0900001006"},
            {"khach07@example.com", "Khách hàng 07", "KH007", "0900001007"},
            {"khach33@example.com", "Khách hàng 08", "KH008", "0900001008"},
            {"khach35@example.com", "Khách hàng 09", "KH009", "0900001009"},
            {"khach21@example.com", "Khách hàng 10", "KH010", "0900001010"},
            {"khach03@example.com", "Khách hàng 11", "KH011", "0900001011"}
        };

        for (String[] cust : newCustomers) {
            String email = cust[0];
            String name = cust[1];
            String code = cust[2];
            String phone = cust[3];
            if (!khachHangRepo.existsByEmail(email)) {
                KhachHang kh = KhachHang.builder()
                        .email(email)
                        .hoVaTen(name)
                        .maKhachHang(code)
                        .soDienThoai(phone)
                        .matKhau(encoder.encode("123456"))
                        .ngayTao(java.time.LocalDateTime.now())
                        .build();
                khachHangRepo.save(kh);
                log.info("Đã khởi tạo khách hàng mới tự động: {} - {}", email, name);
            }
        }
    }
}
