package com.protik.javatirana52.Task2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommandLineWithConstructorInjection implements CommandLineRunner {

    private DummyLogger dummyLogger;

    public CommandLineWithConstructorInjection(DummyLogger dummyLogger) {
        this.dummyLogger = dummyLogger;
    }

    @Override
    public void run(String... args) throws Exception {
        dummyLogger.printMessage("Constructor Injection Example");
    }
}
