package eus.birt.dam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import eus.birt.dam.domain.Restaurantes;
import eus.birt.dam.repository.RestaurantesRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@CrossOrigin (origins= {"http://localhost:4200"})
@RestController
@RequestMapping("/api/restaurantes")
public class RestaurantesController {
    
    @Autowired
    RestaurantesRepository restaurantesRepository;

    /**
     * ENDPOINT 1: Obtener todos los restaurantes
     * GET: http://localhost:8099/api/restaurantes
     */
    @GetMapping
    public ResponseEntity<List<Restaurantes>> getAllRestaurantes() {
        try {
            List<Restaurantes> restaurantes = restaurantesRepository.findAll();
            if (restaurantes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(restaurantes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    /**
     * ENDPOINT 2: Obtener restaurantes con estrella Michelin
     * GET: http://localhost:8099/api/restaurantes/michelin
     */
    @GetMapping("/michelin")
    public ResponseEntity<List<Restaurantes>> getRestaurantesMichelin() {
        try {
            List<Restaurantes> allRestaurantes = restaurantesRepository.findAll();
            List<Restaurantes> michelin = new ArrayList<>();
            
            for (Restaurantes r : allRestaurantes) {
                if (r.getMichelinStar() != null && 
                    !r.getMichelinStar().isEmpty() &&
                    !r.getMichelinStar().equals("0")) {
                    michelin.add(r);
                }
            }
            
            if (michelin.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(michelin, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * ENDPOINT 2: Obtener restaurantes por municipio
     * GET: http://localhost:8099/api/restaurantes/municipio/Bilbao
     */
    @GetMapping("/municipio/{municipio}")
    public ResponseEntity<List<Restaurantes>> getRestaurantesByMunicipio(@PathVariable String municipio) {
        try {
            List<Restaurantes> restaurantes = restaurantesRepository.findByMunicipality(municipio);
            if (restaurantes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(restaurantes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * ENDPOINT 3: Obtener restaurantes por tipo (restaurante, bar, cafetería...)
     * GET: http://localhost:8099/api/restaurantes/tipo/Restaurante
     */
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Restaurantes>> getRestaurantesByTipo(@PathVariable String tipo) {
        try {
            List<Restaurantes> restaurantes = restaurantesRepository.findByRestorationType(tipo);
            if (restaurantes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(restaurantes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    /**
     * ENDPOINT 4: Obtener lista de territorios únicos (provincias)
     * GET: http://localhost:8099/api/restaurantes/territorios
     */
    @GetMapping("/territorios")
    public ResponseEntity<List<String>> getTerritorios() {
        try {
            List<Restaurantes> restaurantes = restaurantesRepository.findAll();
            Set<String> territorios = new HashSet<>();
            
            for (Restaurantes r : restaurantes) {
                if (r.getTerritory() != null && !r.getTerritory().isEmpty()) {
                    territorios.add(r.getTerritory());
                }
            }
            
            List<String> listaTerritorios = new ArrayList<>(territorios);
            Collections.sort(listaTerritorios);
            
            return new ResponseEntity<>(listaTerritorios, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * ENDPOINT 5: Buscar restaurantes por nombre
     * GET: http://localhost:8099/api/restaurantes/buscar?nombre=arzak
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Restaurantes>> buscarRestaurantes(@RequestParam String nombre) {
        try {
            List<Restaurantes> restaurantes = restaurantesRepository.findByDocumentNameContainingIgnoreCase(nombre);
            if (restaurantes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(restaurantes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}