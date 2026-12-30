package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupUpdateEnabledGitAccessProtocol {
    SSH("ssh"),
    HTTP("http"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitLabGroupUpdateEnabledGitAccessProtocol> VALUE_INDEX = EnumUtils.index(
            GitLabGroupUpdateEnabledGitAccessProtocol.class, GitLabGroupUpdateEnabledGitAccessProtocol::value);

    private final String value;

    GitLabGroupUpdateEnabledGitAccessProtocol(final String value) {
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
    public static GitLabGroupUpdateEnabledGitAccessProtocol of(final String value) {
        return VALUE_INDEX.require(value, "group update enabled git access protocol");
    }
}
