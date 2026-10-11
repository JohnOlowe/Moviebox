/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.content.Intent;
import com.transsion.publish.ui.SelectMusicActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SelectMusicActivity$a {
    private SelectMusicActivity$a() {
    }

    public /* synthetic */ SelectMusicActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, SelectMusicActivity.class);
        intent.setFlags(0x10000000);
        context.startActivity(intent);
    }
}

