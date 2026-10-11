/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.content.Context;
import android.content.Intent;
import com.transsion.transfer.impl.TransferStatusActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TransferStatusActivity$a {
    private TransferStatusActivity$a() {
    }

    public /* synthetic */ TransferStatusActivity$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String a() {
        return TransferStatusActivity.D0();
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        TransferStatusActivity.L0(false);
        Intent intent = new Intent(context, TransferStatusActivity.class);
        context.startActivity(intent);
    }

    public final void c(Context context) {
        Intrinsics.h(context, "context");
        Intent intent = new Intent(context, TransferStatusActivity.class);
        TransferStatusActivity.L0(true);
        context.startActivity(intent);
    }
}

