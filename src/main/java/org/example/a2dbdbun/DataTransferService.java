package org.example.a2dbdbun;

import org.example.a2dbdbun.ExerciseDocument;
import org.example.a2dbdbun.Exercise;
import org.example.a2dbdbun.ExerciseMongoRepository;
import org.example.a2dbdbun.ExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataTransferService {

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Autowired
    private ExerciseMongoRepository exerciseMongoRepository;

    // Load data from PostgreSQL to MongoDB
    public void loadDataToMongo() {
        List<Exercise> exercises = exerciseRepository.findAll();
        List<ExerciseDocument> documents = exercises.stream().map(exercise -> {
            ExerciseDocument doc = new ExerciseDocument();
            doc.setTitle(exercise.getTitle());
            doc.setDescription(exercise.getDescription());
            doc.setType(exercise.getType());
            doc.setBodyPart(exercise.getBodyPart());
            doc.setEquipment(exercise.getEquipment());
            doc.setLevel(exercise.getLevel());
            doc.setRating(exercise.getRating());
            doc.setRatingDesc(exercise.getRatingDesc());
            return doc;
        }).collect(Collectors.toList());

        exerciseMongoRepository.saveAll(documents);
    }
}
