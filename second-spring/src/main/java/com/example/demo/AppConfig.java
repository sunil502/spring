package com.example.demo;

import com.example.loose.NotificationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.util.List;

@ComponentScan
@ComponentScan(basePackages = "com.example")
public class AppConfig {

    @Bean(initMethod = "init",destroyMethod = "cleanup")
    public LifeCycleBean lifeCycleBean(NotificationService notificationService){
        return new LifeCycleBean(notificationService);
    }
}
