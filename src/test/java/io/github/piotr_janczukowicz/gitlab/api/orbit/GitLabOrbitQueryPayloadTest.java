package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitQueryPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenQueryIsNull() {
        final GitLabOrbitQueryPayloadBuilder builder = GitLabOrbitQueryPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitQueryPayload())
                .query(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("query");
    }
}
