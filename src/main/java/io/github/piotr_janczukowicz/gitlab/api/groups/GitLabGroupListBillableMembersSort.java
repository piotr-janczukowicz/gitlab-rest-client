package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupListBillableMembersSort {
    ACCESS_LEVEL_ASC("access_level_asc"),
    ACCESS_LEVEL_DESC("access_level_desc"),
    LAST_JOINED("last_joined"),
    NAME_ASC("name_asc"),
    NAME_DESC("name_desc"),
    OLDEST_JOINED("oldest_joined"),
    OLDEST_SIGN_IN("oldest_sign_in"),
    RECENT_SIGN_IN("recent_sign_in"),
    LAST_ACTIVITY_ON_ASC("last_activity_on_asc"),
    LAST_ACTIVITY_ON_DESC("last_activity_on_desc");

    private static final EnumUtils.ValueIndex<GitLabGroupListBillableMembersSort> VALUE_INDEX =
            EnumUtils.index(GitLabGroupListBillableMembersSort.class, GitLabGroupListBillableMembersSort::value);

    private final String value;

    GitLabGroupListBillableMembersSort(final String value) {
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
    public static GitLabGroupListBillableMembersSort of(final String value) {
        return VALUE_INDEX.require(value, "group list billable members sort");
    }
}
