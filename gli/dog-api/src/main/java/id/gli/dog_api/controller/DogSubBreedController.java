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

import id.gli.dog_api.dto.DogSubBreedRequest;
import id.gli.dog_api.dto.ResponseDTO;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.service.DogSubBreedService;
import id.gli.dog_api.utils.ResponseUtils;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Dog Sub Breed API", description = "API for CRUD operations on dog sub breeds")
@RestController
@RequestMapping("/sub-breed")
public class DogSubBreedController {
	//singleton because its annotated as service so will create one spring bean /one object 
	@Autowired
	private DogSubBreedService subBreedService;

	@GetMapping
	public ResponseEntity<ResponseDTO<List<SubBreed>>> subBreedService() {
		List<SubBreed> breeds = subBreedService.getAllSubBreeds();
		return ResponseUtils.createSuccessResponse(breeds, "Sub Breeds fetched successfully");
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseDTO<SubBreed>> getSubBreedById(@PathVariable(name = "id") Long id) {
		Optional<SubBreed> breed = subBreedService.getSubBreedById(id);
		if (breed.isPresent()) {
			return ResponseUtils.createSuccessResponse(breed.get(), "Sub Breed found");
		} else {
			return ResponseUtils.createErrorResponse("Sub Breed not found with id: " + id, null, HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping("{breedName}")
	public ResponseEntity<ResponseDTO<SubBreed>> createSubBreed(@PathVariable(name = "breedName") String breedName,
			@RequestBody DogSubBreedRequest subBreed) {
		SubBreed createdBreed = subBreedService.createSubBreed(subBreed, breedName);
		return ResponseUtils.createCreationResponse(createdBreed, "Sub Breed created successfully");
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseDTO<SubBreed>> updateSubBreed(@PathVariable(name = "id") Long id,
			@RequestBody DogSubBreedRequest updatedBreed) {
		try {
			SubBreed updatedSubBreed = subBreedService.updateSubBreed(id, updatedBreed);
			return ResponseUtils.createSuccessResponse(updatedSubBreed, "Sub Breed updated successfully");
		} catch (Exception e) {
			return ResponseUtils.createErrorResponse(e.getMessage(), null, HttpStatus.NOT_FOUND);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseDTO<Void>> deleteSubBreed(@PathVariable(name = "id") Long id) {
		subBreedService.deleteSubBreed(id);
		return ResponseUtils.createSuccessResponse(null, "Sub Breed deleted successfully");
	}

}
