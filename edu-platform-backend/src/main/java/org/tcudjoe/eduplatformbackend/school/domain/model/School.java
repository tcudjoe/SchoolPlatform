package org.tcudjoe.eduplatformbackend.school.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.tcudjoe.eduplatformbackend.shared.domain.BaseEntity;

@Entity
@Getter
@Setter
@Table(name = "schools")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class School extends BaseEntity {

    @Column(nullable = false)
    private String schoolName;

    @Column(nullable = false)
    private Integer kvkNumber;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(nullable = false, unique = true)
    private String emailDomain;

    @Column
    private String phoneNumber;

    @Column
    private String website;

    @Embedded
    private Address address;

    @Column(nullable = false)
    private String timezone;

    @Column(nullable = false)
    private String locale;

    @Column(nullable = false)
    @Builder.Default
    private boolean active = true;

}