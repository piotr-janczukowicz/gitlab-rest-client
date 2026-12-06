package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserTokensCreateGranularScopeAccess {
    PERSONAL_PROJECTS("personal_projects"),
    ALL_MEMBERSHIPS("all_memberships"),
    SELECTED_MEMBERSHIPS("selected_memberships"),
    USER("user"),
    INSTANCE("instance");

    private static final EnumUtils.ValueIndex<GitLabUserTokensCreateGranularScopeAccess> VALUE_INDEX = EnumUtils.index(
            GitLabUserTokensCreateGranularScopeAccess.class, GitLabUserTokensCreateGranularScopeAccess::value);

    private final String value;

    GitLabUserTokensCreateGranularScopeAccess(final String value) {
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
    public static GitLabUserTokensCreateGranularScopeAccess of(final String value) {
        return VALUE_INDEX.require(value, "user tokens create granular scope access");
    }
}
