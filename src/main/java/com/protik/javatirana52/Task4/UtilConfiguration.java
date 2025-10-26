package com.protik.javatirana52.Task4;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class UtilConfiguration implements CommandLineRunner {

    @Bean(name = "myDummy")
    public DummyLogger dummyLogger(){
        return new DummyLogger();
    }

    @Bean
    public StringUtil stringUtil(){
        return new StringUtil();
    }

    @Bean
    public ListUtil listUtil(){
        return new ListUtil();
    }

    @Override
    public void run(String... args) throws Exception {
        log.info(dummyLogger().toString());
    }
}
