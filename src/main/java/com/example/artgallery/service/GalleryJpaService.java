package com.example.artgallery.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.NoSuchElementException;
import java.util.*;
import com.example.artgallery.model.*;
import com.example.artgallery.repository.*;

@Service
public class GalleryJpaService implements GalleryRepository{

    @Autowired
    private ArtistJpaRepository artistJpaRepository;

    @Autowired
    private GalleryJpaRepository galleryJpaRepository;

    @Override
    public ArrayList<Gallery> getGalleries(){
        List<Gallery> GalleryList = galleryJpaRepository.findAll();
        ArrayList<Gallery> galleries = new ArrayList<>(GalleryList);
        return galleries;
    }
    @Override
    public Gallery getGalleryById(int galleryId){
        try{
            Gallery gallery = galleryJpaRepository.findById(galleryId).get();
            return gallery;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public Gallery addGallery(Gallery gallery){
        try{
            List<Integer> artistIds = new ArrayList<>();
            for (Artist artist : gallery.getArtists()){
                artistIds.add(artist.getArtistId());
            }
            List<Artist> artists  = artistJpaRepository.findAllById(artistIds);
            if (artistIds.size()!=artists.size()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Some artists are not found");
            }
            gallery.setArtists(artists);

            return galleryJpaRepository.save(gallery);
        }
        catch(NoSuchElementException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }


    @Override
    public Gallery updateGallery(int galleryId,Gallery gallery){
        try{
            Gallery existingGallery = galleryJpaRepository.findById(galleryId).get();
            if (gallery.getGalleryName()!=null){
                existingGallery.setGalleryName(gallery.getGalleryName());
            }
            if (gallery.getLocation()!=null){
                existingGallery.setLocation(gallery.getLocation());
            }
            if (gallery.getArtists()!=null){
                List<Integer> artistIds = new ArrayList<>();
                for (Artist artist : gallery.getArtists()){
                    artistIds.add(artist.getArtistId());
                }
                List<Artist> artists = artistJpaRepository.findAllById(artistIds);
                if (artistIds.size()!=artists.size()){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Some artists are not found");
                }
                existingGallery.setArtists(artists);
            }
            return galleryJpaRepository.save(existingGallery);
        }
        catch(NoSuchElementException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }


    @Override
    public void deleteGallery(int galleryId){
        try{
            galleryJpaRepository.deleteById(galleryId);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }

    @Override
    public List<Artist> getGalleryArtists(int galleryId){
        try{
            Gallery gallery = galleryJpaRepository.findById(galleryId).get();
            return gallery.getArtists();
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}