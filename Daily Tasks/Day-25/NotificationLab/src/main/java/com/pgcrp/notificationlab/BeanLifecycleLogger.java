
package com.pgcrp.notificationlab;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BeanLifecycleLogger {

    @PostConstruct
    public void initialize() {
        System.out.println("BeanLifecycleLogger: Bean has been created!");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("BeanLifecycleLogger: Bean is about to be destroyed!");
    }
}
