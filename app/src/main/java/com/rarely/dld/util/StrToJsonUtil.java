package com.rarely.dld.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class StrToJsonUtil {
    private static Map<String, String> map = new HashMap<>();
    private static final Map<String, String> relations = new HashMap<>();
    static{
        // 定义克制关系
        relations.put("金木", "克");
        relations.put("木土", "克");
        relations.put("土水", "克");
        relations.put("水火", "克");
        relations.put("火金", "克");
        // 定义抑制关系
        relations.put("木金", "压");
        relations.put("土木", "压");
        relations.put("水土", "压");
        relations.put("火水", "压");
        relations.put("金火", "压");
        // 侠士对应属性
        map.put("9901", "金");
        map.put("9902", "水");
        map.put("9903", "火");
        map.put("9904", "土");
        map.put("9905", "火");
        map.put("9906", "木");
        map.put("9907", "土");
        map.put("9908", "金");
        map.put("9909", "水");
        map.put("9910", "木");
        map.put("9911", "水");
        map.put("9912", "土");
        map.put("9913", "火");
        map.put("9914", "土");
        map.put("9915", "木");
        map.put("9916", "水");
        map.put("9917", "金");
        map.put("9918", "金");
        map.put("9919", "火");
        map.put("9920", "土");
        map.put("9921", "木");
        map.put("9922", "火");
        map.put("9923", "水");
        map.put("9924", "金");
        map.put("9925", "火");
        map.put("9926", "木");
        map.put("9927", "水");
        map.put("9928", "火");
        map.put("9929", "木");
        map.put("9930", "木");
        map.put("9931", "土");
        map.put("9932", "金");
    }
    private static String checkElementRelation(String str1, String str2) {
        // 构造组合的键值
        String key = map.getOrDefault(str1,"") + map.getOrDefault(str2,"");
//        把空字符串换成一个字的占位符
        String rtn = relations.getOrDefault(key, "");
        if ("".equals(rtn)){
            rtn = "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
        }else{
            String color = "red";
            if("压".equals(rtn)){
                color = "green";
            }
            rtn = "[<span style='color:"+color+"'>"+rtn+"</span>]";
        }
        return rtn;
    }
    public static String getQunXia(String message) {
        StringBuffer all = new StringBuffer();
        try {
            // 使用传入的message参数而不是硬编码的all字符串
            String[] a = message.split("&Build:1;");
            List<Map<String, Object>> me = new ArrayList<>();
            List<Map<String, Object>> other = new ArrayList<>();
            List<Map<String, Object>> allFight = new ArrayList<>();

            for (String i : a) {
                String[] z = i.split("&Bg:");
                if (z.length == 0 || z[0].equals("")) {
                    continue;
                }

                Map<String, Object> bisai = new HashMap<>();
                List<Map<String, String>> record = new ArrayList<>();

                // 获取胜利信息
                String winPart = z[1];
                int winIndex = winPart.indexOf("Win:");
                String win = winPart.substring(winIndex + 4, winIndex + 5);
                bisai.put("win", win);

                String[] playerParts = z[0].split("&Player2:");
                for (String j : playerParts) {
                    if (j.equals("")) {
                        continue;
                    }

                    if (j.contains("&Player1:")) {
                        String cStr = j.replace("&Player1:", "");
                        String[] c = cStr.split(";");

                        Map<String, Object> info = new HashMap<>();
                        info.put("name", safeGetArrayElement(c, 1, ""));
                        info.put("lv", safeGetArrayElement(c, 2, "0"));
                        info.put("hp", safeGetArrayElement(c, 3, "0"));
                        info.put("li", safeGetArrayElement(c, 4, "0"));
                        info.put("min", safeGetArrayElement(c, 5, "0"));
                        info.put("su", safeGetArrayElement(c, 6, "0"));
                        info.put("id", safeGetArrayElement(c, 10, "0"));

                        List<String> list = new ArrayList<>();

                        // 安全地添加技能列表
                        if (c.length > 6)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 7, "0").split(",")));
                        if (c.length > 7)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 8, "0").split(",")));
                        if (c.length > 8)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 9, "0").split(",")));
                        info.put("list", list);

                        boolean add = true;
                        for (Map<String, Object> r : me) {
                            if (r.get("name").equals(info.get("name"))) {
                                add = false;
                                break;
                            }
                        }
                        if (add) {
                            me.add(info);
                        }
                    } else {
                        String[] c = j.split(";");

                        Map<String, Object> info = new HashMap<>();
                        info.put("name", safeGetArrayElement(c, 1, ""));
                        info.put("lv", safeGetArrayElement(c, 2, "0"));
                        info.put("hp", safeGetArrayElement(c, 3, "0"));
                        info.put("li", safeGetArrayElement(c, 4, "0"));
                        info.put("min", safeGetArrayElement(c, 5, "0"));
                        info.put("su", safeGetArrayElement(c, 6, "0"));
                        info.put("id", safeGetArrayElement(c, 10, "0"));

                        List<String> list = new ArrayList<>();
                        // 安全地添加技能列表
                        if (c.length > 6)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 7, "0").split(",")));
                        if (c.length > 7)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 8, "0").split(",")));
                        if (c.length > 8)
                            list.addAll(Arrays.asList(safeGetArrayElement(c, 9, "0").split(",")));
                        info.put("list", list);
                        boolean add = true;
                        for (Map<String, Object> r : other) {
                            if (r.get("name").equals(info.get("name"))) {
                                add = false;
                                break;
                            }
                        }
                        if (add) {
                            other.add(info);
                        }
                    }

                    // 记录战斗信息 - 安全访问数组元素
                    if (j.contains("&Player1:")) {
                        String cStr = j.replace("&Player1:", "");
                        String[] r = cStr.split(";");
                        Map<String, String> recordItem = new HashMap<>();
                        recordItem.put("name", safeGetArrayElement(r, 1, ""));
                        recordItem.put("hp", safeGetArrayElement(r, 3, "0"));
                        recordItem.put("id", safeGetArrayElement(r, 10, "0")); // 安全访问r[9]
//                    System.out.println("play1"+ Arrays.toString(r));
//                    System.out.println("play1"+recordItem);
                        record.add(recordItem);
                    } else {
                        String[] r = j.split(";");
                        Map<String, String> recordItem = new HashMap<>();
                        recordItem.put("name", safeGetArrayElement(r, 1, ""));
                        recordItem.put("hp", safeGetArrayElement(r, 3, "0"));
                        recordItem.put("id", safeGetArrayElement(r, 10, "0")); // 安全访问r[9]
//                    System.out.println("play2"+ Arrays.toString(r));
//                    System.out.println("play2"+recordItem);
                        record.add(recordItem);
                    }
                }
                bisai.put("fight", record);
                allFight.add(bisai);
            }

            // 输出我方侠士信息
            if (!me.isEmpty()) {
                String myName = me.get(0).get("name").toString();
                int startIndex = myName.indexOf('(');
                String idPart = myName;
                if (startIndex != -1) {
                    idPart = myName.substring(startIndex);
                }
                all.append("我方侠士" + idPart + "<br/>");
                for (Map<String, Object> i : me) {
                    if (i.get("id").toString().length() < 5) {
                        String name = i.get("name").toString();
                        int index = name.indexOf('(');
                        String namePart = name;
                        if (index != -1) {
                            namePart = name.substring(0, index);
                        }

//                System.out.println(namePart + "(等级:" + i.get("lv") + ";血:" + i.get("hp") +
//                        ";力:" + i.get("li") + ";敏:" + i.get("min") + ";速:" + i.get("su") + ")");
                        all.append(namePart + "(等级:" + i.get("lv") + ";血:<span style='color:red;font-weight: bold;'>" + i.get("hp") +
                                "</span>;力:<span style='color:blue;font-weight: bold;'>" + i.get("li") + "</span>;敏:<span style='color:green;font-weight: bold;'>" + i.get("min") + "</span>;速:<span style='color:#FFA500;font-weight: bold;'>" + i.get("su") + "</span>)" + "<br/>");
                        String skillName = "";
                        @SuppressWarnings("unchecked")
                        List<String> skillList = (List<String>) i.get("list");
                        for (String j : skillList) {
                            if (!j.equals("0")) {
                                if (Utils.isEmpty(skillName)) {
                                    skillName = KnightWeaponSkillUtils.getWeaponSkillName(j);
                                } else {
                                    skillName += ";" + KnightWeaponSkillUtils.getWeaponSkillName(j);
                                }
                            }
                        }
//                System.out.println("\t技能:" + skill.toString());
                        all.append("&nbsp;&nbsp;&nbsp;[ " + skillName + " ]<br/>");
                    }
                }
            }
            // 输出敌方侠士信息
            if (!other.isEmpty()) {
                String enemyName = other.get(0).get("name").toString();
                int startIndex = enemyName.indexOf('(');
                String idPart = enemyName;
                if (startIndex != -1) {
                    idPart = enemyName.substring(startIndex);
                }
//            System.out.println("敌方侠士" + idPart);
                all.append("<br/>敌方侠士" + idPart + "<br/>");
                for (Map<String, Object> i : other) {
                    if (i.get("id").toString().length() < 5) {
                        String name = i.get("name").toString();
                        int index = name.indexOf('(');
                        String namePart = name;
                        if (index != -1) {
                            namePart = name.substring(0, index);
                        }
                        all.append(namePart + "(等级:" + i.get("lv") + ";血:<span style='color:red;font-weight: bold;'>" + i.get("hp") +
                                "</span>;力:<span style='color:blue;font-weight: bold;'>" + i.get("li") + "</span>;敏:<span style='color:green;font-weight: bold;'>" + i.get("min") + "</span>;速:<span style='color:#FFA500;font-weight: bold;'>" + i.get("su") + "</span>)" + "<br/>");
                        @SuppressWarnings("unchecked")
                        List<String> skillList = (List<String>) i.get("list");
                        String skillName = "";
                        for (String j : skillList) {
                            if (!j.equals("0")) {
                                if (Utils.isEmpty(skillName)) {
                                    skillName = KnightWeaponSkillUtils.getWeaponSkillName(j);
                                } else {
                                    skillName += ";" + KnightWeaponSkillUtils.getWeaponSkillName(j);
                                }
                            }
                        }
                        all.append("&nbsp;&nbsp;&nbsp;[ " + skillName + " ]<br/>");
                    }
                }
            }

            String result = "";
