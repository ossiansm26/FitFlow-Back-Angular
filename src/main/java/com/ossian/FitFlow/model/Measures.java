package com.ossian.FitFlow.model;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "measures")
public class Measures {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "bodyFat")
    private Double bodyFat;

    @Column(name = "calorieIntake")
    private Double calorieIntake;

    @Column(name = "neck")
    private Double neck;

    @Column(name = "shoulders")
    private Double shoulders;

    @Column(name = "chest")
    private Double chest;

    @Column(name = "leftBiceps")
    private Double leftBiceps;

    @Column(name = "rightBiceps")
    private Double rightBiceps;

    @Column(name = "leftForearm")
    private Double leftForearm;

    @Column(name = "rightForearm")
    private Double rightForearm;

    @Column(name = "topAbs")
    private Double topAbs;

    @Column(name = "waist")
    private Double waist;

    @Column(name = "lowerAbs")
    private Double lowerAbs;

    @Column(name = "hip")
    private Double hip;

    @Column(name = "rightQuadriceps")
    private Double rightQuadriceps;

    @Column(name = "leftQuadriceps")
    private Double leftQuadriceps;

    @Column(name = "rightCalf")
    private Double rightCalf;

    @Column(name = "leftCalf")
    private Double leftCalf;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
