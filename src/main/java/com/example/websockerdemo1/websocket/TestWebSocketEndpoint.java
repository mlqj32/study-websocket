package com.example.websockerdemo1.websocket;/**
 * @projectName: websockerdemo1
 * @package: com.example.websockerdemo1.websocket
 * @className: TestWebSocketEndpoint
 * @author: mlqj
 * @description:
 */

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 *@Author: zdh
 *@CreateTime: 2025-03-15
 *@Description:
 *@Version: 0.1
 */
@Component
@ServerEndpoint("/test")
public class TestWebSocketEndpoint {
    @OnOpen
    public void onOpen(Session session) throws IOException {
        System.out.println(session.getId()+"：客户端已连接");
    }

    @OnClose
    public void onClose(Session session,CloseReason reason) throws IOException {
        System.out.println(session.getId()+"：客户端已经关闭，关闭码——"+reason.getCloseCode().getCode());
    }

    @OnMessage
    public void onMessage(String message,Session session) throws IOException {
        System.out.println("客户端发来消息："+message);
        try{
            Thread.sleep(500);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        session.getAsyncRemote().sendText("服务器收到客户端发的消息："+message);
    }

    @OnError
    public void onError(Session session,Throwable error) throws IOException {
        error.printStackTrace();
    }


}
