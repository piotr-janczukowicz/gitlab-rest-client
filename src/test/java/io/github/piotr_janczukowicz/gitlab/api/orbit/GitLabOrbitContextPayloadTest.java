package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitContextPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokensIsNull() {
        final GitLabOrbitContextPayloadBuilder builder = GitLabOrbitContextPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitContextPayload())
                .tokens(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tokens");
    }

    @Test
    void constructor_shouldCopyTokens_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabOrbitContextPayload value = GitLabOrbitContextPayloadBuilder.builder(
                        OrbitCatalogFixtures.orbitContextPayload())
                .tokens(source)
                .build();

        source.clear();

        assertThat(value.tokens()).isEqualTo(List.of("item-0"));
    }
}
