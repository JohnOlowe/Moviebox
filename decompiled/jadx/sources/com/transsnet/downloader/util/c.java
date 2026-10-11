package com.transsnet.downloader.util;

import android.content.Context;
import android.content.DialogInterface;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class c implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f71894a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71895b;

    public /* synthetic */ c(Ref.BooleanRef booleanRef, Context context) {
        this.f71894a = booleanRef;
        this.f71895b = context;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        d.h(this.f71894a, this.f71895b, dialogInterface);
    }
}
