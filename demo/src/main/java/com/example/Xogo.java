package com.example;

import java.nio.channels.Pipe;
import java.util.Arrays;
import java.util.Iterator;

import org.bson.BsonDocument;
import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;
import com.mongodb.internal.operation.AggregateOperation;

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
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("$xogador",Accumulators.sum("PuntuacionSum", "$puntuacion"))));

            Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }

    void buscarPuntuacionMaximaXogador(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("$xogador",Accumulators.max("PuntuacionMax", "$puntuacion"))));
            Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }

        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }
    void buscarPartidaMaisCurta(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("$xogo",Accumulators.min("DuracionMin", "$duracion"))));
            Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }

        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }
    void rankingXogador(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("$xogador",Accumulators.sum("PuntuacionSum", "$puntuacion")),Aggregates.sort(Sorts.descending("PuntuacionSum"))));
            Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }
    }

        void partidasSimplificadas(Bson b){
        try (MongoProvider provider= new MongoProvider()){
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.project(Projections.fields(Projections.include("xogador","xogo","puntuacion"),Projections.excludeId()))));
            Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }
        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }

    }
    void xogosMaisPuntuables(Bson b){
        
        try (MongoProvider provider= new MongoProvider()){
            AggregateIterable<Document> agg=provider.obtenerColection("Partida").aggregate(Arrays.asList(Aggregates.group("$xogo",Accumulators.avg("PuntuacionAvg", "$puntuacion"),Aggregates.sort(Sorts.descending("PuntuacionAvg")))));
           Iterator i= agg.iterator();
            while (i.hasNext()) {
                System.out.println(i.next());               
            }

        }catch (IllegalArgumentException i) {
            // TODO: handle exception
        }catch (Exception e) {
           System.out.println( e.getMessage());
            // TODO: handle exception
        }

    }
    
}
