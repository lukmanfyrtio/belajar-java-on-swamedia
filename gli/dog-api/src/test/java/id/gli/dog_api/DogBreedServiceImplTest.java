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

import id.gli.dog_api.dto.DogBreedRequest;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.repository.DogBreedRepository;
import id.gli.dog_api.service.impl.DogBreedServiceImpl;

public class DogBreedServiceImplTest {

    @Mock
    private DogBreedRepository dogBreedRepository;

    @InjectMocks
    private DogBreedServiceImpl dogBreedService;

    private DogBreed dogBreed;
    private DogBreedRequest dogBreedRequest;

    @BeforeEach
    void setUp() {
        // Initialize mocks and the service
        MockitoAnnotations.openMocks(this);

        // Create a mock dog breed object
        dogBreed = new DogBreed();
        dogBreed.setId(1L);
        dogBreed.setName("Labrador");

        // Create a mock DogBreedRequest
        dogBreedRequest = new DogBreedRequest();
        dogBreedRequest.setName("Labrador");
    }

    @Test
    void testGetAllBreeds() {
        // Arrange
        when(dogBreedRepository.findAll()).thenReturn(List.of(dogBreed));

        // Act
        List<DogBreed> breeds = dogBreedService.getAllBreeds();

        // Assert
        assertNotNull(breeds);
        assertEquals(1, breeds.size());
        assertEquals("Labrador", breeds.get(0).getName());
        verify(dogBreedRepository, times(1)).findAll();
    }

    @Test
    void testGetBreedByIdFound() {
        // Arrange
        when(dogBreedRepository.findById(1L)).thenReturn(Optional.of(dogBreed));

        // Act
        Optional<DogBreed> foundBreed = dogBreedService.getBreedById(1L);

        // Assert
        assertTrue(foundBreed.isPresent());
        assertEquals("Labrador", foundBreed.get().getName());
        verify(dogBreedRepository, times(1)).findById(1L);
    }

    @Test
    void testGetBreedByIdNotFound() {
        // Arrange
        when(dogBreedRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<DogBreed> foundBreed = dogBreedService.getBreedById(1L);

        // Assert
        assertFalse(foundBreed.isPresent());
        verify(dogBreedRepository, times(1)).findById(1L);
    }

    @Test
    void testCreateBreed() {
        // Arrange
        when(dogBreedRepository.save(any(DogBreed.class))).thenReturn(dogBreed);

        // Act
        DogBreed createdBreed = dogBreedService.createBreed(dogBreedRequest);

        // Assert
        assertNotNull(createdBreed);
        assertEquals("Labrador", createdBreed.getName());
        verify(dogBreedRepository, times(1)).save(any(DogBreed.class));
    }

    @Test
    void testUpdateBreedFound() {
        // Arrange
        DogBreedRequest updatedRequest = new DogBreedRequest();
        updatedRequest.setName("Golden Retriever");

        when(dogBreedRepository.findById(1L)).thenReturn(Optional.of(dogBreed));
        when(dogBreedRepository.save(any(DogBreed.class))).thenReturn(dogBreed);

        // Act
        DogBreed updatedBreed = dogBreedService.updateBreed(1L, updatedRequest);

        // Assert
        assertEquals("Golden Retriever", updatedBreed.getName());
        verify(dogBreedRepository, times(1)).findById(1L);
        verify(dogBreedRepository, times(1)).save(any(DogBreed.class));
    }

    @Test
    void testUpdateBreedNotFound() {
        // Arrange
        DogBreedRequest updatedRequest = new DogBreedRequest();
        updatedRequest.setName("Golden Retriever");

        when(dogBreedRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            dogBreedService.updateBreed(1L, updatedRequest);
        });
        assertEquals("Breed not found with id: 1", exception.getMessage());
        verify(dogBreedRepository, times(1)).findById(1L);
    }

    @Test
    void testDeleteBreed() {
        // Arrange
        doNothing().when(dogBreedRepository).deleteById(1L);

        // Act
        dogBreedService.deleteBreed(1L);

        // Assert
        verify(dogBreedRepository, times(1)).deleteById(1L);
    }
}	
