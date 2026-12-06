package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@ValueUnion(
        array = GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items.class,
        object = GitLabBulkImportsExportStatus.class,
        unknown = GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown.class)
public sealed interface GitLabGroupImportAndExportGetExportRelationsStatusVariants
        permits GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items,
                GitLabBulkImportsExportStatus,
                GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown {

    static GitLabGroupImportAndExportGetExportRelationsStatusVariants of(
            final List<GitLabBulkImportsExportStatus> items) {
        return new Items(items);
    }

    record Items(@JsonValue List<GitLabBulkImportsExportStatus> items)
            implements GitLabGroupImportAndExportGetExportRelationsStatusVariants {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Items {
            items = ListUtils.copyOf(items, "items");
        }
    }
}
