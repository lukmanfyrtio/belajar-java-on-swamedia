package id.gli.dog_api.controller;

import java.util.LinkedHashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import id.gli.dog_api.client.DogCeoClient;
import id.gli.dog_api.dto.ResponseDTO;
import id.gli.dog_api.utils.ResponseUtils;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Dog API", description = "API for retrieving dog breeds and sub-breeds from the Dog CEO API, with response formatting.")
public class DogApiController {

	//singleton because its annotated as component so will create one spring bean 
	@Autowired
	private DogCeoClient dogCeoClient;

	@GetMapping("/breeds/list/all")
	public ResponseEntity<ResponseDTO<LinkedHashMap<String, String[]>>> getAllBreeds() {
		LinkedHashMap<String, String[]> result = dogCeoClient.getAllBreedsFormmatedResponse();
		return ResponseUtils.createSuccessResponse(result, "Breeds fetched successfully");
	}

	@GetMapping("/breed/{breed}/list")
	public ResponseEntity<ResponseDTO<List<String>>> getAllSubBreeds(
			@PathVariable(name = "breed") String breed) {
		return ResponseUtils.createSuccessResponse(dogCeoClient.getAllSubBreeds(breed), "Breeds fetched successfully");
	}

	@GetMapping("/breed/{breed}/images")
	public ResponseEntity<ResponseDTO<List<String>>> getAllBreedsImages(
			@PathVariable(name = "breed") String breed) {
		return ResponseUtils.createSuccessResponse(dogCeoClient.getAllBreedImages(breed),
				"Breeds fetched successfully");
	}

	@GetMapping("/breed/{breed}/{subBreed}/images")
	public ResponseEntity<ResponseDTO<List<String>>> getAllSubBreedsImages(
			@PathVariable(name = "breed") String breed, @PathVariable(name = "subBreed") String subBreed) {
		return ResponseUtils.createSuccessResponse(dogCeoClient.getAllSubBreedImages(breed, subBreed),
				"Breeds fetched successfully");
	}


}
