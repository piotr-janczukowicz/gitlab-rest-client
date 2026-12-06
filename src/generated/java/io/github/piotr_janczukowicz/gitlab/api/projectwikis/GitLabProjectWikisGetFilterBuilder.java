package io.github.piotr_janczukowicz.gitlab.api.projectwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWikisGetFilterBuilder {

    private String version;
    private Boolean renderHtml;

    private GitLabProjectWikisGetFilterBuilder() {}

    public static GitLabProjectWikisGetFilterBuilder builder() {
        return new GitLabProjectWikisGetFilterBuilder();
    }

    public static GitLabProjectWikisGetFilterBuilder builder(final GitLabProjectWikisGetFilter from) {
        return new GitLabProjectWikisGetFilterBuilder()
                .version(from.version())
                .renderHtml(from.renderHtml());
    }

    public GitLabProjectWikisGetFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectWikisGetFilterBuilder renderHtml(final Boolean renderHtml) {
        this.renderHtml = renderHtml;
        return this;
    }

    public GitLabProjectWikisGetFilter build() {
        return new GitLabProjectWikisGetFilter(version, renderHtml);
    }
}
