package com.transsion.rewardscenter.task.ad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class p extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final MemberTaskAdHelper f59965e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f59966f;

    /* renamed from: g  reason: collision with root package name */
    private final int f59967g = AdTaskType.REWARD_AD.getValue();

    /* renamed from: h  reason: collision with root package name */
    private final int f59968h = R$layout.member_task_reward_layout;

    public p(MemberTaskAdHelper memberTaskAdHelper) {
        this.f59965e = memberTaskAdHelper;
    }

    /* access modifiers changed from: private */
    public static final void B(p pVar, View view) {
        pVar.D(true);
        MemberTaskAdHelper memberTaskAdHelper = pVar.f59965e;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.Y(new o());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C(boolean z10) {
        return Unit.f74408a;
    }

    private final void D(boolean z10) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "member_ad_task_reward");
        if (z10) {
            i.f61672a.p("MemberAdTask", hashMap);
        } else {
            i.f61672a.D("MemberAdTask", hashMap);
        }
    }

    static /* synthetic */ void E(p pVar, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        pVar.D(z10);
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, v vVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(vVar, WebConstants.FIELD_ITEM);
        if (vVar instanceof v.b) {
            View findViewById = baseViewHolder.itemView.findViewById(R$id.reward_action);
            if (findViewById != null) {
                findViewById.setOnClickListener(new n(this));
            }
            if (!this.f59966f) {
                this.f59966f = true;
                E(this, false, 1, (Object) null);
            }
        }
    }

    public int l() {
        return this.f59967g;
    }

    public int m() {
        return this.f59968h;
    }

    public BaseViewHolder r(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(m(), viewGroup, false);
        Intrinsics.e(inflate);
        return new BaseViewHolder(inflate);
    }
}
