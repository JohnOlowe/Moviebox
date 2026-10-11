/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskCheckInDialog$a {
    private MemberTaskCheckInDialog$a() {
    }

    public /* synthetic */ MemberTaskCheckInDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ String a(MemberTaskCheckInDialog$a memberTaskCheckInDialog$a) {
        return memberTaskCheckInDialog$a.b();
    }

    private final String b() {
        Locale locale = Locale.getDefault();
        Object object = new SimpleDateFormat("yyyyMMdd", locale);
        long l8 = Calendar.getInstance().getTimeInMillis();
        long l9 = 14400000;
        Date date = new Date(l8 -= l9);
        object = ((DateFormat)object).format(date);
        Intrinsics.g(object, "format(...)");
        return object;
    }
}

