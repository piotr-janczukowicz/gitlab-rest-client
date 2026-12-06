package io.github.piotr_janczukowicz.gitlab.api.glql;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGlqlCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenGlqlYamlIsNull() {
        final GitLabGlqlCreatePayloadBuilder builder = GitLabGlqlCreatePayloadBuilder.builder(
                        GlqlCatalogFixtures.glqlCreatePayload())
                .glqlYaml(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("glqlYaml");
    }

    @Test
    void constructor_shouldRefuse_whenGlqlYamlIsTooShort() {
        final GitLabGlqlCreatePayloadBuilder builder = GitLabGlqlCreatePayloadBuilder.builder(
                        GlqlCatalogFixtures.glqlCreatePayload())
                .glqlYaml("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGlqlYamlHasTheMinimumLength() {
        final GitLabGlqlCreatePayloadBuilder builder = GitLabGlqlCreatePayloadBuilder.builder(
                        GlqlCatalogFixtures.glqlCreatePayload())
                .glqlYaml("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
