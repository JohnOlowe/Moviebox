/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.view.View;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenterapi.MemberTaskItem;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ BaseTaskCommonProvider a;
    public final /* synthetic */ MemberTaskItem b;

    public /* synthetic */ a(BaseTaskCommonProvider baseTaskCommonProvider, MemberTaskItem memberTaskItem) {
        this.a = baseTaskCommonProvider;
        this.b = memberTaskItem;
    }

    public final void onClick(View view) {
        BaseTaskCommonProvider baseTaskCommonProvider = this.a;
        MemberTaskItem memberTaskItem = this.b;
        BaseTaskCommonProvider.y(baseTaskCommonProvider, memberTaskItem, view);
    }
}

