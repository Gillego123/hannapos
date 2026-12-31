package com.hannapos;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Theme("hannapos")
public class HannaPosApplication implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(HannaPosApplication.class, args);
    }
}
