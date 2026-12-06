package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabBillableMembershipBuilder {

    private Long id;
    private Long sourceId;
    private String sourceFullName;
    private String sourceMembersUrl;
    private Instant createdAt;
    private LocalDate expiresAt;
    private GitLabBillableMembershipAccessLevel accessLevel;

    private GitLabBillableMembershipBuilder() {}

    public static GitLabBillableMembershipBuilder builder() {
        return new GitLabBillableMembershipBuilder();
    }

    public static GitLabBillableMembershipBuilder builder(final GitLabBillableMembership from) {
        return new GitLabBillableMembershipBuilder()
                .id(from.id())
                .sourceId(from.sourceId())
                .sourceFullName(from.sourceFullName())
                .sourceMembersUrl(from.sourceMembersUrl())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .accessLevel(from.accessLevel());
    }

    public GitLabBillableMembershipBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBillableMembershipBuilder sourceId(final Long sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitLabBillableMembershipBuilder sourceFullName(final String sourceFullName) {
        this.sourceFullName = sourceFullName;
        return this;
    }

    public GitLabBillableMembershipBuilder sourceMembersUrl(final String sourceMembersUrl) {
        this.sourceMembersUrl = sourceMembersUrl;
        return this;
    }

    public GitLabBillableMembershipBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBillableMembershipBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabBillableMembershipBuilder accessLevel(final GitLabBillableMembershipAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabBillableMembership build() {
        return new GitLabBillableMembership(id, sourceId, sourceFullName, sourceMembersUrl, createdAt, expiresAt, accessLevel);
    }
}
