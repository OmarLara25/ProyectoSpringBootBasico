package com.ebac.modulo61.injection;

import com.ebac.modulo61.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServicioAutowired {

    @Autowired
    private Model model;

    public void ejecutar() {
        System.out.println(model.conectarBaseDatos());
    }
}
