package br.com.ciandt.cvc.hotelgateway.domain.model;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import io.quarkus.mongodb.panache.common.MongoEntity;
import java.util.ArrayList;
import java.util.List;

@MongoEntity(collection="hotels")
public class Hotel extends PanacheMongoEntity {
    public String name;
    public String city;
    public String country;
    public Integer rating;
    public List<Room> rooms = new ArrayList<>();
}
