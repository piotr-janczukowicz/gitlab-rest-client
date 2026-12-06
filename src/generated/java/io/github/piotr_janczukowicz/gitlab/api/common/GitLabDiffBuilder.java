package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDiffBuilder {

    private String diff;
    private Boolean collapsed;
    private Boolean tooLarge;
    private String newPath;
    private String oldPath;
    private String aMode;
    private String bMode;
    private Boolean newFile;
    private Boolean renamedFile;
    private Boolean deletedFile;
    private Boolean generatedFile;

    private GitLabDiffBuilder() {}

    public static GitLabDiffBuilder builder() {
        return new GitLabDiffBuilder();
    }

    public static GitLabDiffBuilder builder(final GitLabDiff from) {
        return new GitLabDiffBuilder()
                .diff(from.diff())
                .collapsed(from.collapsed())
                .tooLarge(from.tooLarge())
                .newPath(from.newPath())
                .oldPath(from.oldPath())
                .aMode(from.aMode())
                .bMode(from.bMode())
                .newFile(from.newFile())
                .renamedFile(from.renamedFile())
                .deletedFile(from.deletedFile())
                .generatedFile(from.generatedFile());
    }

    public GitLabDiffBuilder diff(final String diff) {
        this.diff = diff;
        return this;
    }

    public GitLabDiffBuilder collapsed(final Boolean collapsed) {
        this.collapsed = collapsed;
        return this;
    }

    public GitLabDiffBuilder tooLarge(final Boolean tooLarge) {
        this.tooLarge = tooLarge;
        return this;
    }

    public GitLabDiffBuilder newPath(final String newPath) {
        this.newPath = newPath;
        return this;
    }

    public GitLabDiffBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabDiffBuilder aMode(final String aMode) {
        this.aMode = aMode;
        return this;
    }

    public GitLabDiffBuilder bMode(final String bMode) {
        this.bMode = bMode;
        return this;
    }

    public GitLabDiffBuilder newFile(final Boolean newFile) {
        this.newFile = newFile;
        return this;
    }

    public GitLabDiffBuilder renamedFile(final Boolean renamedFile) {
        this.renamedFile = renamedFile;
        return this;
    }

    public GitLabDiffBuilder deletedFile(final Boolean deletedFile) {
        this.deletedFile = deletedFile;
        return this;
    }

    public GitLabDiffBuilder generatedFile(final Boolean generatedFile) {
        this.generatedFile = generatedFile;
        return this;
    }

    public GitLabDiff build() {
        return new GitLabDiff(diff, collapsed, tooLarge, newPath, oldPath, aMode, bMode, newFile, renamedFile, deletedFile, generatedFile);
    }
}
