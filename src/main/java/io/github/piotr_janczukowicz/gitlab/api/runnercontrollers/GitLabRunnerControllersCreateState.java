package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRunnerControllersCreateState {
    DISABLED("disabled"),
    ENABLED("enabled"),
    DRY_RUN("dry_run");

    private static final EnumUtils.ValueIndex<GitLabRunnerControllersCreateState> VALUE_INDEX =
            EnumUtils.index(GitLabRunnerControllersCreateState.class, GitLabRunnerControllersCreateState::value);

    private final String value;

    GitLabRunnerControllersCreateState(final String value) {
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
    public static GitLabRunnerControllersCreateState of(final String value) {
        return VALUE_INDEX.require(value, "runner controllers create state");
    }
}
