package com.rarely.dld.bean.base;

import java.util.ArrayList;
import java.util.List;

public class KeyValueEntity {
    private String key;
    private String value;
    private List<KeyValueEntity> keyValueEntity = new ArrayList<>();
    public KeyValueEntity() {
    }
    public List<KeyValueEntity> getKeyValueEntity() {
        return keyValueEntity;
    }

    public void setKeyValueEntity(List<KeyValueEntity> keyValueEntity) {
        this.keyValueEntity = keyValueEntity;
    }

    public KeyValueEntity(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
