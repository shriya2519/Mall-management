package com.mallmanagement.service;

import com.mallmanagement.model.MallInfo;
import com.mallmanagement.model.Notice;
import com.mallmanagement.repository.MallRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MallService {

    private final MallRepository repo;

    public MallService(MallRepository repo) {
        this.repo = repo;
    }

    public MallInfo getMallInfo() {
        return repo.getMallInfo();
    }

    public String publishNotice(Notice notice) {
        int rows = repo.saveNotice(notice);
        return rows > 0 ? "Notice published successfully!" : "Failed to publish notice.";
    }

    public List<Notice> getAllNotices() {
        return repo.getAllNotices();
    }
//DELETE
    public String deleteNotice(int noticeId) {
        int rows = repo.deleteNoticeById(noticeId);
        return rows > 0 ? "Notice deleted successfully!" : "Notice not found.";
    }


public String updateNotice(int noticeId, Notice notice) {
    int rows = repo.updateNotice(noticeId, notice);
    return rows > 0 ? "Notice updated successfully!" : "Notice not found!";
}
}
