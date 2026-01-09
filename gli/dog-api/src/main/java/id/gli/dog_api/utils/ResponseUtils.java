package id.gli.dog_api.utils;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import id.gli.dog_api.dto.ResponseDTO;

public class ResponseUtils {
	// Utility method to create a success response
	public static <T> ResponseEntity<ResponseDTO<T>> createSuccessResponse(T data, String message) {
		ResponseDTO<T> response = new ResponseDTO<>("success", message, data);
		return ResponseEntity.ok(response);
	}

	// Utility method to create an error response
	public static <T> ResponseEntity<ResponseDTO<T>> createErrorResponse(String message, T data, HttpStatus status) {
		ResponseDTO<T> response = new ResponseDTO<>("error", message, data);
		return ResponseEntity.status(status).body(response);
	}

	// Utility method to create a response for resource creation
	public static <T> ResponseEntity<ResponseDTO<T>> createCreationResponse(T data, String message) {
		ResponseDTO<T> response = new ResponseDTO<>("success", message, data);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	public static String[] getNullPropertyNames (Object source) {
	    final BeanWrapper src = new BeanWrapperImpl(source);
	    java.beans.PropertyDescriptor[] pds = src.getPropertyDescriptors();

	    Set<String> emptyNames = new HashSet<String>();
	    for(java.beans.PropertyDescriptor pd : pds) {
	        Object srcValue = src.getPropertyValue(pd.getName());
	        if (srcValue == null) emptyNames.add(pd.getName());
	    }

	    String[] result = new String[emptyNames.size()];
	    return emptyNames.toArray(result);
	}

}
