package com.apb.security.services;

import com.apb.security.repositories.ImageUrlRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

@Service
public class FileUploadService {

  @Value("${file.upload.path}")
  private String path;

  private ImageUrlRepository repository;


  public String uploadFile(MultipartFile file) throws IOException {
    // Implement file upload logic here
    // Save the fileBytes to the specified path
    Map<String, Object> response = new HashMap<String, Object>();
    if (file.isEmpty()) {
      throw new IOException("File is empty");
    }

    String fileName = String.format("%d_%s", System.currentTimeMillis(), file.getOriginalFilename());

    Path upload = Paths.get(path);
    if (!Files.exists(upload)) {
      Files.createDirectories(upload);
    }

    Path filePath = upload.resolve(fileName);
    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

    return fileName;
  }

  public void deleteFile(String fileName) throws IOException {
    Path filePath = Paths.get(path).resolve(fileName);
    Files.deleteIfExists(filePath);
  }

  public void deleteAllFiles() throws IOException {
    Path filePath = Paths.get(path);
    Files.deleteIfExists(filePath);
  }

  public Path getFilePath(String fileName) {
    return Paths.get(path).resolve(fileName);
  }

  public boolean isFileExists(String fileName) {
    Path filePath = Paths.get(path).resolve(fileName);
    return Files.exists(filePath);
  }


}
