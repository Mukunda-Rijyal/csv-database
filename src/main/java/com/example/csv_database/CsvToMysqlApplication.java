package com.example.csv_database;

import com.example.csv_database.service.CSVService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CsvToMysqlApplication implements CommandLineRunner {

    private final CSVService csvService;

    public CsvToMysqlApplication(CSVService csvService) {
        this.csvService = csvService;
    }

    public static void main(String[] args) {
        SpringApplication.run(CsvToMysqlApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting CSV to MySQL import...\n");

        // Read CSV and save to database
        csvService.readCSVAndSaveToDB();

        System.out.println("\nCSV import completed successfully!");
    }
}
