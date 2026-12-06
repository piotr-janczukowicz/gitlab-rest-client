package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesListStatus {
    DEFAULT("default"),
    HIDDEN("hidden"),
    PROCESSING("processing"),
    ERROR("error"),
    PENDING_DESTRUCTION("pending_destruction"),
    DEPRECATED("deprecated");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesListStatus> VALUE_INDEX =
            EnumUtils.index(GitLabProjectPackagesListStatus.class, GitLabProjectPackagesListStatus::value);

    private final String value;

    GitLabProjectPackagesListStatus(final String value) {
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
    public static GitLabProjectPackagesListStatus of(final String value) {
        return VALUE_INDEX.require(value, "project packages list status");
    }
}
