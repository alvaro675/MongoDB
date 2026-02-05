package com.example;


import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

import org.bson.*;

import com.mongodb.BasicDBObject;

public class Main {
    public static void main(String[] args) {
        Empleados empleados= new Empleados();
/*
         Document datos= new Document("Emp_no",1).append("nombre", "Juan").append("dep", 10).append("salario", 1000).append("fechaalta", "10/10/1999");


            Document datos1= new Document("Emp_no",2).append("nombre", "Alicia").append("dep", 10).append("salario", 1400).append("fechaalta", "7/08/2000").append("officio", "Profesora");

            Document datos2= new Document("Emp_no",3).append("nombre", "María Jesus").append("dep", 20).append("salario", 1500).append("fechaalta", "05/01/2005").append("officio", "Analista").append("commisión", 100);

            Document datos3= new Document("Emp_no",4).append("nombre", "Alberto").append("dep", 20).append("salario", 1100).append("fechaalta", "15/11/2001");

            Document datos4= new Document("Emp_no",5).append("nombre", "Fernando").append("dep", 30).append("salario", 1400).append("fechaalta", "20/11/1999").append("officio", "Analista").append("commisión", 100);
           

        //empleados.crearEmpleado();

        Document[] datosempleados= new Document[]{datos,datos1,datos2,datos3,datos4};


        for (Document document : datosempleados) {
            empleados.insertarEmpleado(document);
        }
        */

//Bson b= new BasicDBObject(null, empleados)

//Bson b= new Document("dep", 10);      //.append("dep", 20);

Bson filtro= Filters.or(Filters.eq("dep", 10), Filters.eq("dep", 20));

Bson filtro2= Filters.or(Filters.gt("salario", 1300), Filters.eq("oficio", "Profesora"));
//Bson filtro2= Filters.in("dep", 10,20); Tambien sirve
empleados.buscarEmpleados(filtro);

empleados.buscarEmpleados(filtro2);




Bson c= new BasicDBObject("officio", "Analista");
Bson u= Updates.inc("salario", 100);
//Document d= new Document("salario", 100 );


empleados.actualizarEmpleados(c,u);
//Bson c= new BasicDBObject(); 
//Bson c= Filters.exists("commisión");
//Bson u= Updates.inc("commisión", -20 );





//empleados.borrarEmpleados(b);
Bson a= new BasicDBObject(); 

empleados.buscarEmpleados(a);

        




    }
}

//$out
//$merge

//Bson filtro= and(
//regex("nombre","^Al"),//regex para buscar a base de un modelo en este caso todos los que empiecen por Al
//);