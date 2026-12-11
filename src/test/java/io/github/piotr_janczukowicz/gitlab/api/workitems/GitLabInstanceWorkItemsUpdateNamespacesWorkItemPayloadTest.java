package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadTest {

    @Test
    void constructor_shouldRefuse_whenLockVersionIsBelowTheMinimum() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .lockVersion(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMinimum() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .lockVersion(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldAccept_whenLockVersionIsTheMaximum() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .lockVersion(2_147_483_647);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooShort() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .workItemTypeName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMinimumLength() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .workItemTypeName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooLong() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .workItemTypeName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMaximumLength() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload())
                        .workItemTypeName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
