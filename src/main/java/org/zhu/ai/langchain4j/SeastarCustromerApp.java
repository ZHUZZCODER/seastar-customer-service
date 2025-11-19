package org.zhu.ai.langchain4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SeastarCustromerApp {

    public static void main(String[] args) {
        SpringApplication.run(SeastarCustromerApp.class,args);
    }
}
