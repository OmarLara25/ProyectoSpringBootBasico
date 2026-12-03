package com.ebac.modulo61.service;


import com.ebac.modulo61.model.DataBase;

public class Service {

    private final DataBase dataBase;

    public Service(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    public void ejecutar() {
        System.out.println(dataBase.conectar());
    }
}
