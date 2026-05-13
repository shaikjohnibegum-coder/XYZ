package com.example.xyz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class XyzApplication {

    public static void main(String[] args)
    {
        int a=23;
        int b=4;
        int c=a+b;
        System.out.println(c);
        System.out.println(a+b);
        SpringApplication.run(XyzApplication.class, args);
    }

}
