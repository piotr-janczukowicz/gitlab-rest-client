package io.github.piotr_janczukowicz.gitlab.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabOrganizationsUpdateUserAccessLevel {
    DEFAULT("default"),
    OWNER("owner");

    private static final EnumUtils.ValueIndex<GitLabOrganizationsUpdateUserAccessLevel> VALUE_INDEX = EnumUtils.index(
            GitLabOrganizationsUpdateUserAccessLevel.class, GitLabOrganizationsUpdateUserAccessLevel::value);

    private final String value;

    GitLabOrganizationsUpdateUserAccessLevel(final String value) {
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
    public static GitLabOrganizationsUpdateUserAccessLevel of(final String value) {
        return VALUE_INDEX.require(value, "organizations update user access level");
    }
}
