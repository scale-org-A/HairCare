package anvdmal.haircare.listeners;

import anvdmal.haircare.events.CalculatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternalCalculateListener {
    private static final Logger log = LoggerFactory.getLogger(InternalCalculateListener.class);

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "gateway-draft-calculated", durable = "true"),
                    exchange = @Exchange(name = "haircare-fanout", type = "fanout")
            )
    )
    public void handleCalculatedEvent(CalculatedEvent event) {
        log.info("[GATEWAY NOTIFY] Расчет завершен: service = {}, total price = {}, total duration = {}",
                event.serviceName(), event.totalPrice(), event.totalDuration());
    }
}
