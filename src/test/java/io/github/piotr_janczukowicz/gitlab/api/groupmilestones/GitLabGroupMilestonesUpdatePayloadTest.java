package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupMilestonesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupMilestonesUpdatePayloadBuilder builder = GitLabGroupMilestonesUpdatePayloadBuilder.builder(
                        GroupMilestonesCatalogFixtures.groupMilestonesUpdatePayload())
                .title(null)
                .stateEvent(null)
                .description(null)
                .dueDate(null)
                .startDate(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of title, stateEvent, description, dueDate or startDate is required");
    }

    private static GitLabGroupMilestonesUpdatePayloadBuilder valid() {
        return GitLabGroupMilestonesUpdatePayloadBuilder.builder(
                GroupMilestonesCatalogFixtures.groupMilestonesUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only title is given",
                        valid().title("item")
                                .stateEvent(null)
                                .description(null)
                                .dueDate(null)
                                .startDate(null)),
                Arguments.of(
                        "only state event is given",
                        valid().title(null)
                                .stateEvent(GitLabGroupMilestonesUpdateStateEvent.CLOSE)
                                .description(null)
                                .dueDate(null)
                                .startDate(null)),
                Arguments.of(
                        "only description is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description("item")
                                .dueDate(null)
                                .startDate(null)),
                Arguments.of(
                        "only due date is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .dueDate(LocalDate.parse("2026-01-01"))
                                .startDate(null)),
                Arguments.of(
                        "only start date is given",
                        valid().title(null)
                                .stateEvent(null)
                                .description(null)
                                .dueDate(null)
                                .startDate(LocalDate.parse("2026-01-01"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupMilestonesUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
