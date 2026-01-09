package id.gli.dog_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.gli.dog_api.model.SubBreed;

@Repository
public interface DogSubBreedRepository extends JpaRepository<SubBreed, Long> {
	Optional<SubBreed> findByName(String name);
}
