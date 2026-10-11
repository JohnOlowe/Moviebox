/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.home.adapter.trending.provider.h;
import com.transsion.home.bean.OperateItem;
import kotlin.jvm.functions.Function0;

public final class f
implements Function0 {
    public final /* synthetic */ h a;
    public final /* synthetic */ OperateItem b;
    public final /* synthetic */ MemberGuideBannerView c;

    public /* synthetic */ f(h h9, OperateItem operateItem, MemberGuideBannerView memberGuideBannerView) {
        this.a = h9;
        this.b = operateItem;
        this.c = memberGuideBannerView;
    }

    public final Object invoke() {
        h h9 = this.a;
        OperateItem operateItem = this.b;
        MemberGuideBannerView memberGuideBannerView = this.c;
        return h.y(h9, operateItem, memberGuideBannerView);
    }
}

