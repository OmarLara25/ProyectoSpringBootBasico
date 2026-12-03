package com.ebac.modulo61.figuras;

import org.springframework.stereotype.Component;

@Component
public class Rectangulo implements Figura {

    @Override
    public void dibujar(){
        System.out.println("Dibujando un Rectángulo");
    }


}
