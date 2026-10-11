package com.transsnet.flow.event;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f72205a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public void log(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    public void log(String str, String str2) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.h(str2, "th");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(",ex:");
        sb2.append(str2);
    }
}
