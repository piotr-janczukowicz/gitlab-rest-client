package io.github.piotr_janczukowicz.gitlab.api.auditevents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AuditEventsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAuditEventsListFilterIsCopied() {
        final GitLabAuditEventsListFilter fixture = AuditEventsCatalogFixtures.auditEventsListFilter();

        assertThat(GitLabAuditEventsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
