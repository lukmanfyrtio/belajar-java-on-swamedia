package id.gli.dog_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.gli.dog_api.model.DogBreed;

@Repository
public interface DogBreedRepository extends JpaRepository<DogBreed, Long> {
	Optional<DogBreed> findByName(String name);
}
