
package com.pgcrp.notificationlab;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
class SingletonBean {
}

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
class PrototypeBean {
}

@Component
public class ScopeDemo implements CommandLineRunner {

    private final ApplicationContext context;

    private final NotificationService notificationService;

    public ScopeDemo(
            ApplicationContext context,
            NotificationService notificationService) {

        this.context = context;
        this.notificationService = notificationService;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n--- Singleton Scope ---");

        System.out.println("\n--- Notification Demo ---");

        notificationService.sendEmail("Your complaint has been registered.");

        notificationService.sendSms("Your complaint ID is C101.");

        SingletonBean singleton1 =
                context.getBean(SingletonBean.class);

        SingletonBean singleton2 =
                context.getBean(SingletonBean.class);

        System.out.println("Singleton 1: "
                + System.identityHashCode(singleton1));

        System.out.println("Singleton 2: "
                + System.identityHashCode(singleton2));

        System.out.println("Same Object: "
                + (singleton1 == singleton2));


        System.out.println("\n--- Prototype Scope ---");

        PrototypeBean prototype1 =
                context.getBean(PrototypeBean.class);

        PrototypeBean prototype2 =
                context.getBean(PrototypeBean.class);

        System.out.println("Prototype 1: "
                + System.identityHashCode(prototype1));

        System.out.println("Prototype 2: "
                + System.identityHashCode(prototype2));

        System.out.println("Same Object: "
                + (prototype1 == prototype2));
    }
}
