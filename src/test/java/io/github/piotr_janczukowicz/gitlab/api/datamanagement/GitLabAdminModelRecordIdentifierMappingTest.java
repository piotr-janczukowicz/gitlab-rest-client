package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabAdminModelRecordIdentifierMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabAdminModelRecordIdentifier decoded =
                decode("admin-model-record-identifier-as-unknown.json", GitLabAdminModelRecordIdentifier.class);

        assertThat(decoded).isInstanceOf(GitLabAdminModelRecordIdentifierUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("admin-model-record-identifier-as-unknown.json", GitLabAdminModelRecordIdentifier.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded =
                decodeText("{\"items\":[" + tree("admin-model-record-identifier-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitLabAdminModelRecordIdentifierUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("admin-model-record-identifier-as-unknown.json"));
    }

    private record ListOf(List<GitLabAdminModelRecordIdentifier> items) {}
}
