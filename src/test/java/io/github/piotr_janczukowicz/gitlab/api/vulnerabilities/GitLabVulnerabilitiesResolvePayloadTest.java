package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesResolvePayloadTest {

    @Test
    void constructor_shouldRefuse_whenCommentIsTooLong() {
        final GitLabVulnerabilitiesResolvePayloadBuilder builder = GitLabVulnerabilitiesResolvePayloadBuilder.builder(
                        VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload())
                .comment("x".repeat(50_001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommentHasTheMaximumLength() {
        final GitLabVulnerabilitiesResolvePayloadBuilder builder = GitLabVulnerabilitiesResolvePayloadBuilder.builder(
                        VulnerabilitiesCatalogFixtures.vulnerabilitiesResolvePayload())
                .comment("x".repeat(50_000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
