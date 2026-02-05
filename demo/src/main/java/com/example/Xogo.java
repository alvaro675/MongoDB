package com.example;

import java.util.Arrays;

import org.bson.BsonDocument;
import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.model.Aggregates;

public class Xogo {
    void crearPartida(){
        try (MongoProvider provider= new MongoProvider()){
            provider.crearColección("Partida");
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }
    void insertarPartida(Document d){
         try (MongoProvider provider= new MongoProvider()){

            provider.obtenerColection("Partida").insertOne(d);
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }

    void buscarPartida(){
        try (MongoProvider provider= new MongoProvider()){

            provider.obtenerColection("Partida").find();
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }
    void buscarPuntuaciontotalXogador(Bson b){
        try (MongoProvider provider= new MongoProvider()){
AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("_id", new BsonDocument())));



        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }


    
}
