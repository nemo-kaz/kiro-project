package model

import spock.lang.Specification

/**
 * Unit tests for ProcessingStatistics class
 */
class ProcessingStatisticsTest extends Specification {
    
    def "should initialize with zero values"() {
        when:
        ProcessingStatistics stats = new ProcessingStatistics()
        
        then:
        stats.totalFilesScanned == 0
        stats.imageFilesFound == 0
        stats.brokenFilesDetected == 0
        stats.processingTimeMs == 0
        stats.brokenFiles.isEmpty()
    }
    
    def "should increment scanned files count"() {
        given:
        ProcessingStatistics stats = new ProcessingStatistics()
        
        when:
        stats.incrementScannedFiles()
        stats.incrementScannedFiles()
        
        then:
        stats.totalFilesScanned == 2
    }
    
    def "should increment image files count"() {
        given:
        ProcessingStatistics stats = new ProcessingStatistics()
        
        when:
        stats.incrementImageFiles()
        
        then:
        stats.imageFilesFound == 1
    }
    
    def "should add broken file and increment count"() {
        given:
        ProcessingStatistics stats = new ProcessingStatistics()
        File brokenFile = new File("broken.jpg")
        
        when:
        stats.addBrokenFile(brokenFile)
        
        then:
        stats.brokenFilesDetected == 1
        stats.brokenFiles.contains(brokenFile)
    }
    
    def "should calculate processing time"() {
        given:
        ProcessingStatistics stats = new ProcessingStatistics()
        long startTime = 1000L
        long endTime = 2500L
        
        when:
        stats.setProcessingTime(startTime, endTime)
        
        then:
        stats.processingTimeMs == 1500L
    }
    
    def "getSummary should return formatted statistics"() {
        given:
        ProcessingStatistics stats = new ProcessingStatistics()
        stats.incrementScannedFiles()
        stats.incrementImageFiles()
        stats.addBrokenFile(new File("broken.jpg"))
        stats.setProcessingTime(1000L, 2000L)
        
        when:
        String summary = stats.getSummary()
        
        then:
        summary.contains("Total files scanned: 1")
        summary.contains("Image files found: 1")
        summary.contains("Broken files detected: 1")
        summary.contains("Processing time: 1000ms")
    }
}