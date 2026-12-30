package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCellEncryptionKeyRotationStatus {
    NO_ROTATION("no_rotation"),
    NOT_STARTED("not_started"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCellEncryptionKeyRotationStatus> VALUE_INDEX =
            EnumUtils.index(GitLabCellEncryptionKeyRotationStatus.class, GitLabCellEncryptionKeyRotationStatus::value);

    private final String value;

    GitLabCellEncryptionKeyRotationStatus(final String value) {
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
    public static GitLabCellEncryptionKeyRotationStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
