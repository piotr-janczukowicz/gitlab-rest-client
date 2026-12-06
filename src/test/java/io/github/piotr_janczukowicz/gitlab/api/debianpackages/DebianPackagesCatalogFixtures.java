package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

public final class DebianPackagesCatalogFixtures {

    private DebianPackagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectDebianPackagesAuthorizePayload projectDebianPackagesAuthorizePayload() {
        return GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder()
                .distribution("distribution")
                .component("component")
                .build();
    }
}
