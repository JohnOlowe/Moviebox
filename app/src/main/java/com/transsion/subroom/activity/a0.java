package com.transsion.subroom.activity;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class a0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainDialogAdManager a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ a0(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity) {
        this.a = mainDialogAdManager;
        this.b = mainActivity;
    }

    public final Object invoke(Object obj) {
        return MainDialogAdManager.H(this.a, this.b, (Throwable) obj);
    }
}
