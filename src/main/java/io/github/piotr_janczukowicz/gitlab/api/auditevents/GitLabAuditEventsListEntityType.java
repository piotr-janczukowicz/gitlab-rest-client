package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAuditEventsListEntityType {
    PROJECT("Project"),
    USER("User"),
    GROUP("Group"),
    GITLAB_AUDIT_INSTANCE_SCOPE("Gitlab::Audit::InstanceScope");

    private static final EnumUtils.ValueIndex<GitLabAuditEventsListEntityType> VALUE_INDEX =
            EnumUtils.index(GitLabAuditEventsListEntityType.class, GitLabAuditEventsListEntityType::value);

    private final String value;

    GitLabAuditEventsListEntityType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabAuditEventsListEntityType of(final String value) {
        return VALUE_INDEX.require(value, "audit events list entity type");
    }
}
