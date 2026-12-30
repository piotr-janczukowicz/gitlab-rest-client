package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

public final class OpenSourceLicenseTemplatesCatalogFixtures {

    private OpenSourceLicenseTemplatesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabOpenSourceLicenseTemplatesGetFilter openSourceLicenseTemplatesGetFilter() {
        return GitLabOpenSourceLicenseTemplatesGetFilterBuilder.builder()
                .project("project")
                .fullname("fullname")
                .build();
    }

    public static GitLabOpenSourceLicenseTemplatesListFilter openSourceLicenseTemplatesListFilter() {
        return GitLabOpenSourceLicenseTemplatesListFilterBuilder.builder()
                .popular(true)
                .build();
    }
}
