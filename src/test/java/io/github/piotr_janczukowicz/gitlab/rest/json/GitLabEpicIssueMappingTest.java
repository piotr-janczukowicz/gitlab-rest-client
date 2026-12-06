package io.github.piotr_janczukowicz.gitlab.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEpicIssue;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitLabEpicIssueMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReadEpicIidAsALong_whenTheServerSendsAWholeNumber() {
        final GitLabEpicIssue decoded = decodeText("{\"epic_iid\":25234}", GitLabEpicIssue.class);

        assertThat(decoded.epicIid()).isEqualTo(25234L);
    }

    @Test
    void roundTrip_shouldSendEpicIidAsANumber_whenItIsSet() {
        final GitLabEpicIssue value =
                roundTrip(decodeText("{\"epic_iid\":3000000000}", GitLabEpicIssue.class), GitLabEpicIssue.class);

        assertThat(treeOf(value).path("epic_iid").isIntegralNumber()).isTrue();
        assertThat(value.epicIid()).isEqualTo(3_000_000_000L);
    }
}
