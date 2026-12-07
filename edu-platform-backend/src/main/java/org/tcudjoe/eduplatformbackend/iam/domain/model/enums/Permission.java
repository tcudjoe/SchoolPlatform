package org.tcudjoe.eduplatformbackend.iam.domain.model.enums;

import lombok.Getter;

@Getter
public enum Permission {

	USER_VIEW("user:view"),
	USER_CREATE("user:create"),
	USER_EDIT("user:edit"),
	USER_ARCHIVE("user:archive"),

	SCHOOL_VIEW("school:view"),
	SCHOOL_CREATE("school:create"),
	SCHOOL_EDIT("school:edit"),
	SCHOOL_ARCHIVE("school:archive"),

	MEMBERSHIP_VIEW("membership:view"),
	MEMBERSHIP_ASSIGN("membership:assign"),
	MEMBERSHIP_EDIT("membership:edit"),
	MEMBERSHIP_REMOVE("membership:remove"),

	STUDENT_VIEW("student:view"),
	STUDENT_CREATE("student:create"),
	STUDENT_EDIT("student:edit"),
	STUDENT_ARCHIVE("student:archive"),

	PARENT_VIEW("parent:view"),
	PARENT_CREATE("parent:create"),
	PARENT_EDIT("parent:edit"),
	PARENT_ARCHIVE("parent:archive"),

	TEACHER_VIEW("teacher:view"),
	TEACHER_CREATE("teacher:create"),
	TEACHER_EDIT("teacher:edit"),
	TEACHER_ARCHIVE("teacher:archive"),

	SCHEDULE_VIEW("schedule:view"),
	SCHEDULE_CREATE("schedule:create"),
	SCHEDULE_EDIT("schedule:edit"),
	SCHEDULE_PUBLISH("schedule:publish"),

	STUDENT_PARENT_LINK("student-parent:link"),
	STUDENT_PARENT_UNLINK("student-parent:unlink");

	private final String permission;

	Permission(String permission) {
		this.permission = permission;
	}

	@Override
	public String toString() {
		return permission;
	}
}