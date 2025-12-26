package com.apb.security.controllers;

import com.apb.security.dto.ImageUrlDto;
import com.apb.security.services.FileUploadService;
import com.apb.security.services.ImageUrlService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/images")
@CrossOrigin(origins = "*")
@Slf4j
public class UploadController {

  private FileUploadService fileUploadService;
  private ImageUrlService imageUrlService;

  @Value("${file.upload.path}")
  private String uploadPath;

  @Autowired
  UploadController(FileUploadService fileUploadService, ImageUrlService imageUrlService) {
    this.fileUploadService = fileUploadService;
    this.imageUrlService = imageUrlService;
  }

  @RequestMapping(value = "/uploads", method = RequestMethod.POST, consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
  public ResponseEntity<ImageUrlDto> uploadFile(@RequestParam("file") MultipartFile file) {
    try {
      // Save the file to the server and return the URL of the uploaded file.
      // Example: https://example.com/api/v1/uploads/file/filename.jpg
      // Replace "filename.jpg" with the actual filename of the uploaded file.


      String fileName = fileUploadService.uploadFile(file);
      ObjectMapper mapper = new ObjectMapper();

      ImageUrlDto dto = new ImageUrlDto();


      String imageUrl = ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/v1/images/")
          .path(fileName)
          .toUriString();

      dto.setId(1L);
      dto.setImageUrl(imageUrl);


      ImageUrlDto saved = imageUrlService.saveImage(dto);

      Map<String, Object> response = new HashMap<>();
      response.put("message", "File Uploaded Successfully");
      response.put("filename", fileName);
      response.put("url", imageUrl);


      return ResponseEntity.status(HttpStatus.OK).body(saved);
    } catch (Exception e) {
      log.error(e.getMessage());
      return ResponseEntity.internalServerError().build();

    }
  }

  @GetMapping("/{fileName:.+}")
  public ResponseEntity<Resource> getImageUrl(@PathVariable String fileName) {
    try {
      Path path = Paths.get(uploadPath).resolve(fileName).normalize();
      Resource resource = new UrlResource(path.toUri());
      if (resource.exists()) {
        return ResponseEntity.ok()
            .contentType(MediaType.IMAGE_JPEG)
            .body(resource);
      } else {
        return ResponseEntity.notFound().build();
      }
    } catch (MalformedURLException e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

  }

}
