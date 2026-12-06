package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

class GitLabCodeSearchUpdateNamespacePayloadMappingTest extends BaseMappingTest {

    @Test
    void encode_shouldLeaveOutNumberOfReplicasOverride_whenItIsNull() {
        final GitLabCodeSearchUpdateNamespacePayload value = GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(
                        CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload())
                .numberOfReplicasOverride(null)
                .build();
        final JsonNode expected = tree("code-search-update-namespace-payload-number-of-replicas-override-absent.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldLeaveNull_whenNumberOfReplicasOverrideIsAbsent() {
        final GitLabCodeSearchUpdateNamespacePayload decoded = decode(
                "code-search-update-namespace-payload-number-of-replicas-override-absent.json",
                GitLabCodeSearchUpdateNamespacePayload.class);

        assertThat(decoded.numberOfReplicasOverride()).isNull();
    }

    @Test
    void encode_shouldWriteJsonNull_whenNumberOfReplicasOverrideIsOfNull() {
        final GitLabCodeSearchUpdateNamespacePayload value = GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(
                        CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload())
                .numberOfReplicasOverride(OptionalNull.ofNull())
                .build();
        final JsonNode expected = tree("code-search-update-namespace-payload-number-of-replicas-override-null.json");

        final JsonNode actual = treeOf(value);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void decode_shouldReadOfNull_whenNumberOfReplicasOverrideIsJsonNull() {
        final GitLabCodeSearchUpdateNamespacePayload decoded = decode(
                "code-search-update-namespace-payload-number-of-replicas-override-null.json",
                GitLabCodeSearchUpdateNamespacePayload.class);

        assertThat(decoded.numberOfReplicasOverride()).isEqualTo(OptionalNull.ofNull());
    }
}
