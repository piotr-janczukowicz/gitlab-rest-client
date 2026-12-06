package io.github.piotr_janczukowicz.gitlab.api.events;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenEventIsCopied() {
        final GitLabEvent fixture = EventsCatalogFixtures.event();

        assertThat(GitLabEventBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceEventsListEventsFilterIsCopied() {
        final GitLabInstanceEventsListEventsFilter fixture = EventsCatalogFixtures.instanceEventsListEventsFilter();

        assertThat(GitLabInstanceEventsListEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceEventsListUsersEventsFilterIsCopied() {
        final GitLabInstanceEventsListUsersEventsFilter fixture =
                EventsCatalogFixtures.instanceEventsListUsersEventsFilter();

        assertThat(GitLabInstanceEventsListUsersEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectEventsListFilterIsCopied() {
        final GitLabProjectEventsListFilter fixture = EventsCatalogFixtures.projectEventsListFilter();

        assertThat(GitLabProjectEventsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPushEventPayloadIsCopied() {
        final GitLabPushEventPayload fixture = EventsCatalogFixtures.pushEventPayload();

        assertThat(GitLabPushEventPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
