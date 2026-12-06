package io.github.piotr_janczukowicz.gitlab.api.accessrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AccessRequestsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAccessRequesterIsCopied() {
        final GitLabAccessRequester fixture = AccessRequestsCatalogFixtures.accessRequester();

        assertThat(GitLabAccessRequesterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessRequestsApprovePayloadIsCopied() {
        final GitLabGroupAccessRequestsApprovePayload fixture =
                AccessRequestsCatalogFixtures.groupAccessRequestsApprovePayload();

        assertThat(GitLabGroupAccessRequestsApprovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessRequestsApprovePayloadIsCopied() {
        final GitLabProjectAccessRequestsApprovePayload fixture =
                AccessRequestsCatalogFixtures.projectAccessRequestsApprovePayload();

        assertThat(GitLabProjectAccessRequestsApprovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
