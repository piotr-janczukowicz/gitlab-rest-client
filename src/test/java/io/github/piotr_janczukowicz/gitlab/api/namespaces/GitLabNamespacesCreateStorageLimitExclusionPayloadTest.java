package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespacesCreateStorageLimitExclusionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenReasonIsNull() {
        final GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder builder =
                GitLabNamespacesCreateStorageLimitExclusionPayloadBuilder.builder(
                                NamespacesCatalogFixtures.namespacesCreateStorageLimitExclusionPayload())
                        .reason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reason");
    }
}
