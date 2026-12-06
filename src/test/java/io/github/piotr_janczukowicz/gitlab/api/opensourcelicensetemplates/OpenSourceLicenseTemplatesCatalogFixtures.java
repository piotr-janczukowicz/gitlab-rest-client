package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import java.util.List;

public final class OpenSourceLicenseTemplatesCatalogFixtures {

    private OpenSourceLicenseTemplatesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabLicense license() {
        return GitLabLicenseBuilder.builder()
                .key("gpl-3.0")
                .name("GNU General Public License v3.0")
                .nickname("GNU GPLv3")
                .htmlUrl("http://choosealicense.com/licenses/gpl-3.0")
                .sourceUrl("source_url")
                .popular(true)
                .description("A simple license")
                .conditions(List.of("include-copyright"))
                .permissions(List.of("commercial-use"))
                .limitations(List.of("liability"))
                .content("GNU GENERAL PUBLIC LICENSE")
                .build();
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
