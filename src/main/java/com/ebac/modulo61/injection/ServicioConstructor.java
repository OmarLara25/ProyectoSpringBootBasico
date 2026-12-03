package com.ebac.modulo61.injection;

import com.ebac.modulo61.model.Model;
import org.springframework.stereotype.Component;

@Component
public class ServicioConstructor {

    private final Model model;

    public ServicioConstructor(Model model) {
        this.model = model;
    }

    public void ejecutar() {
        System.out.println(model.conectarBaseDatos());
    }
}
