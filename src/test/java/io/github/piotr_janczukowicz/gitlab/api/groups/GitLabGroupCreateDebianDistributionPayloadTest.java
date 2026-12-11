package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupCreateDebianDistributionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCodenameIsNull() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .codename(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codename");
    }

    @Test
    void constructor_shouldRefuse_whenCodenameDoesNotMatchThePattern() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .codename("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codename");
    }

    @Test
    void constructor_shouldRefuse_whenSuiteDoesNotMatchThePattern() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .suite("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("suite");
    }

    @Test
    void constructor_shouldRefuse_whenOriginDoesNotMatchThePattern() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .origin("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("origin");
    }

    @Test
    void constructor_shouldRefuse_whenLabelDoesNotMatchThePattern() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .label("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("label");
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabGroupCreateDebianDistributionPayloadBuilder builder =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldCopyComponents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupCreateDebianDistributionPayload value =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .components(source)
                        .build();

        source.clear();

        assertThat(value.components()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyArchitectures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupCreateDebianDistributionPayload value =
                GitLabGroupCreateDebianDistributionPayloadBuilder.builder(
                                GroupsCatalogFixtures.groupCreateDebianDistributionPayload())
                        .architectures(source)
                        .build();

        source.clear();

        assertThat(value.architectures()).isEqualTo(List.of("item-0"));
    }
}
