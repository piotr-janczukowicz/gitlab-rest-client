package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabActiveContextUpdateCodeEnabledNamespaceState {
    PENDING("pending"),
    READY("ready");

    private static final EnumUtils.ValueIndex<GitLabActiveContextUpdateCodeEnabledNamespaceState> VALUE_INDEX =
            EnumUtils.index(
                    GitLabActiveContextUpdateCodeEnabledNamespaceState.class,
                    GitLabActiveContextUpdateCodeEnabledNamespaceState::value);

    private final String value;

    GitLabActiveContextUpdateCodeEnabledNamespaceState(final String value) {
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
    public static GitLabActiveContextUpdateCodeEnabledNamespaceState of(final String value) {
        return VALUE_INDEX.require(value, "active context update code enabled namespace state");
    }
}
