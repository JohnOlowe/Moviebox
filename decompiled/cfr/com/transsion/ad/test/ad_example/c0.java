/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.r;
import kotlin.jvm.internal.Intrinsics;

public final class c0
extends r {
    public c0(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public Integer A() {
        return R$id.flVolumeContainer;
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
        return R$id.call_to_action;
    }

    public Integer m() {
        return R$id.native_ad_body;
    }

    public Integer s() {
        return R$id.native_ad_icon;
    }

    public int t() {
        return R$layout.test_ad_native_layout;
    }

    public Integer v() {
        return R$id.coverview;
    }

    public Integer z() {
        return R$id.native_ad_title;
    }
}

