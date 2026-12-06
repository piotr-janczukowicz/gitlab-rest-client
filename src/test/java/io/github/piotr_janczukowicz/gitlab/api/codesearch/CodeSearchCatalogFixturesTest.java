package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeSearchCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeSearchUpdateNamespacePayloadIsCopied() {
        final GitLabCodeSearchUpdateNamespacePayload fixture =
                CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload();

        assertThat(GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSearchUpdateShardsIndexedNamespacePayloadIsCopied() {
        final GitLabCodeSearchUpdateShardsIndexedNamespacePayload fixture =
                CodeSearchCatalogFixtures.codeSearchUpdateShardsIndexedNamespacePayload();

        assertThat(GitLabCodeSearchUpdateShardsIndexedNamespacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchZoektIndexedNamespaceIsCopied() {
        final GitLabSearchZoektIndexedNamespace fixture = CodeSearchCatalogFixtures.searchZoektIndexedNamespace();

        assertThat(GitLabSearchZoektIndexedNamespaceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchZoektNodeIsCopied() {
        final GitLabSearchZoektNode fixture = CodeSearchCatalogFixtures.searchZoektNode();

        assertThat(GitLabSearchZoektNodeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSearchZoektProjectIndexSuccessIsCopied() {
        final GitLabSearchZoektProjectIndexSuccess fixture = CodeSearchCatalogFixtures.searchZoektProjectIndexSuccess();

        assertThat(GitLabSearchZoektProjectIndexSuccessBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
