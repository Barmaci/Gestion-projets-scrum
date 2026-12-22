package com.ensa.scrum.entity;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public enum TaskStatus {
    TO_DO,
    IN_PROGRESS,
    BLOCKED,
    DONE;

    private static final Map<TaskStatus, Set<TaskStatus>> ALLOWED_TRANSITIONS =
            new EnumMap<>(TaskStatus.class);

    static {
        ALLOWED_TRANSITIONS.put(TO_DO, EnumSet.of(IN_PROGRESS, BLOCKED));
        ALLOWED_TRANSITIONS.put(IN_PROGRESS, EnumSet.of(BLOCKED, DONE));
        ALLOWED_TRANSITIONS.put(BLOCKED, EnumSet.of(IN_PROGRESS));
        ALLOWED_TRANSITIONS.put(DONE, EnumSet.noneOf(TaskStatus.class));
    }

    public boolean canTransitionTo(TaskStatus nextStatus) {
        return ALLOWED_TRANSITIONS.get(this).contains(nextStatus);
    }
}
