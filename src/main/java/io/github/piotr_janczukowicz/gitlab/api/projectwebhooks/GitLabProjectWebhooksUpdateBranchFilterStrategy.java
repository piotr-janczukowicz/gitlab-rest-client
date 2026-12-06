package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWebhooksUpdateBranchFilterStrategy {
    WILDCARD("wildcard"),
    REGEX("regex"),
    ALL_BRANCHES("all_branches");

    private static final EnumUtils.ValueIndex<GitLabProjectWebhooksUpdateBranchFilterStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectWebhooksUpdateBranchFilterStrategy.class,
                    GitLabProjectWebhooksUpdateBranchFilterStrategy::value);

    private final String value;

    GitLabProjectWebhooksUpdateBranchFilterStrategy(final String value) {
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
    public static GitLabProjectWebhooksUpdateBranchFilterStrategy of(final String value) {
        return VALUE_INDEX.require(value, "project webhooks update branch filter strategy");
    }
}
