package com.example.csv_database.service;

import com.example.csv_database.entity.Role;
import com.example.csv_database.entity.User;
import com.example.csv_database.repository.RoleRepository;
import com.example.csv_database.repository.UserRepository;
import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

@Service
public class CSVService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public CSVService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public void readCSVAndSaveToDB() {
        List<User> users = new ArrayList<>();

        try (
            Reader reader = new InputStreamReader(getClass().getResourceAsStream("/data.csv"));
            CSVReader csvReader = new CSVReader(reader)
        ) {
            String[] nextRecord;
            boolean isFirstLine = true;

            while ((nextRecord = csvReader.readNext()) != null) {
                // Skip header
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                User user = new User();
                user.setId(Long.parseLong(nextRecord[0]));
                user.setFirstName(nextRecord[1]);
                user.setMiddleName(nextRecord[2]);
                user.setLastName(nextRecord[3]);

                // Determine role
                String roleName = nextRecord[4].equals("1") ? "ADMIN" : "USER";
                Role role = roleRepository.findByName(roleName)
                        .orElseGet(() -> roleRepository.save(new Role(roleName)));
                user.setRole(role);

                users.add(user); // collect users
            }

            // Save all users to database
            for (User user : users) {
                userRepository.save(user);
            }

            // Print all users at the end
            System.out.println("\nID \tName \t\tRole");
            for (User user : users) {
                System.out.println(user.getId() + " " 
                        + user.getFirstName() + " " 
                        + user.getMiddleName() + " " 
                        + user.getLastName() + " " 
                        + user.getRole().getName());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
