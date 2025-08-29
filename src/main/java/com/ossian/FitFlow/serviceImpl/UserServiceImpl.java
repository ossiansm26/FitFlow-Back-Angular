package com.ossian.FitFlow.serviceImpl;

import com.ossian.FitFlow.model.*;
import com.ossian.FitFlow.repository.*;
import com.ossian.FitFlow.security.CustomerDetailsService;
import com.ossian.FitFlow.security.jwt.JwtUtil;
import com.ossian.FitFlow.service.UserService;
import com.ossian.FitFlow.repository.ExerciceLogRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoutineRepository routineRepository;
    @Autowired
    private ExerciceLogRepository exerciseLogRepository;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private CustomerDetailsService customerDetailsService;
    @Autowired
    private JwtUtil jwtUtil;
    @PersistenceContext
    private EntityManager entityManager;

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User removeRoutineToUser(Long id, Long idRoutine) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Routine routine = routineRepository.findById(idRoutine)
                .orElseThrow(() -> new RuntimeException("routine not found"));

        user.getRoutinesAssociated().remove(routine);
        routine.getUserAdded().remove(user);

        routineRepository.save(routine);
        return userRepository.save(user);
    }


    public User saveUser(User user) {
        System.out.println(user);
        return userRepository.save(user);
    }

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {

    }


    public User updateUser(User user) {
        User existingUser = userRepository.findById(user.getId()).orElseThrow(() -> new RuntimeException("User not found"));
        existingUser.setName(user.getName());
        existingUser.setLastNames(user.getLastNames());
        existingUser.setAge(user.getAge());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        existingUser.setEnrollamentDate(user.getEnrollamentDate());
        existingUser.setImage(user.getImage());
        return userRepository.save(existingUser);
    }

    public User addRoutineToUser(Long id, Long idRoutine) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Routine routine = routineRepository.findById(idRoutine)
                .orElseThrow(() -> new RuntimeException("Routine not found"));

        user.getRoutinesAssociated().add(routine);
        routine.getUserAdded().add(user);

        routineRepository.save(routine);
        return userRepository.save(user);
    }


    public User createRoutine(Long id, Routine routine) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.getRoutinesCreated().add(routine);
        routine.getUserCreated().add(user);
        user.getRoutinesAssociated().add(routine);
        routine.getUserAdded().add(user);
        routineRepository.save(routine);
        return userRepository.save(user);
    }

    public List<User> findUserByAgeIsGreaterThan(Date age) {
        return userRepository.findAll().stream()
                .filter(user -> user.getAge().after(age))
                .collect(Collectors.toList());
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<Routine> getUserRoutines(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getRoutinesAssociated();
    }


    public List<Routine> getUserCreatedRoutines(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getRoutinesCreated();
    }


    public User findUserByName(String name) {
        return userRepository.findByName(name);
    }

    @Override
    public User addAchievementToUser(Long id, Long idAchievement) {
        return null;
    }

    @Override
    public User removeAchievementToUser(Long id, Long idAchievement) {
        return null;
    }


    public User deleteCreatedRoutine(Long id, Long idRoutine) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Routine routine = routineRepository.findById(idRoutine)
                .orElseThrow(() -> new RuntimeException("Routine not found"));

        user.getRoutinesCreated().remove(routine);
        routineRepository.delete(routine);
        return userRepository.save(user);
    }

    @Override
    public User removeCommunityToUser(Long id, Long idCommunity) {
        return null;
    }

    @Override
    public User addCommunityToUser(Long id, Long idCommunity) {
        return null;
    }


    public User removeExerciseLogToUser(Long id, Long idExerciseLog) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        ExerciceLog exerciseLog = exerciseLogRepository.findById(idExerciseLog)
                .orElseThrow(() -> new RuntimeException("ExerciseLog not found"));
        user.getExerciceLog().remove(exerciseLog);
        exerciseLogRepository.delete(exerciseLog);
        return userRepository.save(user);
    }

    public User addExerciseLogToUser(Long id, ExerciceLog exerciseLog) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.getExerciceLog().add(exerciseLog);
        exerciseLog.setUser(user);
        exerciseLogRepository.save(exerciseLog);
        return userRepository.save(user);
    }

    public List<ExerciceLog> getExerciseLog(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getExerciceLog();
    }

    public ResponseEntity<String> authenticate(Map<String, String> requestMap) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(requestMap.get("email"), requestMap.get("password"))
            );

            if (authentication.isAuthenticated()) {
                String token = jwtUtil.generateToken(requestMap.get("email"));
                return ResponseEntity.ok("{\"token\":\"" + token + "\"}");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("{\"mensaje\":\"Credenciales inválidas\"}");
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"mensaje\":\"Credenciales incorrectas\"}");
        }
    }

    @Override
    public User findByEmail(String username) {
        return userRepository.findByEmail(username);
    }

    @Override
    public ResponseEntity<?> authenticateUser(Map<String, String> userAuth) {
         User user = userRepository.findByEmail(userAuth.get("email"));
        if (user.getPassword().equals(userAuth.get("password"))) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
    }


