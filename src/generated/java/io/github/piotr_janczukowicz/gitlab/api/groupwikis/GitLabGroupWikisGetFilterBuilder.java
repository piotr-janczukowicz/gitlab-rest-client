package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWikisGetFilterBuilder {

    private String version;
    private Boolean renderHtml;

    private GitLabGroupWikisGetFilterBuilder() {}

    public static GitLabGroupWikisGetFilterBuilder builder() {
        return new GitLabGroupWikisGetFilterBuilder();
    }

    public static GitLabGroupWikisGetFilterBuilder builder(final GitLabGroupWikisGetFilter from) {
        return new GitLabGroupWikisGetFilterBuilder()
                .version(from.version())
                .renderHtml(from.renderHtml());
    }

    public GitLabGroupWikisGetFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGroupWikisGetFilterBuilder renderHtml(final Boolean renderHtml) {
        this.renderHtml = renderHtml;
        return this;
    }

    public GitLabGroupWikisGetFilter build() {
        return new GitLabGroupWikisGetFilter(version, renderHtml);
    }
}
