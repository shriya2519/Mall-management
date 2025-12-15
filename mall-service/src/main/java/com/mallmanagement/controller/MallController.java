package com.mallmanagement.controller;

import com.mallmanagement.model.MallInfo;
import com.mallmanagement.model.Notice;
import com.mallmanagement.service.MallService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mall")
public class MallController {

    private final MallService service;

    public MallController(MallService service) {
        this.service = service;
    }

    @GetMapping("/info")
    public ResponseEntity<MallInfo> getMallInfo() {
        MallInfo info = service.getMallInfo();
        if (info == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(info);
    }

    @PostMapping("/notice/add")
    public ResponseEntity<String> addNotice(@RequestBody Notice notice) {
        String res = service.publishNotice(notice);
        if (res.startsWith("Notice published")) return ResponseEntity.ok(res);
        return ResponseEntity.status(500).body(res);
    }

    @GetMapping("/notices")
    public ResponseEntity<List<Notice>> getNotices() {
        List<Notice> list = service.getAllNotices();
        return ResponseEntity.ok(list);
    }
//DELETE
    @DeleteMapping("/notice/delete/{id}")
    public ResponseEntity<String> deleteNotice(@PathVariable int id) {
        String res = service.deleteNotice(id);

        if (res.startsWith("Notice deleted")) {
            return ResponseEntity.ok(res);
        }
        return ResponseEntity.notFound().build();
    }


//UPDATE (PUT)
@PutMapping("/notice/update/{id}")
public ResponseEntity<String> updateNotice(
        @PathVariable("id") int id,
        @RequestBody Notice notice) {

    String res = service.updateNotice(id, notice);

    if (res.startsWith("Notice updated")) {
        return ResponseEntity.ok(res);
    }
    return ResponseEntity.notFound().build();
}
}