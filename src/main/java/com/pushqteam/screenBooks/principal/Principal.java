package com.pushqteam.screenBooks.principal;

import com.pushqteam.screenBooks.model.Datos;
import com.pushqteam.screenBooks.model.DatosLibros;
import com.pushqteam.screenBooks.service.ConsumoAPI;
import com.pushqteam.screenBooks.service.ConvierteDatos;
import com.pushqteam.screenBooks.service.IConvierteDatos;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner teclado = new Scanner(System.in);

    private static final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    public void muestraElMenu() {
        var json = consumoAPI.obtenerDatos(URL_BASE);
        System.out.println(json);

        var datos = conversor.obtenerDatos(json, Datos.class);
        System.out.println(datos);

        //Top 10 mas descargados
        System.out.println("Top 10 mas descargados");
        datos.resultados().stream()
                .sorted(Comparator.comparing(DatosLibros::numeroDeDescargas).reversed())
                .limit(10)
                .map(l -> l.titulo().toUpperCase())
                .forEach(System.out::println);

        //Buscar libro
        System.out.println("Ingrese el nombre del libroque desea buscar");
        var tituloLibro = teclado.nextLine();
        json = consumoAPI.obtenerDatos(URL_BASE+"?search="+tituloLibro.replace(" ","+"));
        var datosBusqueda = conversor.obtenerDatos(json, Datos.class);
        Optional<DatosLibros> librosBuscados = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(tituloLibro.toUpperCase()))
                .findFirst();
        if (librosBuscados.isPresent()) {
            System.out.println("Libros encontrados");
            System.out.println(librosBuscados.get());
        } else {
            System.out.println("Libro no encontrado");
        }

        //Trabajando con estadisticas
        DoubleSummaryStatistics est = datos.resultados().stream()
                .filter(d -> d.numeroDeDescargas()>0)
                .collect(Collectors.summarizingDouble(DatosLibros::numeroDeDescargas));

        System.out.println("Cantidad media de descargas: "+est.getAverage());
        System.out.println("Cantidad maxima de descargas: "+est.getMax());
        System.out.println("Cantidad minima de descargas: "+est.getMin());
        System.out.println("Cantidad de registros evaluados para calcular las estadísticas: "+est.getCount());
    }
 }
