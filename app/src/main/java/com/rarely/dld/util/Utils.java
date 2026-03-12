package com.rarely.dld.util;

import android.graphics.Color;
import android.util.Log;
import android.widget.TextView;

import com.rarely.dld.bean.base.WeaponEntity;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Utils {
    private static final String URL_REGEX = "^(https?://)([a-zA-Z0-9]+[.-]?)+([a-zA-Z]{2,6})(:[0-9]{1,5})?(/.*)?$";
    private static final String[] QUENCH = {"雷神之锤", "盘古开天斧", "核弹", "降妖宝杖", "盘龙之戟", "海洋之心", "龙武之魂", "龙脊", "射雕神弓", "鸭爪叉", "钟馗道剑", "王牌飞行鼠", "可乐终结者", "螺旋手里剑", "蒸汽重锤", "青龙偃月刀", "加特林", "穿刺之枪", "老虎凳", "双持狂战斧", "月光宝盒", "沙漠之鹰", "蛟龙水枪", "奇妙种子", "贯星长枪", "老虎鸡", "死神之镰", "生死簿", "玲珑宝塔", "缚龙仙绳", "真·斗战神剑", "定海神针", "圣道之剑", "死亡之翼", "黄金酒桶", "万磁头盔", "暴雨梨花针", "扑克王"};
    private static final String[] NORMAL = {"祥云火炬", "砖家之怒", "大夏龙雀", "九齿钉耙", "传说之杖", "佛跳墙", "合金钻头", "豪华午餐", "我的篮球鞋", "光剑"};
    private static final String[] SPECIAL = {"斗神剑", "霹雳鞭", "蚀骨鞭", "混元金钩", "锁魂藤", "游龙惊鸿", "仙人指路", "雷霆万钧", "五雷轰顶", "北斗七星", "桃木扇", "玄铁扇", "秋风孤叶扇", "新春鞭炮", "劳动节扫把", "乐斗拳套", "冰镇西瓜", "圣诞棒棒糖", "邪·霸皇", "魔·命运枪", "幻·月光炮", "灵·霸天鼠", "梦迪戒", "皮卡丘", "霸者之刃", "倾城泪", "弘远神枪", "倚天剑", "真·倚天剑", "打狗棒", "直.打狗棒", "屠龙刀", "真·屠龙刀", "方天画戟", "真·方天画戟"};
//    private static final String[] ARTIFACT = {"神·命运之枪","神·致命老虎鸡","神·双截棍","神·雷神之锤","神·电饭煲","神·可乐切割枪","神·桃木剑","神·金刚爪","神·熔岩蒸汽锤","神·沁金耙","神·青龙戟","神·海王叉","神·风刃","神·死亡笔记","神·无限板砖","神·星之杖","神·宽刃龙脊","神·死寂","神·龙雀","神·射雕神弓","神·鬼鳍","神·折凳","神·全家桶","神·丈八蛇矛","神·双刃光剑","神·无敌飞鞋","神·钻头粉碎者","神·圣手雷","神·月光炮","神·埃辛诺斯战刃","神·花仙子","神·冈格尼尔","神·炼狱加特林","神·马格南左轮",
//            "神·大力神杯","神·霸天鼠","神·霸皇"};
    // 判断是不是链接
    public static boolean isValidURL(String urlString) {
        Pattern pattern = Pattern.compile(URL_REGEX);
        Matcher matcher = pattern.matcher(urlString);
        return matcher.matches();
    }

    public static void getWeaponColor(TextView tv, Integer imgLevel) {

        if (imgLevel==9) {
            tv.setTextColor(Color.parseColor("#FFA500"));
        } else if (imgLevel==8) {
            tv.setTextColor(Color.parseColor("#FF0000"));
        } else if (imgLevel==7) {
            tv.setTextColor(Color.parseColor("#002EA6"));
        }else if(imgLevel==6){
            tv.setTextColor(Color.parseColor("#67B057"));
        }
    }

    public static List<WeaponEntity> weaponListSort(List<WeaponEntity> listWeapons) {
        for (WeaponEntity weaponEntity : listWeapons) {
                if (weaponEntity.getName().contains("神·")) {
                    weaponEntity.setImgLevel(9);
                    weaponEntity.setImgPath(WeaponImageUtils.getWeaponImage(weaponEntity.getName()));
                } else if (hasQuench(weaponEntity.getName())) {
                    weaponEntity.setImgLevel(8);
                    weaponEntity.setImgPath(WeaponImageUtils.getWeaponImage(weaponEntity.getName()));
                } else if (hasNormal(weaponEntity.getName())) {
                    weaponEntity.setImgLevel(7);
                    weaponEntity.setImgPath(WeaponImageUtils.getWeaponImage(weaponEntity.getName()));
                } else {
                    if(weaponEntity.getUpgrades()>0) {
                        if (weaponEntity.getStar() >= 5) {
                            weaponEntity.setImgLevel(5);
                            weaponEntity.setImgPath(WeaponImageUtils.getWeaponImage(weaponEntity.getName()));
                        } else if (weaponEntity.getStar() >= 3) {
                            weaponEntity.setImgLevel(4);
                            weaponEntity.setImgPath(WeaponImageUtils.getWeaponMiddleImage(weaponEntity.getName()));
                        } else if (weaponEntity.getStar() >= 0) {
                            weaponEntity.setImgLevel(3);
                            weaponEntity.setImgPath(WeaponImageUtils.getWeaponBaseImage(weaponEntity.getName()));
                        } else {
                            weaponEntity.setImgLevel(2);
                        }
                    }else{
                        if(weaponEntity.getName().contains("真·")){
                            weaponEntity.setImgLevel(6);
                        }else {
                            weaponEntity.setImgLevel(1);
                        }
                        weaponEntity.setImgPath(WeaponImageUtils.getWeaponImage(weaponEntity.getName()));
                    }
                }
//            if (weaponEntity.getStar() <= 2) {
//                weaponEntity.setImgLevel(3);
//            } else if (weaponEntity.getStar() < 5) {
//                weaponEntity.setImgLevel(4);
//            } else {
//            }

        }
        return listWeapons.stream()
                .sorted((s1, s2) -> {
                    int imgLevelCompare = Integer.compare(s2.getImgLevel(), s1.getImgLevel());
                    if (imgLevelCompare != 0) {
                        return imgLevelCompare;
                    }
                    // 如果 imgLevel 相同，则根据 start 进行排序
                    return Integer.compare(s2.getStar(), s1.getStar());
                })
                .collect(Collectors.toList());
//        return listWeapons.stream()
//                .sorted((s1, s2) -> Integer.compare(s2.getImgLevel(), s1.getImgLevel()))
//                .collect(Collectors.toList());
    }

    private static boolean hasNormal(String weaponName) {
        for (String normal : NORMAL) {
            if (weaponName.equals(normal)) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasQuench(String weaponName) {
        for (String quench : QUENCH) {
            if (weaponName.equals(quench)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isEmpty(String msg) {
        if (null == msg || "".equals(msg)) {
            return true;
        }
        return false;
    }
    public static boolean isNotEmpty(String msg) {
        if (null == msg || "".equals(msg)) {
            return false;
        }
        return true;
    }
    public static boolean isToday(String dateStr) {
        try {
            String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
            return dateStr.substring(0, 10).equals(today);
        } catch (Exception e) {
            return false;
        }
    }
    public static boolean isBeforeHour(int hour) {
        Calendar calendar = Calendar.getInstance();
        int hourOfDay = calendar.get(Calendar.HOUR_OF_DAY);
        return hourOfDay < hour;
    }
    static class WeaponImage{
        private String name;
        private String img;
        public WeaponImage(String name,String img){
            this.name=name;
            this.img=img;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }
    }
}
