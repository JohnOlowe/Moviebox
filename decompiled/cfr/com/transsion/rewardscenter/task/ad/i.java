/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.MemberTaskAdView;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ MemberTaskAdView a;

    public /* synthetic */ i(MemberTaskAdView memberTaskAdView) {
        this.a = memberTaskAdView;
    }

    public final Object invoke(Object object) {
        MemberTaskAdView memberTaskAdView = this.a;
        object = (List)object;
        return MemberTaskAdView.j(memberTaskAdView, (List)object);
    }
}

