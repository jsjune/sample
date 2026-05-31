package org.example.samplememo.memo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MemoServiceTests {

    @Autowired
    private MemoService memoService;

    @Autowired
    private MemoRepository memoRepository;

    @BeforeEach
    void setUp() {
        memoRepository.deleteAll();
    }

    @Test
    void createsAndFindsMemo() {
        Memo created = memoService.create("회의 기록", "다음 작업을 정리한다.");

        Memo found = memoService.findById(created.getId());

        assertThat(found.getTitle()).isEqualTo("회의 기록");
        assertThat(found.getContent()).isEqualTo("다음 작업을 정리한다.");
        assertThat(found.getCreatedAt()).isNotNull();
        assertThat(found.getUpdatedAt()).isNotNull();
    }

    @Test
    void updatesMemo() {
        Memo created = memoService.create("수정 전", "수정 전 내용");

        memoService.update(created.getId(), "수정 후", "수정 후 내용");

        Memo updated = memoService.findById(created.getId());
        assertThat(updated.getTitle()).isEqualTo("수정 후");
        assertThat(updated.getContent()).isEqualTo("수정 후 내용");
    }

    @Test
    void deletesMemo() {
        Memo created = memoService.create("삭제할 메모", "삭제할 내용");

        memoService.delete(created.getId());

        assertThatThrownBy(() -> memoService.findById(created.getId()))
                .isInstanceOf(MemoNotFoundException.class);
    }
}
