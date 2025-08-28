package com.example.artgallery.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.example.artgallery.model.Gallery;
import javax.persistence.*;
import java.util.*;

@Entity
@Table(name="artist")
public class Artist{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int artistId;
    @Column(name= "name")
    private String artistName;
    @Column(name="genre")
    private String genre;
    @ManyToMany(mappedBy="artists")
    @JsonIgnoreProperties("artists")
    private List<Gallery> galleries	 = new ArrayList<>();

    public Artist(){}

    public Artist(int artistId,String artistName,String genre){
        this.artistId = artistId;
        this.artistName = artistName;
        this.genre = genre;
    }

    public int getArtistId(){
        return artistId;
    }
    public String getArtistName(){
        return artistName;
    }
    public String getGenre(){
        return genre;
    }
    public List<Gallery> getGalleries(){
        return galleries;
    }
    public void setArtistId(int artistId){
        this.artistId = artistId;
    }
    public void setArtistName(String artistName){
        this.artistName = artistName;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }
    public void setGalleries(List<Gallery> galleries){
        this.galleries = galleries;
    }
}