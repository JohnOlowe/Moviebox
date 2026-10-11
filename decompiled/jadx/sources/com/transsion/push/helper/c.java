package com.transsion.push.helper;

import com.transsion.push.bean.CalendarData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CalendarData f59730a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59731b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function1 f59732c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function0 f59733d;

    public /* synthetic */ c(CalendarData calendarData, String str, Function1 function1, Function0 function0) {
        this.f59730a = calendarData;
        this.f59731b = str;
        this.f59732c = function1;
        this.f59733d = function0;
    }

    public final Object invoke() {
        return CalendarRemindHelper.l(this.f59730a, this.f59731b, this.f59732c, this.f59733d);
    }
}
