package com.back.domain.wiseSaying.service;

import com.back.AppContext;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;

import java.util.ArrayList;
import java.util.List;

//com.back.domain.wiseSaying.service.WiseSayingService.java
//역할 : 순수 비지니스 로직
//스캐너 사용금지, 출력 금지
public class WiseSayingService {
    WiseSayingRepository repo;

    public WiseSayingService() {
        repo = AppContext.wRepository;
    }
    public WiseSaying write(String author, String content) {
        WiseSaying ws = new WiseSaying(content, author);
        repo.add(ws);
        return ws;
    }
    public WiseSaying findById(int id) {
        WiseSaying answer = repo.findById(id);
        return answer;
    }
    public boolean deleteById(int id)
    {
        return repo.delete(id);
    }
    public void modify(WiseSaying ws, String content, String author) {
        ws.setContent(content);
        ws.setAuthor(author);
    }

    public List<WiseSaying> getPage(int pageNum, String keywordType, String keyword) {
        List<WiseSaying> answer;
        if(keywordType == null) keywordType = "";

        switch(keywordType)
        {
            case "content" -> answer = repo.contentFindByKeyword(keyword);
            case "author" ->answer = repo.authorFindByKeyword(keyword);
            default -> answer = getPage(pageNum);
        }
        answer = sepPage(answer,pageNum);
        return answer;
    }
    public List<WiseSaying> sepPage(List<WiseSaying> list, int pageNum) {
        List<WiseSaying> answer = new ArrayList<>();
        if(list.size() == 0)return list;
        int totalPageCnt = (int)Math.ceil((double)list.size()/WiseSayingRepository.PAGE_MAX_ELEMENT);
        if(pageNum > totalPageCnt) pageNum = totalPageCnt;

        int startPage = (pageNum-1) * WiseSayingRepository.PAGE_MAX_ELEMENT;
        int endPage = Math.min(startPage+WiseSayingRepository.PAGE_MAX_ELEMENT, list.size());
        for(int i = startPage;i < endPage; i++)answer.add(list.get(i));
        return answer;
    }
    public List<WiseSaying> getPage(int page) {
        return repo.getPage(page);
    }
    public int getCntPages() {
        return repo.getCntPages();
    }
    public boolean build() {
        //임시
        return repo.build();
    }
}
