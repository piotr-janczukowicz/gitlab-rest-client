package io.github.piotr_janczukowicz.gitlab.api.groupsshcertificates;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSshCertificatesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabGroupSshCertificatesCreatePayloadBuilder builder =
                GitLabGroupSshCertificatesCreatePayloadBuilder.builder(
                                GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload())
                        .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabGroupSshCertificatesCreatePayloadBuilder builder =
                GitLabGroupSshCertificatesCreatePayloadBuilder.builder(
                                GroupSshCertificatesCatalogFixtures.groupSshCertificatesCreatePayload())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
