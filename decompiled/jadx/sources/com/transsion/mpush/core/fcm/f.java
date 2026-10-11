package com.transsion.mpush.core.fcm;

import android.app.Application;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f56393a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56394b;

    public /* synthetic */ f(Application application, String str) {
        this.f56393a = application;
        this.f56394b = str;
    }

    public final Object invoke(Object obj) {
        return FCMPushHelper.A(this.f56393a, this.f56394b, ((Boolean) obj).booleanValue());
    }
}
