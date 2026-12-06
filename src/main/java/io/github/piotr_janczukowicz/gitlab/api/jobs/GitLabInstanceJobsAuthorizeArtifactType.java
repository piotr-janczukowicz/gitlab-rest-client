package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceJobsAuthorizeArtifactType {
    ARCHIVE("archive"),
    METADATA("metadata"),
    TRACE("trace"),
    JUNIT("junit"),
    SAST("sast"),
    DEPENDENCY_SCANNING("dependency_scanning"),
    CONTAINER_SCANNING("container_scanning"),
    DAST("dast"),
    CODEQUALITY("codequality"),
    LICENSE_SCANNING("license_scanning"),
    PERFORMANCE("performance"),
    METRICS("metrics"),
    METRICS_REFEREE("metrics_referee"),
    NETWORK_REFEREE("network_referee"),
    LSIF("lsif"),
    DOTENV("dotenv"),
    COBERTURA("cobertura"),
    TERRAFORM("terraform"),
    ACCESSIBILITY("accessibility"),
    CLUSTER_APPLICATIONS("cluster_applications"),
    SECRET_DETECTION("secret_detection"),
    REQUIREMENTS("requirements"),
    COVERAGE_FUZZING("coverage_fuzzing"),
    BROWSER_PERFORMANCE("browser_performance"),
    LOAD_PERFORMANCE("load_performance"),
    API_FUZZING("api_fuzzing"),
    CLUSTER_IMAGE_SCANNING("cluster_image_scanning"),
    CYCLONEDX("cyclonedx"),
    REQUIREMENTS_V2("requirements_v2"),
    ANNOTATIONS("annotations"),
    REPOSITORY_XRAY("repository_xray"),
    JACOCO("jacoco"),
    SARIF("sarif");

    private static final EnumUtils.ValueIndex<GitLabInstanceJobsAuthorizeArtifactType> VALUE_INDEX = EnumUtils.index(
            GitLabInstanceJobsAuthorizeArtifactType.class, GitLabInstanceJobsAuthorizeArtifactType::value);

    private final String value;

    GitLabInstanceJobsAuthorizeArtifactType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabInstanceJobsAuthorizeArtifactType of(final String value) {
        return VALUE_INDEX.require(value, "instance jobs authorize artifact type");
    }
}
