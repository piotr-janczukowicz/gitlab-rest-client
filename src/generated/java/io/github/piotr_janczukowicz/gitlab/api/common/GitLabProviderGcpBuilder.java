package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProviderGcpBuilder {

    private String clusterId;
    private String statusName;
    private String gcpProjectId;
    private String zone;
    private String machineType;
    private String numNodes;
    private String endpoint;

    private GitLabProviderGcpBuilder() {}

    public static GitLabProviderGcpBuilder builder() {
        return new GitLabProviderGcpBuilder();
    }

    public static GitLabProviderGcpBuilder builder(final GitLabProviderGcp from) {
        return new GitLabProviderGcpBuilder()
                .clusterId(from.clusterId())
                .statusName(from.statusName())
                .gcpProjectId(from.gcpProjectId())
                .zone(from.zone())
                .machineType(from.machineType())
                .numNodes(from.numNodes())
                .endpoint(from.endpoint());
    }

    public GitLabProviderGcpBuilder clusterId(final String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public GitLabProviderGcpBuilder statusName(final String statusName) {
        this.statusName = statusName;
        return this;
    }

    public GitLabProviderGcpBuilder gcpProjectId(final String gcpProjectId) {
        this.gcpProjectId = gcpProjectId;
        return this;
    }

    public GitLabProviderGcpBuilder zone(final String zone) {
        this.zone = zone;
        return this;
    }

    public GitLabProviderGcpBuilder machineType(final String machineType) {
        this.machineType = machineType;
        return this;
    }

    public GitLabProviderGcpBuilder numNodes(final String numNodes) {
        this.numNodes = numNodes;
        return this;
    }

    public GitLabProviderGcpBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitLabProviderGcp build() {
        return new GitLabProviderGcp(clusterId, statusName, gcpProjectId, zone, machineType, numNodes, endpoint);
    }
}
