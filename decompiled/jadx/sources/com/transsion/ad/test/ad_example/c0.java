package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.r;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c0 extends r {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    public Integer A() {
        return Integer.valueOf(R$id.flVolumeContainer);
    }

    public Integer c() {
        return Integer.valueOf(R$id.adChoicesView);
    }

    public Integer h() {
        return Integer.valueOf(R$id.store_mark_view);
    }

    public Integer i() {
        return Integer.valueOf(R$id.adIcon);
    }

    public Integer l() {
        return Integer.valueOf(R$id.call_to_action);
    }

    public Integer m() {
        return Integer.valueOf(R$id.native_ad_body);
    }

    public Integer s() {
        return Integer.valueOf(R$id.native_ad_icon);
    }

    public int t() {
        return R$layout.test_ad_native_layout;
    }

    public Integer v() {
        return Integer.valueOf(R$id.coverview);
    }

    public Integer z() {
        return Integer.valueOf(R$id.native_ad_title);
    }
}
