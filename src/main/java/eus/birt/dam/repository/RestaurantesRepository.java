package eus.birt.dam.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import eus.birt.dam.domain.Restaurantes;
import java.util.List;

public interface RestaurantesRepository extends MongoRepository<Restaurantes, String> {
    // Métodos de consulta personalizados
    List<Restaurantes> findByMunicipality(String municipality);
    List<Restaurantes> findByRestorationType(String restorationType);
    List<Restaurantes> findByMichelinStarNotNull();
    List<Restaurantes> findByAccesibility(String accesibility);
    List<Restaurantes> findByTerritory(String territory);
    
    // Búsqueda por nombre (parcial, insensible a mayúsculas)
    List<Restaurantes> findByDocumentNameContainingIgnoreCase(String name);
    
    // Búsqueda por coordenadas aproximadas (ejemplo)
    List<Restaurantes> findByLatwgs84Between(String latMin, String latMax);
}
