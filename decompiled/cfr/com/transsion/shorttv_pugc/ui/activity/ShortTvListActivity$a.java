/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.activity;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvListActivity$a {
    private ShortTvListActivity$a() {
    }

    public /* synthetic */ ShortTvListActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void b(ShortTvListActivity$a shortTvListActivity$a, Context context, String string2, Integer n8, long l8, boolean bl, int n9, Object object) {
        int n10;
        int n11 = n9 & 4;
        if (n11 != 0) {
            n10 = 0;
            n8 = null;
        }
        Integer n12 = n8;
        n10 = n9 & 8;
        if (n10 != 0) {
            l8 = 0L;
        }
        long l9 = l8;
        n10 = n9 & 0x10;
        if (n10 != 0) {
            bl = false;
        }
        shortTvListActivity$a.a(context, string2, n12, l9, bl);
    }

    public final void a(Context context, String string2, Integer n8, long l8, boolean bl) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "subjectId");
    }
}

