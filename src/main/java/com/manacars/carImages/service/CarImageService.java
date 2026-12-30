package com.manacars.carImages.service;

import com.manacars.carImages.dto.CarImageResponse;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface CarImageService {

    void uploadImages(Long carId, List<MultipartFile> files);

    List<CarImageResponse> getCarImages(Long carId);
}
