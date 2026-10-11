/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.transsion.payment.lib.bean.HttpErrorBodyBean;
import java.io.Reader;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.j0;

public final class HttpErrorBodyBean$a {
    private HttpErrorBodyBean$a() {
    }

    public /* synthetic */ HttpErrorBodyBean$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final HttpErrorBodyBean a(HttpException object) {
        Intrinsics.h(object, "httpException");
        object = ((HttpException)object).response();
        Object object2 = null;
        if (object == null) return object2;
        if ((object = ((j0)object).d()) == null) {
            return object2;
        }
        try {
            Gson gson = o.f();
            object = ((ResponseBody)object).charStream();
            object = TextStreamsKt.e((Reader)object);
            Class<HttpErrorBodyBean> clazz = HttpErrorBodyBean.class;
            object = gson.fromJson((String)object, clazz);
            return object = (HttpErrorBodyBean)object;
        }
        catch (Exception exception) {
            return object2;
        }
    }
}

