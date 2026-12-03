package com.ebac.modulo61.injection;

import com.ebac.modulo61.model.Model;
import org.springframework.stereotype.Component;

@Component
public class ServicioSetter {

    private Model model;

    public void setModel(Model model){
        this.model = model;
    }

    public void ejecutar(){
        System.out.println(model.conectarBaseDatos());
    }

}
