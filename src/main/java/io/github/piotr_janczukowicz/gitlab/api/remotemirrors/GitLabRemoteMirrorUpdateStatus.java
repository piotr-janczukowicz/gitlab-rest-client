package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabRemoteMirrorUpdateStatus {
    STARTED("started"),
    FINISHED("finished"),
    FAILED("failed"),
    TO_RETRY("to_retry"),
    NONE("none"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabRemoteMirrorUpdateStatus> VALUE_INDEX =
            EnumUtils.index(GitLabRemoteMirrorUpdateStatus.class, GitLabRemoteMirrorUpdateStatus::value);

    private final String value;

    GitLabRemoteMirrorUpdateStatus(final String value) {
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
    public static GitLabRemoteMirrorUpdateStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
