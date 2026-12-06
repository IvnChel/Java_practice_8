package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Чтение и запись списка тел в JSON-файл. */
public class BodyStorage {
    private final Path file;
    private final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public BodyStorage(Path file) {
        this.file = file;
    }

    /** Читает список из файла; если файла ещё нет, возвращает пустой список. */
    public List<Body> load() throws IOException {
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }
        return mapper.readValue(file.toFile(), new TypeReference<ArrayList<Body>>() { });
    }

    /** Полностью перезаписывает файл текущим состоянием списка. */
    public void save(List<Body> bodies) throws IOException {
        mapper.writerFor(new TypeReference<List<Body>>() { }).writeValue(file.toFile(), bodies);
    }
}
