package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWebhooksUpdateBranchFilterStrategy {
    WILDCARD("wildcard"),
    REGEX("regex"),
    ALL_BRANCHES("all_branches");

    private static final EnumUtils.ValueIndex<GitLabGroupWebhooksUpdateBranchFilterStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupWebhooksUpdateBranchFilterStrategy.class,
                    GitLabGroupWebhooksUpdateBranchFilterStrategy::value);

    private final String value;

    GitLabGroupWebhooksUpdateBranchFilterStrategy(final String value) {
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
    public static GitLabGroupWebhooksUpdateBranchFilterStrategy of(final String value) {
        return VALUE_INDEX.require(value, "group webhooks update branch filter strategy");
    }
}
