package com.protik.javatirana52.Task2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DummyLogger {

    public void printMessage(String message) {
        log.info("Hello from Task1. I am a DummyLogger " + message);
    }

//    public static void main(String[] args) {
//        printMessage();
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        log.warn("Hello from Task1. I am a DummyLogger");
//        System.out.println("Hello from Task1. I am a DummyLogger");
//    }
}
