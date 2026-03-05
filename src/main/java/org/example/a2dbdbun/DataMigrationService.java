package org.example.a2dbdbun;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataMigrationService {

    private final ExerciseRepository exerciseRepository; // PostgreSQL Repository
    private final ExerciseMongoRepository exerciseMongoRepository; // MongoDB Repository

    @Autowired
    public DataMigrationService(ExerciseRepository exerciseRepository,
                                ExerciseMongoRepository exerciseMongoRepository) {
        this.exerciseRepository = exerciseRepository;
        this.exerciseMongoRepository = exerciseMongoRepository;

    }

    public void migrateData() {
        List<Exercise> exercises = exerciseRepository.findAll();

        List<ExerciseDocument> exerciseDocuments = exercises.stream()
                .map(e -> {
                    ExerciseDocument doc = new ExerciseDocument();
                    doc.setTitle(e.getTitle());
                    doc.setDescription(e.getDescription());
                    return doc;
                })
                .collect(Collectors.toList());

        exerciseMongoRepository.saveAll(exerciseDocuments);
        System.out.println("Data migration complete!");
    }
}
