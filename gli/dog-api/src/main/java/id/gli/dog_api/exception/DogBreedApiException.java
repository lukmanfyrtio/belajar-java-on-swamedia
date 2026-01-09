package id.gli.dog_api.exception;

public class DogBreedApiException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = -7824984838004090462L;

	public DogBreedApiException(String message) {
		super(message);
	}

	public DogBreedApiException(String message, Throwable cause) {
		super(message, cause);
	}

}
