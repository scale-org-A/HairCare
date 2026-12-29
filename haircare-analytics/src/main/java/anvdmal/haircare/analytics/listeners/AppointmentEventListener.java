package anvdmal.haircare.analytics.listeners;

import anvdmal.haircare.analytics.service.AnalyticsService;
import com.rabbitmq.client.Channel;
import anvdmal.haircare.events.AppointmentCancelledEvent;
import anvdmal.haircare.events.AppointmentCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class AppointmentEventListener {
    private static final Logger log = LoggerFactory.getLogger(AppointmentEventListener.class);
    private static final String EXCHANGE_NAME = "haircare-exchange";

    private final Set<UUID> processedCreateEvent = ConcurrentHashMap.newKeySet();
    private final Set<UUID> processedCancelEvent = ConcurrentHashMap.newKeySet();

    private AnalyticsService analyticsService;
    @Autowired
    public void setAnalyticsService(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(
                            name = "analytics-appointment-created",
                            durable = "true",
                            arguments = {
                                    @Argument(name = "x-dead-letter-exchange", value = "dlx-exchange"),
                                    @Argument(name = "x-dead-letter-routing-key", value = "dlq.appointments")
                            }
                    ),
                    exchange = @Exchange(name = EXCHANGE_NAME, type = "topic", durable = "true"),
                    key = "appointment.created"
            )
    )
    public void handleAppointmentCreated(@Payload AppointmentCreatedEvent event, Channel channel,
                                         @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        if (!processedCreateEvent.add(event.appointmentId())) {
            log.warn("Duplicate event received for create appointment with id: {}", event.appointmentId());
            channel.basicAck(deliveryTag, false);
            return;
        }

        try {
            log.info("Received AppointmentCreatedEvent: {}", event);
            analyticsService.onAppointmentCreated(event);
            analyticsService.printSummary();
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process AppointmentCreatedEvent: {}. Sending to DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(
                            name = "analytics-appointment-cancelled",
                            durable = "true",
                            arguments = {
                                    @Argument(name = "x-dead-letter-exchange", value = "dlx-exchange"),
                                    @Argument(name = "x-dead-letter-routing-key", value = "dlq.appointments")
                            }
                    ),
                    exchange = @Exchange(name = EXCHANGE_NAME, type = "topic", durable = "true"),
                    key = "appointment.cancelled"
            )
    )
    public void handleAppointmentCancelled(@Payload AppointmentCancelledEvent event, Channel channel,
                                           @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        if (!processedCancelEvent.add(event.appointmentId())) {
            log.warn("Duplicate event received for cancel appointment with id: {}", event.appointmentId());
            channel.basicAck(deliveryTag, false);
            return;
        }

        try {
            log.info("Received AppointmentCancelledEvent: {}", event);
            analyticsService.onAppointmentCancelled(event);
            analyticsService.printSummary();
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process AppointmentCancelledEvent: {}. Sending to DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "analytics-queue.dlq", durable = "true"),
                    exchange = @Exchange(name = "dlx-exchange", type = "topic", durable = "true"),
                    key = "dlq.notifications"
            )
    )
    public void handleDlqMessages(Object failedMessage) {
        log.error("!!! Received message in DLQ: {}", failedMessage);
    }
}
