package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class OrbitCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenOrbitContextIsCopied() {
        final GitLabOrbitContext fixture = OrbitCatalogFixtures.orbitContext();

        assertThat(GitLabOrbitContextBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitContextEntityIsCopied() {
        final GitLabOrbitContextEntity fixture = OrbitCatalogFixtures.orbitContextEntity();

        assertThat(GitLabOrbitContextEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitContextPayloadIsCopied() {
        final GitLabOrbitContextPayload fixture = OrbitCatalogFixtures.orbitContextPayload();

        assertThat(GitLabOrbitContextPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitCreateQueryPayloadIsCopied() {
        final GitLabOrbitCreateQueryPayload fixture = OrbitCatalogFixtures.orbitCreateQueryPayload();

        assertThat(GitLabOrbitCreateQueryPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitQueryPayloadIsCopied() {
        final GitLabOrbitQueryPayload fixture = OrbitCatalogFixtures.orbitQueryPayload();

        assertThat(GitLabOrbitQueryPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitQueryResponseIsCopied() {
        final GitLabOrbitQueryResponse fixture = OrbitCatalogFixtures.orbitQueryResponse();

        assertThat(GitLabOrbitQueryResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitSkillIsCopied() {
        final GitLabOrbitSkill fixture = OrbitCatalogFixtures.orbitSkill();

        assertThat(GitLabOrbitSkillBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitSkillCollectionIsCopied() {
        final GitLabOrbitSkillCollection fixture = OrbitCatalogFixtures.orbitSkillCollection();

        assertThat(GitLabOrbitSkillCollectionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitSkillFileIsCopied() {
        final GitLabOrbitSkillFile fixture = OrbitCatalogFixtures.orbitSkillFile();

        assertThat(GitLabOrbitSkillFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenOrbitSkillSummaryIsCopied() {
        final GitLabOrbitSkillSummary fixture = OrbitCatalogFixtures.orbitSkillSummary();

        assertThat(GitLabOrbitSkillSummaryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
