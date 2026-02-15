package service;


import dao.CustomerDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerDao dao;

    @Autowired
    public CustomerService(CustomerDao dao) {
        this.dao = dao;
    }

    @Transactional // AOP to make sure, @Before, @After, @Around
    // commit()
    // rollback()
    public void createCustomer() {
        dao.insertCustomer("John");// success
        dao.insertAddress("Delhi"); // failed
    }
}