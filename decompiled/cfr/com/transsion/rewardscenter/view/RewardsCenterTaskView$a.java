/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.view;

import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.view.RewardsCenterTaskView;
import java.lang.ref.Reference;
import wp.a;

public final class RewardsCenterTaskView$a
implements BaseStageTaskAdHelper$a {
    final /* synthetic */ RewardsCenterTaskView a;

    RewardsCenterTaskView$a(RewardsCenterTaskView rewardsCenterTaskView) {
        this.a = rewardsCenterTaskView;
    }

    public void a(Integer object) {
        if (object != null) {
            Object object2 = this.a;
            int n8 = ((Number)object).intValue();
            if ((object2 = RewardsCenterTaskView.access$getCtxConfig$p((RewardsCenterTaskView)object2)) != null && (object2 = ((a)object2).c()) != null) {
                ((RewardsCenterModel)object2).C(n8);
            }
        }
        if ((object = RewardsCenterTaskView.access$getCtxConfig$p(this.a)) != null && (object = ((a)object).a()) != null && (object = (RewardsCenterFragment)((Reference)object).get()) != null) {
            ((RewardsCenterFragment)object).V0();
        }
    }

    public void b() {
        Object object = RewardsCenterTaskView.access$getCtxConfig$p(this.a);
        if (object != null && (object = ((a)object).a()) != null && (object = (RewardsCenterFragment)((Reference)object).get()) != null) {
            ((RewardsCenterFragment)object).V0();
        }
    }

    public void start() {
        Object object = RewardsCenterTaskView.access$getCtxConfig$p(this.a);
        if (object != null && (object = ((a)object).a()) != null && (object = (RewardsCenterFragment)((Reference)object).get()) != null) {
            ((RewardsCenterFragment)object).showLoading();
        }
    }
}

