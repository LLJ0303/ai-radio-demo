package com.radio.service;

import com.radio.pojo.RecommendResponse;
import com.radio.pojo.RecommendResponse.Song;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RadioServiceImpl implements RadioService {

    @Value("${deepseek.api.key:sk-your-key}")
    private String apiKey;

    @Override
    public RecommendResponse getRecommendation(String userId) {
        RecommendResponse resp = new RecommendResponse();

        // 1. 判断当前时间段
        int hour = LocalTime.now().getHour();
        String timeSlot;
        if (hour >= 6 && hour < 9) timeSlot = "清晨通勤";
        else if (hour >= 9 && hour < 12) timeSlot = "上午时光";
        else if (hour >= 12 && hour < 14) timeSlot = "午后小憩";
        else if (hour >= 14 && hour < 18) timeSlot = "下午工作";
        else if (hour >= 18 && hour < 22) timeSlot = "傍晚放松";
        else timeSlot = "深夜治愈";
        resp.setTimeSlot(timeSlot);

        // 2. 固定音乐人格（Demo 简化）
        resp.setPersonality("夜行诗人 · 独立音乐收藏家");

        // 3. 调用 DeepSeek API 生成推荐
        try {
            String aiResponse = callDeepSeek(timeSlot);
            // 解析 AI 返回（简化处理：AI 应返回歌曲列表）
            resp.setDjTalk(aiResponse);
        } catch (Exception e) {
            // API 调用失败时使用本地占位数据
            resp.setDjTalk("嘿，现在是" + timeSlot + "，想听点不一样的？");
        }

        // 4. 本地占位歌曲（Demo 用）
        List<Song> songs = new ArrayList<>();
        Song s1 = new Song();
        s1.setName("唯一的");
        s1.setArtist("告五人");
        s1.setReason("你的深夜保留曲目，温柔又有力量");
        s1.setCoverUrl("https://p2.music.126.net/xxx1.jpg");
        songs.add(s1);

        Song s2 = new Song();
        s2.setName("My Jinji");
        s2.setArtist("落日飞车");
        s2.setReason("和你常听的风格一样，复古浪漫");
        s2.setCoverUrl("https://p2.music.126.net/xxx2.jpg");
        songs.add(s2);

        Song s3 = new Song();
        s3.setName("山海");
        s3.setArtist("草东没有派对");
        s3.setReason("这个时间你最容易被打动的一首");
        s3.setCoverUrl("https://p2.music.126.net/xxx3.jpg");
        songs.add(s3);

        resp.setSongs(songs);
        return resp;
    }

    /**
     * 调用 DeepSeek API 生成电台推荐语
     */
    private String callDeepSeek(String timeSlot) throws Exception {
        String prompt = """
            你现在是一个有品味的音乐电台 DJ。
            时间：%s
            用户：喜欢告五人、落日飞车、草东没有派对、deca joins 这类独立乐队。
            请用一段 50 字以内的中文，像一个老朋友一样说一段话，引出推荐。

            示例：\"下午四点半，阳光刚好洒进来。这时候适合来点温柔的——翻出你列表里那张落日飞车，让那些复古的旋律陪你发呆一会儿。\"
            """.formatted(timeSlot);

        String requestBody = """
            {
                "model": "deepseek-chat",
                "messages": [
                    {"role": "system", "content": "你是一个温暖有品味的音乐电台 DJ"},
                    {"role": "user", "content": "%s"}
                ],
                "temperature": 0.8,
                "max_tokens": 100
            }
            """.formatted(prompt.replace("\"", "\\\"").replace("\n", "\\n"));

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.deepseek.com/v1/chat/completions"))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 简化解析（实际应为 JSON 解析）
        if (response.statusCode() == 200) {
            return response.body(); // demo 简化，实际要解析 JSON
        }
        return "现在是" + timeSlot + "，给你放几首喜欢的。";
    }
}
