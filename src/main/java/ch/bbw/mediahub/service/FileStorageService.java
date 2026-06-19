package ch.bbw.mediahub.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Responsible only for moving bytes to and from local disk.
 * Kept separate from MediaService so the storage backend (local,
 * S3, etc.) can be swapped later without touching business logic.
 */
@Service
public class FileStorageService {

    private final Path uploadDir;

    public FileStorageService(@Value("${media.upload-dir:uploads}") String uploadDirPath) {
        this.uploadDir = Paths.get(uploadDirPath).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.uploadDir);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create upload directory: " + this.uploadDir, e);
        }
    }

    /**
     * Stores the file under a generated UUID-based name to avoid
     * collisions and overwrites. Returns the generated stored filename
     * (not the full path) — this is what gets persisted on the Media entity.
     */
    public String store(MultipartFile file) {
        String extension = extractExtension(file.getOriginalFilename());
        String storedFilename = UUID.randomUUID() + extension;

        Path target = uploadDir.resolve(storedFilename);
        try {
            Files.copy(file.getInputStream(), target);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to store file " + storedFilename, e);
        }
        return storedFilename;
    }

    public void delete(String storedFilename) {
        try {
            Files.deleteIfExists(uploadDir.resolve(storedFilename));
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to delete file " + storedFilename, e);
        }
    }

    public Path resolve(String storedFilename) {
        return uploadDir.resolve(storedFilename);
    }

    private String extractExtension(String originalFilename) {
        if (originalFilename == null || !originalFilename.contains(".")) {
            return "";
        }
        return originalFilename.substring(originalFilename.lastIndexOf('.'));
    }
}
