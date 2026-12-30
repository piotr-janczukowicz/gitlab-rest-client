package io.github.piotr_janczukowicz.gitlab.test;

import io.github.piotr_janczukowicz.gitlab.json.GitLabJsonCodecs;
import io.github.piotr_janczukowicz.json.JsonCodec;
import io.github.piotr_janczukowicz.json.testsupport.AbstractMappingTest;

public abstract class BaseMappingTest extends AbstractMappingTest {

    @Override
    protected JsonCodec codec() {
        return GitLabJsonCodecs.defaults();
    }
}
