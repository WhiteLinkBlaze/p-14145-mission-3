package com.back;



import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.io.PrintStream;
import java.util.Scanner;

public class AppContext {
    public static Scanner sc;
    public static WiseSayingController wCtrl;
    public static WiseSayingService wService;
    public static WiseSayingRepository wRepository;
    public static SystemController sysCtrl;
    static{
        renew("");
    }
    public static void renew(String stream)
    {
        sysCtrl = new SystemController();
        if(sc != null)sc.close();
        if(stream.isBlank())sc = new Scanner(System.in);
        else sc = new Scanner(stream);
        wRepository = new WiseSayingRepository(sysCtrl.get("folder.path"));
        wService = new WiseSayingService();
        wCtrl = new WiseSayingController();

    }
}
