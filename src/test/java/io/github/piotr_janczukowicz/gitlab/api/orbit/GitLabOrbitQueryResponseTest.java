package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitQueryResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenResultIsNull() {
        final GitLabOrbitQueryResponseBuilder builder = GitLabOrbitQueryResponseBuilder.builder(
                        OrbitCatalogFixtures.orbitQueryResponse())
                .result(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("result");
    }

    @Test
    void constructor_shouldRefuseNull_whenQueryTypeIsNull() {
        final GitLabOrbitQueryResponseBuilder builder = GitLabOrbitQueryResponseBuilder.builder(
                        OrbitCatalogFixtures.orbitQueryResponse())
                .queryType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("queryType");
    }
}
