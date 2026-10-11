package com.transsion.mpush.core.fcm;

import android.app.Application;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f56389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56390b;

    public /* synthetic */ d(Application application, String str) {
        this.f56389a = application;
        this.f56390b = str;
    }

    public final Object invoke(Object obj) {
        return FCMPushHelper.y(this.f56389a, this.f56390b, ((Boolean) obj).booleanValue());
    }
}
