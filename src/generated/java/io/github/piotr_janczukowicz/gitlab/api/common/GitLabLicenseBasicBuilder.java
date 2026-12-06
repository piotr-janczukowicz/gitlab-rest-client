package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLicenseBasicBuilder {

    private String key;
    private String name;
    private String nickname;
    private String htmlUrl;
    private String sourceUrl;

    private GitLabLicenseBasicBuilder() {}

    public static GitLabLicenseBasicBuilder builder() {
        return new GitLabLicenseBasicBuilder();
    }

    public static GitLabLicenseBasicBuilder builder(final GitLabLicenseBasic from) {
        return new GitLabLicenseBasicBuilder()
                .key(from.key())
                .name(from.name())
                .nickname(from.nickname())
                .htmlUrl(from.htmlUrl())
                .sourceUrl(from.sourceUrl());
    }

    public GitLabLicenseBasicBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabLicenseBasicBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabLicenseBasicBuilder nickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }

    public GitLabLicenseBasicBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitLabLicenseBasicBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitLabLicenseBasic build() {
        return new GitLabLicenseBasic(key, name, nickname, htmlUrl, sourceUrl);
    }
}
