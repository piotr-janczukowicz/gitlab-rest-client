package io.github.piotr_janczukowicz.gitlab.api.applications;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApplicationsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenScopesIsTooShort() {
        final GitLabApplicationsUpdatePayloadBuilder builder = GitLabApplicationsUpdatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsUpdatePayload())
                .scopes("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenScopesHasTheMinimumLength() {
        final GitLabApplicationsUpdatePayloadBuilder builder = GitLabApplicationsUpdatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsUpdatePayload())
                .scopes("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyGranularScopes_whenSourceChanges() {
        final List<GitLabApplicationsUpdateGranularScope> source =
                new ArrayList<>(List.of(ApplicationsCatalogFixtures.applicationsUpdateGranularScope()));
        final GitLabApplicationsUpdatePayload value = GitLabApplicationsUpdatePayloadBuilder.builder(
                        ApplicationsCatalogFixtures.applicationsUpdatePayload())
                .granularScopes(source)
                .build();

        source.clear();

        assertThat(value.granularScopes())
                .isEqualTo(List.of(ApplicationsCatalogFixtures.applicationsUpdateGranularScope()));
    }
}
