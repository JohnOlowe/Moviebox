package com.transsion.mpush.core.renderer;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsNotificationRenderer f56445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f56446b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56447c;

    public /* synthetic */ a(AbsNotificationRenderer absNotificationRenderer, Context context, String str) {
        this.f56445a = absNotificationRenderer;
        this.f56446b = context;
        this.f56447c = str;
    }

    public final Object invoke() {
        return AbsNotificationRenderer.B(this.f56445a, this.f56446b, this.f56447c);
    }
}
