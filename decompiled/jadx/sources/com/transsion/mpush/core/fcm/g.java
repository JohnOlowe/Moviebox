package com.transsion.mpush.core.fcm;

import android.app.Application;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Application f56395a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f56396b;

    public /* synthetic */ g(Application application, String str) {
        this.f56395a = application;
        this.f56396b = str;
    }

    public final Object invoke(Object obj) {
        return FCMPushHelper.B(this.f56395a, this.f56396b, ((Boolean) obj).booleanValue());
    }
}
