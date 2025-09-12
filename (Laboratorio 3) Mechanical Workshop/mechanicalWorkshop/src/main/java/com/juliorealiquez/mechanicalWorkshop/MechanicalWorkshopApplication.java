
package com.juliorealiquez.mechanicalWorkshop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MechanicalWorkshopApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(MechanicalWorkshopApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Api Funcionanado");
    }
}