package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectExportStatusExportStatus {
    QUEUED("queued"),
    STARTED("started"),
    FINISHED("finished"),
    FAILED("failed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabProjectExportStatusExportStatus> VALUE_INDEX =
            EnumUtils.index(GitLabProjectExportStatusExportStatus.class, GitLabProjectExportStatusExportStatus::value);

    private final String value;

    GitLabProjectExportStatusExportStatus(final String value) {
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
    public static GitLabProjectExportStatusExportStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
