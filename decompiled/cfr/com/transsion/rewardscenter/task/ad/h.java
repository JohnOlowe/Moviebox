/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.MemberTaskAdView;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ MemberTaskAdView a;

    public /* synthetic */ h(MemberTaskAdView memberTaskAdView) {
        this.a = memberTaskAdView;
    }

    public final Object invoke(Object object) {
        MemberTaskAdView memberTaskAdView = this.a;
        object = (List)object;
        return MemberTaskAdView.i(memberTaskAdView, (List)object);
    }
}

