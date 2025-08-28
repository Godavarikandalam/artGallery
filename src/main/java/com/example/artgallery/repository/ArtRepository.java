package com.example.artgallery.repository;
import java.util.*;
import org.springframework.stereotype.Repository;
import com.example.artgallery.model.*;

@Repository
public interface ArtRepository{
    
    ArrayList<Art> getArts();
    Art getArtById(int artId);
    Art addArt(Art art);
    Art updateArt(int artId,Art art);
    void deleteArt(int artId);
    Artist getArtArtist(int artId);
}