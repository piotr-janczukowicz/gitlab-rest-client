package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminModelRecordIdentifierTest {

    @Test
    void of_shouldGiveText() {
        final GitLabAdminModelRecordIdentifier value = GitLabAdminModelRecordIdentifier.of("text");

        assertThat(value).isEqualTo(new GitLabAdminModelRecordIdentifier.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabAdminModelRecordIdentifier value = GitLabAdminModelRecordIdentifier.of(2L);

        assertThat(value).isEqualTo(new GitLabAdminModelRecordIdentifier.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabAdminModelRecordIdentifier.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabAdminModelRecordIdentifierUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabAdminModelRecordIdentifierUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabAdminModelRecordIdentifierUnknownIsGivenOne() {
        final GitLabAdminModelRecordIdentifierUnknown value = new GitLabAdminModelRecordIdentifierUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabAdminModelRecordIdentifierUnknownHoldsAMap() {
        final GitLabAdminModelRecordIdentifierUnknown unknown =
                new GitLabAdminModelRecordIdentifierUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabAdminModelRecordIdentifierUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabAdminModelRecordIdentifierUnknownHoldsAList() {
        final GitLabAdminModelRecordIdentifierUnknown unknown =
                new GitLabAdminModelRecordIdentifierUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabAdminModelRecordIdentifierUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabAdminModelRecordIdentifierUnknownHoldsAFlag() {
        final GitLabAdminModelRecordIdentifierUnknown unknown = new GitLabAdminModelRecordIdentifierUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabAdminModelRecordIdentifierUnknown[type=Boolean]");
    }
}
