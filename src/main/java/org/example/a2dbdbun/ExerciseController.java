package org.example.a2dbdbun;



import org.example.a2dbdbun.ExerciseDocument;
import org.example.a2dbdbun.DataTransferService;
import org.example.a2dbdbun.ExerciseMongoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

    @Autowired
    private DataTransferService dataTransferService;

    @Autowired
    private ExerciseMongoRepository exerciseMongoRepository;

    // Load data from PostgreSQL to MongoDB
    @PostMapping("/load")
    public ResponseEntity<String> loadDataToMongo() {
        dataTransferService.loadDataToMongo();
        return ResponseEntity.ok("Data loaded to MongoDB successfully.");
    }

    // Create
    @PostMapping
    public ExerciseDocument createExercise(@RequestBody ExerciseDocument exercise) {
        return exerciseMongoRepository.save(exercise);
    }

    // Read All
    @GetMapping
    public List<ExerciseDocument> getAllExercises() {
        return exerciseMongoRepository.findAll();
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<ExerciseDocument> getExercise(@PathVariable String id) {
        return exerciseMongoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<ExerciseDocument> updateExercise(@PathVariable String id, @RequestBody ExerciseDocument updatedExercise) {
        return exerciseMongoRepository.findById(id).map(existing -> {
            updatedExercise.setId(existing.getId());
            return ResponseEntity.ok(exerciseMongoRepository.save(updatedExercise));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercise(@PathVariable String id) {
        exerciseMongoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

