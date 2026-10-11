/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.AdTaskType;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.StageTaskAdView;
import com.transsion.rewardscenter.task.ad.q;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$c;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class r
extends BaseItemProvider {
    private final BaseStageTaskAdHelper e;
    private boolean f;
    private final int g;
    private final int h;

    public r(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        int n8;
        this.e = baseStageTaskAdHelper;
        this.g = n8 = AdTaskType.STAGE_AD.getValue();
        this.h = n8 = R$layout.member_task_stage_item_layout;
    }

    private static final Unit A(r r8, v v8, v$c v$c) {
        Intrinsics.h(v$c, "it");
        v8 = (v$c)v8;
        r8.B((v$c)v8);
        return Unit.a;
    }

    private final void B(v$c object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", "member_ad_task_stage");
        object = ((v$c)object).e().name();
        hashMap.put("ad_state", object);
        i.a.p("MemberAdTask", hashMap);
    }

    private final void C() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "member_ad_task_stage");
        i.a.D("MemberAdTask", hashMap);
    }

    public static /* synthetic */ Unit y(r r8, v v8, v$c v$c) {
        return r.A(r8, v8, v$c);
    }

    public int l() {
        return this.g;
    }

    public int m() {
        return this.h;
    }

    public void z(BaseViewHolder object, v v8) {
        Intrinsics.h(object, "helper");
        Object object2 = "item";
        Intrinsics.h(v8, (String)object2);
        boolean bl = v8 instanceof v$c;
        if (!bl) {
            return;
        }
        object = ((RecyclerView$b0)object).itemView;
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.rewardscenter.task.ad.StageTaskAdView");
        object = (StageTaskAdView)object;
        object2 = this.e;
        ((StageTaskAdView)object).setAdHelper((BaseStageTaskAdHelper)object2);
        object2 = v8;
        object2 = (v$c)v8;
        ((StageTaskAdView)object).setData((v$c)object2);
        object2 = new q(this, v8);
        ((StageTaskAdView)object).setClickCallback((Function1)object2);
        boolean bl2 = this.f;
        if (!bl2) {
            this.f = bl2 = true;
            this.C();
        }
    }
}

