package org.ismaelg.ejemplos.set;

import java.util.HashSet;
import java.util.Set;

public class EjemploHashSetBuscarDuplicados {
    public static void main(String[] args) {

        String[] peces = {"Corvina", "Lenguado", "Pejerey","Robalo", "Atun", "Lenguado"};

        Set<String> unicos = new HashSet<>();
        for (String pez: peces){
            if (!unicos.add(pez)){
                System.out.println("Elementos duplicados: "+ pez);
            }
        }
        System.out.println(unicos.size()+ " elemento no duplicados: " + unicos);
    }
}
