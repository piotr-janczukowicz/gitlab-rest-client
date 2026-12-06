package io.github.piotr_janczukowicz.gitlab.api.saml;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

public final class SamlCatalogFixtures {

    private SamlCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupSamlCreatePayload groupSamlCreatePayload() {
        return GitLabGroupSamlCreatePayloadBuilder.builder()
                .samlGroupName("saml_group_name")
                .accessLevel(GitLabAccessLevel.MINIMAL_ACCESS)
                .memberRoleId(3_000_000_000L)
                .provider("provider")
                .build();
    }

    public static GitLabGroupSamlDeleteFilter groupSamlDeleteFilter() {
        return GitLabGroupSamlDeleteFilterBuilder.builder().provider("provider").build();
    }

    public static GitLabGroupSamlGetFilter groupSamlGetFilter() {
        return GitLabGroupSamlGetFilterBuilder.builder().provider("provider").build();
    }
}
