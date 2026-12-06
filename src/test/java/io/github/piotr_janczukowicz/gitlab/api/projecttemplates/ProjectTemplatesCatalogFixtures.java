package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

public final class ProjectTemplatesCatalogFixtures {

    private ProjectTemplatesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectTemplatesGetFilter projectTemplatesGetFilter() {
        return GitLabProjectTemplatesGetFilterBuilder.builder()
                .sourceTemplateProjectId(3_000_000_000L)
                .project("project")
                .fullname("fullname")
                .build();
    }
}
