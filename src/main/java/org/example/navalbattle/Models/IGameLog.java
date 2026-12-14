package org.example.navalbattle.Models;


public interface IGameLog {
    default void logEvent(String mensaje) {
        System.out.println("[LOG]: " + mensaje);
    }
}