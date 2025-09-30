package ru.devops.backend.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@CrossOrigin(origins = "*")
@RestController
public class BasicController {

    private final Path path = Paths.get("data.txt");

    @PostMapping("/save")
    public ResponseEntity<String> saveData(@RequestParam String data) {
        try {
            Files.write(
                    path,
                    (data + System.lineSeparator()).getBytes(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
            return ResponseEntity.ok("Data: '" + data + "' saved");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error saving data: '" + data + "'");
        }
    }

    @GetMapping("/get")
    public ResponseEntity<String> getData() {
        try {
            String data = Files.readString(path);
            return ResponseEntity.ok(data);
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error reading data");
        }
    }


}
