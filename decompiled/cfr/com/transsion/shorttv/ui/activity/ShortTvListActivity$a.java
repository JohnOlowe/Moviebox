/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.shorttv.ui.activity.ShortTvListActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvListActivity$a {
    private ShortTvListActivity$a() {
    }

    public /* synthetic */ ShortTvListActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void b(ShortTvListActivity$a shortTvListActivity$a, Context context, String string2, Integer n8, long l8, boolean bl, String string3, int n9, Object object) {
        boolean bl2;
        long l9;
        int n10 = n9 & 4;
        Integer n11 = n10 != 0 ? null : n8;
        n10 = n9 & 8;
        long l10 = n10 != 0 ? (l9 = 0L) : l8;
        n10 = n9 & 0x10;
        if (n10 != 0) {
            n10 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        n10 = n9 & 0x20;
        String string4 = n10 != 0 ? null : string3;
        shortTvListActivity$a.a(context, string2, n11, l10, bl2, string4);
    }

    public final void a(Context context, String string2, Integer n8, long l8, boolean bl, String string3) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "subjectId");
        Intent intent = new Intent(context, ShortTvListActivity.class);
        Bundle bundle = d.a();
        String string4 = "id";
        bundle.putString(string4, string2);
        string2 = "ops";
        bundle.putString(string2, string3);
        if (n8 != null) {
            int n9 = n8;
            bundle.putInt("ep", n9);
            bundle.putLong("ms", l8);
            string2 = "historyFist";
            bundle.putBoolean(string2, bl);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}

