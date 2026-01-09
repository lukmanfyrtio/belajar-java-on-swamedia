package id.gli.dog_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.gli.dog_api.model.DogImage;

@Repository
public interface DogImageRepository extends JpaRepository<DogImage, Long> {

}
