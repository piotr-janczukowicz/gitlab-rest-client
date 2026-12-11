package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateDebianDistributionPayloadTest {

    @Test
    void constructor_shouldRefuse_whenSuiteDoesNotMatchThePattern() {
        final GitLabGroupUpdateDebianDistributionPayloadBuilder builder =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .suite("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("suite");
    }

    @Test
    void constructor_shouldRefuse_whenOriginDoesNotMatchThePattern() {
        final GitLabGroupUpdateDebianDistributionPayloadBuilder builder =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .origin("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("origin");
    }

    @Test
    void constructor_shouldRefuse_whenLabelDoesNotMatchThePattern() {
        final GitLabGroupUpdateDebianDistributionPayloadBuilder builder =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .label("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("label");
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabGroupUpdateDebianDistributionPayloadBuilder builder =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldCopyComponents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupUpdateDebianDistributionPayload value =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .components(source)
                        .build();

        source.clear();

        assertThat(value.components()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyArchitectures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupUpdateDebianDistributionPayload value =
                GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload())
                        .architectures(source)
                        .build();

        source.clear();

        assertThat(value.architectures()).isEqualTo(List.of("item-0"));
    }
}
