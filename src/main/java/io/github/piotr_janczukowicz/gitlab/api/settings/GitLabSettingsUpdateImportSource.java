package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabSettingsUpdateImportSource {
    GITHUB("github"),
    BITBUCKET("bitbucket"),
    BITBUCKET_SERVER("bitbucket_server"),
    FOGBUGZ("fogbugz"),
    GIT("git"),
    GITLAB_PROJECT("gitlab_project"),
    GITEA("gitea"),
    MANIFEST("manifest");

    private static final EnumUtils.ValueIndex<GitLabSettingsUpdateImportSource> VALUE_INDEX =
            EnumUtils.index(GitLabSettingsUpdateImportSource.class, GitLabSettingsUpdateImportSource::value);

    private final String value;

    GitLabSettingsUpdateImportSource(final String value) {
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
    public static GitLabSettingsUpdateImportSource of(final String value) {
        return VALUE_INDEX.require(value, "settings update import source");
    }
}
