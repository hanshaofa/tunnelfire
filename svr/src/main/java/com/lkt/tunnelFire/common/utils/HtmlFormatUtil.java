package com.lkt.tunnelFire.common.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlFormatUtil {
    private static final String regEx_script = "]*?<script>[\\s\\S]*?</script>"; // 定义script的正则表达式
    private static final String regEx_style = "]*?>[\\s\\S]*?</style>"; // 定义style的正则表达式
    private static final String regEx_html = "<[^>]+>"; // 定义HTML标签的正则表达式
    private static final String regEx_space = "\\s*|\t|\r|\n";//定义空格回车换行符
    private static final String regEx_on = "on";//定义空格回车换行符


    public static void main(String[] args) {
        String str = "111 <script>近 日，徐工无人集群智能\" +\n" +
                "\t\t\t\t\"化施工火了~央视综合频道《新闻30分》媒体纷纷报道了徐工\" +\n" +
                "\t\t\t\t\"上驰骋出“中国速度”！</script> <div onclick=\"test\"></div>";
        System.out.println("aaa" + getTextFromHtml(str));
    }

    public static String getTextFromHtml(String htmlStr) {
        htmlStr = delHTMLTag(htmlStr);
        return htmlStr;
    }

    /**
     * @param htmlStr
     * @return 删除Html标签
     */
    public static String delHTMLTag(String htmlStr) {
        Pattern p_script = Pattern.compile(regEx_script, Pattern.CASE_INSENSITIVE);
        Matcher m_script = p_script.matcher(htmlStr);
        // 过滤script标签包涵内容
        htmlStr = m_script.replaceAll("");
        // 过滤on标签包涵内容
        String result = htmlStr.replaceAll("on", "");
        return result.trim(); // 返回文本字符串
    }
}
