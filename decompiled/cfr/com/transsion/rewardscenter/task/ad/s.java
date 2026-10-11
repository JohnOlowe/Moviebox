/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.AdTaskType;
import com.transsion.rewardscenter.task.ad.v;
import kotlin.jvm.internal.Intrinsics;

public final class s
extends BaseItemProvider {
    private final int e;
    private final int f;

    public s() {
        int n8;
        this.e = n8 = AdTaskType.TITLE.getValue();
        this.f = n8 = R$layout.member_task_title_item;
    }

    public int l() {
        return this.e;
    }

    public int m() {
        return this.f;
    }

    public BaseViewHolder r(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        Object object = LayoutInflater.from(view.getContext());
        int n9 = this.m();
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.e(view);
        object = new BaseViewHolder(view);
        return object;
    }

    public void y(BaseViewHolder baseViewHolder, v v8) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(v8, "item");
    }
}

