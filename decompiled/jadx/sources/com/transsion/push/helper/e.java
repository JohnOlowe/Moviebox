package com.transsion.push.helper;

import com.transsion.push.bean.CalendarData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CalendarData f59735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f59736b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Function0 f59737c;

    public /* synthetic */ e(CalendarData calendarData, Function1 function1, Function0 function0) {
        this.f59735a = calendarData;
        this.f59736b = function1;
        this.f59737c = function0;
    }

    public final Object invoke() {
        return CalendarRemindHelper.i(this.f59735a, this.f59736b, this.f59737c);
    }
}