//        System.out.println();
//        System.out.println("战斗结果");
            all.append("<br/>战斗记录<br/>");
            for (Map<String, Object> i : allFight) {
                String winResult = i.get("win").toString().equals("1") ? "<span style='color:green;font-weight: bold;'>负</span>" : "<span style='color:red;font-weight: bold;'>胜</span>";
                @SuppressWarnings("unchecked")
                List<Map<String, String>> fightList = (List<Map<String, String>>) i.get("fight");

                if (fightList.size() >= 2) {
                    String name1 = fightList.get(0).get("name");
                    int index1 = name1.indexOf('(');
                    String namePart1 = name1;
                    if (index1 != -1) {
                        namePart1 = name1.substring(0, index1);
                    }
                    String name2 = fightList.get(1).get("name");
                    int index2 = name2.indexOf('(');
                    String namePart2 = name2;
                    if (index2 != -1) {
                        namePart2 = name2.substring(0, index2);
                    }

                    String resultLine = winResult + checkElementRelation(fightList.get(0).get("id"), fightList.get(1).get("id")) + "" + namePart1 + "(血<span style='color:red;font-weight: bold;'>" + fightList.get(0).get("hp") +
                            "</span>) VS " + namePart2 + "(血<span style='color:red;font-weight: bold;'>" + fightList.get(1).get("hp") + "</span>)";
                    if (fightList.get(0).get("id").length() < 5 && fightList.get(1).get("id").length() < 5) {
                        result = i.get("win").toString().equals("1") ? "<span style='color:green;font-weight: bold;'>负</span>" : "<span style='color:red;font-weight: bold;'>胜</span>";
                        System.out.println(result);
                    }
//                System.out.println(resultLine);
                    all.append(resultLine + "<br/>");
                }
            }


