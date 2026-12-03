package com.ebac.modulo61.configuration;

import com.ebac.modulo61.figuras.Rectangulo;
import com.ebac.modulo61.figuras.Circulo;
import com.ebac.modulo61.injection.ServicioAutowired;
import com.ebac.modulo61.injection.ServicioConstructor;
import com.ebac.modulo61.injection.ServicioSetter;
import com.ebac.modulo61.model.Model;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.ebac.modulo61.figuras.FiguraService;
import com.ebac.modulo61.service.Service;

import java.lang.annotation.Annotation;

public class Contexto {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext contexto =
                new AnnotationConfigApplicationContext();



        // Registrar el componente Model y los servicios
        contexto.register(
                Model.class,
                ServicioSetter.class,
                ServicioConstructor.class,
                ServicioAutowired.class,
                AppConfiguration.class,
                FiguraService.class,
                Rectangulo.class,
                Circulo.class
        );


        // Inicializar el contexto
        contexto.refresh();

        // Recuperar los Beans
        ServicioSetter servicioSetter =
                contexto.getBean(ServicioSetter.class);

        ServicioConstructor servicioConstructor =
                contexto.getBean(ServicioConstructor.class);

        ServicioAutowired servicioAutowired =
                contexto.getBean(ServicioAutowired.class);

        // Ejecutar los servicios
        System.out.println("=== INYECCIÓN POR SETTER ===");
        servicioSetter.setModel(contexto.getBean(Model.class));
        servicioSetter.ejecutar();

        System.out.println("=== INYECCIÓN POR CONSTRUCTOR ===");
        servicioConstructor.ejecutar();

        System.out.println("=== INYECCIÓN CON @Autowired ===");
        servicioAutowired.ejecutar();

        System.out.println("=== CONFIGURACIÓN CON @Bean ===");

        Service service = contexto.getBean(Service.class);
        service.ejecutar();


        FiguraService figuraService = contexto.getBean(FiguraService.class);

        System.out.println("=== INYECCIÓN DE DEPENDENCIAS CON @QUALIFIER ===");

        figuraService.dibujarCirculo();
        figuraService.dibujarRectangulo();

        contexto.close();

    }

}
