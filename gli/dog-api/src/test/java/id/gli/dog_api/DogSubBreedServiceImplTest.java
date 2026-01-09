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

import id.gli.dog_api.dto.DogSubBreedRequest;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.repository.DogBreedRepository;
import id.gli.dog_api.repository.DogSubBreedRepository;
import id.gli.dog_api.service.impl.DogSubBreedServiceImpl;

public class DogSubBreedServiceImplTest {

	@Mock
	private DogSubBreedRepository dogSubBreedRepository;

	@Mock
	private DogBreedRepository breedRepository;

	@InjectMocks
	private DogSubBreedServiceImpl dogSubBreedService;

	private DogBreed dogBreed;
	private SubBreed subBreed;
	private DogSubBreedRequest dogSubBreedRequest;

	@BeforeEach
	void setUp() {
		// Initialize mocks and the service
		MockitoAnnotations.openMocks(this);

		// Create a mock DogBreed object
		dogBreed = new DogBreed();
		dogBreed.setName("Bulldog");

		// Create a mock SubBreed object
		subBreed = new SubBreed();
		subBreed.setId(1L);
		subBreed.setName("Mini Bulldog");
		subBreed.setDogBreed(dogBreed);

		// Create a mock DogSubBreedRequest
		dogSubBreedRequest = new DogSubBreedRequest();
		dogSubBreedRequest.setName("Mini Bulldog");
	}

	@Test
    void testGetAllSubBreeds() {
        // Arrange
        when(dogSubBreedRepository.findAll()).thenReturn(List.of(subBreed));

        // Act
        List<SubBreed> subBreeds = dogSubBreedService.getAllSubBreeds();

        // Assert
        assertNotNull(subBreeds);
        assertEquals(1, subBreeds.size());
        assertEquals("Mini Bulldog", subBreeds.get(0).getName());
        verify(dogSubBreedRepository, times(1)).findAll();
    }

	@Test
    void testGetSubBreedByIdFound() {
        // Arrange
        when(dogSubBreedRepository.findById(1L)).thenReturn(Optional.of(subBreed));

        // Act
        Optional<SubBreed> foundSubBreed = dogSubBreedService.getSubBreedById(1L);

        // Assert
        assertTrue(foundSubBreed.isPresent());
        assertEquals("Mini Bulldog", foundSubBreed.get().getName());
        verify(dogSubBreedRepository, times(1)).findById(1L);
    }

	@Test
    void testGetSubBreedByIdNotFound() {
        // Arrange
        when(dogSubBreedRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<SubBreed> foundSubBreed = dogSubBreedService.getSubBreedById(1L);

        // Assert
        assertFalse(foundSubBreed.isPresent());
        verify(dogSubBreedRepository, times(1)).findById(1L);
    }

	@Test
    void testCreateSubBreedBreedNotFound() {
        // Arrange
        when(breedRepository.findByName("Bulldog")).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            dogSubBreedService.createSubBreed(dogSubBreedRequest, "Bulldog");
        });
        assertEquals("Breed not found with name: Bulldog", exception.getMessage());
        verify(breedRepository, times(1)).findByName("Bulldog");
    }

	@Test
    void testCreateSubBreed() {
        // Arrange
        when(breedRepository.findByName("Bulldog")).thenReturn(Optional.of(dogBreed));
        when(dogSubBreedRepository.save(any(SubBreed.class))).thenReturn(subBreed);

        // Act
        SubBreed createdSubBreed = dogSubBreedService.createSubBreed(dogSubBreedRequest, "Bulldog");

        // Assert
        assertNotNull(createdSubBreed);
        assertEquals("Mini Bulldog", createdSubBreed.getName());
        verify(breedRepository, times(1)).findByName("Bulldog");
        verify(dogSubBreedRepository, times(1)).save(any(SubBreed.class));
    }

	@Test
	void testUpdateSubBreedFound() {
		// Arrange
		DogSubBreedRequest updatedRequest = new DogSubBreedRequest();
		updatedRequest.setName("Updated Bulldog");

		when(dogSubBreedRepository.findById(1L)).thenReturn(Optional.of(subBreed));
		when(dogSubBreedRepository.save(any(SubBreed.class))).thenReturn(subBreed);

		// Act
		SubBreed updatedSubBreed = dogSubBreedService.updateSubBreed(1L, updatedRequest);

		// Assert
		assertEquals("Updated Bulldog", updatedSubBreed.getName());
		verify(dogSubBreedRepository, times(1)).findById(1L);
		verify(dogSubBreedRepository, times(1)).save(any(SubBreed.class));
	}

	@Test
	void testUpdateSubBreedNotFound() {
		// Arrange
		DogSubBreedRequest updatedRequest = new DogSubBreedRequest();
		updatedRequest.setName("Updated Bulldog");

		when(dogSubBreedRepository.findById(1L)).thenReturn(Optional.empty());

		// Act & Assert
		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			dogSubBreedService.updateSubBreed(1L, updatedRequest);
		});
		assertEquals("Sub Breed not found with id: 1", exception.getMessage());
		verify(dogSubBreedRepository, times(1)).findById(1L);
	}

	@Test
	void testDeleteSubBreed() {
		// Arrange
		doNothing().when(dogSubBreedRepository).deleteById(1L);

		// Act
		dogSubBreedService.deleteSubBreed(1L);

		// Assert
		verify(dogSubBreedRepository, times(1)).deleteById(1L);
	}
}
