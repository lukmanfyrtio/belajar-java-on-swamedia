package id.gli.dog_api.dto;

import java.util.LinkedHashMap;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DogAPIResponse {
    private LinkedHashMap<String, String[]> message;
    private String status;
}
