package springaop;

import config.AppConfig;
import dao.CustomerDao;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.CustomerService;
import service.OrderService;

/**
 * spring by default have datasource
 */
public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Spring is ready!");
        OrderService orderService = context.getBean(OrderService.class); // runtime

        // runtime accesibility to the classes, methods
//        Class<?> orderServiceClass = orderService.getClass();
//        System.out.println(orderServiceClass.getAnnotations());
//        System.out.println(orderServiceClass.getMethods());

         CustomerService customerService = context.getBean(CustomerService.class);

         customerService.createCustomer();

        orderService.placeOrder("Lux Soap", 10);

        // Close the context when done
        context.close();
    }
}
