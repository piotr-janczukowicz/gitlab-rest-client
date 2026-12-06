package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectValidateGitlabCiYmlFileCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder builder =
                GitLabProjectValidateGitlabCiYmlFileCreatePayloadBuilder.builder(
                                ValidateGitlabCiYmlFileCatalogFixtures.projectValidateGitlabCiYmlFileCreatePayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
