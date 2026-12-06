package io.github.piotr_janczukowicz.gitlab.api.commits;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCommitsListOrder {
    DEFAULT("default"),
    TOPO("topo");

    private static final EnumUtils.ValueIndex<GitLabProjectCommitsListOrder> VALUE_INDEX =
            EnumUtils.index(GitLabProjectCommitsListOrder.class, GitLabProjectCommitsListOrder::value);

    private final String value;

    GitLabProjectCommitsListOrder(final String value) {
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
    public static GitLabProjectCommitsListOrder of(final String value) {
        return VALUE_INDEX.require(value, "project commits list order");
    }
}
