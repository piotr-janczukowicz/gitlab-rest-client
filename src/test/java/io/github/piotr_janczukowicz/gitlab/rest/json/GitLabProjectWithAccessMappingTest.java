package io.github.piotr_janczukowicz.gitlab.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.projects.GitLabProjectWithAccess;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitLabProjectWithAccessMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReadTheDuoSwitchesAsBooleans_whenTheServerSendsBooleans() {
        final String json = "{\"duo_secret_detection_fp_enabled\":false,"
                + "\"duo_dependency_bump_breaking_changes_enabled\":true}";

        final GitLabProjectWithAccess decoded = decodeText(json, GitLabProjectWithAccess.class);

        assertThat(decoded.duoSecretDetectionFpEnabled()).isFalse();
        assertThat(decoded.duoDependencyBumpBreakingChangesEnabled()).isTrue();
    }
}
