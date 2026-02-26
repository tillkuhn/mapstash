package com.mapstash;

import com.mapstash.controller.GpxController;
import com.mapstash.model.GpxFile;
import com.mapstash.repository.GpxFileRepository;
import com.mapstash.service.FileStorageService;
import com.mapstash.service.GpxService;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class GpxControllerUnitTest {

    @Test
    void indexReturnsIndexViewAndFilesList() {
        FileStorageService fileStorageService = new FileStorageService() {
            @Override
            public java.util.List<com.mapstash.model.GpxFile> listFiles() {
                return List.of();
            }

            @Override
            public com.mapstash.model.GpxFile storeFile(org.springframework.web.multipart.MultipartFile file, String description) {
                throw new UnsupportedOperationException();
            }

            @Override
            public String getGeoJsonForFile(String fileId) throws IOException {
                throw new UnsupportedOperationException();
            }

            @Override
            public double[] getBoundsForFile(String fileId) {
                throw new UnsupportedOperationException();
            }

            @Override
            public void deleteFile(String fileId) throws IOException {
                throw new UnsupportedOperationException();
            }
        };

        GpxService gpxService = new GpxService() {
            // not used in this test
        };

        GpxFileRepository repo = new GpxFileRepository() {
            @Override
            public <S extends GpxFile> S save(S entity) { throw new UnsupportedOperationException(); }
            @Override
            public <S extends GpxFile> java.util.List<S> saveAll(java.lang.Iterable<S> entities) { throw new UnsupportedOperationException(); }
            @Override
            public Optional<GpxFile> findById(String s) { return Optional.empty(); }
            @Override
            public boolean existsById(String s) { return false; }
            @Override
            public java.util.List<GpxFile> findAll() { return List.of(); }
            @Override
            public java.util.List<GpxFile> findAllById(java.lang.Iterable<String> strings) { return List.of(); }
            @Override
            public long count() { return 0; }
            @Override
            public void deleteById(String s) { }
            @Override
            public void delete(GpxFile entity) { }
            @Override
            public void deleteAllById(java.lang.Iterable<? extends String> strings) { }
            @Override
            public void deleteAll(java.lang.Iterable<? extends GpxFile> entities) { }
            @Override
            public void deleteAll() { }
            @Override
            public java.util.List<GpxFile> findAll(org.springframework.data.domain.Sort sort) { return List.of(); }
            @Override
            public Page<GpxFile> findAll(org.springframework.data.domain.Pageable pageable) { return Page.empty(); }
            @Override
            public void flush() { }
            @Override
            public <S extends GpxFile> S saveAndFlush(S entity) { throw new UnsupportedOperationException(); }
            @Override
            public <S extends GpxFile> java.util.List<S> saveAllAndFlush(java.lang.Iterable<S> entities) { throw new UnsupportedOperationException(); }
            @Override
            public void deleteAllInBatch(java.lang.Iterable<GpxFile> entities) { }
            @Override
            public void deleteAllByIdInBatch(java.lang.Iterable<String> strings) { }
            @Override
            public void deleteAllInBatch() { }
            @Override
            public GpxFile getOne(String s) { return null; }
            @Override
            public GpxFile getById(String s) { return null; }
            @Override
            public GpxFile getReferenceById(String s) { return null; }
            @Override
            public Optional<GpxFile> findOne(org.springframework.data.domain.Example<GpxFile> example) { return Optional.empty(); }
            @Override
            public <S extends GpxFile> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example) { return List.of(); }
            @Override
            public <S extends GpxFile> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example, org.springframework.data.domain.Sort sort) { return List.of(); }
            @Override
            public <S extends GpxFile> long count(org.springframework.data.domain.Example<S> example) { return 0; }
            @Override
            public <S extends GpxFile> boolean exists(org.springframework.data.domain.Example<S> example) { return false; }
            @Override
            public <S extends GpxFile, R> R findBy(org.springframework.data.domain.Example<S> example, java.util.function.Function<org.springframework.data.domain.Example<S>, R> queryFunction) { return null; }
        };

        GpxController controller = new GpxController(fileStorageService, gpxService, repo);
        // set mapboxToken via reflection (field is private)
        try {
            java.lang.reflect.Field f = GpxController.class.getDeclaredField("mapboxToken");
            f.setAccessible(true);
            f.set(controller, "test-token");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Model model = new ConcurrentModel();
        String view = controller.index(model);
        assertThat(view).isEqualTo("index");
        assertThat(model.getAttribute("files")).isInstanceOf(List.class);
    }

    @Test
    void apiReturnsGeoJson() throws Exception {
        FileStorageService fileStorageService = new FileStorageService() {
            @Override
            public java.util.List<com.mapstash.model.GpxFile> listFiles() { return List.of(); }
            @Override
            public com.mapstash.model.GpxFile storeFile(org.springframework.web.multipart.MultipartFile file, String description) { throw new UnsupportedOperationException(); }
            @Override
            public String getGeoJsonForFile(String fileId) throws IOException { return "{\"type\":\"FeatureCollection\",\"features\":[]}"; }
            @Override
            public double[] getBoundsForFile(String fileId) { return new double[]{0,0,0,0}; }
            @Override
            public void deleteFile(String fileId) throws IOException { }
        };

        GpxService gpxService = new GpxService() { };
        GpxFileRepository repo = new GpxFileRepository() {
            @Override public <S extends GpxFile> S save(S entity) { throw new UnsupportedOperationException(); }
            @Override public <S extends GpxFile> java.util.List<S> saveAll(java.lang.Iterable<S> entities) { throw new UnsupportedOperationException(); }
            @Override public Optional<GpxFile> findById(String s) { return Optional.of(new GpxFile()); }
            @Override public boolean existsById(String s) { return false; }
            @Override public java.util.List<GpxFile> findAll() { return List.of(); }
            @Override public java.util.List<GpxFile> findAllById(java.lang.Iterable<String> strings) { return List.of(); }
            @Override public long count() { return 0; }
            @Override public void deleteById(String s) { }
            @Override public void delete(GpxFile entity) { }
            @Override public void deleteAllById(java.lang.Iterable<? extends String> strings) { }
            @Override public void deleteAll(java.lang.Iterable<? extends GpxFile> entities) { }
            @Override public void deleteAll() { }
            @Override public java.util.List<GpxFile> findAll(org.springframework.data.domain.Sort sort) { return List.of(); }
            @Override public org.springframework.data.domain.Page<GpxFile> findAll(org.springframework.data.domain.Pageable pageable) { return org.springframework.data.domain.Page.empty(); }
            @Override public void flush() { }
            @Override public <S extends GpxFile> S saveAndFlush(S entity) { throw new UnsupportedOperationException(); }
            @Override public <S extends GpxFile> java.util.List<S> saveAllAndFlush(java.lang.Iterable<S> entities) { throw new UnsupportedOperationException(); }
            @Override public void deleteAllInBatch(java.lang.Iterable<GpxFile> entities) { }
            @Override public void deleteAllByIdInBatch(java.lang.Iterable<String> strings) { }
            @Override public void deleteAllInBatch() { }
            @Override public GpxFile getOne(String s) { return null; }
            @Override public GpxFile getById(String s) { return null; }
            @Override public GpxFile getReferenceById(String s) { return null; }
            @Override public Optional<GpxFile> findOne(org.springframework.data.domain.Example<GpxFile> example) { return Optional.empty(); }
            @Override public <S extends GpxFile> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example) { return List.of(); }
            @Override public <S extends GpxFile> java.util.List<S> findAll(org.springframework.data.domain.Example<S> example, org.springframework.data.domain.Sort sort) { return List.of(); }
            @Override public <S extends GpxFile> long count(org.springframework.data.domain.Example<S> example) { return 0; }
            @Override public <S extends GpxFile> boolean exists(org.springframework.data.domain.Example<S> example) { return false; }
            @Override public <S extends GpxFile, R> R findBy(org.springframework.data.domain.Example<S> example, java.util.function.Function<org.springframework.data.domain.Example<S>, R> queryFunction) { return null; }
        };

        GpxController controller = new GpxController(fileStorageService, gpxService, repo);
        try {
            java.lang.reflect.Field f = GpxController.class.getDeclaredField("mapboxToken");
            f.setAccessible(true);
            f.set(controller, "test-token");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        String geoJson = controller.getGeoJson("1234");
        assertThat(geoJson).contains("FeatureCollection");
    }
}
