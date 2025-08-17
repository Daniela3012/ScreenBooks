package com.pushqteam.screenBooks.service;

public interface IConvierteDatos {
    <T> T obtenerDatos(String json, Class<T> clase);
}
