package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCellEncryptionKeyRotationTable(
        @Nullable String tableName,
        @Nullable GitLabCellEncryptionKeyRotationTableStatus status,
        @Nullable Integer pass) {}
