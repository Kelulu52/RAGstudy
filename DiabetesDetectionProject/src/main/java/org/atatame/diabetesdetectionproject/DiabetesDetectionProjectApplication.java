package org.atatame.diabetesdetectionproject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@MapperScan("org.atatame.diabetesdetectionproject.mapper")
@ServletComponentScan
@SpringBootApplication
public class DiabetesDetectionProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiabetesDetectionProjectApplication.class, args);
    }

}
