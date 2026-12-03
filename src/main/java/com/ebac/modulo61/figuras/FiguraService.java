package com.ebac.modulo61.figuras;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class FiguraService {

    @Autowired
    @Qualifier("rectangulo")
    private Figura rectangulo;


    @Autowired
    @Qualifier("circulo")
    private Figura circulo;

    public void dibujarRectangulo(){
        rectangulo.dibujar();
    }

    public void dibujarCirculo(){
        circulo.dibujar();
    }

}
