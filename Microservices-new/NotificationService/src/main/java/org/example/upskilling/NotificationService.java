package org.example.upskilling;

//import com.example.upskilling.order_service.dto.OrderPlaced;
//import com.example.upskilling.order_service.dto.OrderPlaced;
import lombok.extern.slf4j.Slf4j;
import org.example.upskilling.dto.OrderPlaced;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.annotation.Order;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
@Slf4j
public class NotificationService {

    public static void main(String[] args) {
        SpringApplication.run(NotificationService.class, args);
    }

    @KafkaListener(topics = "NotificationTopic", groupId = "my-group")
    public void notification(OrderPlaced orderPlaced) {
        log.info("Order received Notification {}", orderPlaced.getOrderNumber());
    }

}
