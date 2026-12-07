package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabActiveContextReplayDeadQueueSourceQueueTest
        extends AbstractClosedStringEnumTest<GitLabActiveContextReplayDeadQueueSourceQueue> {

    GitLabActiveContextReplayDeadQueueSourceQueueTest() {
        super(
                GitLabActiveContextReplayDeadQueueSourceQueue.class,
                GitLabActiveContextReplayDeadQueueSourceQueue::of,
                GitLabActiveContextReplayDeadQueueSourceQueue::value,
                "unknown-value");
    }
}
