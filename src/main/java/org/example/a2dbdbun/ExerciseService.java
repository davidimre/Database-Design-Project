package org.example.a2dbdbun;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExerciseService {

    private final ExerciseMongoRepository exerciseRepository;

    @Autowired
    public ExerciseService(ExerciseMongoRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    // Create
    public ExerciseDocument createExercise(ExerciseDocument exercise) {
        return exerciseRepository.save(exercise);
    }

    // Read All
    public List<ExerciseDocument> getAllExercises() {
        return exerciseRepository.findAll();
    }

    // Read By ID
    public Optional<ExerciseDocument> getExerciseById(String id) {
        return exerciseRepository.findById(id);
    }

    // Update
    public ExerciseDocument updateExercise(String id, ExerciseDocument updatedExercise) {
        return exerciseRepository.findById(id).map(existingExercise -> {
            existingExercise.setTitle(updatedExercise.getTitle());
            existingExercise.setDescription(updatedExercise.getDescription());
            existingExercise.setType(updatedExercise.getType());
            existingExercise.setBodyPart(updatedExercise.getBodyPart());
            existingExercise.setEquipment(updatedExercise.getEquipment());
            existingExercise.setLevel(updatedExercise.getLevel());
            existingExercise.setRating(updatedExercise.getRating());
            existingExercise.setRatingDesc(updatedExercise.getRatingDesc());
            return exerciseRepository.save(existingExercise);
        }).orElseThrow(() -> new RuntimeException("Exercise not found"));
    }

    // Delete
    public void deleteExercise(String id) {
        exerciseRepository.deleteById(id);
    }
}
