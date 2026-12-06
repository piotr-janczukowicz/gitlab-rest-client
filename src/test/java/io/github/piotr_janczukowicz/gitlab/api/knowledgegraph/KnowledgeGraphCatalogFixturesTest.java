package io.github.piotr_janczukowicz.gitlab.api.knowledgegraph;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class KnowledgeGraphCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAnalyticsKnowledgeGraphEnabledNamespaceIsCopied() {
        final GitLabAnalyticsKnowledgeGraphEnabledNamespace fixture =
                KnowledgeGraphCatalogFixtures.analyticsKnowledgeGraphEnabledNamespace();

        assertThat(GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
