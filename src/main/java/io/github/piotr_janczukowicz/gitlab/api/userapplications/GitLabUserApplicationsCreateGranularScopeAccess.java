package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserApplicationsCreateGranularScopeAccess {
    PERSONAL_PROJECTS("personal_projects"),
    ALL_MEMBERSHIPS("all_memberships"),
    SELECTED_MEMBERSHIPS("selected_memberships"),
    USER("user"),
    INSTANCE("instance");

    private static final EnumUtils.ValueIndex<GitLabUserApplicationsCreateGranularScopeAccess> VALUE_INDEX =
            EnumUtils.index(
                    GitLabUserApplicationsCreateGranularScopeAccess.class,
                    GitLabUserApplicationsCreateGranularScopeAccess::value);

    private final String value;

    GitLabUserApplicationsCreateGranularScopeAccess(final String value) {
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
    public static GitLabUserApplicationsCreateGranularScopeAccess of(final String value) {
        return VALUE_INDEX.require(value, "user applications create granular scope access");
    }
}
