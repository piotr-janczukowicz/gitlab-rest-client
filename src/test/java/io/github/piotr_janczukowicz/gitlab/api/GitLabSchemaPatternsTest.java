package io.github.piotr_janczukowicz.gitlab.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.lang.reflect.Constructor;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabSchemaPatternsTest {

    @Test
    void constructor_shouldThrow_whenInvoked() throws Exception {
        final Constructor<GitLabSchemaPatterns> constructor = GitLabSchemaPatterns.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        final Throwable thrown = catchThrowable(constructor::newInstance);

        assertThat(thrown).hasCauseInstanceOf(UnsupportedOperationException.class);
    }

    private static Stream<Arguments> constants() {
        return Stream.of(
                Arguments.of("COMMIT_SHA_1", GitLabSchemaPatterns.COMMIT_SHA_1, "^[0-9a-f]{40}$"),
                Arguments.of(
                        "DEBIAN_COMPONENT",
                        GitLabSchemaPatterns.DEBIAN_COMPONENT,
                        "^(?:[0-9A-Za-z\\u017F\\u212A][\\x2D.0-9A-Za-z\\u017F\\u212A]*)$"),
                Arguments.of(
                        "DEBIAN_NAME",
                        GitLabSchemaPatterns.DEBIAN_NAME,
                        "(?:^(?:[0-9A-Za-z\\u017F\\u212A][\\x2D.0-9A-Za-z\\u017F\\u212A]*)$)"),
                Arguments.of(
                        "DEBIAN_VERSION",
                        GitLabSchemaPatterns.DEBIAN_VERSION,
                        "(?:^(?:(?:(\\d{1,9}):)?(\\d[+.0-9A-Za-z~\\u017F\\u212A]*)(-[+.0-9A-Za-z~\\u017F\\u212A]+){0,14}(?<!-))$)"),
                Arguments.of("DIFF_SHA", GitLabSchemaPatterns.DIFF_SHA, "^[0-9a-f]{40}(?:[0-9a-f]{24})?$"),
                Arguments.of(
                        "GOOGLE_CLOUD_PROJECT_ID",
                        GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID,
                        "^[a-z][a-z0-9\\-]{5,28}[a-z0-9]$"),
                Arguments.of("NUGET_ID", GitLabSchemaPatterns.NUGET_ID, "^[\\-+._a-zA-Z0-9]+$"),
                Arguments.of(
                        "RUNNER_VERSION_PREFIX", GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "(?<=^|\\n(?!$))[\\d+.]+"),
                Arguments.of(
                        "SEMVER",
                        GitLabSchemaPatterns.SEMVER,
                        "(?:(?:(0|[1-9]\\d*))\\.(?:(0|[1-9]\\d*))\\.(?:(0|[1-9]\\d*)))(?:(?:-((?:\\d*[a-zA-Z\\-][0-9a-zA-Z\\-]*|[1-9]\\d*|0)(?:\\.(?:\\d*[a-zA-Z\\-][0-9a-zA-Z\\-]*|[1-9]\\d*|0))*))?(?:\\+([0-9a-zA-Z\\-]+(?:\\.[0-9a-zA-Z\\-]+)*))?)"),
                Arguments.of("SHA256_HEX", GitLabSchemaPatterns.SHA256_HEX, "^\\p{XDigit}{64}$"),
                Arguments.of("SNAKE_NAME", GitLabSchemaPatterns.SNAKE_NAME, "^[a-z0-9_]+$"),
                Arguments.of(
                        "UNICODE_TEXT_255",
                        GitLabSchemaPatterns.UNICODE_TEXT_255,
                        "^(?:[\\uD800-\\uDBFF][\\uDC00-\\uDFFF]|[^\\n\\uD800-\\uDFFF]){1,255}$"),
                Arguments.of(
                        "UUID",
                        GitLabSchemaPatterns.UUID,
                        "(?:^[0-9A-Fa-f]{8}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{4}-[0-9A-Fa-f]{12}$)"));
    }

    @MethodSource("constants")
    @ParameterizedTest(name = "{0}")
    void constant_shouldHoldTheSpecRegex_whenItIsCompiled(
            final String constant, final Pattern pattern, final String regex) {
        assertThat(pattern.pattern()).isEqualTo(regex);
    }

    private static Stream<Arguments> matched() {
        return Stream.of(
                Arguments.of(
                        "COMMIT_SHA_1", GitLabSchemaPatterns.COMMIT_SHA_1, "0000000000000000000000000000000000000000"),
                Arguments.of("DEBIAN_COMPONENT", GitLabSchemaPatterns.DEBIAN_COMPONENT, "0"),
                Arguments.of("DEBIAN_NAME", GitLabSchemaPatterns.DEBIAN_NAME, "0"),
                Arguments.of("DIFF_SHA", GitLabSchemaPatterns.DIFF_SHA, "0000000000000000000000000000000000000000"),
                Arguments.of("GOOGLE_CLOUD_PROJECT_ID", GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID, "aaaaaaa"),
                Arguments.of("NUGET_ID", GitLabSchemaPatterns.NUGET_ID, "-"),
                Arguments.of("SNAKE_NAME", GitLabSchemaPatterns.SNAKE_NAME, "a"),
                Arguments.of("UNICODE_TEXT_255", GitLabSchemaPatterns.UNICODE_TEXT_255, "uu"),
                Arguments.of("UUID", GitLabSchemaPatterns.UUID, "00000000-0000-0000-0000-000000000000"));
    }

    @MethodSource("matched")
    @ParameterizedTest(name = "{0}")
    void constant_shouldMatch_whenTheValueIsPlain(final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isTrue();
    }

    private static Stream<Arguments> refused() {
        return Stream.of(
                Arguments.of("COMMIT_SHA_1", GitLabSchemaPatterns.COMMIT_SHA_1, "x"),
                Arguments.of("DEBIAN_COMPONENT", GitLabSchemaPatterns.DEBIAN_COMPONENT, "!"),
                Arguments.of("DEBIAN_NAME", GitLabSchemaPatterns.DEBIAN_NAME, "!"),
                Arguments.of("DEBIAN_VERSION", GitLabSchemaPatterns.DEBIAN_VERSION, "x"),
                Arguments.of("DIFF_SHA", GitLabSchemaPatterns.DIFF_SHA, "x"),
                Arguments.of("GOOGLE_CLOUD_PROJECT_ID", GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID, "x"),
                Arguments.of("NUGET_ID", GitLabSchemaPatterns.NUGET_ID, "!"),
                Arguments.of("SEMVER", GitLabSchemaPatterns.SEMVER, "x"),
                Arguments.of("SNAKE_NAME", GitLabSchemaPatterns.SNAKE_NAME, "!"),
                Arguments.of("UUID", GitLabSchemaPatterns.UUID, "x"));
    }

    @MethodSource("refused")
    @ParameterizedTest(name = "{0}")
    void constant_shouldNotMatch_whenTheValueIsOutsideIt(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isFalse();
    }

    private static Stream<Arguments> sampleAccepted() {
        return Stream.of(
                Arguments.of(
                        "COMMIT_SHA_1", GitLabSchemaPatterns.COMMIT_SHA_1, "0123456789abcdef0123456789abcdef01234567"),
                Arguments.of("DEBIAN_COMPONENT", GitLabSchemaPatterns.DEBIAN_COMPONENT, "main"),
                Arguments.of("DEBIAN_NAME", GitLabSchemaPatterns.DEBIAN_NAME, "bookworm-1.0"),
                Arguments.of("DEBIAN_VERSION", GitLabSchemaPatterns.DEBIAN_VERSION, "1:2.3-4"),
                Arguments.of("GOOGLE_CLOUD_PROJECT_ID", GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID, "my-project-123"),
                Arguments.of("NUGET_ID", GitLabSchemaPatterns.NUGET_ID, "Some.Package-1"),
                Arguments.of("RUNNER_VERSION_PREFIX", GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "16.5"),
                Arguments.of("SEMVER", GitLabSchemaPatterns.SEMVER, "1.2.3-rc.1+build.5"),
                Arguments.of(
                        "SHA256_HEX",
                        GitLabSchemaPatterns.SHA256_HEX,
                        "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"),
                Arguments.of("SNAKE_NAME", GitLabSchemaPatterns.SNAKE_NAME, "risk_level_2"),
                Arguments.of("UNICODE_TEXT_255", GitLabSchemaPatterns.UNICODE_TEXT_255, "some text"),
                Arguments.of("UUID", GitLabSchemaPatterns.UUID, "123e4567-e89b-12d3-a456-426614174000"));
    }

    @MethodSource("sampleAccepted")
    @ParameterizedTest(name = "{0}")
    void constant_shouldMatch_whenTheSampleIsAccepted(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isTrue();
    }

    private static Stream<Arguments> sampleRefused() {
        return Stream.of(
                Arguments.of(
                        "COMMIT_SHA_1", GitLabSchemaPatterns.COMMIT_SHA_1, "0123456789abcdef0123456789abcdef0123456"),
                Arguments.of("DEBIAN_COMPONENT", GitLabSchemaPatterns.DEBIAN_COMPONENT, "-main"),
                Arguments.of("DEBIAN_NAME", GitLabSchemaPatterns.DEBIAN_NAME, "-x"),
                Arguments.of("DEBIAN_VERSION", GitLabSchemaPatterns.DEBIAN_VERSION, "-1"),
                Arguments.of("GOOGLE_CLOUD_PROJECT_ID", GitLabSchemaPatterns.GOOGLE_CLOUD_PROJECT_ID, "My Project"),
                Arguments.of("NUGET_ID", GitLabSchemaPatterns.NUGET_ID, "a b"),
                Arguments.of("RUNNER_VERSION_PREFIX", GitLabSchemaPatterns.RUNNER_VERSION_PREFIX, "abc"),
                Arguments.of("SEMVER", GitLabSchemaPatterns.SEMVER, "v1"),
                Arguments.of(
                        "SHA256_HEX",
                        GitLabSchemaPatterns.SHA256_HEX,
                        "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef0"),
                Arguments.of("SNAKE_NAME", GitLabSchemaPatterns.SNAKE_NAME, "Risk"),
                Arguments.of("UNICODE_TEXT_255", GitLabSchemaPatterns.UNICODE_TEXT_255, ""),
                Arguments.of("UUID", GitLabSchemaPatterns.UUID, "123e4567"));
    }

    @MethodSource("sampleRefused")
    @ParameterizedTest(name = "{0}")
    void constant_shouldNotMatch_whenTheSampleIsRefused(
            final String constant, final Pattern pattern, final String value) {
        assertThat(pattern.matcher(value).find()).isFalse();
    }
}
