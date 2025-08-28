package com.example.artgallery.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import com.example.artgallery.model.*;
import com.example.artgallery.service.ArtistJpaService;

@RestController
public class ArtistController{

    @Autowired
    public ArtistJpaService artistService;

    @GetMapping("/galleries/artists")
    public ArrayList<Artist> getArtists(){
        return artistService.getArtists();
    }

    @GetMapping("/galleries/artists/{artistId}")
    public Artist getArtistById(@PathVariable("artistId") int artistId){
        return artistService.getArtistById(artistId);
    }
    @PostMapping("/galleries/artists")
    public Artist addArtist(@RequestBody Artist artist){
        return artistService.addArtist(artist);
    }
    @PutMapping("/galleries/artists/{artistId}")
    public Artist updateArtist(@PathVariable("artistId") int artistId,@RequestBody Artist artist){
        return artistService.updateArtist(artistId,artist);
    }
    @DeleteMapping("/galleries/artists/{artistId}")
    public void deleteArtist(@PathVariable("artistId") int artistId){
        artistService.deleteArtist(artistId);
    }
    @GetMapping("/artists/{artistId}/galleries")
    public List<Gallery> getArtistGalleries(@PathVariable("artistId") int artistId){
        return artistService.getArtistGalleries(artistId);
    }

    @GetMapping("/artists/{artistId}/arts")
    public ArrayList<Art> getArtistArts(@PathVariable("artistId") int artistId){
        return artistService.getArtistArts(artistId);
    }
}