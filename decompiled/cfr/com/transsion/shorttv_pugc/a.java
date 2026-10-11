/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import ao.e;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import kotlin.jvm.internal.Intrinsics;

public abstract class a {
    public static final e a(ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        e e9;
        Intrinsics.h(shorttvModel$UGCVideo, "<this>");
        String string2 = shorttvModel$UGCVideo.getPlayUrl();
        Object object = shorttvModel$UGCVideo.getPlayUrl();
        if (object == null) {
            object = "";
        }
        String string3 = object;
        int n8 = shorttvModel$UGCVideo.videoUGCPosition();
        object = e9;
        e9 = new e(string2, string3, n8, null, null, 24, null);
        return e9;
    }
}

