/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.view.View;
import com.transsion.rewardscenter.task.ad.StageTaskAdView;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ StageTaskAdView a;

    public /* synthetic */ a0(StageTaskAdView stageTaskAdView) {
        this.a = stageTaskAdView;
    }

    public final Object invoke(Object object) {
        StageTaskAdView stageTaskAdView = this.a;
        object = (View)object;
        return StageTaskAdView.m(stageTaskAdView, (View)object);
    }
}

