
package com.pgcrp.publicgrievancecomplaintredressalportal;

import com.pgcrp.publicgrievancecomplaintredressalportal.menu.ConsoleMenu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PublicGrievanceComplaintRedressalPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                PublicGrievanceComplaintRedressalPortalApplication.class,
                args
        );
    }

    @Bean
    @ConditionalOnProperty(
            name = "pgcrp.console.enabled",
            havingValue = "true"
    )
    public CommandLineRunner consoleRunner(ConsoleMenu consoleMenu) {
        return args -> consoleMenu.displayMenu();
    }
}
