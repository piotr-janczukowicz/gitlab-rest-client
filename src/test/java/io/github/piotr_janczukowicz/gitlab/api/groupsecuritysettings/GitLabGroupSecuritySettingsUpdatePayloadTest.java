package io.github.piotr_janczukowicz.gitlab.api.groupsecuritysettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecuritySettingsUpdatePayloadTest {

    @Test
    void constructor_shouldCopyProjectsToExclude_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupSecuritySettingsUpdatePayload value = GitLabGroupSecuritySettingsUpdatePayloadBuilder.builder(
                        GroupSecuritySettingsCatalogFixtures.groupSecuritySettingsUpdatePayload())
                .projectsToExclude(source)
                .build();

        source.clear();

        assertThat(value.projectsToExclude()).isEqualTo(List.of(1L));
    }
}
