package anvdmal.haircare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.hateoas.config.EnableHypermediaSupport;

@SpringBootApplication(scanBasePackages = {"anvdmal.haircare", "anvdmal.haircare.api",
        "anvdmal.haircare.events"})
@EnableHypermediaSupport(type = EnableHypermediaSupport.HypermediaType.HAL)
public class HaircareApplication {

    public static void main(String[] args) {
        SpringApplication.run(HaircareApplication.class, args);
    }
}
