package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SystemHooksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSystemHookIsCopied() {
        final GitLabSystemHook fixture = SystemHooksCatalogFixtures.systemHook();

        assertThat(GitLabSystemHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksCreateCustomHeaderIsCopied() {
        final GitLabSystemHooksCreateCustomHeader fixture = SystemHooksCatalogFixtures.systemHooksCreateCustomHeader();

        assertThat(GitLabSystemHooksCreateCustomHeaderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksCreatePayloadIsCopied() {
        final GitLabSystemHooksCreatePayload fixture = SystemHooksCatalogFixtures.systemHooksCreatePayload();

        assertThat(GitLabSystemHooksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksCreateUrlVariableIsCopied() {
        final GitLabSystemHooksCreateUrlVariable fixture = SystemHooksCatalogFixtures.systemHooksCreateUrlVariable();

        assertThat(GitLabSystemHooksCreateUrlVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksUpdateCustomHeaderIsCopied() {
        final GitLabSystemHooksUpdateCustomHeader fixture = SystemHooksCatalogFixtures.systemHooksUpdateCustomHeader();

        assertThat(GitLabSystemHooksUpdateCustomHeaderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksUpdateCustomHeaderPayloadIsCopied() {
        final GitLabSystemHooksUpdateCustomHeaderPayload fixture =
                SystemHooksCatalogFixtures.systemHooksUpdateCustomHeaderPayload();

        assertThat(GitLabSystemHooksUpdateCustomHeaderPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksUpdatePayloadIsCopied() {
        final GitLabSystemHooksUpdatePayload fixture = SystemHooksCatalogFixtures.systemHooksUpdatePayload();

        assertThat(GitLabSystemHooksUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksUpdateUrlVariableIsCopied() {
        final GitLabSystemHooksUpdateUrlVariable fixture = SystemHooksCatalogFixtures.systemHooksUpdateUrlVariable();

        assertThat(GitLabSystemHooksUpdateUrlVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemHooksUpdateUrlVariablePayloadIsCopied() {
        final GitLabSystemHooksUpdateUrlVariablePayload fixture =
                SystemHooksCatalogFixtures.systemHooksUpdateUrlVariablePayload();

        assertThat(GitLabSystemHooksUpdateUrlVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
