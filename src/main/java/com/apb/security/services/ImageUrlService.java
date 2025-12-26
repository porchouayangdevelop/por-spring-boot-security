package com.apb.security.services;

import com.apb.security.dto.ImageUrlDto;
import com.apb.security.mapper.ImageUrlMapper;
import com.apb.security.models.ImageUrl;
import com.apb.security.repositories.ImageUrlRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ImageUrlService {

  private ImageUrlRepository imageUrlRepository;

  @Autowired
  public ImageUrlService(ImageUrlRepository imageUrlRepository) {
    this.imageUrlRepository = imageUrlRepository;
  }

  public List<ImageUrlDto> getImages() {
    // TODO: Implement logic to fetch and transform image URLs from a database or other data source

    List<ImageUrl> imageUrls = imageUrlRepository.findAll();

    List<ImageUrlDto> imageUrlDto = new ArrayList<>();
    for (ImageUrl imageUrl : imageUrls) {
      imageUrlDto.add(ImageUrlMapper.INSTANCE.toDto(imageUrl));
    }

    return imageUrlDto;
  }

  public ImageUrlDto saveImage(ImageUrlDto imageUrlDto) {
    // TODO: Implement logic to save the image URL to a database or other data source
    ImageUrl imageUrl = ImageUrlMapper.INSTANCE.toEntity(imageUrlDto);
    log.info(imageUrl.getImageUrl());
    ImageUrl saveImg = imageUrlRepository.save(imageUrl);
    return ImageUrlMapper.INSTANCE.toDto(saveImg);
  }

  public ImageUrlDto delete(Long imageUrlId) {
    // TODO: Implement logic to delete the image URL from a database or other data source
    return null;
  }

  public Optional<ImageUrlDto> update(Long imageUrlId, ImageUrlDto imageUrlDto) {
    // TODO: Implement logic to update the image URL in a database or other data source
    Optional<ImageUrl> imageUrl = Optional.ofNullable(imageUrlRepository.findById(imageUrlId).orElseThrow(() -> new RuntimeException("Image not found")));

    if (imageUrl.isPresent()) {
      imageUrl.get().setImageUrl(imageUrlDto.getImageUrl());
      imageUrlRepository.save(imageUrl.get());
      return Optional.of(ImageUrlMapper.INSTANCE.toDto(imageUrl.get()));
    }

    return Optional.empty();
  }

  // Add more methods as needed for other CRUD operations on image URLs
  // (e.g., update, delete, etc.)

  public ImageUrlDto getImage(Long imageUrlId) {
    // TODO: Implement logic to fetch and transform the image URL from a database or other data source
    return null;
  }

  // Add more methods as needed for other image URL-related operations
  // (e.g., upload, download, etc.)
  public ImageUrlDto uploadImage(ImageUrlDto imageUrlDto) {
    // TODO: Implement logic to upload the image URL to a database or other data source
    return null;
  }

  public ImageUrlDto downloadImage(Long imageUrlId) {
    // TODO: Implement logic to download the image URL from a database or other data source
    return null;
  }


}
