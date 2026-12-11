package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemPayloadTest {

    @Test
    void constructor_shouldRefuse_whenLockVersionIsBelowTheMinimum() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .lockVersion(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMinimum() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .lockVersion(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMaximum() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .lockVersion(2_147_483_647);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooShort() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMinimumLength() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooLong() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMaximumLength() {
        final GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload())
                        .workItemTypeName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
