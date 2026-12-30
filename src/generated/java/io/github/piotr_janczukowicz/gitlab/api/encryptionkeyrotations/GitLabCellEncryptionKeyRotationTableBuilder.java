package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCellEncryptionKeyRotationTableBuilder {

    private String tableName;
    private GitLabCellEncryptionKeyRotationTableStatus status;
    private Integer pass;

    private GitLabCellEncryptionKeyRotationTableBuilder() {}

    public static GitLabCellEncryptionKeyRotationTableBuilder builder() {
        return new GitLabCellEncryptionKeyRotationTableBuilder();
    }

    public static GitLabCellEncryptionKeyRotationTableBuilder builder(final GitLabCellEncryptionKeyRotationTable from) {
        return new GitLabCellEncryptionKeyRotationTableBuilder()
                .tableName(from.tableName())
                .status(from.status())
                .pass(from.pass());
    }

    public GitLabCellEncryptionKeyRotationTableBuilder tableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }

    public GitLabCellEncryptionKeyRotationTableBuilder status(final GitLabCellEncryptionKeyRotationTableStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCellEncryptionKeyRotationTableBuilder pass(final Integer pass) {
        this.pass = pass;
        return this;
    }

    public GitLabCellEncryptionKeyRotationTable build() {
        return new GitLabCellEncryptionKeyRotationTable(tableName, status, pass);
    }
}
