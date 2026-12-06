package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import java.time.Instant;
import java.util.List;

public final class PagesSettingsCatalogFixtures {

    private PagesSettingsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabPagesDeployments pagesDeployments() {
        return GitLabPagesDeploymentsBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("http://group.example.com/project/")
                .pathPrefix("mr3")
                .rootDirectory("public")
                .build();
    }

    public static GitLabPagesProjectSettings pagesProjectSettings() {
        return GitLabPagesProjectSettingsBuilder.builder()
                .url("http://group.example.com/project")
                .deployments(List.of(pagesDeployments()))
                .isUniqueDomainEnabled(true)
                .forceHttps(true)
                .pagesPrimaryDomain("https://custom.example.com")
                .build();
    }

    public static GitLabProjectPagesSettingsUpdatePayload projectPagesSettingsUpdatePayload() {
        return GitLabProjectPagesSettingsUpdatePayloadBuilder.builder()
                .pagesUniqueDomainEnabled(true)
                .pagesHttpsOnly(true)
                .pagesPrimaryDomain("pages_primary_domain")
                .build();
    }
}
