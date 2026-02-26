package com.mapstash;

import com.mapstash.controller.GpxController;
import com.mapstash.model.GpxFile;
import com.mapstash.repository.GpxFileRepository;
import com.mapstash.service.FileStorageService;
import com.mapstash.service.GpxService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = GpxController.class)
@AutoConfigureMockMvc(addFilters = false)
public class GpxControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FileStorageService fileStorageService;

    @MockBean
    private GpxService gpxService;

    @MockBean
    private GpxFileRepository gpxFileRepository;

    @Test
    void indexShowsUploadFormWhenNoFiles() throws Exception {
        given(fileStorageService.listFiles()).willReturn(List.of());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Upload GPX File")));
    }

    @Test
    void apiReturnsGeoJsonFromService() throws Exception {
        String geoJson = "{\"type\":\"FeatureCollection\",\"features\":[]}";
        given(fileStorageService.getGeoJsonForFile(anyString())).willReturn(geoJson);

        mockMvc.perform(get("/api/gpx/1234"))
                .andExpect(status().isOk())
                .andExpect(content().string(geoJson));
    }
}
