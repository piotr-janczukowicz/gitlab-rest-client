package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueLinksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenIssueLinkIsCopied() {
        final GitLabIssueLink fixture = IssueLinksCatalogFixtures.issueLink();

        assertThat(GitLabIssueLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectIssueLinksCreatePayloadIsCopied() {
        final GitLabProjectIssueLinksCreatePayload fixture = IssueLinksCatalogFixtures.projectIssueLinksCreatePayload();

        assertThat(GitLabProjectIssueLinksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelatedIssueIsCopied() {
        final GitLabRelatedIssue fixture = IssueLinksCatalogFixtures.relatedIssue();

        assertThat(GitLabRelatedIssueBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRelatedIssueLinksIsCopied() {
        final GitLabRelatedIssueLinks fixture = IssueLinksCatalogFixtures.relatedIssueLinks();

        assertThat(GitLabRelatedIssueLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
