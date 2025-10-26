package com.protik.javatirana52.Task3;

import org.springframework.stereotype.Component;

@Component
public class SystemLogger implements DummyLogger {

    @Override
    public void sayHello() {
        System.out.println("Hello, Kodi eshte 1472# .");
    }

    @Override
    public void run(String... args) throws Exception {
        sayHello();
    }
}
