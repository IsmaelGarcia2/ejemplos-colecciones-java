package org.ismaelg.ejemplos.map;


import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EjemploHashMap {
    public static void main(String[] args) {

        Map<String, String> persona = new HashMap<>();
        System.out.println("Contiene elementos= "+ !persona.isEmpty());
        persona.put(null,"1234");
        persona.put("nombre","John");
        persona.put("apellido","Doe");
        persona.put("apellidoPaterno","Doe");
        persona.put("eMail","john.doe@gmail.com");
        persona.put("edad", "30");
        System.out.println("persona = " + persona);

        Map<String, String> direccion = new HashMap<>();
        direccion.put("pais", "USA");
        direccion.put("estado", "USA");
        direccion.put("ciudad", "USA");
        direccion.put("calle", "USA");
        
        String nombre = persona.get("nombre");
        System.out.println("nombre = " + nombre);
        String apellido = persona.get("apellido");
        System.out.println("apellido = " + apellido);

        //String apellidoPaterno = persona.remove("apellidoPaterno");
        boolean b = persona.remove("apellidoPaterno","Doe");
        System.out.println("Eliminado = " + b);
        System.out.println("Persona= "+ persona);
        
        boolean b2 = persona.containsKey("apellidoPaterno");
        System.out.println("b2 = " + b2);
        
        b2 = persona.containsValue("john.de@gmail.com");
        System.out.println("b2 = " + b2);
        System.out.println("=====================================");
        Collection<Object> valores = persona.values();
        for (Object v : valores){
            System.out.println("v = " + v);
        }
        System.out.println("=================keySet====================");
        Set<String> llaves = persona.keySet();
        for (String k: llaves){
            System.out.println("k = " + k);
        }
        System.out.println("=======================entrySet==============");
        for (Map.Entry<String, Object > par: persona.entrySet()){
            System.out.println(par.getKey() + " => "+ par.getValue());
        }

        System.out.println("================keySet=====================");
        for (String llave: persona.keySet()){
            String valor = persona.get(llave);
            System.out.println(llave+ " => "+ valor);
        }

        System.out.println("==============Java 8 =======================");
        persona.forEach((llave,valor) ->{
            System.out.println(llave+ " => " +valor);
        });

        System.out.println("Total: " + persona.size());
        System.out.println("Contiene elementos= "+ !persona.isEmpty());
        boolean b3 = persona.replace("nombre", "Juan", "Andres");
        System.out.println("b3 = " + b3);
        System.out.println("persona = " + persona);

    }
}
