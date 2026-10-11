/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Map a(String object) {
        Object object2;
        Object object3;
        block5: {
            Throwable throwable2;
            block4: {
                Intrinsics.h(object, "urlString");
                object3 = new LinkedHashMap();
                try {
                    boolean bl;
                    object2 = Result.Companion;
                    object = Uri.parse((String)object);
                    object2 = "parse(...)";
                    Intrinsics.g(object, (String)object2);
                    object2 = ((Uri)object).getPath();
                    String string2 = "urlPath";
                    object3.put(string2, object2);
                    object2 = ((Uri)object).getQueryParameterNames();
                    string2 = "getQueryParameterNames(...)";
                    Intrinsics.g(object2, string2);
                    object2 = object2.iterator();
                    while (bl = object2.hasNext()) {
                        string2 = object2.next();
                        String string3 = ((Uri)object).getQueryParameter(string2);
                        object3.put(string2, string3);
                    }
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                object = Result.constructor-impl(object3);
                break block5;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        return (Map)object3;
    }
}

