package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabCiInputValueMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabCiInputValue decoded = decode("ci-input-value-as-unknown.json", GitLabCiInputValue.class);

        assertThat(decoded).isInstanceOf(GitLabCiInputValueUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips("ci-input-value-as-unknown.json", GitLabCiInputValue.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText("{\"items\":[" + tree("ci-input-value-as-unknown.json") + "]}", ListOf.class);

        assertThat(decoded.items()).singleElement().isInstanceOf(GitLabCiInputValueUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0)).isEqualTo(tree("ci-input-value-as-unknown.json"));
    }

    private record ListOf(List<GitLabCiInputValue> items) {}
}
