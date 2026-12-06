package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabActiveContextUpdateCodeEnabledNamespacePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder builder =
                GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload())
                        .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder builder =
                GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder.builder(
                                ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload())
                        .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }
}
