/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import android.content.Context;
import com.transsion.ad.bidding.base.r;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends r {
    public d(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public Integer c() {
        return R$id.adChoicesView;
    }

    public Integer h() {
        return R$id.store_mark_view;
    }

    public Integer i() {
        return R$id.adIcon;
    }

    public Integer l() {
        return null;
    }

    public Integer m() {
        return R$id.native_ad_body;
    }

    public Integer s() {
        return R$id.native_ad_icon;
    }

    public int t() {
        return R$layout.treasure_ad_native_layout;
    }

    public Integer v() {
        return R$id.coverview;
    }

    public Integer z() {
        return R$id.native_ad_title;
    }
}

