package org.tcudjoe.eduplatformbackend.iam.domain.model.enums;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;

import java.util.HashSet;
import java.util.Set;

@Getter
public enum RoleEnum implements GrantedAuthority {
    STUDENT(Set.of(
            Permission.STUDENT_VIEW
    )),

    PARENT(Set.of(
            Permission.PARENT_VIEW,
            Permission.PARENT_EDIT,
            Permission.STUDENT_VIEW
    )),

    TEACHER(Set.of(
            Permission.TEACHER_VIEW,
            Permission.STUDENT_VIEW,
            Permission.STUDENT_EDIT,
            Permission.SCHEDULE_VIEW
    )),

    SCHEDULE_MAKER(Set.of(
            Permission.SCHEDULE_VIEW,
            Permission.SCHEDULE_CREATE,
            Permission.SCHEDULE_EDIT,
            Permission.SCHEDULE_PUBLISH
    )),

    SCHOOL_ADMIN(Set.of(
            Permission.USER_VIEW,
            Permission.USER_CREATE,
            Permission.USER_EDIT,
            Permission.USER_ARCHIVE,
            Permission.SCHOOL_VIEW,
            Permission.SCHOOL_EDIT,
            Permission.MEMBERSHIP_VIEW,
            Permission.MEMBERSHIP_ASSIGN,
            Permission.MEMBERSHIP_EDIT,
            Permission.MEMBERSHIP_REMOVE,
            Permission.STUDENT_VIEW,
            Permission.STUDENT_CREATE,
            Permission.STUDENT_EDIT,
            Permission.STUDENT_ARCHIVE,
            Permission.PARENT_VIEW,
            Permission.PARENT_CREATE,
            Permission.PARENT_EDIT,
            Permission.PARENT_ARCHIVE,
            Permission.TEACHER_VIEW,
            Permission.TEACHER_CREATE,
            Permission.TEACHER_EDIT,
            Permission.TEACHER_ARCHIVE,
            Permission.SCHEDULE_VIEW,
            Permission.SCHEDULE_CREATE,
            Permission.SCHEDULE_EDIT,
            Permission.SCHEDULE_PUBLISH,
            Permission.STUDENT_PARENT_LINK,
            Permission.STUDENT_PARENT_UNLINK
    )),

    PLATFORM_ADMIN(Set.of(
            Permission.USER_VIEW,
            Permission.USER_CREATE,
            Permission.USER_EDIT,
            Permission.USER_ARCHIVE,
            Permission.SCHOOL_VIEW,
            Permission.SCHOOL_CREATE,
            Permission.SCHOOL_EDIT,
            Permission.SCHOOL_ARCHIVE,
            Permission.MEMBERSHIP_VIEW,
            Permission.MEMBERSHIP_ASSIGN,
            Permission.MEMBERSHIP_EDIT,
            Permission.MEMBERSHIP_REMOVE
    ));

    private final Set<Permission> permissions;

    RoleEnum(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<GrantedAuthority> getGrantedAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();
        authorities.add(this);
        permissions.forEach(permission -> authorities.add(() -> permission.getPermission()));
        return authorities;
    }

    @Override
    public String getAuthority() {
        return "ROLE_" + name();
    }
}