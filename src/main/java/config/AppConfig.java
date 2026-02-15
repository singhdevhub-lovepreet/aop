package config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan({"service", "aspect", "dao"})
@EnableAspectJAutoProxy
public class AppConfig {

    @Value("${app.name}") // inject app.name into name
    private String name;

    @Bean
    public HikariDataSource initHikari(
            @Value("${spring.datasource.url}") String url,
            @Value("${spring.datasource.username}") String username
//            @Value("${spring.datasource.driver-class-name:com.mysql.cj.jdbc.Driver}") String driver
    ) {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(url);
        ds.setUsername(username);
//        ds.setDriverClassName(driver);
        return ds;
    }

    @Bean
    public JdbcTemplate initJDBCTemplates(HikariDataSource dataSource){
        return new JdbcTemplate(dataSource);
    }

    @PostConstruct
    public void init() {
        // This will print "MySpringApp"
        System.out.println("PostConstruct: Application name is " + name);
    }
}
