package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffRefsBuilder {

    private String baseSha;
    private String headSha;
    private String startSha;

    private GitLabDiffRefsBuilder() {}

    public static GitLabDiffRefsBuilder builder() {
        return new GitLabDiffRefsBuilder();
    }

    public static GitLabDiffRefsBuilder builder(final GitLabDiffRefs from) {
        return new GitLabDiffRefsBuilder()
                .baseSha(from.baseSha())
                .headSha(from.headSha())
                .startSha(from.startSha());
    }

    public GitLabDiffRefsBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitLabDiffRefsBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabDiffRefsBuilder startSha(final String startSha) {
        this.startSha = startSha;
        return this;
    }

    public GitLabDiffRefs build() {
        return new GitLabDiffRefs(baseSha, headSha, startSha);
    }
}
