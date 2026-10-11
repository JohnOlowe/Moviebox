/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvDetailListFragment$c
extends DiffUtil$e {
    ShortTvDetailListFragment$c() {
    }

    public boolean a(ShorttvModel$UGCVideo shorttvModel$UGCVideo, ShorttvModel$UGCVideo shorttvModel$UGCVideo2) {
        Intrinsics.h(shorttvModel$UGCVideo, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(shorttvModel$UGCVideo2, string2);
        int n8 = shorttvModel$UGCVideo.getEp();
        int n9 = shorttvModel$UGCVideo2.getEp();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            shorttvModel$UGCVideo = null;
        }
        return n8;
    }

    public boolean b(ShorttvModel$UGCVideo shorttvModel$UGCVideo, ShorttvModel$UGCVideo shorttvModel$UGCVideo2) {
        Intrinsics.h(shorttvModel$UGCVideo, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(shorttvModel$UGCVideo2, string2);
        int n8 = shorttvModel$UGCVideo.getEp();
        int n9 = shorttvModel$UGCVideo2.getEp();
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            shorttvModel$UGCVideo = null;
        }
        return n8;
    }
}

