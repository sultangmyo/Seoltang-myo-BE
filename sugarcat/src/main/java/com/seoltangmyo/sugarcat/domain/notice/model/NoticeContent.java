package com.seoltangmyo.sugarcat.domain.notice.model;

import com.seoltangmyo.sugarcat.domain.notice.dto.NoticeResponse;

public class NoticeContent {

    private static final boolean ENABLED = true;
    private static final String NOTICE_ID = "service-end-2026-12";
    private static final String TITLE = "설탕묘 종료 안내";
    private static final String MESSAGE = "설탕묘는 2026년 12월 31일부로 서비스가 종료될 예정입니다. 그전까지 기록을 PDF를 통해 백업해주세요. 그동안의 성원에 감사했습니다.";

    private NoticeContent() {
    }

    public static NoticeResponse activeNotice() {
        if (!ENABLED) {
            return new NoticeResponse(false, null, null, null);
        }

        return new NoticeResponse(true, NOTICE_ID, TITLE, MESSAGE);
    }
}
