package com.transsion.rewardscenter.task.ad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class s extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f59975e = AdTaskType.TITLE.getValue();

    /* renamed from: f  reason: collision with root package name */
    private final int f59976f = R$layout.member_task_title_item;

    public int l() {
        return this.f59975e;
    }

    public int m() {
        return this.f59976f;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(m(), viewGroup, false);
        Intrinsics.e(inflate);
        return new BaseViewHolder(inflate);
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, v vVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(vVar, WebConstants.FIELD_ITEM);
    }
}
