package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupServiceAccountsListPersonalAccessTokensState {
    ALL("all"),
    ACTIVE("active"),
    INACTIVE("inactive");

    private static final EnumUtils.ValueIndex<GitLabGroupServiceAccountsListPersonalAccessTokensState> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupServiceAccountsListPersonalAccessTokensState.class,
                    GitLabGroupServiceAccountsListPersonalAccessTokensState::value);

    private final String value;

    GitLabGroupServiceAccountsListPersonalAccessTokensState(final String value) {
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
    public static GitLabGroupServiceAccountsListPersonalAccessTokensState of(final String value) {
        return VALUE_INDEX.require(value, "group service accounts list personal access tokens state");
    }
}
