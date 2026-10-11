/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import com.transsion.mpush.core.fcm.FCMPushHelper;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ FCMPushHelper a;

    public /* synthetic */ b(FCMPushHelper fCMPushHelper) {
        this.a = fCMPushHelper;
    }

    public final Object invoke(Object object) {
        FCMPushHelper fCMPushHelper = this.a;
        object = (String)object;
        return FCMPushHelper.g(fCMPushHelper, (String)object);
    }
}

