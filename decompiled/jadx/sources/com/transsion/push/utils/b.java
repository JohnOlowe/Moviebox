package com.transsion.push.utils;

import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f59790a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final String a() {
        if (Calendar.getInstance().get(5) % 2 == 0) {
            return "push/2/notification.json";
        }
        return "push/1/notification.json";
    }
}
