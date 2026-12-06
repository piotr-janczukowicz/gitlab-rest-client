package io.github.piotr_janczukowicz.gitlab.api.keys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabKeysGetFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFingerprintIsNull() {
        final GitLabKeysGetFilterBuilder builder = GitLabKeysGetFilterBuilder.builder(
                        GitLabKeysGetFilterBuilder.builder()
                                .fingerprint("fingerprint")
                                .build())
                .fingerprint(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fingerprint");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFingerprintIsBlank() {
        final GitLabKeysGetFilterBuilder builder = GitLabKeysGetFilterBuilder.builder(
                        GitLabKeysGetFilterBuilder.builder()
                                .fingerprint("fingerprint")
                                .build())
                .fingerprint(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("fingerprint");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabKeysGetFilter filter =
                GitLabKeysGetFilterBuilder.builder().fingerprint("fingerprint").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fingerprint", "fingerprint"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabKeysGetFilter filter = GitLabKeysGetFilter.of("fingerprint");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("fingerprint", "fingerprint"));
    }
}
