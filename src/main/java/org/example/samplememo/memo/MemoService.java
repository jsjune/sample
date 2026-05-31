package org.example.samplememo.memo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MemoService {

    private final MemoRepository memoRepository;

    public MemoService(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    public List<Memo> findAll() {
        return memoRepository.findAllByOrderByUpdatedAtDesc();
    }

    public Memo findById(Long id) {
        return memoRepository.findById(id)
                .orElseThrow(() -> new MemoNotFoundException(id));
    }

    @Transactional
    public Memo create(String title, String content) {
        return memoRepository.save(new Memo(title, content));
    }

    @Transactional
    public Memo update(Long id, String title, String content) {
        Memo memo = findById(id);
        memo.update(title, content);
        return memo;
    }

    @Transactional
    public void delete(Long id) {
        Memo memo = findById(id);
        memoRepository.delete(memo);
    }
}
