package com.example.artgallery.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.example.artgallery.model.Artist;
import javax.persistence.*;
import java.util.*;

@Entity
@Table(name="gallery")
public class Gallery{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int galleryId;
    @Column(name = "name")
    private String galleryName;
    @Column(name="location")
    private String location;
    @ManyToMany
    @JoinTable(
        name = "artist_gallery",
        joinColumns = @JoinColumn(name = "galleryid"),
        inverseJoinColumns = @JoinColumn(name = "artistid")
    )
    @JsonIgnoreProperties("galleries")
    private List<Artist> artists = new ArrayList<>();

    public Gallery(){}

    public Gallery(int galleryId,String galleryName,String location){
        this.galleryId = galleryId;
        this.galleryName = galleryName;
        this.location = location;
    }	

    public int getGalleryId(){
        return galleryId;
    }
    public String getGalleryName(){
        return galleryName;
    }
    public String getLocation(){
        return location;
    }
    public List<Artist> getArtists(){
        return artists;
    }

    public void setGalleryId(int galleryId){
        this.galleryId =  galleryId;
    }
    public void setGalleryName(String galleryName){
        this.galleryName =  galleryName;
    }
    public void setLocation(String location){
        this.location =  location;
    }
    public void setArtists(List<Artist> artists){
        this.artists =  artists;
    }
}