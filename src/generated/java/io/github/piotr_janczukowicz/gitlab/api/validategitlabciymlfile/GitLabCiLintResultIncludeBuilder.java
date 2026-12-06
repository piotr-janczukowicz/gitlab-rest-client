package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabCiLintResultIncludeBuilder {

    private String type;
    private String location;
    private String blob;
    private String raw;
    private Map<String, Object> extra;
    private String contextProject;
    private String contextSha;

    private GitLabCiLintResultIncludeBuilder() {}

    public static GitLabCiLintResultIncludeBuilder builder() {
        return new GitLabCiLintResultIncludeBuilder();
    }

    public static GitLabCiLintResultIncludeBuilder builder(final GitLabCiLintResultInclude from) {
        return new GitLabCiLintResultIncludeBuilder()
                .type(from.type())
                .location(from.location())
                .blob(from.blob())
                .raw(from.raw())
                .extra(from.extra())
                .contextProject(from.contextProject())
                .contextSha(from.contextSha());
    }

    public GitLabCiLintResultIncludeBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder blob(final String blob) {
        this.blob = blob;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder extra(final Map<String, Object> extra) {
        this.extra = extra;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder contextProject(final String contextProject) {
        this.contextProject = contextProject;
        return this;
    }

    public GitLabCiLintResultIncludeBuilder contextSha(final String contextSha) {
        this.contextSha = contextSha;
        return this;
    }

    public GitLabCiLintResultInclude build() {
        return new GitLabCiLintResultInclude(type, location, blob, raw, extra, contextProject, contextSha);
    }
}
