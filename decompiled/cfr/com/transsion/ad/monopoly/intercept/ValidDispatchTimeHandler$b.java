/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.p;

public final class ValidDispatchTimeHandler$b {
    private ValidDispatchTimeHandler$b() {
    }

    public /* synthetic */ ValidDispatchTimeHandler$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ Pair a(ValidDispatchTimeHandler$b validDispatchTimeHandler$b, String string2, String string3) {
        return validDispatchTimeHandler$b.b(string2, string3);
    }

    private final Pair b(String object, String object2) {
        Calendar calendar;
        Object object3;
        Object object4;
        CharSequence charSequence;
        Object object5;
        block36: {
            block35: {
                block34: {
                    object5 = "null cannot be cast to non-null type java.util.Calendar";
                    charSequence = p.a.c();
                    object4 = ValidDispatchTimeHandler.g();
                    boolean bl = Intrinsics.c(object4, charSequence);
                    if (!bl) {
                        object4 = ValidDispatchTimeHandler.h();
                        ((ConcurrentHashMap)object4).clear();
                        ValidDispatchTimeHandler.j((String)charSequence);
                    }
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append("_");
                    ((StringBuilder)charSequence).append((String)object2);
                    charSequence = ((StringBuilder)charSequence).toString();
                    object4 = (Pair)ValidDispatchTimeHandler.h().get(charSequence);
                    if (object4 != null) {
                        return object4;
                    }
                    bl = false;
                    object4 = null;
                    object3 = Result.Companion;
                    object3 = ValidDispatchTimeHandler.i();
                    object3 = ((ThreadLocal)object3).get();
                    object3 = (SimpleDateFormat)object3;
                    if (object3 != null) break block34;
                    return null;
                }
                calendar = Calendar.getInstance();
                object = ((DateFormat)object3).parse((String)object);
                if (object != null) break block35;
                return null;
            }
            object2 = ((DateFormat)object3).parse((String)object2);
            if (object2 != null) break block36;
            return null;
        }
        object3 = calendar.clone();
        Intrinsics.f(object3, (String)object5);
        object3 = (Calendar)object3;
        ((Calendar)object3).setTime((Date)object);
        int n8 = 1;
        int n9 = calendar.get(n8);
        ((Calendar)object3).set(n8, n9);
        n9 = 2;
        int n10 = calendar.get(n9);
        ((Calendar)object3).set(n9, n10);
        n10 = 5;
        int n11 = calendar.get(n10);
        ((Calendar)object3).set(n10, n11);
        long l8 = ((Calendar)object3).getTimeInMillis();
        object3 = calendar.clone();
        Intrinsics.f(object3, (String)object5);
        object3 = (Calendar)object3;
        ((Calendar)object3).setTime((Date)object2);
        int n12 = calendar.get(n8);
        ((Calendar)object3).set(n8, n12);
        n8 = calendar.get(n9);
        ((Calendar)object3).set(n9, n8);
        n8 = calendar.get(n10);
        ((Calendar)object3).set(n10, n8);
        long l9 = ((Calendar)object3).getTimeInMillis();
        object3 = l8;
        object = l9;
        try {
            object5 = new Pair(object3, object);
            object = Result.constructor-impl(object5);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        n12 = Result.isFailure-impl(object);
        if (n12 != 0) {
            n8 = 0;
            object = null;
        }
        if ((object = (Pair)object) != null) {
            object2 = ValidDispatchTimeHandler.h();
            object2.put(charSequence, object);
            object4 = object;
        }
        return object4;
    }
}

