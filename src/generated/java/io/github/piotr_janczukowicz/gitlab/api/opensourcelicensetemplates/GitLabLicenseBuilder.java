package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabLicenseBuilder {

    private String key;
    private String name;
    private String nickname;
    private String htmlUrl;
    private String sourceUrl;
    private Boolean popular;
    private String description;
    private List<String> conditions;
    private List<String> permissions;
    private List<String> limitations;
    private String content;

    private GitLabLicenseBuilder() {}

    public static GitLabLicenseBuilder builder() {
        return new GitLabLicenseBuilder();
    }

    public static GitLabLicenseBuilder builder(final GitLabLicense from) {
        return new GitLabLicenseBuilder()
                .key(from.key())
                .name(from.name())
                .nickname(from.nickname())
                .htmlUrl(from.htmlUrl())
                .sourceUrl(from.sourceUrl())
                .popular(from.popular())
                .description(from.description())
                .conditions(from.conditions())
                .permissions(from.permissions())
                .limitations(from.limitations())
                .content(from.content());
    }

    public GitLabLicenseBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabLicenseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabLicenseBuilder nickname(final String nickname) {
        this.nickname = nickname;
        return this;
    }

    public GitLabLicenseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitLabLicenseBuilder sourceUrl(final String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }

    public GitLabLicenseBuilder popular(final Boolean popular) {
        this.popular = popular;
        return this;
    }

    public GitLabLicenseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabLicenseBuilder conditions(final List<String> conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitLabLicenseBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabLicenseBuilder limitations(final List<String> limitations) {
        this.limitations = limitations;
        return this;
    }

    public GitLabLicenseBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabLicense build() {
        return new GitLabLicense(key, name, nickname, htmlUrl, sourceUrl, popular, description, conditions, permissions, limitations, content);
    }
}
