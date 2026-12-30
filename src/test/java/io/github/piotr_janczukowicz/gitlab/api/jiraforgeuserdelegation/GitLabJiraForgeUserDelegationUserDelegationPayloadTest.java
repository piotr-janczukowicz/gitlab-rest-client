package io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraForgeUserDelegationUserDelegationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAccountIdIsNull() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .accountId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accountId");
    }

    @Test
    void constructor_shouldRefuse_whenAccountIdIsTooLong() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .accountId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAccountIdHasTheMaximumLength() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .accountId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenCloudIdIsNull() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .cloudId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("cloudId");
    }

    @Test
    void constructor_shouldRefuse_whenCloudIdIsTooLong() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .cloudId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCloudIdHasTheMaximumLength() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .cloudId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAppIdIsTooLong() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .appId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAppIdHasTheMaximumLength() {
        final GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder =
                GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder.builder(
                                JiraForgeUserDelegationCatalogFixtures.jiraForgeUserDelegationUserDelegationPayload())
                        .appId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
