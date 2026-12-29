package anvdmal.haircare.analytics.listeners;

import anvdmal.haircare.analytics.service.AnalyticsService;
import com.rabbitmq.client.Channel;
import anvdmal.haircare.events.CalculatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CalculateEventListener {
    private static final Logger log = LoggerFactory.getLogger(CalculateEventListener.class);
    private static final String FANOUT_EXCHANGE = "haircare-fanout";

    private AnalyticsService analyticsService;
    @Autowired
    public void setAnalyticsService(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(
                            name = "analytics-draft-calculated",
                            durable = "true",
                            arguments = {
                                    @Argument(name = "x-dead-letter-exchange", value = "dlx-exchange"),
                                    @Argument(name = "x-dead-letter-routing-key", value = "dlq.calculations")
                            }
                    ),
                    exchange = @Exchange(name = FANOUT_EXCHANGE, type = "fanout")
            )
    )
    public void handleDraftCalculated(@Payload CalculatedEvent event, Channel channel,
                                      @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("Received CalculatedEvent: {}", event);
            analyticsService.onCalculated(event);
            if (event.serviceName() != null && event.serviceName().equalsIgnoreCase("TEST_DLQ")) {
                throw new RuntimeException("Simulating processing error for DLQ test");
            }
            analyticsService.printSummary();
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            log.error("Failed to process CalculatedEvent: {}. Sending to DLQ.", event, e);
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