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
public class ArtistJpaService implements ArtistRepository{

    @Autowired
    private ArtistJpaRepository artistJpaRepository;

    @Autowired
    private GalleryJpaRepository galleryJpaRepository;

    @Autowired
    private ArtJpaRepository artJpaRepository;

    @Override
    public ArrayList<Artist> getArtists(){
        List<Artist> artistlist = artistJpaRepository.findAll();
        ArrayList<Artist> artists = new ArrayList<>(artistlist);
        return artists;
    }


    @Override
    public Artist getArtistById(int artistId){
        try{
            Artist artist = artistJpaRepository.findById(artistId).get();
            return artist;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Artist addArtist(Artist artist){
        try{
            List<Integer> galleryIds = new ArrayList<>();
            for (Gallery gallery: artist.getGalleries()){
                galleryIds.add(gallery.getGalleryId());
            }
            List<Gallery> galleries = galleryJpaRepository.findAllById(galleryIds);
            if (galleryIds.size()!= galleries.size()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Some galleries are not found");
            }
            artist.setGalleries(galleries);
            for (Gallery gallery : galleries){
                gallery.getArtists().add(artist);
            }
            Artist savedArtist =  artistJpaRepository.save(artist);
            galleryJpaRepository.saveAll(galleries);
            return savedArtist;
        }
        catch(NoSuchElementException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public Artist updateArtist(int artistId,Artist artist){
        try{
            Artist existingArtist = artistJpaRepository.findById(artistId).get();
            if (artist.getArtistName()!=null){
                existingArtist.setArtistName(artist.getArtistName());
            }
            if (artist.getGenre()!=null){
                existingArtist.setGenre(artist.getGenre());
            }
            if (artist.getGalleries()!=null){
                List<Gallery> galleryList = existingArtist.getGalleries();
                for (Gallery gallery : galleryList){
                    gallery.getArtists().remove(existingArtist);
                }
                galleryJpaRepository.saveAll(galleryList);

                List<Integer> galleryIds = new ArrayList<>();
                for (Gallery gallery:artist.getGalleries()){
                    galleryIds.add(gallery.getGalleryId());
                }
                List<Gallery> galleries = galleryJpaRepository.findAllById(galleryIds);
                if (galleryIds.size()!=galleries.size()){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Some galleries are not found");
                }
                for (Gallery gallery:galleries){
                    gallery.getArtists().add(existingArtist);
                }
                galleryJpaRepository.saveAll(galleries);
                existingArtist.setGalleries(galleries);
            }
            return artistJpaRepository.save(existingArtist);
        }
        catch(NoSuchElementException e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public void deleteArtist(int artistId){
        try{
            Artist artist = artistJpaRepository.findById(artistId).get();

            ArrayList<Art> arts = artJpaRepository.findByArtist(artist);
            for (Art art:arts){
                art.setArtist(null);
            }
            artJpaRepository.saveAll(arts);

            List<Gallery> galleries = artist.getGalleries();
            for (Gallery gallery : galleries){
                gallery.getArtists().remove(artist);
            }
            galleryJpaRepository.saveAll(galleries);
            
            artistJpaRepository.deleteById(artistId);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }


    @Override
    public List<Gallery> getArtistGalleries(int artistId){
        try{
            Artist artist = artistJpaRepository.findById(artistId).get();
            return artist.getGalleries();
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
    @Override
    public ArrayList<Art> getArtistArts(int artistId){
        try{
            Artist artist = artistJpaRepository.findById(artistId).get();
            ArrayList<Art> arts = artJpaRepository.findByArtist(artist);
            return arts;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}