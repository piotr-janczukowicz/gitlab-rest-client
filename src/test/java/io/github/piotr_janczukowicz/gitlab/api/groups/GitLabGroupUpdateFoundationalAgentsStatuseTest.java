package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateFoundationalAgentsStatuseTest {

    @Test
    void constructor_shouldRefuseNull_whenReferenceIsNull() {
        final GitLabGroupUpdateFoundationalAgentsStatuseBuilder builder =
                GitLabGroupUpdateFoundationalAgentsStatuseBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateFoundationalAgentsStatuse())
                        .reference(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reference");
    }
}
