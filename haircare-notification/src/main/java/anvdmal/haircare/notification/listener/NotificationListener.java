package anvdmal.haircare.notification.listener;

import anvdmal.haircare.events.AppointmentCancelledEvent;
import anvdmal.haircare.events.AppointmentCreatedEvent;
import anvdmal.haircare.events.CalculatedEvent;
import anvdmal.haircare.notification.handler.NotificationHandler;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);
    private final NotificationHandler notificationHandler;
    private final ObjectMapper objectMapper;

    public NotificationListener(NotificationHandler notificationHandler) {
        this.notificationHandler = notificationHandler;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule()); // Для корректной работы с LocalDateTime
    }

    // Слушаем Fanout Exchange (CalculatedEvent)
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "notification-draft-calculated", durable = "true"),
                    exchange = @Exchange(name = "haircare-fanout", type = "fanout")
            )
    )
    public void handleCalculatedEvent(CalculatedEvent event) {
        log.info("Received CalculatedEvent: {}", event);
        notifyFrontend("CALCULATED", event);
    }

    // Слушаем Topic Exchange (AppointmentCreatedEvent)
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "notification-appointment-created", durable = "true"),
                    exchange = @Exchange(name = "haircare-exchange", type = "topic"),
                    key = "appointment.created"
            )
    )
    public void handleCreatedEvent(AppointmentCreatedEvent event) {
        log.info("Received AppointmentCreatedEvent: {}", event);
        notifyFrontend("CREATED", event);
    }

    // Слушаем Topic Exchange (AppointmentCancelledEvent)
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "notification-appointment-cancelled", durable = "true"),
                    exchange = @Exchange(name = "haircare-exchange", type = "topic"),
                    key = "appointment.cancelled"
            )
    )
    public void handleCancelledEvent(AppointmentCancelledEvent event) {
        log.info("Received AppointmentCancelledEvent: {}", event);
        notifyFrontend("CANCELLED", event);
    }

    private void notifyFrontend(String type, Object eventData) {
        try {
            // Оборачиваем данные в структуру, понятную фронтенду
            Map<String, Object> messageMap = new HashMap<>();
            messageMap.put("type", type);
            messageMap.put("payload", eventData);

            String jsonMessage = objectMapper.writeValueAsString(messageMap);
            notificationHandler.broadcast(jsonMessage);
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize event for notification", e);
        }
    }
}
