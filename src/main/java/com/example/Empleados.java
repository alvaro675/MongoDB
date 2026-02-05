package com.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.bson.BsonDocument;
import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.BasicDBObject;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Sorts;
import com.example.MongoProvider;

public class Empleados {
    void insertarEmpleado(Document datosEmpleado){
        try (MongoProvider provider= new MongoProvider()){//; Scanner sc= new Scanner(System.in)

           
           //Document[] datosempleados= new Document[]{datos1,datos2,datos3,datos4};

       



           /*for (Document document : datosempleados) {
            provider.obtenerColection("Empleados").insertOne(document);
           }*/

            provider.obtenerColection("Empleados").insertOne(datosEmpleado);
            //provider.obtenerColection("Empleados").insertMany(listadatos);






            

            
        } catch(IllegalArgumentException i){
            System.out.println("no existe esa coleccion");
        }catch (Exception e) {
           System.out.println("Error"+e.getMessage());
        }

    }
    void crearEmpleado(){
        try (MongoProvider provider= new MongoProvider()){
            provider.crearColección("Empleados");
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
        
    }
    void buscarEmpleados(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            
            //provider.obtenerColection("Empleados").find(b).forEach(d -> System.out.println(d.toJson()));
            Iterator i=provider.obtenerColection("Empleados").find(b).iterator();//
            while (i.hasNext()) {
                System.out.println(i.next());
                
                
            }
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }
    void buscarMediaEmpleados(Bson b){// Repasar este
        try (MongoProvider provider= new MongoProvider()){
            
            
            //AggregateIterable<Document> agg= provider.obtenerColection("Empleados").aggregate(Arrays.asList(Aggregates.group("_id", new BsonDocument())));
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }
    void buscarMediaEmpleadosDepto(Bson b){// Repasar este
        try (MongoProvider provider= new MongoProvider()){
            
            //Aggregates.sort(Sorts.ascending("dep"));
            AggregateIterable<Document> agg= provider.obtenerColection("Empleados").aggregate(Arrays.asList(Aggregates.group("$dep",Accumulators.sum("numEmpleados", 1),Accumulators.avg("salarioMedio", "$salario"),Accumulators.max("salarioMaximo", "$salario" ))));
            
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }
    void buscarNombreEmpleadosSalarioMaximo(Bson b){// Repasar este
        try (MongoProvider provider= new MongoProvider()){
            
            //Aggregates.sort(Sorts.ascending("dep"));
            AggregateIterable<Document> agg= provider.obtenerColection("Empleados").aggregate(Arrays.asList(Aggregates.group("$nombre",Accumulators.max("salarioMaximo", "$salario" ))));
            
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }
    void actualizarEmpleados(Bson b, Bson u){
        try (MongoProvider provider= new MongoProvider()){
            provider.obtenerColection("Empleados").find(b);//.forEach(null); //b.projection(fields(include("nombre","notaMedia"),excludeId()))
             
            provider.obtenerColection("Empleados").updateMany( b, u) ; 
                    
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }
    void borrarEmpleados(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            provider.obtenerColection("Empleados").deleteOne(b);
            
        } catch (Exception e) {
            System.out.println("Error"+e.getMessage());
            // TODO: handle exception
        }
    }


    

    
}
    //ArrayList<Document> lista= new ArrayList<>();  
    //provider.obtenerColection("Empleados").find(filtro).into(lista);