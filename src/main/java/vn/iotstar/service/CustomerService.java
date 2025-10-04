package vn.iotstar.service;

import org.springframework.stereotype.Service;
import vn.iotstar.entity.Customer;
import vn.iotstar.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    // ✅ Constructor injection chuẩn (Spring sẽ tự inject repository)
    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    // Lấy tất cả khách hàng
    public List<Customer> findAll() {
        return repo.findAll();
    }
    
    // Tạo dữ liệu mẫu khi cơ sở dữ liệu trống
    public void createSampleData() {
        if (repo.count() == 0) {
            repo.save(new Customer("C001", "Nguyen Van A", "0909123456", "a@gmail.com"));
            repo.save(new Customer("C002", "Le Thi B", "0912123456", "b@gmail.com"));
            repo.save(new Customer("C003", "Tran Van C", "0989123456", "c@gmail.com"));
        }
    }
}