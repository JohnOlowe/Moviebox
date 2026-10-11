/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import android.app.Application;
import com.transsion.mpush.core.fcm.FCMPushHelper;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ Application a;
    public final /* synthetic */ String b;

    public /* synthetic */ e(Application application, String string2) {
        this.a = application;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        Application application = this.a;
        String string2 = this.b;
        boolean bl = (Boolean)object;
        return FCMPushHelper.e(application, string2, bl);
    }
}

