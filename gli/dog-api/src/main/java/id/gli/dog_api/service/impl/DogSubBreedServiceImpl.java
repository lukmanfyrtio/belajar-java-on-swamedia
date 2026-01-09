package id.gli.dog_api.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.gli.dog_api.dto.DogSubBreedRequest;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.repository.DogBreedRepository;
import id.gli.dog_api.repository.DogSubBreedRepository;
import id.gli.dog_api.service.DogSubBreedService;
import id.gli.dog_api.utils.ResponseUtils;

@Service
public class DogSubBreedServiceImpl implements DogSubBreedService {

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogSubBreedRepository dogSubBreedRepository;

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogBreedRepository breedRepository;

	@Override
	public List<SubBreed> getAllSubBreeds() {
		return dogSubBreedRepository.findAll();
	}

	@Override
	public Optional<SubBreed> getSubBreedById(Long id) {
		return dogSubBreedRepository.findById(id);
	}

	@Override
	public SubBreed createSubBreed(DogSubBreedRequest subBreedRequest, String breadName) {
		Optional<DogBreed> optDogBreed = breedRepository.findByName(breadName);
		if (optDogBreed.isEmpty()) {
			throw new RuntimeException("Breed not found with name: " + breadName);
		}
		SubBreed subBreed = new SubBreed();
		subBreed.setDogBreed(optDogBreed.get());
		BeanUtils.copyProperties(subBreed, subBreedRequest, ResponseUtils.getNullPropertyNames(subBreed));
		return dogSubBreedRepository.save(subBreed);
	}

	@Override
	public SubBreed updateSubBreed(Long id, DogSubBreedRequest updatedSubBreed) {
		return dogSubBreedRepository.findById(id).map(subBreed -> {
			BeanUtils.copyProperties(updatedSubBreed, subBreed, ResponseUtils.getNullPropertyNames(updatedSubBreed));
			return dogSubBreedRepository.save(subBreed);
		}).orElseThrow(() -> new RuntimeException("Sub Breed not found with id: " + id));
	}

	@Override
	public void deleteSubBreed(Long id) {
		dogSubBreedRepository.deleteById(id);
	}

}
