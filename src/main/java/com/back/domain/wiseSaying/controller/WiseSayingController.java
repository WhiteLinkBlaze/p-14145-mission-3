package com.back.domain.wiseSaying.controller;

import com.back.AppContext;
import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;
import com.back.global.Rq;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;


//사실상 필터겸, 출력 영역
// service 영역에는 올바른 값만 전달될 수 있도록 함
public class WiseSayingController {
    WiseSayingService wservice;
    Scanner sc;

    public WiseSayingController() {
        wservice = AppContext.wService;
        this.sc = AppContext.sc;
    }

    public void build(){
        if(wservice.build())
        {
            System.out.println("data.json 파일의 내용이 갱신되었습니다.");
        }
    }

    public String getInput()
    {
        return sc.nextLine().trim();
    }

    public void delete(Rq rq) {
        int index = rq.getParamAsInt("id", -1);
        if(index == -1) {
            System.out.println("id를 입력해주세요.");
            return;
        }
        boolean result =  wservice.deleteById(index);
        if(result) System.out.println("삭제되었습니다.");
    }

    public void write() {
        System.out.print("명언 : ");
        String content = getInput();

        System.out.print("작가 : ");
        String author = getInput();
        WiseSaying ws = wservice.write(author, content);
        if(ws != null)
            System.out.println("%d번 명언이 등록되었습니다.".formatted(ws.getIdx()));
    }

    public void modify(Rq rq) {
        int index = rq.getParamAsInt("id", -1);
        if(index == -1){
            System.out.println("id를 입력해주세요.");
            return;
        }
        WiseSaying ws = wservice.findById(index);
        if(ws == null) {
            System.out.println(index+"번 명언은 존재하지 않습니다.");
            return;
        }
        //content
        String afterContent = "";
        System.out.println("명언(기존) : "+ ws.getContent());
        System.out.print("명언 : ");
        afterContent = getInput();

        //author
        String afterAuthor = "작자 미상";
        System.out.println("작가(기존) : "+ ws.getAuthor());
        System.out.print("작가 : ");
        afterAuthor = getInput();

        wservice.modify(ws, afterContent, afterAuthor);
    }

    public void printList(Rq rq) {
        StringBuilder answer  = new StringBuilder();
        List<WiseSaying> wList = null;
        int totalPages = wservice.getCntPages();
        int page = rq.getParamAsInt("page",1);
        String keywordType = rq.getParam("keywordType","");
        String keyword = rq.getParam("keyword","");

        wList = wservice.getPage(page, keywordType, keyword);

        if(!keywordType.isBlank() || !keyword.isBlank()) {
            answer.append("------------------------\n");
            answer.append("검색타입 : "+ keywordType+"\n");
            answer.append("검색어 : " + keyword    +"\n");
            answer.append("------------------------\n");
            totalPages = (int)Math.ceil(wList.size()/5);
        }
        answer.append("\n번호 / 작가 / 명언\n")
                .append("------------------------\n");

        // 페이지 표현
        for(int i=wList.size()-1; i>=0; i--)answer.append(wList.get(i));
        answer.append("------------------------\n")
                        .append("페이지 : ");
        if(page > totalPages)page = totalPages;
        for(int i = 1; i <= totalPages; i++)
        {
            if(i!=1)answer.append(" / ");
            if(i == page)
                answer.append("["+i+"]");
            else
                answer.append(i);
        }
        answer.append("\n");
        //print
        System.out.print(answer.toString());
    }
}
