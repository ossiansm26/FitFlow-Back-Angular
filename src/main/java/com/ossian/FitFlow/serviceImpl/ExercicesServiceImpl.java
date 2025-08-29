package com.ossian.FitFlow.serviceImpl;


import com.ossian.FitFlow.model.Exercices;
import com.ossian.FitFlow.model.MuscleGroup;
import com.ossian.FitFlow.repository.ExercicesRepository;
import com.ossian.FitFlow.repository.MuscleGroupRepository;
import com.ossian.FitFlow.service.ExercicesService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ExercicesServiceImpl implements ExercicesService {
    @Autowired
    ExercicesRepository exercicesRepository;

    @Autowired
    MuscleGroupRepository muscleGroupRepository;
    

    public Exercices saveExercices(Exercices exercices) {
        return exercicesRepository.save(exercices);
    }

    public List<Exercices> getAllExercices(){return exercicesRepository.findAll();};

    public void deleteExercices(Long id) {
        exercicesRepository.deleteById(id);
    }

    public Exercices updateExercices(Exercices exercices) {
        return exercicesRepository.save(exercices);
    }

    @Override
    public Exercices addMaterialToExercices(Long id, Long idMaterial) {
        return null;
    }


    public Exercices addMuscleGroupToExercices(Long id, Long idMuscleGroup) {
        Exercices exercices = exercicesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercices not found"));

        MuscleGroup muscleGroup = muscleGroupRepository.findById(idMuscleGroup)
                .orElseThrow(() -> new RuntimeException("MuscleGroup not found"));

        exercices.getMuscleGroup().add(muscleGroup);
        muscleGroup.getExercices().add(exercices);

        muscleGroupRepository.save(muscleGroup);
        return exercicesRepository.save(exercices);
    }



    @Override
    public Exercices getExercicesById(Long id) {
        return exercicesRepository.findById(id).orElseThrow(() -> new RuntimeException("Exercices not found"));

    }

    @Override
    public Exercices deleteMaterialFromExercices(Long id, Long idMaterial) {
        return null;
    }

    @Override
    public List<MuscleGroup> getMuscleGroupFromExercices(Long id) {
        Exercices exercices = exercicesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercices not found"));
        return exercices.getMuscleGroup();
    }

    @Override
    public Exercices deleteMuscleGroupFromExercices(Long id, Long idMuscleGroup) {
        Exercices exercices = exercicesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercices not found"));

        MuscleGroup muscleGroup = muscleGroupRepository.findById(idMuscleGroup)
                .orElseThrow(() -> new RuntimeException("MuscleGroup not found"));

        exercices.getMuscleGroup().remove(muscleGroup);
        muscleGroup.getExercices().remove(exercices);

        muscleGroupRepository.save(muscleGroup);
        return exercicesRepository.save(exercices);
    }
}
