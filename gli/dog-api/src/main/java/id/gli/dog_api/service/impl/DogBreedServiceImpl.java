package id.gli.dog_api.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.gli.dog_api.dto.DogBreedRequest;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.repository.DogBreedRepository;
import id.gli.dog_api.service.DogBreedService;
import id.gli.dog_api.utils.ResponseUtils;

@Service
public class DogBreedServiceImpl implements DogBreedService {

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogBreedRepository dogBreedRepository;

	public List<DogBreed> getAllBreeds() {
		return dogBreedRepository.findAll();
	}

	public Optional<DogBreed> getBreedById(Long id) {
		return dogBreedRepository.findById(id);
	}

	public DogBreed createBreed(DogBreedRequest breedRequest) {
		DogBreed breed = new DogBreed();
		BeanUtils.copyProperties(breedRequest, breed, ResponseUtils.getNullPropertyNames(breedRequest));
		return dogBreedRepository.save(breed);
	}

	public DogBreed updateBreed(Long id, DogBreedRequest updatedBreed) {
		return dogBreedRepository.findById(id).map(breed -> {
			BeanUtils.copyProperties(updatedBreed, breed, ResponseUtils.getNullPropertyNames(updatedBreed));
			return dogBreedRepository.save(breed);
		}).orElseThrow(() -> new RuntimeException("Breed not found with id: " + id));
	}

	public void deleteBreed(Long id) {
		dogBreedRepository.deleteById(id);
	}
}
