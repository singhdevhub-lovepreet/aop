package dao;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class CustomerDao {

    private final JdbcTemplate jdbc;

    @Autowired
    public CustomerDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insertCustomer(String name) {
        String sql = "INSERT INTO customer(name) VALUES (?)";
        jdbc.update(sql, name);
    }

    public void insertAddress(String street) {
        String sql = "INSERT INTO address(street) VALUES (?)";
        jdbc.update(sql, street);
    }
}
