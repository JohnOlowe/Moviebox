/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.seek;

import android.content.Context;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SeekPushFeature$a {
    private SeekPushFeature$a() {
    }

    public /* synthetic */ SeekPushFeature$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        int n9 = 0;
        object = ((Context)object).getSharedPreferences("seek_push_prefs", 0);
        Object object2 = "key_seek_show_time";
        long l8 = 0L;
        long l9 = object.getLong((String)object2, l8);
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 == false) {
            return false;
        }
        object = Calendar.getInstance();
        ((Calendar)object).setTimeInMillis(l9);
        object2 = Calendar.getInstance();
        int n10 = 1;
        int n11 = ((Calendar)object).get(n10);
        int n12 = ((Calendar)object2).get(n10);
        if (n11 == n12 && (l10 = (long)((Calendar)object).get(n11 = 6)) == (n8 = ((Calendar)object2).get(n11))) {
            n9 = n10;
        }
        return n9 != 0;
    }

    public final void b(Context object) {
        Intrinsics.h(object, "context");
        object = ((Context)object).getSharedPreferences("seek_push_prefs", 0).edit();
        long l8 = System.currentTimeMillis();
        object.putLong("key_seek_show_time", l8).apply();
    }
}

