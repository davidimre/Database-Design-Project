package org.example.a2dbdbun;



import org.example.a2dbdbun.ExerciseDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExerciseMongoRepository extends MongoRepository<ExerciseDocument, String> {
}
