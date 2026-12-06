package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitSkillFileBuilder {

    private String path;
    private String sha256;
    private String content;

    private GitLabOrbitSkillFileBuilder() {}

    public static GitLabOrbitSkillFileBuilder builder() {
        return new GitLabOrbitSkillFileBuilder();
    }

    public static GitLabOrbitSkillFileBuilder builder(final GitLabOrbitSkillFile from) {
        return new GitLabOrbitSkillFileBuilder()
                .path(from.path())
                .sha256(from.sha256())
                .content(from.content());
    }

    public GitLabOrbitSkillFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabOrbitSkillFileBuilder sha256(final String sha256) {
        this.sha256 = sha256;
        return this;
    }

    public GitLabOrbitSkillFileBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabOrbitSkillFile build() {
        return new GitLabOrbitSkillFile(path, sha256, content);
    }
}
