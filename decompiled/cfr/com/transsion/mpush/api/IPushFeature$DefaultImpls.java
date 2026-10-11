/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import com.transsion.mpush.api.IPushFeature;
import kotlin.jvm.internal.Intrinsics;

public final class IPushFeature$DefaultImpls {
    public static void destroy(IPushFeature iPushFeature) {
    }

    public static void onMessageReceive(IPushFeature iPushFeature, String string2, Object object) {
        Intrinsics.h(string2, "msgId");
    }

    public static boolean refreshMessage(IPushFeature iPushFeature, Object object) {
        Intrinsics.h(object, "message");
        return false;
    }
}

