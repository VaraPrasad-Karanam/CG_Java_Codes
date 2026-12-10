package OOP.Interface;

interface CloudStorage {
    void uploadFile();
}

class AwsS3 implements CloudStorage {
    public void uploadFile() {
        System.out.println("File uploaded using AWS S3");
    }
}

class GoogleCloudStorage implements CloudStorage {
    public void uploadFile() {
        System.out.println("File uploaded using Google Cloud Storage");
    }
}

class AzureBlobStorage implements CloudStorage {
    public void uploadFile() {
        System.out.println("File uploaded using Azure Blob Storage");
    }
}

public class CloudStorageProblem {
    public static void main(String[] args) {
        CloudStorage s1 = new AwsS3();
        CloudStorage s2 = new GoogleCloudStorage();
        CloudStorage s3 = new AzureBlobStorage();
        s1.uploadFile();
        s2.uploadFile();
        s3.uploadFile();
    }
}