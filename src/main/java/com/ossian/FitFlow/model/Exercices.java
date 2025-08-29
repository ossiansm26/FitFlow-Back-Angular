package com.ossian.FitFlow.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name="exercices")
public class Exercices {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "exerciseName", nullable = false)
    private String exerciseName;
    @Column(name = "description")
    private String description;
    @Column(name = "explanationVideo")
    private String explanationVideo;



    @ManyToMany(mappedBy = "exercices", cascade = CascadeType.ALL)
    private List<Routine> routines = new ArrayList<>();

    @ManyToMany(mappedBy = "exercices", cascade = CascadeType.ALL)
    private List<MuscleGroup> muscleGroup = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "exercice", cascade = CascadeType.ALL)
    private List<ExerciceLog> exerciceLogs = new ArrayList<>();

}
