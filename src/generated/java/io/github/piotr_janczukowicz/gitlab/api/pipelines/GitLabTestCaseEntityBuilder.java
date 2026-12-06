package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabTestCaseEntityBuilder {

    private String status;
    private String name;
    private String classname;
    private String file;
    private Double executionTime;
    private String systemOutput;
    private String stackTrace;
    private Map<String, Object> recentFailures;
    private String attachmentUrl;

    private GitLabTestCaseEntityBuilder() {}

    public static GitLabTestCaseEntityBuilder builder() {
        return new GitLabTestCaseEntityBuilder();
    }

    public static GitLabTestCaseEntityBuilder builder(final GitLabTestCaseEntity from) {
        return new GitLabTestCaseEntityBuilder()
                .status(from.status())
                .name(from.name())
                .classname(from.classname())
                .file(from.file())
                .executionTime(from.executionTime())
                .systemOutput(from.systemOutput())
                .stackTrace(from.stackTrace())
                .recentFailures(from.recentFailures())
                .attachmentUrl(from.attachmentUrl());
    }

    public GitLabTestCaseEntityBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabTestCaseEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTestCaseEntityBuilder classname(final String classname) {
        this.classname = classname;
        return this;
    }

    public GitLabTestCaseEntityBuilder file(final String file) {
        this.file = file;
        return this;
    }

    public GitLabTestCaseEntityBuilder executionTime(final Double executionTime) {
        this.executionTime = executionTime;
        return this;
    }

    public GitLabTestCaseEntityBuilder systemOutput(final String systemOutput) {
        this.systemOutput = systemOutput;
        return this;
    }

    public GitLabTestCaseEntityBuilder stackTrace(final String stackTrace) {
        this.stackTrace = stackTrace;
        return this;
    }

    public GitLabTestCaseEntityBuilder recentFailures(final Map<String, Object> recentFailures) {
        this.recentFailures = recentFailures;
        return this;
    }

    public GitLabTestCaseEntityBuilder attachmentUrl(final String attachmentUrl) {
        this.attachmentUrl = attachmentUrl;
        return this;
    }

    public GitLabTestCaseEntity build() {
        return new GitLabTestCaseEntity(status, name, classname, file, executionTime, systemOutput, stackTrace, recentFailures, attachmentUrl);
    }
}
