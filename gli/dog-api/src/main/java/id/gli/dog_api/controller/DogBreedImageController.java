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

import id.gli.dog_api.dto.DogImageRequest;
import id.gli.dog_api.dto.ResponseDTO;
import id.gli.dog_api.model.DogImage;
import id.gli.dog_api.service.DogImageService;
import id.gli.dog_api.utils.ResponseUtils;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Dog Breed Image API", description = "API for CRUD operations on dog breed images")
@RestController
@RequestMapping("/breed-image")
public class DogBreedImageController {

	//singleton because its annotated as service so will create one spring bean 
	@Autowired
	private DogImageService dogImageService;

	@GetMapping
	public ResponseEntity<ResponseDTO<List<DogImage>>> getAllDogImages() {
		List<DogImage> breeds = dogImageService.getAllDogImages();
		return ResponseUtils.createSuccessResponse(breeds, "Breed Image fetched successfully");
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO<DogImage>> getDogImageById(@PathVariable(name = "id") Long id) {
		Optional<DogImage> breed = dogImageService.getDogImageById(id);
		if (breed.isPresent()) {
			return ResponseUtils.createSuccessResponse(breed.get(), "Dog Image found");
		} else {
			return ResponseUtils.createErrorResponse("Breed Image not found with id: " + id, null, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping("{subBreedName}")
	public ResponseEntity<ResponseDTO<DogImage>> createDogImage(@PathVariable(name = "subBreedName")String subBreedName, @RequestBody DogImageRequest breed) {
		DogImage createdBreed = dogImageService.createDogImage(breed, subBreedName);
		return ResponseUtils.createCreationResponse(createdBreed, "Breed Image created successfully");
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseDTO<DogImage>> updateDogImage(@PathVariable(name = "id") Long id,
			@RequestBody DogImageRequest updatedBreed) {
		try {
			DogImage updatedSubBreed = dogImageService.updateDogImage(id, updatedBreed);
			return ResponseUtils.createSuccessResponse(updatedSubBreed, "Breed Image updated successfully");
		} catch (Exception e) {
			return ResponseUtils.createErrorResponse(e.getMessage(), null, HttpStatus.NOT_FOUND);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseDTO<Void>> dogImageService(@PathVariable(name = "id") Long id) {
		dogImageService.deleteDogImage(id);
		return ResponseUtils.createSuccessResponse(null, "Breed Image deleted successfully");
	}

}
