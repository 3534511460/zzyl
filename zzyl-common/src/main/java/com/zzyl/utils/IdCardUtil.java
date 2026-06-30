package com.zzyl.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class IdCardUtil {

    /**
     * 从身份证号码中提取出生日期
     *
     * @param idCard 身份证号码字符串 (15位或18位)
     * @return LocalDateTime 对象，如果身份证非法则返回 null
     */
    public static LocalDateTime extractBirthDateTime(String idCard) {
        if (idCard == null || idCard.trim().isEmpty()) {
            return null;
        }

        // 去除首尾空格并转为大写（防止最后一位x导致问题）
        idCard = idCard.trim().toUpperCase();
        int length = idCard.length();
        String datePart = null;

        try {
            if (length == 18) {
                // --- 处理18位身份证 ---
                // 截取第7到14位 (索引6到14)，格式 yyyyMMdd
                datePart = idCard.substring(6, 14);
                // 使用 DateTimeFormatter 解析
                LocalDate localDate = LocalDate.parse(datePart, DateTimeFormatter.ofPattern("yyyyMMdd"));
                return localDate.atStartOfDay(); // 转换为 LocalDateTime，时间设为 00:00:00

            } else if (length == 15) {
                // --- 处理15位身份证 ---
                // 截取第7到12位 (索引6到12)，格式 yyMMdd
                String shortYear = idCard.substring(6, 8);
                String month = idCard.substring(8, 10);
                String day = idCard.substring(10, 12);

                // 15位身份证默认是19xx年
                String fullYear = "19" + shortYear;

                // 手动构建日期以验证合法性
                int y = Integer.parseInt(fullYear);
                int m = Integer.parseInt(month);
                int d = Integer.parseInt(day);

                LocalDate localDate = LocalDate.of(y, m, d);
                return localDate.atStartOfDay();
            }
        } catch (DateTimeParseException | NumberFormatException e) {
            // 捕获日期解析异常（例如身份证号里写了 19990230 这种不存在的日期）
            System.err.println("身份证日期格式错误: " + e.getMessage());
            return null;
        }

        // 长度不符合标准
        return null;
    }


    /**
     * 根据出生日期（LocalDateTime）计算年龄
     *
     * @param birthDateTime 出生时间
     * @return 年龄（int），如果输入为空则返回 -1
     */
    public static int calculateAge(LocalDateTime birthDateTime) {
        if (birthDateTime == null) {
            return -1; // 或者抛出异常
        }

        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();

        // 只有当出生时间在当前时间之前才计算，防止未来时间
        if (birthDateTime.isAfter(now)) {
            return -1;
        }

        // 使用 ChronoUnit.YEARS 计算两个日期之间的整年数
        // 这会自动处理闰年和“还没过生日”的情况
        long age = ChronoUnit.YEARS.between(birthDateTime, now);

        return (int) age;
    }


    /**
     * 从身份证号码中提取性别
     *
     * @param idCard 身份证号码字符串 (15位或18位)
     * @return "0男" 或 "1女"，如果无法识别则返回 "-1"
     */
    public static Integer getGender(String idCard) {
        if (idCard == null || idCard.trim().isEmpty()) {
            return -1;
        }

        // 去除首尾空格并转为大写
        idCard = idCard.trim().toUpperCase();
        int length = idCard.length();
        char genderChar;

        try {
            if (length == 18) {
                // --- 处理18位身份证 ---
                // 第17位是索引16 (从0开始计数)
                genderChar = idCard.charAt(16);
            } else if (length == 15) {
                // --- 处理15位身份证 ---
                // 最后一位是索引14
                genderChar = idCard.charAt(14);
            } else {
                // 长度不符合标准
                return -1;
            }

            // 判断字符是否为数字
            if (!Character.isDigit(genderChar)) {
                return -1;
            }

            // 将字符转换为数字
            int genderCode = Character.getNumericValue(genderChar);

            // 奇数为男，偶数为女
            if (genderCode % 2 == 1) {
                return 0;
            } else {
                return 1;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    // 测试 main 方法
    public static void main(String[] args) {
        // 测试 18位
        String id18 = "110101199003072316";
        LocalDateTime result18 = extractBirthDateTime(id18);
        System.out.println("18位提取结果: " + result18); // 输出: 1990-03-07T00:00

        // 测试 15位
        String id15 = "110101900307231";
        LocalDateTime result15 = extractBirthDateTime(id15);
        System.out.println("15位提取结果: " + result15); // 输出: 1990-03-07T00:00

        // 测试非法日期 (2月30日不存在)
        String invalid = "110101199902301234";
        LocalDateTime resultInvalid = extractBirthDateTime(invalid);
        System.out.println("非法日期结果: " + resultInvalid); // 输出: null
    }
}