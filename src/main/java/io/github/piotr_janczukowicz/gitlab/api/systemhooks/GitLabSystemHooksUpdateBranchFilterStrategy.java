package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSystemHooksUpdateBranchFilterStrategy {
    WILDCARD("wildcard"),
    REGEX("regex"),
    ALL_BRANCHES("all_branches");

    private static final EnumUtils.ValueIndex<GitLabSystemHooksUpdateBranchFilterStrategy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabSystemHooksUpdateBranchFilterStrategy.class,
                    GitLabSystemHooksUpdateBranchFilterStrategy::value);

    private final String value;

    GitLabSystemHooksUpdateBranchFilterStrategy(final String value) {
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
    public static GitLabSystemHooksUpdateBranchFilterStrategy of(final String value) {
        return VALUE_INDEX.require(value, "system hooks update branch filter strategy");
    }
}
