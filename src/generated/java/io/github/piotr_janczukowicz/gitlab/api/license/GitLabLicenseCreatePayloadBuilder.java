package io.github.piotr_janczukowicz.gitlab.api.license;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLicenseCreatePayloadBuilder {

    private String license;

    private GitLabLicenseCreatePayloadBuilder() {}

    public static GitLabLicenseCreatePayloadBuilder builder() {
        return new GitLabLicenseCreatePayloadBuilder();
    }

    public static GitLabLicenseCreatePayloadBuilder builder(final GitLabLicenseCreatePayload from) {
        return new GitLabLicenseCreatePayloadBuilder()
                .license(from.license());
    }

    public GitLabLicenseCreatePayloadBuilder license(final String license) {
        this.license = license;
        return this;
    }

    public GitLabLicenseCreatePayload build() {
        return new GitLabLicenseCreatePayload(license);
    }
}
