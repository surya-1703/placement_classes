abstract class CloudFile {

    final String fileName;
    protected double sizeMB;
    static final double MAX_ALLOWED_SIZE_MB = 1024.0;

    CloudFile(String fileName, double sizeMB) {
        this.fileName = fileName;
        this.sizeMB = sizeMB;
    }

    final boolean validateFile() {
        if (sizeMB <= 0) {
            System.out.println("Invalid file: Size must be greater than zero.");
            return false;
        }

        if (sizeMB > MAX_ALLOWED_SIZE_MB) {
            System.out.println("Invalid file: Maximum allowed size is "
                    + MAX_ALLOWED_SIZE_MB + " MB.");
            return false;
        }

        System.out.println(fileName + " is valid.");
        return true;
    }

    abstract double calculateStorageCost();

    void displayFileDetails() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + sizeMB + " MB");
        System.out.println("Storage Cost: Rs." + calculateStorageCost());
    }
}

class ImageFile extends CloudFile {

    ImageFile(String fileName, double sizeMB) {
        super(fileName, sizeMB);
    }

    @Override
    double calculateStorageCost() {
        return sizeMB * 2.0;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String fileName, double sizeMB) {
        super(fileName, sizeMB);
    }

    @Override
    double calculateStorageCost() {
        return sizeMB * 5.0;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String fileName, double sizeMB) {
        super(fileName, sizeMB);
    }

    @Override
    double calculateStorageCost() {
        return sizeMB * 1.0;
    }
}

public class CloudStorage {

    public static void main(String[] args) {
        CloudFile[] files = {
            new ImageFile("photo.jpg", 20),
            new VideoFile("tutorial.mp4", 300),
            new DocumentFile("report.pdf", 15)
        };

        for (CloudFile file : files) {
            if (file.validateFile()) {
                file.displayFileDetails();
            }
            System.out.println();
        }
    }
}
