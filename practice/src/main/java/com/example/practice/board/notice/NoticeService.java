package com.example.practice.board.notice;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.practice.board.BoardService;

public class NoticeService extends BoardService {

	@Autowired
	NoticeMapper noticeDAO;
}
