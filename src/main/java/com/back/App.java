package com.back;

import com.back.global.Rq;
import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;

import java.util.Scanner;

//컨트롤러 => 서비스 => 리포지터리 => 파일DB
public class App {
    WiseSayingController controller;
    SystemController systemController;

    App() {
        systemController = AppContext.sysCtrl;
        controller = AppContext.wCtrl;
    }


    public void run()
    {
        boolean online = true;
        System.out.println("== 명언 앱 ==");
        while(online) {
            System.out.print("명령) ");

            Rq rq = new Rq(controller.getInput());

            switch (rq.getActionName())
            {
                case "종료" -> online = false;
                case "등록" -> controller.write();
                case "목록" -> controller.printList(rq);
                case "삭제" -> controller.delete(rq);
                case "수정" -> controller.modify(rq);
                case "빌드" -> controller.build();
            }
        }
    }
}
