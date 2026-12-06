package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserTokensCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUserTokensCreateGranularScopeIsCopied() {
        final GitLabUserTokensCreateGranularScope fixture = UserTokensCatalogFixtures.userTokensCreateGranularScope();

        assertThat(GitLabUserTokensCreateGranularScopeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserTokensCreatePayloadIsCopied() {
        final GitLabUserTokensCreatePayload fixture = UserTokensCatalogFixtures.userTokensCreatePayload();

        assertThat(GitLabUserTokensCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
