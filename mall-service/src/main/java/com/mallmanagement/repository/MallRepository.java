package com.mallmanagement.repository;

import com.mallmanagement.model.MallInfo;
import com.mallmanagement.model.Notice;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MallRepository {

    private final JdbcTemplate jdbc;

    public MallRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public MallInfo getMallInfo() {
        List<MallInfo> list = jdbc.query(
            "SELECT info_id, mall_name, address, operating_hours, contact_email FROM mall_info",
            (rs, rowNum) -> mapMallInfo(rs));
        return list.isEmpty() ? null : list.get(0);
    }

    public int saveNotice(Notice notice) {
        return jdbc.update(
            "INSERT INTO notices (title, description, start_date, end_date) VALUES (?, ?, ?, ?)",
            notice.getTitle(),
            notice.getDescription(),
            java.sql.Date.valueOf(notice.getStartDate()),
            java.sql.Date.valueOf(notice.getEndDate())
        );
    }

    public List<Notice> getAllNotices() {
        return jdbc.query(
            "SELECT notice_id, title, description, start_date, end_date FROM notices ORDER BY notice_id DESC",
            (rs, rowNum) -> mapNotice(rs));
    }

    private MallInfo mapMallInfo(ResultSet rs) throws SQLException {
        MallInfo m = new MallInfo();
        m.setInfoId(rs.getInt("info_id"));
        m.setMallName(rs.getString("mall_name"));
        m.setAddress(rs.getString("address"));
        m.setOperatingHours(rs.getString("operating_hours"));
        m.setContactEmail(rs.getString("contact_email"));
        return m;
    }

    private Notice mapNotice(ResultSet rs) throws SQLException {
        Notice n = new Notice();
        n.setNoticeId(rs.getInt("notice_id"));
        n.setTitle(rs.getString("title"));
        n.setDescription(rs.getString("description"));
        n.setStartDate(rs.getDate("start_date").toLocalDate());
        n.setEndDate(rs.getDate("end_date").toLocalDate());
        return n;
    }

//DELETE
    public int deleteNoticeById(int noticeId) {
        return jdbc.update(
            "DELETE FROM notices WHERE notice_id = ?",
            noticeId
        );
    }

//UPDATE (PUT)

public int updateNotice(int noticeId, Notice notice) {
    return jdbc.update(
        "UPDATE notices SET title=?, description=?, start_date=?, end_date=? WHERE notice_id=?",
        notice.getTitle(),
        notice.getDescription(),
        java.sql.Date.valueOf(notice.getStartDate()),
        java.sql.Date.valueOf(notice.getEndDate()),
        noticeId
    );
}}


