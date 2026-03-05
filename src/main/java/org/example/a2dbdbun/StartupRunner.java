package org.example.a2dbdbun;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final DataMigrationService dataMigrationService;

    @Autowired
    public StartupRunner(DataMigrationService dataMigrationService) {
        this.dataMigrationService = dataMigrationService;
    }

    @Override
    public void run(String... args) throws Exception {
        dataMigrationService.migrateData();
    }
}
