package com.ebac.modulo61.configuration;

import com.ebac.modulo61.model.DataBase;
import com.ebac.modulo61.service.Service;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean
    public DataBase dataBase() {
        return new DataBase();
    }

    @Bean
    public Service service(DataBase dataBase) {
        return new Service(dataBase);
    }
}
