package org.example.session01_it210.exercises.Bai2;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class CyberManager {

    private final ObjectProvider<PlaySession> playSessionProvider;

    public CyberManager(ObjectProvider<PlaySession> playSessionProvider) {
        this.playSessionProvider = playSessionProvider;
    }

    public void testSessions() {
        PlaySession sessionMay01 = playSessionProvider.getObject();
        sessionMay01.addTime(50);

        PlaySession sessionMay02 = playSessionProvider.getObject();
        sessionMay02.addTime(20);

        System.out.println("Thời gian Máy 01: " + sessionMay01.getPlayTime());
        System.out.println("Thời gian Máy 02: " + sessionMay02.getPlayTime());

        System.out.println("Hai phiên chơi có khác nhau không? " + (sessionMay01 != sessionMay02));
    }
}

//Vấn đề máy 01 nạp giờ mà máy 02 cũng bị trừ tiền xuất phát từ cơ chế quản lý vòng đời đối tượng (Scope) mặc định của Spring IoC Container