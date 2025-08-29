package com.ossian.FitFlow.service;


import com.ossian.FitFlow.model.Exercices;

import com.ossian.FitFlow.model.MuscleGroup;

import java.util.List;


public interface ExercicesService {


    Exercices saveExercices(Exercices exercices);

   List<Exercices> getAllExercices();

   void deleteExercices(Long id);

   Exercices updateExercices(Exercices exercices);

   Exercices addMaterialToExercices(Long id, Long idMaterial);

    Exercices addMuscleGroupToExercices(Long id, Long idMuscleGroup);



    Exercices getExercicesById(Long id);

    Exercices deleteMaterialFromExercices(Long id, Long idMaterial);



    List<MuscleGroup> getMuscleGroupFromExercices(Long id);

    Exercices deleteMuscleGroupFromExercices(Long id, Long idMuscleGroup);
}
