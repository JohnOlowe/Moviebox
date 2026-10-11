package com.transsion.mpush.core.fcm;

import android.app.Application;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f56391a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56392b;

    public /* synthetic */ e(Application application, String str) {
        this.f56391a = application;
        this.f56392b = str;
    }

    public final Object invoke(Object obj) {
        return FCMPushHelper.z(this.f56391a, this.f56392b, ((Boolean) obj).booleanValue());
    }
}
