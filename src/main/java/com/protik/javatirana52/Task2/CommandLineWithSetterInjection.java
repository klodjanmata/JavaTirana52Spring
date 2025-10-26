package com.protik.javatirana52.Task2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommandLineWithSetterInjection implements CommandLineRunner {

    private DummyLogger dummyLogger;

    @Autowired
    public void setDummyLogger(DummyLogger dummyLogger) {
        this.dummyLogger = dummyLogger;
    }


    @Override
    public void run(String... args) throws Exception {
        dummyLogger.printMessage("Setter Injection Example");
    }
}