//        if (!allFight.isEmpty()) {
//            result = allFight.get(allFight.size() - 1).get("win").toString().equals("1") ? "<span style='color:green;font-weight: bold;'>负</span>" : "<span style='color:red;font-weight: bold;'>胜</span>";
//        }
//            System.out.println("我方侠士" + idPart + result);
            all.insert(0, "战斗结果：" + result + "<br/>");
            all.append("<br/>");
        }catch (Exception e){
            all.append("<span style='color:red;font-weight: bold;'>"+e.getMessage()+"</span>");
        }
        return all.toString();
    }

    /**
     * 安全地从数组中获取元素
     * @param array 数组
     * @param index 索引
     * @param defaultValue 默认值
     * @return 数组元素或默认值
     */
    private static String safeGetArrayElement(String[] array, int index, String defaultValue) {
        if (array != null && index >= 0 && index < array.length) {
            return array[index];
        }
        return defaultValue;
    }

    public static void main(String[] args) {
        String str = "&Build:1;&Player1:0;林朝英(1561301708);20;232;85;30;28;0;2679,2676,2686;544,537;9915;0;0;9915,1;;,,0;0;&Player2:0;石破天(319935732);20;186;41;20;58;806;2671,2687,2683;179;9931;0;0;9931,1;;,,0;0;&Bg:1;&Act:1,0,179|0|0,0,0,1,0,0,0,0,0,0,0,0,1,114,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;0,0,537|0|0,0,0,2,0,0,1,0,179,0,0,0,1,23,0,0,0,0,0,0*0|0,40,40,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,56,0,0,0,0,0,0*0|0,60,60,0,0,0,0,0,0;1,0,0|0|0,0,0,1,52,0,0,2686,0,2,1,0,1,55,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;0,0,544|0|0,0,0,1,0,0,1,0,0,0,0,0,1,119,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;&Win:0;0,1;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;林朝英(1561301708);20;7;85;30;28;0;2679,2676,2686;544,537;9915;0;0;9915,1;;,,0;0;&Player2:0;行者鹅(319935732);20;172;21;17;93;0;2701,2687,2683;124,155;9929;0;0;9929,1;;,,0;0;&Bg:1;&Act:1,0,155|537|0,0,0,1,0,0,0,0,0,0,0,0,1,70,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;&Win:1;5,1;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;郭靖(1561301708);20;183;43;26;48;0;2676,2687,2683,2673;537;9919;0;0;9919,1;;,,0;0;&Player2:0;行者鹅(319935732);20;172;21;17;93;0;2701,2687,2683;124,155;9929;0;0;9929,1;;,,0;0;&Bg:1;&Act:1,0,124|0|0,0,0,1,0,0,0,0,0,0,0,0,1,103,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;0,0,537|0|0,0,0,1,0,0,1,0,124,0,0,0,1,66,0,0,0,0,0,0*0|0,40,40,0,0,0,0,0,0;1,32,155|0|0,0,0,1,0,0,0,2683,537,0,0,0,6,109,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,155,0,0,0,1,64,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,2683,0,0,0,0,6,67,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,3,14,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;&Win:1;4,0;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;张三丰(1561301708);20;226;62;25;49;0;2671,2676,2677,2681;537;9925;0;0;9925,1;;,,0;0;&Player2:0;行者鹅(319935732);20;1;21;17;93;0;2701,2687,2683;124,155;9929;0;0;9929,1;;,,0;0&Bg:1;&Act:1,0,155|537|0,0,0,1,0,0,0,0,0,0,0,0,1,51,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,2683,155,0,0,0,6,90,0,0,0,0,0,0*0|0,40,40,0,0,0,0,0,0;1,0,124|0|0,0,0,1,0,0,0,0,0,0,0,0,1,56,0,0,0,0,0,0*0|0,60,60,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,124,0,0,0,1,85,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;&Win:0;0,1;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;张三丰(1561301708);20;119;62;25;49;0;2671,2676,2677,2681;537;9925;0;0;9925,1;;,,0;0;&Player2:0;梅超风(319935732);20;212;33;80;40;0;2679,2677,2683,2668;559;9920;0;0;9920,1;;,,0;0;&Bg:1;&Act:0,0,537|0|0,0,0,2,0,0,1,0,0,0,0,0,1,34,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,30,20,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,30,30,0,0,0,0,0,0;1,0,559|0|0,0,0,2,0,0,0,0,0,0,0,0,1,28,0,0,0,0,0,0*0|0,50,50,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,33,0,0,0,0,0,0*0|0,70,70,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,30,0,0,0,0,0,0*0|0,90,90,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,90,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,42,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;&Win:1;0,0;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;王重阳(1561301708);20;210;32;37;88;2693;2687,2677,2683;535;9909;0;0;9909,1;;,,0;0;&Player2:0;梅超风(319935732);20;186;33;80;40;0;2679,2677,2683,2668;559;9920;0;0;9920,1;;,,0;0;&Bg:1;&Act:0,0,535|0|0,0,0,1,0,0,1,0,0,0,0,0,1,70,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;1,0,559|0|0,0,0,1,0,0,0,0,535,0,0,0,2,0,0,0,0,0,0,0*0|0,30,20,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,559,0,0,0,2,0,0,0,0,0,0,0*0|0,30,30,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,559,0,0,0,1,43,0,0,0,0,0,0*0|0,50,50,0,0,0,0,0,0;1,0,559|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,60,50,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,559,0,0,0,2,0,0,0,0,0,0,0*0|0,60,60,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,50,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;0,0,0|0|0,2693,0,0,-50,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,90,80,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,50,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,53,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,1,38,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,53,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,2683,0,0,0,0,6,45,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,43,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,2683,0,0,0,0,6,57,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,1,40,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;&Win:0;3,0;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;王重阳(1561301708);20;1;32;37;88;2693;2687,2677,2683;535;9909;0;0;9909,1;;,,0;0;&Player2:0;王处一(319935732);20;217;58;29;60;0;2687,2676,2683;547,535;9924;0;0;9924,1;;,,0;0;&Bg:1;&Act:0,0,535|0|0,0,0,1,0,0,1,0,0,0,0,0,1,50,0,0,0,0,0,0*0|0,20,20,0,0,0,0,0,0;1,0,535|0|0,0,0,2,0,0,0,2683,535,0,0,0,6,33,0,0,0,0,0,0*0|0,40,40,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,1,36,0,0,0,0,0,0*0|0,60,60,0,0,0,0,0,0;1,0,547|0|0,0,0,1,0,0,0,0,0,0,0,0,1,116,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;&Win:1;0,1;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Build:1;&Player1:0;梅超风(1561301708);20;209;38;72;40;2674;2677,2679,2683;559;9920;0;0;9920,1;;,,0;0;&Player2:0;王处一(319935732);20;131;58;29;60;0;2687,2676,2683;547,535;9924;0;0;9924,1;;,,0;0;&Bg:1;&Act:1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,10,0,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,1,41,0,0,0,0,0,0*0|0,20,30,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,63,0,0,0,0,0,0*0|0,50,40,0,0,0,0,0,0;0,0,559|0|0,0,0,1,0,0,1,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,50,50,0,0,0,0,0,0;1,0,535|0|0,0,0,1,0,0,0,0,559,0,0,0,1,83,0,0,0,0,0,0*0|0,70,70,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,535,0,0,0,2,0,0,0,0,0,0,0*0|0,80,70,0,0,0,0,0,0;1,0,547|0|0,0,0,1,0,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0*0|0,80,80,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,2683,0,0,0,0,6,87,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;0,0,0|0|0,0,0,1,0,0,1,0,0,0,0,0,1,54,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;1,0,0|0|0,0,0,1,0,0,0,0,0,0,0,0,1,69,0,0,0,0,0,0*0|0,100,100,0,0,0,0,0,0;&Win:1;0,0;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;&Exp:0;&type:45;&contribute:0;&yueli:0;&vip1:0;&vip2:0;&animation:0;&outfit1:;&outfit2:;&weaponspe1:;&weaponspe2:;&astrolabe1:0|;&astrolabe2:0|;&inscription1:;&inscription2:;&skillenhance1:;&skillenhance2:;&anciengod1:0;&anciengod2:0;&feixian1:1,0,0,0,0;&feixian2:1,0,0,0,0;";
        StrToJsonUtil.getQunXia(str);
    }
}
