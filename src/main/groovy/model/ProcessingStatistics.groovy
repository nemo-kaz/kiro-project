package model

/**
 * Contains statistics about the image processing operation
 * Tracks file counts, processing time, and broken files list
 */
class ProcessingStatistics {
    /** Total number of files scanned */
    int totalFilesScanned = 0
    
    /** Number of image files found */
    int imageFilesFound = 0
    
    /** Number of broken files detected */
    int brokenFilesDetected = 0
    
    /** Processing time in milliseconds */
    long processingTimeMs = 0
    
    /** List of broken files */
    List<File> brokenFiles = []
    
    /**
     * Add a broken file to the statistics
     */
    void addBrokenFile(File file) {
        brokenFiles.add(file)
        brokenFilesDetected++
    }
    
    /**
     * Increment the count of scanned files
     */
    void incrementScannedFiles() {
        totalFilesScanned++
    }
    
    /**
     * Increment the count of image files found
     */
    void incrementImageFiles() {
        imageFilesFound++
    }
    
    /**
     * Set the processing time
     */
    void setProcessingTime(long startTime, long endTime) {
        processingTimeMs = endTime - startTime
    }
    
    /**
     * Get a summary string of the statistics
     */
    String getSummary() {
        return """Processing Statistics:
- Total files scanned: ${totalFilesScanned}
- Image files found: ${imageFilesFound}
- Broken files detected: ${brokenFilesDetected}
- Processing time: ${processingTimeMs}ms"""
    }
    
    @Override
    String toString() {
        return getSummary()
    }
}