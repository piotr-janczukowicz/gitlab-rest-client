package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateSamlPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenExternUidIsNull() {
        final GitLabGroupUpdateSamlPayloadBuilder builder = GitLabGroupUpdateSamlPayloadBuilder.builder(
                        GroupsCatalogFixtures.groupUpdateSamlPayload())
                .externUid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("externUid");
    }
}
