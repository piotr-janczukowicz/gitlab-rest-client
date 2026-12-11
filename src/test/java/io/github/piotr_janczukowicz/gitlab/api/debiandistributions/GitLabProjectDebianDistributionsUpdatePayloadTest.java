package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDebianDistributionsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenSuiteDoesNotMatchThePattern() {
        final GitLabProjectDebianDistributionsUpdatePayloadBuilder builder =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .suite("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("suite");
    }

    @Test
    void constructor_shouldRefuse_whenOriginDoesNotMatchThePattern() {
        final GitLabProjectDebianDistributionsUpdatePayloadBuilder builder =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .origin("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("origin");
    }

    @Test
    void constructor_shouldRefuse_whenLabelDoesNotMatchThePattern() {
        final GitLabProjectDebianDistributionsUpdatePayloadBuilder builder =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .label("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("label");
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabProjectDebianDistributionsUpdatePayloadBuilder builder =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldCopyComponents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectDebianDistributionsUpdatePayload value =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .components(source)
                        .build();

        source.clear();

        assertThat(value.components()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyArchitectures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectDebianDistributionsUpdatePayload value =
                GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(
                                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload())
                        .architectures(source)
                        .build();

        source.clear();

        assertThat(value.architectures()).isEqualTo(List.of("item-0"));
    }
}
