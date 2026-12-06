package io.github.piotr_janczukowicz.gitlab.api.avatar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAvatarGetFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitLabAvatarGetFilterBuilder builder = GitLabAvatarGetFilterBuilder.builder(
                        GitLabAvatarGetFilterBuilder.builder()
                                .email("email")
                                .size(3_000_000_000L)
                                .build())
                .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }

    @Test
    void constructor_shouldRefuseBlank_whenEmailIsBlank() {
        final GitLabAvatarGetFilterBuilder builder = GitLabAvatarGetFilterBuilder.builder(
                        GitLabAvatarGetFilterBuilder.builder()
                                .email("email")
                                .size(3_000_000_000L)
                                .build())
                .email(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("email");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabAvatarGetFilter filter = GitLabAvatarGetFilterBuilder.builder()
                .email("email")
                .size(3_000_000_000L)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("email", "email"), Map.entry("size", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabAvatarGetFilter filter = GitLabAvatarGetFilter.of("email");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("email", "email"));
    }
}
