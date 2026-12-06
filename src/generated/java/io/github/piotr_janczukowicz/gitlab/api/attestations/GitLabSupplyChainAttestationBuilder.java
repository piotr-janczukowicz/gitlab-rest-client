package io.github.piotr_janczukowicz.gitlab.api.attestations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabSupplyChainAttestationBuilder {

    private Long id;
    private Long iid;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant expireAt;
    private Long projectId;
    private Long buildId;
    private String status;
    private String predicateKind;
    private String predicateType;
    private String subjectDigest;
    private GitLabSupplyChainAttestationSigningMethod signingMethod;
    private String downloadUrl;

    private GitLabSupplyChainAttestationBuilder() {}

    public static GitLabSupplyChainAttestationBuilder builder() {
        return new GitLabSupplyChainAttestationBuilder();
    }

    public static GitLabSupplyChainAttestationBuilder builder(final GitLabSupplyChainAttestation from) {
        return new GitLabSupplyChainAttestationBuilder()
                .id(from.id())
                .iid(from.iid())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .expireAt(from.expireAt())
                .projectId(from.projectId())
                .buildId(from.buildId())
                .status(from.status())
                .predicateKind(from.predicateKind())
                .predicateType(from.predicateType())
                .subjectDigest(from.subjectDigest())
                .signingMethod(from.signingMethod())
                .downloadUrl(from.downloadUrl());
    }

    public GitLabSupplyChainAttestationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder expireAt(final Instant expireAt) {
        this.expireAt = expireAt;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder buildId(final Long buildId) {
        this.buildId = buildId;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder predicateKind(final String predicateKind) {
        this.predicateKind = predicateKind;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder predicateType(final String predicateType) {
        this.predicateType = predicateType;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder subjectDigest(final String subjectDigest) {
        this.subjectDigest = subjectDigest;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder signingMethod(final GitLabSupplyChainAttestationSigningMethod signingMethod) {
        this.signingMethod = signingMethod;
        return this;
    }

    public GitLabSupplyChainAttestationBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitLabSupplyChainAttestation build() {
        return new GitLabSupplyChainAttestation(id, iid, createdAt, updatedAt, expireAt, projectId, buildId, status, predicateKind, predicateType, subjectDigest, signingMethod, downloadUrl);
    }
}
