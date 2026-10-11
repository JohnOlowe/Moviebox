/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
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
        Object object2;
        Object object3;
        int n8;
        Object object4;
        Intrinsics.h(object, "httpException");
        int n9 = 0;
        Object object5 = null;
        try {
            int n10;
            object4 = ((HttpException)object).response();
            if (object4 != null) {
                object4 = ((j0)object4).d();
            } else {
                n8 = 0;
                object4 = null;
            }
            if (object4 == null || (object4 = ((ResponseBody)object4).charStream()) == null || (object4 = TextStreamsKt.e((Reader)object4)) == null || (n10 = object4.length()) <= 0) {
                n8 = 0;
                object4 = null;
            }
            if (object4 != null) {
                object3 = o.f();
                object2 = HttpErrorBodyBean.class;
                object4 = ((Gson)object3).fromJson((String)object4, (Class)object2);
                object5 = object4 = (HttpErrorBodyBean)object4;
            }
        }
        catch (Exception exception) {}
        if (object5 != null && (n8 = (object4 = ((HttpErrorBodyBean)object5).getCode()).length()) > 0) {
            return object5;
        }
        n9 = ((HttpException)object).code();
        object2 = String.valueOf(n9);
        if ((object = ((HttpException)object).message()) == null) {
            object = "default_msg";
        }
        object3 = object;
        object4 = object;
        return new HttpErrorBodyBean((String)object3, (String)object2, null, 4, null);
    }
}

