package io.github.piotr_janczukowicz.gitlab.api.glql;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGlqlResultBuilder {

    private GitLabGlqlData data;
    private String error;
    private List<GitLabGlqlField> fields;
    private Boolean success;

    private GitLabGlqlResultBuilder() {}

    public static GitLabGlqlResultBuilder builder() {
        return new GitLabGlqlResultBuilder();
    }

    public static GitLabGlqlResultBuilder builder(final GitLabGlqlResult from) {
        return new GitLabGlqlResultBuilder()
                .data(from.data())
                .error(from.error())
                .fields(from.fields())
                .success(from.success());
    }

    public GitLabGlqlResultBuilder data(final GitLabGlqlData data) {
        this.data = data;
        return this;
    }

    public GitLabGlqlResultBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitLabGlqlResultBuilder fields(final List<GitLabGlqlField> fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGlqlResultBuilder success(final Boolean success) {
        this.success = success;
        return this;
    }

    public GitLabGlqlResult build() {
        return new GitLabGlqlResult(data, error, fields, success);
    }
}
