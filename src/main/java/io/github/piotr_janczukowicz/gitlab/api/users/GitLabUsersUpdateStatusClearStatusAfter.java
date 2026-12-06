package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUsersUpdateStatusClearStatusAfter {
    N_30_MINUTES("30_minutes"),
    N_3_HOURS("3_hours"),
    N_8_HOURS("8_hours"),
    N_1_DAY("1_day"),
    N_3_DAYS("3_days"),
    N_7_DAYS("7_days"),
    N_30_DAYS("30_days");

    private static final EnumUtils.ValueIndex<GitLabUsersUpdateStatusClearStatusAfter> VALUE_INDEX = EnumUtils.index(
            GitLabUsersUpdateStatusClearStatusAfter.class, GitLabUsersUpdateStatusClearStatusAfter::value);

    private final String value;

    GitLabUsersUpdateStatusClearStatusAfter(final String value) {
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
    public static GitLabUsersUpdateStatusClearStatusAfter of(final String value) {
        return VALUE_INDEX.require(value, "users update status clear status after");
    }
}
