package io.github.piotr_janczukowicz.gitlab.api.environments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabProjectEnvironmentsUpdatePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutClusterAgentId_whenItIsNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .clusterAgentId(null)
                .build();
        final JsonNode expected = tree("project-environments-update-payload-cluster-agent-id-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenClusterAgentIdIsAbsent() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-cluster-agent-id-absent.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.clusterAgentId()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenClusterAgentIdIsOfNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .clusterAgentId(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("project-environments-update-payload-cluster-agent-id-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenClusterAgentIdIsJsonNull() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-cluster-agent-id-null.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.clusterAgentId()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutKubernetesNamespace_whenItIsNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .kubernetesNamespace(null)
                .build();
        final JsonNode expected = tree("project-environments-update-payload-kubernetes-namespace-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenKubernetesNamespaceIsAbsent() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-kubernetes-namespace-absent.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.kubernetesNamespace()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenKubernetesNamespaceIsOfNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .kubernetesNamespace(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("project-environments-update-payload-kubernetes-namespace-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenKubernetesNamespaceIsJsonNull() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-kubernetes-namespace-null.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.kubernetesNamespace()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void encode_shouldLeaveOutFluxResourcePath_whenItIsNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .fluxResourcePath(null)
                .build();
        final JsonNode expected = tree("project-environments-update-payload-flux-resource-path-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenFluxResourcePathIsAbsent() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-flux-resource-path-absent.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.fluxResourcePath()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenFluxResourcePathIsOfNull() {
        final GitLabProjectEnvironmentsUpdatePayload value = GitLabProjectEnvironmentsUpdatePayloadBuilder.builder(
                        EnvironmentsCatalogFixtures.projectEnvironmentsUpdatePayload())
                .fluxResourcePath(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("project-environments-update-payload-flux-resource-path-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenFluxResourcePathIsJsonNull() {
        final GitLabProjectEnvironmentsUpdatePayload decoded = decode(
                "project-environments-update-payload-flux-resource-path-null.json",
                GitLabProjectEnvironmentsUpdatePayload.class);

        assertThat(decoded.fluxResourcePath()).isEqualTo(OptionalNull.ofNull());
    }
}
