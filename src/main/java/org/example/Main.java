package org.example;

import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    static void main() {

        ArrayList<HashMap<String,Object>> empleados=new ArrayList<>();
        ArrayList<HashMap<String,Object>> productos=new ArrayList<>();

        HashMap<String,Object> empleado1=new HashMap<>();
        HashMap<String,Object> empleado2=new HashMap<>();
        HashMap<String,Object> empleado3=new HashMap<>();
        HashMap<String,Object> empleado4=new HashMap<>();
        HashMap<String,Object> empleado5=new HashMap<>();

        HashMap<String,Object> producto1=new HashMap<>();
        HashMap<String,Object> producto2=new HashMap<>();
        HashMap<String,Object> producto3=new HashMap<>();
        HashMap<String,Object> producto4=new HashMap<>();
        HashMap<String,Object> producto5=new HashMap<>();

        empleado1.put("id", 1);
        empleado1.put("nombre", "Monica");
        empleado1.put("cargo","Auxilair");
        empleado1.put("salario",1500000);

        empleado2.put("id", 2);
        empleado2.put("nombre", "Luis");
        empleado2.put("cargo","Aseador");
        empleado2.put("salario",1800000);

        empleado3.put("id", 3);
        empleado3.put("nombre", "Maria");
        empleado3.put("cargo","Auxiliar");
        empleado3.put("salario",1900000);

        empleado4.put("id", 4);
        empleado4.put("nombre", "Lorenzo");
        empleado4.put("cargo","Aseador");
        empleado4.put("salario",1700000);

        empleado5.put("id", 5);
        empleado5.put("nombre", "Mauricio");
        empleado5.put("cargo","Auxiliar");
        empleado5.put("salario",1900000);

        empleados.add(empleado1);
        empleados.add(empleado2);
        empleados.add(empleado3);
        empleados.add(empleado4);
        empleados.add(empleado5);

        producto1.put("id", 1);
        producto1.put("nombre", "Papel");
        producto1.put("precioUnitario",2000);
        producto1.put("cantidadEnBodega",1500);

        producto2.put("id", 2);
        producto2.put("nombre", "Pan");
        producto2.put("precioUnitario",1500);
        producto2.put("cantidadEnBodega",3000);

        producto3.put("id", 3);
        producto3.put("nombre", "Fabuloso");
        producto3.put("precioUnitario",7000);
        producto3.put("cantidadEnBodega",1000);

        producto4.put("id", 4);
        producto4.put("nombre", "Detergente");
        producto4.put("precioUnitario",6000);
        producto4.put("cantidadEnBodega",4000);

        producto5.put("id", 5);
        producto5.put("nombre", "BotellaAgua");
        producto5.put("precioUnitario",3000);
        producto5.put("cantidadEnBodega",10000);

        productos.add(producto1);
        productos.add(producto2);
        productos.add(producto3);
        productos.add(producto4);
        productos.add(producto5);


        System.out.println(empleados);
        System.out.println(productos);


    }
}
