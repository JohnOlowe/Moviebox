/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import com.transsion.publish.ui.SelectImageActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SelectImageActivity$a {
    private SelectImageActivity$a() {
    }

    public /* synthetic */ SelectImageActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context, int n8, int n9, List object) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SelectImageActivity.class);
        int n10 = 0x10000000;
        intent.setFlags(n10);
        String string2 = "key_type";
        intent.putExtra(string2, n8);
        if (object != null) {
            String string3 = "key_list";
            object = (Serializable)object;
            intent.putExtra(string3, (Serializable)object);
        }
        intent.putExtra("key_limited", n9);
        context.startActivity(intent);
    }
}

