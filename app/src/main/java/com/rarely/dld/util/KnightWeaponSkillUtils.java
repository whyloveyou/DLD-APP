package com.rarely.dld.util;

import com.rarely.dld.bean.base.KeyValueEntity;

import java.util.ArrayList;
import java.util.List;


public class KnightWeaponSkillUtils {


//    [{'id': '1536', 'name': '小李飞刀'}, {'id': '1537', 'name': '判官笔'}, {'id': '1544', 'name': '木剑'}, {'id': '1548', 'name': '木槌'}, {'id': '1550', 'name': '汽水罐'}, {'id': '1551', 'name': '烧饼'}, {'id': '1557', 'name': '扳手'}, {'id': '1558', 'name': '开山斧'}, {'id': '1561', 'name': '老鼠'}, {'id': '1563', 'name': '手雷'}, {'id': '1564', 'name': '短剑'}, {'id': '1565', 'name': '宽刃剑'}, {'id': '22673', 'name': '霸气护体'}, {'id': '22675', 'name': '势如暴雨'}, {'id': '22681', 'name': '避重就轻'}, {'id': '22688', 'name': '天残脚'}, {'id': '22689', 'name': '企鹅挠痒'}, {'id': '22690', 'name': '黯然一击'}, {'id': '22708', 'name': '点穴'}, {'id': '22710', 'name': '血祭术'}, {'id': '1543', 'name': '大哥大'}, {'id': '1552', 'name': '接力棒'}, {'id': '1554', 'name': '手电筒'}, {'id': '22677', 'name': '均衡发展'}, {'id': '22680', 'name': '武器好手'}, {'id': '22685', 'name': '嗜血'}, {'id': '22686', 'name': '大海无量'}, {'id': '22687', 'name': '快人一步'}, {'id': '22704', 'name': '人品爆发'}, {'id': '22707', 'name': '佛山无影脚'}, {'id': '1541', 'name': '三叉戟'}, {'id': '1546', 'name': '蛇影弓'}, {'id': '1553', 'name': '平底锅'}, {'id': '22667', 'name': '冲击波'}, {'id': '22668', 'name': '第六感'}, {'id': '22676', 'name': '天生大力'}, {'id': '22683', 'name': '装死'}, {'id': '1534', 'name': '关刀'}, {'id': '1539', 'name': '充气锤子'}, {'id': '1542', 'name': '仙人掌'}, {'id': '1545', 'name': '红缨枪'}, {'id': '1566', 'name': '双截棍'}, {'id': '22693', 'name': '矿泉水'}, {'id': '22696', 'name': '修心术'}, {'id': '22697', 'name': '疾风步'}, {'id': '22706', 'name': '晴天霹雳'}, {'id': '1538', 'name': '水枪'}, {'id': '1549', 'name': '拖鞋'}, {'id': '22682', 'name': '气功'}, {'id': '22691', 'name': '太极拳'}, {'id': '22694', 'name': '无影手'}, {'id': '22695', 'name': '残影'}, {'id': '22701', 'name': '肉搏好手'}, {'id': '22703', 'name': '缴械'}, {'id': '22705', 'name': '冲锋'}, {'id': '22678', 'name': '神来一击'}, {'id': '22670', 'name': '凌波微步'}, {'id': '22672', 'name': '易筋经'}, {'id': '22692', 'name': '气疗术'}, {'id': '1535', 'name': '狂魔镰'}, {'id': '22698', 'name': '企鹅吼'}, {'id': '22700', 'name': '抖抖拳'}, {'id': '22702', 'name': '鬼影缠身'}, {'id': '22674', 'name': '天使之翼'}, {'id': '22679', 'name': '身手敏捷'}, {'id': '1562', 'name': '流星球'}, {'id': '22671', 'name': '皮糙肉厚'}, {'id': '22669', 'name': '强健身躯'}, {'id': '22684', 'name': '黑龙波'}, {'id': '22699', 'name': '龙卷风'}, {'id': '1540', 'name': '青龙戟'}, {'id': '1547', 'name': '板砖'}, {'id': '1559', 'name': '折凳'}, {'id': '22709', 'name': '胶水'}, {'id': '1560', 'name': '蛇矛'}, {'id': '1108', 'name': '蚀骨鞭'}, {'id': '1555', 'name': '环扣刀'}, {'id': '1556', 'name': '铁铲'}, {'id': '2805', 'name': '愈合祷言'}, {'id': '2605', 'name': '潜龙勿用'}, {'id': '2864', 'name': '吸血咒'}, {'id': '1143', 'name': '龙舌弓'}, {'id': '2031', 'name': '如来神掌'}, {'id': '2113', 'name': '早死早超生'}, {'id': '2919', 'name': '迷踪步'}, {'id': '1124', 'name': '如意金箍棒'}, {'id': '1155', 'name': '玄铁磁石'}, {'id': '2034', 'name': '天马流星拳'}, {'id': '1179', 'name': '啤酒瓶'}, {'id': '2806', 'name': '希望之歌'}, {'id': '1142', 'name': '绣花针'}, {'id': '2601', 'name': '七星八卦剑'}, {'id': '1090', 'name': '桃木扇'}, {'id': '2866', 'name': '虹吸大法'}, {'id': '2910', 'name': '足下生根'}, {'id': '2698', 'name': '无懈可击'}]
    public static List<KeyValueEntity> weaponSkillList = new ArrayList<KeyValueEntity>(){{
    add(new KeyValueEntity("2034", "天马流星拳"));
    add(new KeyValueEntity("2031", "如来神掌"));
    add(new KeyValueEntity("1090", "桃木扇"));
    add(new KeyValueEntity("1536", "小李飞刀"));
    add(new KeyValueEntity("1537", "判官笔"));
    add(new KeyValueEntity("1544", "木剑"));
    add(new KeyValueEntity("1548", "木槌"));
    add(new KeyValueEntity("1550", "汽水罐"));
    add(new KeyValueEntity("1551", "烧饼"));
    add(new KeyValueEntity("1557", "扳手"));
    add(new KeyValueEntity("1558", "开山斧"));
    add(new KeyValueEntity("1561", "老鼠"));
    add(new KeyValueEntity("1563", "手雷"));
    add(new KeyValueEntity("1564", "短剑"));
    add(new KeyValueEntity("1565", "宽刃剑"));
    add(new KeyValueEntity("22673", "霸气护体"));
    add(new KeyValueEntity("22675", "势如暴雨"));
    add(new KeyValueEntity("22681", "避重就轻"));
    add(new KeyValueEntity("22688", "天残脚"));
    add(new KeyValueEntity("22689", "企鹅挠痒"));
    add(new KeyValueEntity("22690", "黯然一击"));
    add(new KeyValueEntity("22708", "点穴"));
    add(new KeyValueEntity("22710", "血祭术"));
    add(new KeyValueEntity("1543", "大哥大"));
    add(new KeyValueEntity("1552", "接力棒"));
    add(new KeyValueEntity("1554", "手电筒"));
    add(new KeyValueEntity("22677", "均衡发展"));
    add(new KeyValueEntity("22680", "武器好手"));
    add(new KeyValueEntity("22685", "嗜血"));
    add(new KeyValueEntity("22686", "大海无量"));
    add(new KeyValueEntity("22687", "快人一步"));
    add(new KeyValueEntity("22704", "人品爆发"));
    add(new KeyValueEntity("22707", "佛山无影脚"));
    add(new KeyValueEntity("1541", "三叉戟"));
    add(new KeyValueEntity("1546", "蛇影弓"));
    add(new KeyValueEntity("1553", "平底锅"));
    add(new KeyValueEntity("22667", "冲击波"));
    add(new KeyValueEntity("22668", "第六感"));
    add(new KeyValueEntity("22676", "天生大力"));
    add(new KeyValueEntity("22683", "装死"));
    add(new KeyValueEntity("1534", "关刀"));
    add(new KeyValueEntity("1539", "充气锤子"));
    add(new KeyValueEntity("1542", "仙人掌"));
    add(new KeyValueEntity("1545", "红缨枪"));
    add(new KeyValueEntity("1566", "双截棍"));
    add(new KeyValueEntity("22693", "矿泉水"));
    add(new KeyValueEntity("22696", "修心术"));
    add(new KeyValueEntity("22697", "疾风步"));
    add(new KeyValueEntity("22706", "晴天霹雳"));
    add(new KeyValueEntity("1538", "水枪"));
    add(new KeyValueEntity("1549", "拖鞋"));
    add(new KeyValueEntity("22682", "气功"));
    add(new KeyValueEntity("22691", "太极拳"));
    add(new KeyValueEntity("22694", "无影手"));
    add(new KeyValueEntity("22695", "残影"));
    add(new KeyValueEntity("22701", "肉搏好手"));
    add(new KeyValueEntity("22703", "缴械"));
    add(new KeyValueEntity("22705", "冲锋"));
    add(new KeyValueEntity("22678", "神来一击"));
    add(new KeyValueEntity("22670", "凌波微步"));
    add(new KeyValueEntity("22672", "易筋经"));
    add(new KeyValueEntity("22692", "气疗术"));
    add(new KeyValueEntity("1535", "狂魔镰"));
    add(new KeyValueEntity("22698", "企鹅吼"));
    add(new KeyValueEntity("22700", "抖抖拳"));
    add(new KeyValueEntity("22702", "鬼影缠身"));
    add(new KeyValueEntity("22674", "天使之翼"));
    add(new KeyValueEntity("22679", "身手敏捷"));
    add(new KeyValueEntity("1562", "流星球"));
    add(new KeyValueEntity("22671", "皮糙肉厚"));
    add(new KeyValueEntity("22669", "强健身躯"));
    add(new KeyValueEntity("22684", "黑龙波"));
    add(new KeyValueEntity("22699", "龙卷风"));
    add(new KeyValueEntity("1540", "青龙戟"));
    add(new KeyValueEntity("1547", "板砖"));
    add(new KeyValueEntity("1559", "折凳"));
    add(new KeyValueEntity("22709", "胶水"));
    add(new KeyValueEntity("1560", "蛇矛"));
    add(new KeyValueEntity("1108", "蚀骨鞭"));
    add(new KeyValueEntity("1555", "环扣刀"));
    add(new KeyValueEntity("1556", "铁铲"));
    add(new KeyValueEntity("2805", "愈合祷言"));
    add(new KeyValueEntity("2605", "潜龙勿用"));
    add(new KeyValueEntity("2864", "吸血咒"));
    add(new KeyValueEntity("1143", "龙舌弓"));
    add(new KeyValueEntity("2113", "早死早超生"));
    add(new KeyValueEntity("2919", "迷踪步"));
    add(new KeyValueEntity("1124", "如意金箍棒"));
    add(new KeyValueEntity("1155", "玄铁磁石"));
    add(new KeyValueEntity("1179", "啤酒瓶"));
    add(new KeyValueEntity("2806", "希望之歌"));
    add(new KeyValueEntity("1142", "绣花针"));
    add(new KeyValueEntity("2601", "七星八卦剑"));
    add(new KeyValueEntity("2866", "虹吸大法"));
    add(new KeyValueEntity("2910", "足下生根"));
    add(new KeyValueEntity("2698", "无懈可击"));
    add(new KeyValueEntity("1657", "铁锅盾"));
    add(new KeyValueEntity("23169", "嘲讽盾法"));
    add(new KeyValueEntity("23170", "红尘敦敦"));
    add(new KeyValueEntity("23171", "战术偷袭"));
    add(new KeyValueEntity("23172", "磐石锻体法"));
}};
    public static String getWeaponSkillName(String key) {
        for (KeyValueEntity keyValueEntity : weaponSkillList) {
            int index = Integer.parseInt(keyValueEntity.getKey().substring(1));
            int index2 = Integer.parseInt(key);
            if (index == index2) {
                return keyValueEntity.getValue();
            }
        }
        return key;
    }
}
