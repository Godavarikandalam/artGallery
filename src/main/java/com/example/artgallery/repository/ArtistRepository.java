package com.example.artgallery.repository;
import java.util.*;
import org.springframework.stereotype.Repository;
import com.example.artgallery.model.*;

@Repository
public interface ArtistRepository{

    ArrayList<Artist> getArtists();
    Artist getArtistById(int artistId);
    Artist addArtist(Artist artist);
    Artist updateArtist(int artistId,Artist artist);
    void deleteArtist(int artistId);
    List<Gallery> getArtistGalleries(int artistId);
    ArrayList<Art> getArtistArts(int artistId);
}