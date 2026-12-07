package com.wilson.inkwell.catalog.entity;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A Book is an entity that models a work of an author. For example,
 * Crime and Punishment is a work. One work might have many editions.
 */
@Entity
@Table(name = "TBL_WORK")
@Getter
@Setter
@ToString
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Work {

    @Id
    @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String title;

    private String description;

    private LocalDate dateOfPublication;

    private String language;

    @OneToMany(mappedBy = "work")
    private Set<AuthorWork> authorWorks = new HashSet<>();

    @OneToMany(mappedBy = "work")
    private Set<WorkSubject> workSubjects = new HashSet<>();
}
