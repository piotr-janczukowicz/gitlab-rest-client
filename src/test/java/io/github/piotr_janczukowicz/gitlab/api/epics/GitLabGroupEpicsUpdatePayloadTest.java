package io.github.piotr_janczukowicz.gitlab.api.epics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabGroupEpicsUpdatePayloadTest {

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupEpicsUpdatePayload value = GitLabGroupEpicsUpdatePayloadBuilder.builder(
                        EpicsCatalogFixtures.groupEpicsUpdatePayload())
                .title(null)
                .color(null)
                .description(null)
                .confidential(null)
                .startDate(null)
                .startDateFixed(null)
                .startDateIsFixed(null)
                .endDate(null)
                .dueDateFixed(null)
                .dueDateIsFixed(null)
                .addLabels(null)
                .removeLabels(null)
                .stateEvent(null)
                .parentId(null)
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyAddLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupEpicsUpdatePayload value = GitLabGroupEpicsUpdatePayloadBuilder.builder(
                        EpicsCatalogFixtures.groupEpicsUpdatePayload())
                .title(null)
                .color(null)
                .description(null)
                .confidential(null)
                .startDate(null)
                .startDateFixed(null)
                .startDateIsFixed(null)
                .endDate(null)
                .dueDateFixed(null)
                .dueDateIsFixed(null)
                .labels(null)
                .removeLabels(null)
                .stateEvent(null)
                .parentId(null)
                .addLabels(source)
                .build();

        source.clear();

        assertThat(value.addLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRemoveLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupEpicsUpdatePayload value = GitLabGroupEpicsUpdatePayloadBuilder.builder(
                        EpicsCatalogFixtures.groupEpicsUpdatePayload())
                .title(null)
                .color(null)
                .description(null)
                .confidential(null)
                .startDate(null)
                .startDateFixed(null)
                .startDateIsFixed(null)
                .endDate(null)
                .dueDateFixed(null)
                .dueDateIsFixed(null)
                .labels(null)
                .addLabels(null)
                .stateEvent(null)
                .parentId(null)
                .removeLabels(source)
                .build();

        source.clear();

        assertThat(value.removeLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabGroupEpicsUpdatePayloadBuilder builder = GitLabGroupEpicsUpdatePayloadBuilder.builder(
                        EpicsCatalogFixtures.groupEpicsUpdatePayload())
                .title(null)
                .color(null)
                .description(null)
                .confidential(null)
                .startDate(null)
                .startDateFixed(null)
                .startDateIsFixed(null)
                .endDate(null)
                .dueDateFixed(null)
                .dueDateIsFixed(null)
                .labels(null)
                .addLabels(null)
                .removeLabels(null)
                .stateEvent(null)
                .parentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of title, color, description, confidential, startDate, startDateFixed, startDateIsFixed, endDate, dueDateFixed, dueDateIsFixed, labels, addLabels, removeLabels, stateEvent or parentId is required");
    }

    private static GitLabGroupEpicsUpdatePayloadBuilder valid() {
        return GitLabGroupEpicsUpdatePayloadBuilder.builder(EpicsCatalogFixtures.groupEpicsUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only title is given",
                        valid().title("item")
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only color is given",
                        valid().title(null)
                                .color("item")
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only description is given",
                        valid().title(null)
                                .color(null)
                                .description("item")
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only confidential is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(true)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only start date is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(LocalDate.parse("2026-01-01"))
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only start date fixed is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(LocalDate.parse("2026-01-01"))
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only start date is fixed is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(true)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only end date is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(LocalDate.parse("2026-01-01"))
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only due date fixed is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(LocalDate.parse("2026-01-01"))
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only due date is fixed is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(true)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only labels is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(List.of("item-0"))
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only add labels is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(List.of("item-0"))
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only remove labels is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(List.of("item-0"))
                                .stateEvent(null)
                                .parentId(null)),
                Arguments.of(
                        "only state event is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(GitLabGroupEpicsUpdateStateEvent.REOPEN)
                                .parentId(null)),
                Arguments.of(
                        "only parent id is given",
                        valid().title(null)
                                .color(null)
                                .description(null)
                                .confidential(null)
                                .startDate(null)
                                .startDateFixed(null)
                                .startDateIsFixed(null)
                                .endDate(null)
                                .dueDateFixed(null)
                                .dueDateIsFixed(null)
                                .labels(null)
                                .addLabels(null)
                                .removeLabels(null)
                                .stateEvent(null)
                                .parentId(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabGroupEpicsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
