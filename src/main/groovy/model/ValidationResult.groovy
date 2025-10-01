package model

/**
 * Represents the result of image validation
 * Contains validation status, error information, and file reference
 */
class ValidationResult {
    /** Whether the image file is valid */
    boolean isValid
    
    /** Error message if validation failed */
    String errorMessage
    
    /** The file that was validated */
    File file
    
    /**
     * Constructor for successful validation
     */
    ValidationResult(File file, boolean isValid) {
        this.file = file
        this.isValid = isValid
        this.errorMessage = null
    }
    
    /**
     * Constructor for failed validation with error message
     */
    ValidationResult(File file, boolean isValid, String errorMessage) {
        this.file = file
        this.isValid = isValid
        this.errorMessage = errorMessage
    }
    
    @Override
    String toString() {
        return "ValidationResult{file=${file?.name}, isValid=${isValid}, error='${errorMessage}'}"
    }
}