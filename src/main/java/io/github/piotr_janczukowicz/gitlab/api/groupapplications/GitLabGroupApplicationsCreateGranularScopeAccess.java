package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupApplicationsCreateGranularScopeAccess {
    PERSONAL_PROJECTS("personal_projects"),
    ALL_MEMBERSHIPS("all_memberships"),
    SELECTED_MEMBERSHIPS("selected_memberships"),
    USER("user"),
    INSTANCE("instance");

    private static final EnumUtils.ValueIndex<GitLabGroupApplicationsCreateGranularScopeAccess> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupApplicationsCreateGranularScopeAccess.class,
                    GitLabGroupApplicationsCreateGranularScopeAccess::value);

    private final String value;

    GitLabGroupApplicationsCreateGranularScopeAccess(final String value) {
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
    public static GitLabGroupApplicationsCreateGranularScopeAccess of(final String value) {
        return VALUE_INDEX.require(value, "group applications create granular scope access");
    }
}
