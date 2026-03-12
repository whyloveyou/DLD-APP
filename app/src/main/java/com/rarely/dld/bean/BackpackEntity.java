package com.rarely.dld.bean;

public class BackpackEntity {
    // 类型
    private String type;
    // id
    private String id;
    // 图片
    private String pic;
    // 名字
    private String name;
    // 描述
    private String desc;
    // 数量
    private String num;
    // 是否可以使用 0 不可以 1 可以
    private String canuse;
    // 是否可存
    private String storage;
    // 类型
    private String goods_type;
    // 价格
    private String price;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getCanuse() {
        return canuse;
    }

    public void setCanuse(String canuse) {
        this.canuse = canuse;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public String getGoods_type() {
        return goods_type;
    }

    public void setGoods_type(String goods_type) {
        this.goods_type = goods_type;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
