package com.ebac.modulo61.model;

import org.springframework.stereotype.Component;

@Component
public class Model {

    public String conectarBaseDatos(){
        return "Conexión a la base de datos establecida correctamente";
    }

}
