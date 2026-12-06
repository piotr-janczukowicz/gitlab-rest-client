package io.github.piotr_janczukowicz.gitlab.api.modelregistry;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectModelRegistryAuthorizeFileByPathStatus {
    DEFAULT("default"),
    HIDDEN("hidden");

    private static final EnumUtils.ValueIndex<GitLabProjectModelRegistryAuthorizeFileByPathStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectModelRegistryAuthorizeFileByPathStatus.class,
                    GitLabProjectModelRegistryAuthorizeFileByPathStatus::value);

    private final String value;

    GitLabProjectModelRegistryAuthorizeFileByPathStatus(final String value) {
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
    public static GitLabProjectModelRegistryAuthorizeFileByPathStatus of(final String value) {
        return VALUE_INDEX.require(value, "project model registry authorize file by path status");
    }
}
