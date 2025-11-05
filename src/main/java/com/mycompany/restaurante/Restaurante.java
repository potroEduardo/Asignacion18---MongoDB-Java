/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.restaurante;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.InsertManyResult;
import com.mongodb.client.result.InsertOneResult;
import org.bson.Document;
import org.bson.conversions.Bson;
import java.util.Arrays;
import java.util.List;
/**
 *
 * @author Laptop
 */
public class Restaurante {

    public static void main(String[] args) {
       
        String uri = "mongodb://localhost:27017"; 
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("restaurants");
            MongoCollection<Document> collection = database.getCollection("cafes");

              Document cafePlaza = new Document("name", "Café de la Plaza")
                    .append("stars", 4.3)
                    .append("categories", Arrays.asList("Café", "Postres", "Desayuno"));
                 InsertOneResult resultOne = collection.insertOne(cafePlaza);
          
            List<Document> cafesList = Arrays.asList(
                    new Document("name", "Espresso Express")
                            .append("stars", 4.8)
                            .append("categories", Arrays.asList("Café", "Rápido", "Takeaway")),
                    new Document("name", "The Tea House")
                            .append("stars", 3.9)
                            .append("categories", Arrays.asList("Té", "Infusiones", "Postres")),
                    new Document("name", "Morning Brew")
                            .append("stars", 4.0)
                            .append("categories", Arrays.asList("Café", "Desayuno", "Bakery"))
            );

            InsertManyResult resultMany = collection.insertMany(cafesList);
         

    
            collection.find(Filters.gte("stars", 4.5));
            collection.find(Filters.regex("name", "Café"));
            collection.find(Filters.eq("categories", "Postres"));
            
            Bson filterEstrellas = Filters.and(
                    Filters.gte("stars", 3.0),
                    Filters.lte("stars", 4.3)
            );
            collection.find(filterEstrellas);
            
            collection.find(Filters.regex("name", "^T"));

       
            Bson filterMorning = Filters.eq("name", "Morning Brew");
            Bson updateMorning = Updates.set("stars", 4.5);
            collection.updateOne(filterMorning, updateMorning);

         
            Bson filterCategoria = Filters.in("categories", Arrays.asList("Bakery", "Desayuno"));
            Bson updateIncremento = Updates.inc("stars", 0.2);
            collection.updateMany(filterCategoria, updateIncremento);


            Bson filterPlaza = Filters.eq("name", "Café de la Plaza");
            Bson updateCampos = Updates.combine(
                    Updates.set("phone", "555-111-2222"),
                    Updates.set("open", true)
            );
            collection.updateOne(filterPlaza, updateCampos);

  
            collection.deleteOne(Filters.eq("name", "Espresso Express"));

      
            collection.deleteMany(Filters.lt("stars", 4.0));

  
            Bson filterDeleteCat = Filters.in("categories", Arrays.asList("Takeaway", "Infusiones"));
            collection.deleteMany(filterDeleteCat);
    }
        
    }
   }

