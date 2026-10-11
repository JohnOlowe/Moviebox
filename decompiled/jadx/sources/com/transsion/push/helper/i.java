package com.transsion.push.helper;

import com.transsion.mb.config.manager.ConfigBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;
import lg.a;
import sm.f;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f59740a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f59741b = LazyKt.b(new h());

    private i() {
    }

    /* access modifiers changed from: private */
    public static final Integer c() {
        Integer num;
        String value;
        ConfigBean c11 = f.f2508c.a().c("push_remind_notification_time", true);
        if (c11 == null || (value = c11.getValue()) == null) {
            num = null;
        } else {
            num = StringsKt.v(value);
        }
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "PushConfigHelper", "remindTime:" + num, false, 4, (Object) null);
        return num;
    }

    public final Integer b() {
        return (Integer) f59741b.getValue();
    }
}
