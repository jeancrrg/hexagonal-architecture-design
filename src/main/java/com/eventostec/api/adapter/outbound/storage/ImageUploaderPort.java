package com.eventostec.api.adapter.outbound.storage;

import org.springframework.web.multipart.MultipartFile;

public interface ImageUploaderPort {

    String uploadImage(MultipartFile file);

}
