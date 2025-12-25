package com.example.app;

import java.util.HashMap;
import java.util.Map;

import com.azure.core.util.polling.SyncPoller;
import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import com.azure.storage.blob.models.BlobCopyInfo;

/**
 * Azure Blob Storage Console Application
 *
 * This application demonstrates copying blobs between containers and updating metadata.
 * It uses the Azure Storage Blob SDK to perform server-side copy operations.
 */
public class App {
    /**
     * Main entry point for the application.
     * Copies a blob from source container to destination container and sets metadata.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Welcome to Blob Console App!");

        // Configuration: Update these values for your Azure Storage Account
        String connectionString = "Your Azure Blob Storage connection string here";
        String sourceContainer = "demo-container";
        String destinationContainer = "second-demo-container";
        String sourceFile ="Aadhar_Shanthkumar.pdf";
        String destinationFile = "Aadhar_Shanthkumar_BACKUP.pdf";

        // Initialize the BlobServiceClient with connection string
        BlobServiceClient blobServiceClient = new BlobServiceClientBuilder()
                .connectionString(connectionString)
                .buildClient();

        // Get client references for source and destination containers
        BlobContainerClient sourceContainerClient = blobServiceClient.getBlobContainerClient(sourceContainer);
        BlobContainerClient destinationContainerClient = blobServiceClient.getBlobContainerClient(destinationContainer);

        // Get client references for specific blobs
        BlobClient sourceBlobClient = sourceContainerClient.getBlobClient(sourceFile);
        BlobClient destinationBlobClient = destinationContainerClient.getBlobClient(destinationFile);

        // Start async server-side copy operation from source to destination
        // This performs the copy operation on Azure's servers without downloading/uploading
        SyncPoller<BlobCopyInfo, Void> poller = destinationBlobClient.beginCopy(sourceBlobClient.getBlobUrl(), null);
        poller.waitForCompletion();

        System.out.println("Blob copied successfully from " + sourceFile + " to " + destinationFile);

        // Add custom metadata to the destination blob for tracking purposes
        Map<String, String> metadata = new HashMap<>();
        metadata.put("source", "agia-service");
        metadata.put("processedBy", "springboot");

        destinationBlobClient.setMetadata(metadata);

        System.out.println("Metadata updated successfully");
    }
}
