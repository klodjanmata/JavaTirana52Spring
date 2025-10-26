package com.protik.javatirana52.Task4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class MyApp {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(MyApp.class, args);
        System.out.println("O Minel kto jane emrat e grosheve: ");
        for (String beanName : context.getBeanDefinitionNames()){
            System.out.println(beanName);
        }
        DummyLogger dummyLogger = context.getBean("myDummy", DummyLogger.class);
        dummyLogger.sayHi();
    }
}
