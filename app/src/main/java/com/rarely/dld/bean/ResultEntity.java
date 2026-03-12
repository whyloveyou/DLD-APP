package com.rarely.dld.bean;

public class ResultEntity {
    private Integer result = 0;
    private Integer code = 0;
    private boolean isSuccess = true;
    private String msg = "操作成功！";
    private Object data;


    public ResultEntity(Integer result, boolean isSuccess, String msg) {
        this.result = result;
        this.isSuccess = isSuccess;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
        this.result = code;
        if(code!= 0){
            this.isSuccess = false;
        }
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public ResultEntity() {
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
        this.code = result;
        if(result!= 0){
            this.isSuccess = false;
        }
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
