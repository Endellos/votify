package com.example.votify.presentation.controllers.rest;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import com.example.votify.service.impl.GcpStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
public class FileUploadControllerTest {

    @Mock
    private GcpStorageService gcpStorageService;

    @InjectMocks
    private GCSController fileUploadController;
/*
    @Test
    public void testFileUpload() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(fileUploadController).build();
        MockMultipartFile file = new MockMultipartFile("file", "test.jpg", MediaType.IMAGE_JPEG_VALUE, "test image content".getBytes());

        when(gcpStorageService.uploadFile(any())).thenReturn("File uploaded successfully to the storage bucket: test.jpg");

        mockMvc.perform(multipart("/api/gcs/upload").file(file))
                .andExpect(status().isOk());
    }*/
}
