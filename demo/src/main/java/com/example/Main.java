package com.example;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.BasicDBObject;

public class Main {
    public static void main(String[] args) {

        Xogo xogo= new Xogo();


        xogo.crearPartida();

        Document d= new Document("xogador","Mario").append("xogo", "SpaceInvaders").append("puntuacion", 1200).append("duracion", 1500).append("nivel", 3);

        xogo.insertarPartida(d);


        xogo.buscarPartida();


        xogo.buscarPartidaMaisCurta(d);




    }
}