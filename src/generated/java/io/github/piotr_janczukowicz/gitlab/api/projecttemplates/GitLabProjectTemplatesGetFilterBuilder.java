package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTemplatesGetFilterBuilder {

    private Long sourceTemplateProjectId;
    private String project;
    private String fullname;

    private GitLabProjectTemplatesGetFilterBuilder() {}

    public static GitLabProjectTemplatesGetFilterBuilder builder() {
        return new GitLabProjectTemplatesGetFilterBuilder();
    }

    public static GitLabProjectTemplatesGetFilterBuilder builder(final GitLabProjectTemplatesGetFilter from) {
        return new GitLabProjectTemplatesGetFilterBuilder()
                .sourceTemplateProjectId(from.sourceTemplateProjectId())
                .project(from.project())
                .fullname(from.fullname());
    }

    public GitLabProjectTemplatesGetFilterBuilder sourceTemplateProjectId(final Long sourceTemplateProjectId) {
        this.sourceTemplateProjectId = sourceTemplateProjectId;
        return this;
    }

    public GitLabProjectTemplatesGetFilterBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabProjectTemplatesGetFilterBuilder fullname(final String fullname) {
        this.fullname = fullname;
        return this;
    }

    public GitLabProjectTemplatesGetFilter build() {
        return new GitLabProjectTemplatesGetFilter(sourceTemplateProjectId, project, fullname);
    }
}
