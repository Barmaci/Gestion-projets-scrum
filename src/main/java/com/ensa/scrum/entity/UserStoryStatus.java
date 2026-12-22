package com.ensa.scrum.entity;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public enum UserStoryStatus {
    TO_DO,
    IN_PROGRESS,
    BLOCKED,
    IN_TEST,
    TESTED,
    DONE;

    private static final Map<UserStoryStatus, Set<UserStoryStatus>> ALLOWED_TRANSITIONS =
            new EnumMap<>(UserStoryStatus.class);

    static {
        ALLOWED_TRANSITIONS.put(TO_DO, EnumSet.of(IN_PROGRESS, BLOCKED));
        ALLOWED_TRANSITIONS.put(IN_PROGRESS, EnumSet.of(BLOCKED, IN_TEST));
        ALLOWED_TRANSITIONS.put(BLOCKED, EnumSet.of(IN_PROGRESS));
        ALLOWED_TRANSITIONS.put(IN_TEST, EnumSet.of(TESTED, BLOCKED));
        ALLOWED_TRANSITIONS.put(TESTED, EnumSet.of(DONE));
        ALLOWED_TRANSITIONS.put(DONE, EnumSet.noneOf(UserStoryStatus.class));
    }

    public boolean canTransitionTo(UserStoryStatus nextStatus) {
        return ALLOWED_TRANSITIONS.get(this).contains(nextStatus);
    }
}