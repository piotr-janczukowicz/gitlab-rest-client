package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

public final class DependencyListExportsCatalogFixtures {

    private DependencyListExportsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDependencyListExportsCreatePayload dependencyListExportsCreatePayload() {
        return GitLabDependencyListExportsCreatePayloadBuilder.builder()
                .sendEmail(true)
                .exportType(GitLabDependencyListExportsCreateExportType.SBOM)
                .separateComponentGroupAndName(true)
                .build();
    }
}
