package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabImportOfflineImportStatus {
    CREATED("created"),
    STARTED("started"),
    FINISHED("finished"),
    TIMEOUT("timeout"),
    FAILED("failed"),
    CANCELED("canceled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabImportOfflineImportStatus> VALUE_INDEX =
            EnumUtils.index(GitLabImportOfflineImportStatus.class, GitLabImportOfflineImportStatus::value);

    private final String value;

    GitLabImportOfflineImportStatus(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabImportOfflineImportStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
