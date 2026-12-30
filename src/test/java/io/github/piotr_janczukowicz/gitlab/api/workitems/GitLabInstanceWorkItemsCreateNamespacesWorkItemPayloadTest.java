package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooShort() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .workItemTypeId(null)
                        .workItemTypeName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMinimumLength() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .workItemTypeId(null)
                        .workItemTypeName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkItemTypeNameIsTooLong() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .workItemTypeId(null)
                        .workItemTypeName("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkItemTypeNameHasTheMaximumLength() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .workItemTypeId(null)
                        .workItemTypeName("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload())
                        .workItemTypeName(null)
                        .workItemTypeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of workItemTypeName or workItemTypeId is required");
    }

    private static GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder valid() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only work item type name is given",
                        valid().workItemTypeName("item").workItemTypeId(null)),
                Arguments.of(
                        "only work item type id is given",
                        valid().workItemTypeName(null).workItemTypeId(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
