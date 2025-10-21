package com.townstamp.entity;

import com.townstamp.enums.Adventure_Travel;
import com.townstamp.enums.Lifestyle_Personality;
import com.townstamp.enums.Sports_Fitness;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Data
@Getter
@Setter
public class Interest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @ElementCollection(targetClass = Adventure_Travel.class)
    @CollectionTable(name = "user_adventure_travel", joinColumns = @JoinColumn(name = "interest_id"))
    @Enumerated(EnumType.STRING)
    private Set<Adventure_Travel> adventureTravels;

    @ElementCollection(targetClass = Lifestyle_Personality.class)
    @CollectionTable(name = "user_lifestyle_personality", joinColumns = @JoinColumn(name = "interest_id"))
    @Enumerated(EnumType.STRING)
    private Set<Lifestyle_Personality> lifestylePersonalities;

    @ElementCollection(targetClass = Sports_Fitness.class)
    @CollectionTable(name = "user_sports_fitness", joinColumns = @JoinColumn(name = "interest_id"))
    @Enumerated(EnumType.STRING)
    private Set<Sports_Fitness> sportsFitness;


}
