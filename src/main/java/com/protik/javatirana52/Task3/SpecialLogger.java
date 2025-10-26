package com.protik.javatirana52.Task3;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SpecialLogger implements DummyLogger, CommandLineRunner {

    @Override
    public void sayHello() {
        log.info("Minel Says Hello, E di kodin e banjos? :)");
    }

    @Override
    public void run(String... args) throws Exception {
        sayHello();
    }
}
