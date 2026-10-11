package com.transsion.push.bean;

/* compiled from: source */
public class PushResponse {
    public SignedEncryptedData data;
    public String message;
    public int status;

    /* compiled from: source */
    public static class SignedEncryptedData {
        public String data;
        public String sign;

        public String toString() {
            return "DataContent{data='" + this.data + '\'' + ", sign='" + this.sign + '\'' + '}';
        }
    }

    public String toString() {
        return "PushResponse{status=" + this.status + ", message='" + this.message + '\'' + ", data=" + this.data + '}';
    }
}
