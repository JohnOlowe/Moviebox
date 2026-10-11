/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import android.content.Context;
import com.transsion.ad.bidding.base.r;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends r {
    public f(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public Integer c() {
        return R$id.ad_choices_view;
    }

    public Integer h() {
        return R$id.store_mark_view;
    }

    public Integer i() {
        return R$id.ad_tag_view;
    }

    public Integer k() {
        return R$id.ad_blur_view;
    }

    public Integer l() {
        return null;
    }

    public Integer m() {
        return null;
    }

    public Integer s() {
        return null;
    }

    public int t() {
        return R$layout.shorttv_player_ad_overlay_layout;
    }

    public Integer v() {
        return R$id.ad_media_view;
    }

    public Integer z() {
        return null;
    }
}

