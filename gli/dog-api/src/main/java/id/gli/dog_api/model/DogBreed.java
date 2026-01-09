package id.gli.dog_api.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "dog_breed")
public class DogBreed {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String name;

	@JsonIgnoreProperties("dogBreed")
	@OneToMany(mappedBy = "dogBreed", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<SubBreed> subBreeds = new ArrayList<>();

	public DogBreed(String name) {
		super();
		this.name = name;
	}
	
	public void addSubBreed(SubBreed subBreed) {
	    if (this.subBreeds == null) {
	        this.subBreeds = new ArrayList<>();
	    }
	    subBreed.setDogBreed(this);
	    this.subBreeds.add(subBreed);
	}
	
	
}
