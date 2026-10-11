package com.transsion.gslb;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: source */
public class NetResponse<T> {
    public static final String EMPTY_RESPONSE = "{}";
    public int code;
    public T data;

    @Retention(RetentionPolicy.SOURCE)
    /* compiled from: source */
    public @interface ResponseCode {
        public static final int ERROR = -1;
        public static final int NOT_MODIFIED = 1;
        public static final int OK = 0;
        public static final int SDK_ERROR = 2;
    }

    public NetResponse(int i11, T t11) {
        this.code = i11;
        this.data = t11;
    }
}
