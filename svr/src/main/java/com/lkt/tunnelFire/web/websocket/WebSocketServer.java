package com.lkt.tunnelFire.web.websocket;


import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.websocket.OnClose;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.GZIPOutputStream;


@Component
@Slf4j
@ServerEndpoint("/websocket/")
public class WebSocketServer {


    /**
     * 人员房间
     * examId - userId - socket
     */
    public static Map<String, WebSocketServer> rooms = new HashMap<>();

    /**
     * 与某个客户端的连接会话
     */
    private Session session;

    private Map<String, Lock> sessionLocks = new ConcurrentHashMap<>();


    @OnOpen
    public void onOpen(Session session) {
        this.session = session;
        if (!rooms.containsKey(session.getId())) {
            rooms.put(session.getId(), this);
        } else {
            rooms.remove(session.getId());
            rooms.put(session.getId(), this);
        }
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        try {
            session.getBasicRemote().sendText(message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @OnClose
    public void onClose(Session session) {
        if (!ObjectUtil.isEmpty(rooms)) {
            if (rooms.containsKey(session.getId())) {
                rooms.remove(session.getId());
            }
        } else {
            rooms.clear();
        }
    }

    private Lock getSessionLock(String sessionId) {
        sessionLocks.putIfAbsent(sessionId, new ReentrantLock());
        return sessionLocks.get(sessionId);
    }

    /**
     * 发送消息给网页用户
     */
    public synchronized void sendMsg(String wsMsg) {
        try {
            System.out.println("发送消息给网页用户" + wsMsg);
            String string = JSONObject.toJSONString(wsMsg);
            if (rooms != null && !rooms.isEmpty()) {
                Set<String> userIds = rooms.keySet();
                Iterator<String> iterator = userIds.iterator();
                while (iterator.hasNext()) {
                    String next = iterator.next();
                    Session session = rooms.get(next).session;
                    if (session.isOpen()) { // 检查会话是否打开
                        Lock sessionLock = getSessionLock(session.getId());
                        sessionLock.lock();
                        try {
                            // 发送二进制数据
                            ByteBuffer byteBuffer = ByteBuffer.wrap(string.getBytes(StandardCharsets.UTF_8));
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try (GZIPOutputStream gzipOutputStream = new GZIPOutputStream(byteArrayOutputStream)) {
                                gzipOutputStream.write(byteBuffer.array());
                            }
                            byte[] gzip_result = byteArrayOutputStream.toByteArray();
                            byteBuffer = ByteBuffer.wrap(gzip_result);

                            session.getAsyncRemote().sendBinary(byteBuffer, result -> {
                                if (result.getException() != null) {
                                    log.error("发送失败: {}", result.getException().getMessage());
                                    // 可能需要从rooms中移除这个session
                                    iterator.remove();
                                }
                            });
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        } finally {
                            sessionLock.unlock();
                        }

                    } else {
                        log.warn("会话已关闭，无法发送消息.");
                    }
                }
            } else {
                // log.error("rooms为空");
            }
        } catch (Exception e) {
            if (e instanceof IllegalStateException) {
                // log.error(e.getMessage(), e);
            } else {
                // 记录堆栈跟踪
                log.error(e.getMessage(), e);
            }
        }
    }

    /**
     * 发送字符串消息给网页用户
     */
    public void sendMsg(String wsMsg, String userId) {
        try {
            System.out.println("发送消息给网页用户" + wsMsg);
            String string = JSONObject.toJSONString(wsMsg);
            if (rooms != null && !rooms.isEmpty()) {
                Set<String> userIds = rooms.keySet();
                Iterator<String> iterator = userIds.iterator();
                while (iterator.hasNext()) {
                    String next = iterator.next();
                    if (next.equals(userId)) {
                        Session session = rooms.get(next).session;
                        if (session.isOpen()) {
                            session.getAsyncRemote().sendText(string);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }


    public void main() {
        while (true) {
            if (rooms != null) {
                sendMsg(String.valueOf(System.currentTimeMillis()));
            } else {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {

                }
            }
        }
    }

}
