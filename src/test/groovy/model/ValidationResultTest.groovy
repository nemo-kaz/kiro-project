package model

import spock.lang.Specification

/**
 * Unit tests for ValidationResult class
 */
class ValidationResultTest extends Specification {
    
    def "should create valid ValidationResult with success constructor"() {
        given:
        File testFile = new File("test.jpg")
        
        when:
        ValidationResult result = new ValidationResult(testFile, true)
        
        then:
        result.file == testFile
        result.isValid == true
        result.errorMessage == null
    }
    
    def "should create invalid ValidationResult with error message"() {
        given:
        File testFile = new File("broken.jpg")
        String errorMsg = "Image format not supported"
        
        when:
        ValidationResult result = new ValidationResult(testFile, false, errorMsg)
        
        then:
        result.file == testFile
        result.isValid == false
        result.errorMessage == errorMsg
    }
    
    def "toString should include file name and validation status"() {
        given:
        File testFile = new File("test.jpg")
        ValidationResult result = new ValidationResult(testFile, true)
        
        when:
        String str = result.toString()
        
        then:
        str.contains("test.jpg")
        str.contains("isValid=true")
    }
}