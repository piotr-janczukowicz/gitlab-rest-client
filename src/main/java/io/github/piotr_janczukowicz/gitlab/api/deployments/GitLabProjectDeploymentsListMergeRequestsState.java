package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDeploymentsListMergeRequestsState {
    OPENED("opened"),
    CLOSED("closed"),
    LOCKED("locked"),
    MERGED("merged"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabProjectDeploymentsListMergeRequestsState> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectDeploymentsListMergeRequestsState.class,
                    GitLabProjectDeploymentsListMergeRequestsState::value);

    private final String value;

    GitLabProjectDeploymentsListMergeRequestsState(final String value) {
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
    public static GitLabProjectDeploymentsListMergeRequestsState of(final String value) {
        return VALUE_INDEX.require(value, "project deployments list merge requests state");
    }
}
