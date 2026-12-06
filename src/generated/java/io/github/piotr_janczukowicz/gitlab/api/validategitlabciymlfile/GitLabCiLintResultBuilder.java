package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabCiLintResultBuilder {

    private Boolean valid;
    private List<String> errors;
    private List<String> warnings;
    private String mergedYaml;
    private List<GitLabCiLintResultInclude> includes;
    private List<Map<String, Object>> jobs;

    private GitLabCiLintResultBuilder() {}

    public static GitLabCiLintResultBuilder builder() {
        return new GitLabCiLintResultBuilder();
    }

    public static GitLabCiLintResultBuilder builder(final GitLabCiLintResult from) {
        return new GitLabCiLintResultBuilder()
                .valid(from.valid())
                .errors(from.errors())
                .warnings(from.warnings())
                .mergedYaml(from.mergedYaml())
                .includes(from.includes())
                .jobs(from.jobs());
    }

    public GitLabCiLintResultBuilder valid(final Boolean valid) {
        this.valid = valid;
        return this;
    }

    public GitLabCiLintResultBuilder errors(final List<String> errors) {
        this.errors = errors;
        return this;
    }

    public GitLabCiLintResultBuilder warnings(final List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public GitLabCiLintResultBuilder mergedYaml(final String mergedYaml) {
        this.mergedYaml = mergedYaml;
        return this;
    }

    public GitLabCiLintResultBuilder includes(final List<GitLabCiLintResultInclude> includes) {
        this.includes = includes;
        return this;
    }

    public GitLabCiLintResultBuilder jobs(final List<Map<String, Object>> jobs) {
        this.jobs = jobs;
        return this;
    }

    public GitLabCiLintResult build() {
        return new GitLabCiLintResult(valid, errors, warnings, mergedYaml, includes, jobs);
    }
}
