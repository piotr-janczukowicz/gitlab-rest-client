package io.github.piotr_janczukowicz.gitlab.api.topics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class TopicsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectTopicIsCopied() {
        final GitLabProjectTopic fixture = TopicsCatalogFixtures.projectTopic();

        assertThat(GitLabProjectTopicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicsCreatePayloadIsCopied() {
        final GitLabTopicsCreatePayload fixture = TopicsCatalogFixtures.topicsCreatePayload();

        assertThat(GitLabTopicsCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicsListFilterIsCopied() {
        final GitLabTopicsListFilter fixture = TopicsCatalogFixtures.topicsListFilter();

        assertThat(GitLabTopicsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicsMergePayloadIsCopied() {
        final GitLabTopicsMergePayload fixture = TopicsCatalogFixtures.topicsMergePayload();

        assertThat(GitLabTopicsMergePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTopicsUpdatePayloadIsCopied() {
        final GitLabTopicsUpdatePayload fixture = TopicsCatalogFixtures.topicsUpdatePayload();

        assertThat(GitLabTopicsUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
