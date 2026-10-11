/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import android.content.DialogInterface;
import com.transsnet.downloader.util.d;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class c
implements DialogInterface.OnDismissListener {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ Context b;

    public /* synthetic */ c(Ref$BooleanRef ref$BooleanRef, Context context) {
        this.a = ref$BooleanRef;
        this.b = context;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        Ref$BooleanRef ref$BooleanRef = this.a;
        Context context = this.b;
        d.c(ref$BooleanRef, context, dialogInterface);
    }
}

