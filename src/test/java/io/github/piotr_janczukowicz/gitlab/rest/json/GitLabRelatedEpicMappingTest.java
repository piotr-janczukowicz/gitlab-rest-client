package io.github.piotr_janczukowicz.gitlab.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.linkedepics.GitLabRelatedEpic;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class GitLabRelatedEpicMappingTest extends BaseMappingTest {

    private static final String JSON =
            "{\"start_date_fixed\":\"2026-06-01\",\"end_date\":\"2026-06-12\",\"due_date_fixed\":\"2026-06-12\"}";

    @Test
    void decode_shouldReadPlainDates_whenTheServerSendsThemForTheFixedAndEndDates() {
        final GitLabRelatedEpic decoded = decodeText(JSON, GitLabRelatedEpic.class);

        assertThat(decoded.startDateFixed()).isEqualTo(LocalDate.of(2026, 6, 1));
        assertThat(decoded.endDate()).isEqualTo(LocalDate.of(2026, 6, 12));
        assertThat(decoded.dueDateFixed()).isEqualTo(LocalDate.of(2026, 6, 12));
    }

    @Test
    void roundTrip_shouldSendPlainDates_whenTheyAreSet() {
        final GitLabRelatedEpic value = roundTrip(decodeText(JSON, GitLabRelatedEpic.class), GitLabRelatedEpic.class);

        assertThat(treeOf(value).path("end_date").asText()).isEqualTo("2026-06-12");
        assertThat(treeOf(value).path("start_date_fixed").asText()).isEqualTo("2026-06-01");
    }
}
