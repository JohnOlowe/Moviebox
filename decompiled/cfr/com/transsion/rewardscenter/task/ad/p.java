/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.AdTaskType;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.n;
import com.transsion.rewardscenter.task.ad.o;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$b;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class p
extends BaseItemProvider {
    private final MemberTaskAdHelper e;
    private boolean f;
    private final int g;
    private final int h;

    public p(MemberTaskAdHelper memberTaskAdHelper) {
        int n8;
        this.e = memberTaskAdHelper;
        this.g = n8 = AdTaskType.REWARD_AD.getValue();
        this.h = n8 = R$layout.member_task_reward_layout;
    }

    private static final void B(p object, View object2) {
        boolean bl = true;
        ((p)object).D(bl);
        object = ((p)object).e;
        if (object != null) {
            object2 = new o();
            ((MemberTaskAdHelper)object).Y((Function1)object2);
        }
    }

    private static final Unit C(boolean bl) {
        return Unit.a;
    }

    private final void D(boolean bl) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "member_ad_task_reward";
        hashMap.put("module_name", string2);
        String string3 = "MemberAdTask";
        if (bl) {
            i i8 = i.a;
            i8.p(string3, hashMap);
        } else {
            i i9 = i.a;
            i9.D(string3, hashMap);
        }
    }

    static /* synthetic */ void E(p p8, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        p8.D(bl);
    }

    public static /* synthetic */ Unit y(boolean bl) {
        return p.C(bl);
    }

    public static /* synthetic */ void z(p p8, View view) {
        p.B(p8, view);
    }

    public void A(BaseViewHolder object, v object2) {
        int n8;
        Intrinsics.h(object, "helper");
        String string2 = "item";
        Intrinsics.h(object2, string2);
        int n9 = object2 instanceof v$b;
        if (n9 == 0) {
            return;
        }
        object = ((RecyclerView$b0)object).itemView;
        n9 = R$id.reward_action;
        if ((object = ((View)object).findViewById(n9)) != null) {
            object2 = new n(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((n8 = this.f) == 0) {
            n8 = 1;
            this.f = n8;
            n9 = 0;
            object2 = null;
            string2 = null;
            p.E(this, false, n8, null);
        }
    }

    public int l() {
        return this.g;
    }

    public int m() {
        return this.h;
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
}

