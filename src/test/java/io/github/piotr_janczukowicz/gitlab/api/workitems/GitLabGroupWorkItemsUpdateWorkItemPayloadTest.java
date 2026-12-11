package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemPayloadTest {

    @Test
    void constructor_shouldRefuse_whenLockVersionIsBelowTheMinimum() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .lockVersion(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMinimum() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .lockVersion(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMaximum() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .lockVersion(2_147_483_647);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooShort() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMinimumLength() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooLong() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMaximumLength() {
        final GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
