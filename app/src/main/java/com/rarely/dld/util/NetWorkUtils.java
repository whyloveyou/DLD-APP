package com.rarely.dld.util;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class NetWorkUtils {
    public static String getParam(String url, String paramName){
        // 获取url中的参数

        String query = url.split("\\?")[1];
        String[] pairs = query.split("&");

        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2 && keyValue[0].equals(paramName)) {
                try {
                    return URLDecoder.decode(keyValue[1], "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return ""; // 如果没有找到参数
    }
    public static String removeGuocheng(String nextPageContent) {
        int startIndex = nextPageContent.indexOf("参战角色");
        int endIndex = nextPageContent.indexOf("回合");
        if (startIndex != -1 && endIndex != -1 && endIndex > startIndex) {
            // 保留"回合"之前的内容和"回合"之后的内容，删除中间部分
            String beforePart = nextPageContent.substring(0, startIndex);
            String afterPart = nextPageContent.substring(endIndex);
            nextPageContent = beforePart + afterPart;
        }
        return nextPageContent;
    }
    // 检查下一页链接并继续
    public static String addColor(String content){
        String regex = "HP[+-][^（]*（HP余\\d+）";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(content);

        // 替换匹配的字符串
        while (matcher.find()) {
            String match = matcher.group();
            // 判断匹配到的字符串是加号还是减号
            if (match.contains("HP-")) {
                content = content.replace(match, "<font color='red' style='font-weight: bold;'>" + match + "</font>");
            } else if (match.contains("HP+")) {
                content = content.replace(match, "<font color='green' style='font-weight: bold;'>" + match + "</font>");
            }
        }
        return content;
    }
//
//    // 重试方法
//    private void retryFetch(String url,String cookie) {
//        // 延迟 3 秒后重试加载页面
//        new Handler(Looper.getMainLooper()).postDelayed(() -> {
//            fetchPageContent(url,cookie);
//        }, 1000);
//    }
}
