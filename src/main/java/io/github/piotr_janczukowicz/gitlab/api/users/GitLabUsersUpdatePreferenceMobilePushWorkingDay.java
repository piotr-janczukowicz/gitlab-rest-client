package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUsersUpdatePreferenceMobilePushWorkingDay {
    MONDAY("monday"),
    TUESDAY("tuesday"),
    WEDNESDAY("wednesday"),
    THURSDAY("thursday"),
    FRIDAY("friday"),
    SATURDAY("saturday"),
    SUNDAY("sunday");

    private static final EnumUtils.ValueIndex<GitLabUsersUpdatePreferenceMobilePushWorkingDay> VALUE_INDEX =
            EnumUtils.index(
                    GitLabUsersUpdatePreferenceMobilePushWorkingDay.class,
                    GitLabUsersUpdatePreferenceMobilePushWorkingDay::value);

    private final String value;

    GitLabUsersUpdatePreferenceMobilePushWorkingDay(final String value) {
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
    public static GitLabUsersUpdatePreferenceMobilePushWorkingDay of(final String value) {
        return VALUE_INDEX.require(value, "users update preference mobile push working day");
    }
}
