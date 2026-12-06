package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSearchUpdateNamespacePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNumberOfReplicasOverrideIsBelowTheMinimum() {
        final GitLabCodeSearchUpdateNamespacePayloadBuilder builder =
                GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(
                                CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload())
                        .numberOfReplicasOverride(OptionalNull.of(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNumberOfReplicasOverrideIsTheMinimum() {
        final GitLabCodeSearchUpdateNamespacePayloadBuilder builder =
                GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(
                                CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload())
                        .numberOfReplicasOverride(OptionalNull.of(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveNumberOfReplicasOverrideNull_whenNumberOfReplicasOverrideIsNull() {
        final GitLabCodeSearchUpdateNamespacePayload value = GitLabCodeSearchUpdateNamespacePayloadBuilder.builder(
                        CodeSearchCatalogFixtures.codeSearchUpdateNamespacePayload())
                .numberOfReplicasOverride(null)
                .build();

        assertThat(value.numberOfReplicasOverride()).isNull();
    }
}
