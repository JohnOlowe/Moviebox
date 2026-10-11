package com.transsion.rewardscenter.task.ad;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final BaseStageTaskAdHelper f59971e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f59972f;

    /* renamed from: g  reason: collision with root package name */
    private final int f59973g = AdTaskType.STAGE_AD.getValue();

    /* renamed from: h  reason: collision with root package name */
    private final int f59974h = R$layout.member_task_stage_item_layout;

    public r(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        this.f59971e = baseStageTaskAdHelper;
    }

    /* access modifiers changed from: private */
    public static final Unit A(r rVar, v vVar, v.c cVar) {
        Intrinsics.h(cVar, "it");
        rVar.B((v.c) vVar);
        return Unit.f74408a;
    }

    private final void B(v.c cVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "member_ad_task_stage");
        hashMap.put("ad_state", cVar.e().name());
        i.f61672a.p("MemberAdTask", hashMap);
    }

    private final void C() {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "member_ad_task_stage");
        i.f61672a.D("MemberAdTask", hashMap);
    }

    public int l() {
        return this.f59973g;
    }

    public int m() {
        return this.f59974h;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, v vVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(vVar, WebConstants.FIELD_ITEM);
        if (vVar instanceof v.c) {
            View view = baseViewHolder.itemView;
            Intrinsics.f(view, "null cannot be cast to non-null type com.transsion.rewardscenter.task.ad.StageTaskAdView");
            StageTaskAdView stageTaskAdView = (StageTaskAdView) view;
            stageTaskAdView.setAdHelper(this.f59971e);
            stageTaskAdView.setData((v.c) vVar);
            stageTaskAdView.setClickCallback(new q(this, vVar));
            if (!this.f59972f) {
                this.f59972f = true;
                C();
            }
        }
    }
}
