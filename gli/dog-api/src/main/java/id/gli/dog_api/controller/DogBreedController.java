package id.gli.dog_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.gli.dog_api.dto.DogBreedRequest;
import id.gli.dog_api.dto.ResponseDTO;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.service.DogBreedService;
import id.gli.dog_api.utils.ResponseUtils;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Dog Breed API", description = "API for CRUD operations on dog breeds")
@RestController
@RequestMapping("/breed")
public class DogBreedController {

	//singleton because its annotated as service so will create one spring bean 
	@Autowired
	private DogBreedService dogBreedService;

	@GetMapping
	public ResponseEntity<ResponseDTO<List<DogBreed>>> getAllBreeds() {
		List<DogBreed> breeds = dogBreedService.getAllBreeds();
		return ResponseUtils.createSuccessResponse(breeds, "Breeds fetched successfully");
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO<DogBreed>> getBreedById(@PathVariable(name = "id") Long id) {
		Optional<DogBreed> breed = dogBreedService.getBreedById(id);
		if (breed.isPresent()) {
			return ResponseUtils.createSuccessResponse(breed.get(), "Breed found");
		} else {
			return ResponseUtils.createErrorResponse("Breed not found with id: " + id, null, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping
	public ResponseEntity<ResponseDTO<DogBreed>> createBreed(@RequestBody DogBreedRequest breed) {
		DogBreed createdBreed = dogBreedService.createBreed(breed);
		return ResponseUtils.createCreationResponse(createdBreed, "Breed created successfully");
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseDTO<DogBreed>> updateBreed(@PathVariable(name = "id") Long id,
			@RequestBody DogBreedRequest updatedBreed) {
		try {
			DogBreed updatedDogBreed = dogBreedService.updateBreed(id, updatedBreed);
			return ResponseUtils.createSuccessResponse(updatedDogBreed, "Breed updated successfully");
		} catch (Exception e) {
			return ResponseUtils.createErrorResponse(e.getMessage(), null, HttpStatus.NOT_FOUND);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseDTO<Void>> deleteBreed(@PathVariable(name = "id") Long id) {
		dogBreedService.deleteBreed(id);
		return ResponseUtils.createSuccessResponse(null, "Breed deleted successfully");
	}

}
