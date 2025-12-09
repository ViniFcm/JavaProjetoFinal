package util;

import anotacoes.InfoAutor;

public class LeitorAnotacao {

    public static void imprimirInfoAutor(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            if (clazz.isAnnotationPresent(InfoAutor.class)) {
                InfoAutor info = clazz.getAnnotation(InfoAutor.class);
                System.out.println("Classe: " + clazz.getSimpleName()
                        + " | Autor: " + info.nome()
                        + " | Data: " + info.data());
            } else {
                System.out.println("Classe: " + clazz.getSimpleName() + " - sem @InfoAutor.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Classe não encontrada: " + className);
        }
    }

    public static void imprimirParaTodas(String... classNames) {
        for (String cn : classNames) {
            imprimirInfoAutor(cn);
        }
    }
}
