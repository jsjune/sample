package org.example.samplememo.memo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MemoNotFoundException extends RuntimeException {

    public MemoNotFoundException(Long id) {
        super("메모를 찾을 수 없습니다. id=" + id);
    }
}
