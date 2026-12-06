package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabBillableMembershipAccessLevelBuilder {

    private String stringValue;
    private Integer integerValue;
    private Map<String, Object> customRole;

    private GitLabBillableMembershipAccessLevelBuilder() {}

    public static GitLabBillableMembershipAccessLevelBuilder builder() {
        return new GitLabBillableMembershipAccessLevelBuilder();
    }

    public static GitLabBillableMembershipAccessLevelBuilder builder(final GitLabBillableMembershipAccessLevel from) {
        return new GitLabBillableMembershipAccessLevelBuilder()
                .stringValue(from.stringValue())
                .integerValue(from.integerValue())
                .customRole(from.customRole());
    }

    public GitLabBillableMembershipAccessLevelBuilder stringValue(final String stringValue) {
        this.stringValue = stringValue;
        return this;
    }

    public GitLabBillableMembershipAccessLevelBuilder integerValue(final Integer integerValue) {
        this.integerValue = integerValue;
        return this;
    }

    public GitLabBillableMembershipAccessLevelBuilder customRole(final Map<String, Object> customRole) {
        this.customRole = customRole;
        return this;
    }

    public GitLabBillableMembershipAccessLevel build() {
        return new GitLabBillableMembershipAccessLevel(stringValue, integerValue, customRole);
    }
}
