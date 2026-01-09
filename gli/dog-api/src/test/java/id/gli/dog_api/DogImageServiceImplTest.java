package id.gli.dog_api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import id.gli.dog_api.dto.DogImageRequest;
import id.gli.dog_api.model.DogImage;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.repository.DogImageRepository;
import id.gli.dog_api.repository.DogSubBreedRepository;
import id.gli.dog_api.service.impl.DogImageServiceImpl;

public class DogImageServiceImplTest {

	@Mock
	private DogImageRepository dogImageRepository;

	@Mock
	private DogSubBreedRepository dogSubBreedRepository;

	@InjectMocks
	private DogImageServiceImpl dogImageService;

	private DogImage dogImage;
	private DogImageRequest dogImageRequest;
	private SubBreed subBreed;

	@BeforeEach
	void setUp() {
		// Initialize mocks and the service
		MockitoAnnotations.openMocks(this);

		// Create a mock DogImage object
		dogImage = new DogImage();
		dogImage.setId(1L);
		dogImage.setImageUrl("https://example.com/dog.jpg");

		// Create a mock DogImageRequest
		dogImageRequest = new DogImageRequest();
		dogImageRequest.setImageUrl("https://example.com/dog.jpg");

		// Create a mock SubBreed object
		subBreed = new SubBreed();
		subBreed.setName("Bulldog");
	}

	@Test
    void testGetAllDogImages() {
        // Arrange
        when(dogImageRepository.findAll()).thenReturn(List.of(dogImage));

        // Act
        List<DogImage> dogImages = dogImageService.getAllDogImages();

        // Assert
        assertNotNull(dogImages);
        assertEquals(1, dogImages.size());
        assertEquals("https://example.com/dog.jpg", dogImages.get(0).getImageUrl());
        verify(dogImageRepository, times(1)).findAll();
    }

	@Test
    void testGetDogImageByIdFound() {
        // Arrange
        when(dogImageRepository.findById(1L)).thenReturn(Optional.of(dogImage));

        // Act
        Optional<DogImage> foundDogImage = dogImageService.getDogImageById(1L);

        // Assert
        assertTrue(foundDogImage.isPresent());
        assertEquals("https://example.com/dog.jpg", foundDogImage.get().getImageUrl());
        verify(dogImageRepository, times(1)).findById(1L);
    }

	@Test
    void testGetDogImageByIdNotFound() {
        // Arrange
        when(dogImageRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<DogImage> foundDogImage = dogImageService.getDogImageById(1L);

        // Assert
        assertFalse(foundDogImage.isPresent());
        verify(dogImageRepository, times(1)).findById(1L);
    }

	@Test
    void testCreateDogImageSubBreedNotFound() {
        // Arrange
        when(dogSubBreedRepository.findByName("Bulldog")).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            dogImageService.createDogImage(dogImageRequest, "Bulldog");
        });
        assertEquals("Sub Breed not found with name: Bulldog", exception.getMessage());
        verify(dogSubBreedRepository, times(1)).findByName("Bulldog");
    }

	@Test
    void testCreateDogImage() {
        // Arrange
        when(dogSubBreedRepository.findByName("Bulldog")).thenReturn(Optional.of(subBreed));
        when(dogImageRepository.save(any(DogImage.class))).thenReturn(dogImage);

        // Act
        DogImage createdDogImage = dogImageService.createDogImage(dogImageRequest, "Bulldog");

        // Assert
        assertNotNull(createdDogImage);
        assertEquals("https://example.com/dog.jpg", createdDogImage.getImageUrl());
        verify(dogSubBreedRepository, times(1)).findByName("Bulldog");
        verify(dogImageRepository, times(1)).save(any(DogImage.class));
    }

	@Test
	void testUpdateDogImageFound() {
		// Arrange
		DogImageRequest updatedRequest = new DogImageRequest();
		updatedRequest.setImageUrl("https://example.com/updated_dog.jpg");

		when(dogImageRepository.findById(1L)).thenReturn(Optional.of(dogImage));
		when(dogImageRepository.save(any(DogImage.class))).thenReturn(dogImage);

		// Act
		DogImage updatedDogImage = dogImageService.updateDogImage(1L, updatedRequest);

		// Assert
		assertEquals("https://example.com/updated_dog.jpg", updatedDogImage.getImageUrl());
		verify(dogImageRepository, times(1)).findById(1L);
		verify(dogImageRepository, times(1)).save(any(DogImage.class));
	}

	@Test
	void testUpdateDogImageNotFound() {
		// Arrange
		DogImageRequest updatedRequest = new DogImageRequest();
		updatedRequest.setImageUrl("https://example.com/updated_dog.jpg");

		when(dogImageRepository.findById(1L)).thenReturn(Optional.empty());

		// Act & Assert
		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			dogImageService.updateDogImage(1L, updatedRequest);
		});
		assertEquals("Dog Image not found with id: 1", exception.getMessage());
		verify(dogImageRepository, times(1)).findById(1L);
	}

	@Test
	void testDeleteDogImage() {
		// Arrange
		doNothing().when(dogImageRepository).deleteById(1L);

		// Act
		dogImageService.deleteDogImage(1L);

		// Assert
		verify(dogImageRepository, times(1)).deleteById(1L);
	}
}
