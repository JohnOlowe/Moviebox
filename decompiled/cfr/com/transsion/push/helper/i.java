/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.push.helper.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import sm.f;

public final class i {
    public static final i a;
    private static final Lazy b;

    static {
        Object object = new i();
        a = object;
        object = new h();
        b = LazyKt.b((Function0)object);
    }

    private i() {
    }

    public static /* synthetic */ Integer a() {
        return i.c();
    }

    private static final Integer c() {
        Object object = f.c.a();
        Object object2 = "push_remind_notification_time";
        boolean bl = true;
        object = (object = ((f)object).c((String)object2, bl)) != null && (object = ((ConfigBean)object).getValue()) != null ? StringsKt.v((String)object) : null;
        object2 = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("remindTime:");
        stringBuilder.append(object);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object2, "PushConfigHelper", string2, false, 4, null);
        return object;
    }

    public final Integer b() {
        return (Integer)b.getValue();
    }
}

