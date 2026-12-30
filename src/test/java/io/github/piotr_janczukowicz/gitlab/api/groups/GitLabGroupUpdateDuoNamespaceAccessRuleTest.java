package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupUpdateDuoNamespaceAccessRuleTest {

    @Test
    void constructor_shouldRefuseNull_whenFeaturesIsNull() {
        final GitLabGroupUpdateDuoNamespaceAccessRuleBuilder builder =
                GitLabGroupUpdateDuoNamespaceAccessRuleBuilder.builder(
                                GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRule())
                        .features(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("features");
    }

    @Test
    void constructor_shouldCopyFeatures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupUpdateDuoNamespaceAccessRule value = GitLabGroupUpdateDuoNamespaceAccessRuleBuilder.builder(
                        GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRule())
                .features(source)
                .build();

        source.clear();

        assertThat(value.features()).isEqualTo(List.of("item-0"));
    }
}
