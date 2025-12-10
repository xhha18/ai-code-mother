package com.s1xbyte.s1xaicodemother;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy(exposeProxy = true)
@SpringBootApplication
public class S1xAiCodeMotherApplication {

    public static void main(String[] args) {
        SpringApplication.run(S1xAiCodeMotherApplication.class, args);
    }

}
