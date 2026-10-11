package com.transsion.mpush.core.renderer;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsNotificationRenderer f56448a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f56449b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f56450c;

    public /* synthetic */ b(AbsNotificationRenderer absNotificationRenderer, Context context, String str) {
        this.f56448a = absNotificationRenderer;
        this.f56449b = context;
        this.f56450c = str;
    }

    public final Object invoke() {
        return AbsNotificationRenderer.G(this.f56448a, this.f56449b, this.f56450c);
    }
}
