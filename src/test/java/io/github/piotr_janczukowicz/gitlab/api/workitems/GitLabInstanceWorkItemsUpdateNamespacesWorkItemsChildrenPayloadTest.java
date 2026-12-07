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
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload())
                        .moveBeforeId(null)
                        .moveAfterId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of moveBeforeId or moveAfterId is required");
    }

    private static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder valid() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder.builder(
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only move before id is given",
                        valid().moveBeforeId(3_000_000_000L).moveAfterId(null)),
                Arguments.of(
                        "only move after id is given",
                        valid().moveBeforeId(null).moveAfterId(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
