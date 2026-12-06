package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListPackagesStatus {
    DEFAULT("default"),
    HIDDEN("hidden"),
    PROCESSING("processing"),
    ERROR("error"),
    PENDING_DESTRUCTION("pending_destruction"),
    DEPRECATED("deprecated");

    private static final EnumUtils.ValueIndex<GitLabGroupListPackagesStatus> VALUE_INDEX =
            EnumUtils.index(GitLabGroupListPackagesStatus.class, GitLabGroupListPackagesStatus::value);

    private final String value;

    GitLabGroupListPackagesStatus(final String value) {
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
    public static GitLabGroupListPackagesStatus of(final String value) {
        return VALUE_INDEX.require(value, "group list packages status");
    }
}
