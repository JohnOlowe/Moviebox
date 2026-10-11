/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.c;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider$startClaim$1;
import com.transsion.rewardscenter.task.member.a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.MemberTaskItem;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public abstract class BaseTaskCommonProvider
extends BaseItemProvider {
    private final wp.a e;
    private final int f;
    private boolean g;

    public BaseTaskCommonProvider(wp.a a9) {
        Intrinsics.h(a9, "config");
        this.e = a9;
        this.f = 1;
    }

    private static final void A(BaseTaskCommonProvider baseTaskCommonProvider, MemberTaskItem memberTaskItem, View view) {
        Object object = c.a;
        int n8 = R$id.member_item_task_button;
        long l8 = 2000L;
        boolean bl = ((c)object).a(n8, l8);
        if (bl) {
            return;
        }
        bl = baseTaskCommonProvider.F(memberTaskItem);
        if (bl) {
            baseTaskCommonProvider.J(memberTaskItem);
        } else {
            object = "null cannot be cast to non-null type android.widget.TextView";
            Intrinsics.f(view, (String)object);
            view = (TextView)view;
            baseTaskCommonProvider.K((TextView)view, memberTaskItem);
        }
        baseTaskCommonProvider.I(memberTaskItem);
    }

    private final int C() {
        Locale locale = Locale.getDefault();
        String string2 = "getDefault(...)";
        Intrinsics.g(locale, string2);
        int n8 = TextUtils.getLayoutDirectionFromLocale(locale);
        int n9 = 1;
        n8 = n8 == n9 ? 0x800005 : 0x800003;
        return n8;
    }

    private final void H(MemberTaskItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "task_browse";
        hashMap.put("event_type", string2);
        String string3 = ((MemberTaskItem)object).getTaskId();
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("taskId", string3);
        string3 = String.valueOf(((MemberTaskItem)object).getTaskSubType());
        hashMap.put("taskSubType", string3);
        string3 = String.valueOf(((MemberTaskItem)object).getRewardType());
        hashMap.put("rewardType", string3);
        object = String.valueOf(((MemberTaskItem)object).getRewardAmount());
        hashMap.put("rewardAmount", object);
        object = String.valueOf(this.g);
        hashMap.put("showClaim", object);
        com.transsion.baselib.helper.a.a.a("rewards_center", hashMap);
    }

    private final void I(MemberTaskItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "task_click";
        hashMap.put("event_type", string2);
        String string3 = ((MemberTaskItem)object).getTaskId();
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("taskId", string3);
        string3 = String.valueOf(((MemberTaskItem)object).getTaskSubType());
        hashMap.put("taskSubType", string3);
        string3 = String.valueOf(((MemberTaskItem)object).getRewardType());
        hashMap.put("rewardType", string3);
        object = String.valueOf(((MemberTaskItem)object).getRewardAmount());
        hashMap.put("rewardAmount", object);
        object = String.valueOf(this.g);
        hashMap.put("showClaim", object);
        com.transsion.baselib.helper.a.a.b("rewards_center", hashMap);
    }

    private final void J(MemberTaskItem memberTaskItem) {
        RewardsCenterFragment rewardsCenterFragment = (RewardsCenterFragment)this.e.a().get();
        if (rewardsCenterFragment != null) {
            rewardsCenterFragment.showLoading();
        }
        n0 n02 = this.e.b();
        BaseTaskCommonProvider$startClaim$1 baseTaskCommonProvider$startClaim$1 = new BaseTaskCommonProvider$startClaim$1(memberTaskItem, this, null);
        i.d(n02, null, null, baseTaskCommonProvider$startClaim$1, 3, null);
    }

    public static /* synthetic */ void y(BaseTaskCommonProvider baseTaskCommonProvider, MemberTaskItem memberTaskItem, View view) {
        BaseTaskCommonProvider.A(baseTaskCommonProvider, memberTaskItem, view);
    }

    protected final wp.a B() {
        return this.e;
    }

    public String D(MemberTaskItem object) {
        String string2 = "item";
        Intrinsics.h(object, string2);
        object = ((MemberTaskItem)object).getTitle();
        if (object == null) {
            object = "";
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void E(TextView textView, MemberTaskItem object) {
        float f9;
        int n8;
        int n9;
        Intrinsics.h(textView, "button");
        Intrinsics.h(object, "item");
        this.g = n9 = this.F((MemberTaskItem)object);
        Integer n10 = ((MemberTaskItem)object).getStatus();
        if (n10 != null) {
            n9 = n10;
            n8 = 3;
            f9 = 4.2E-45f;
            if (n9 == n8) {
                object = this.k();
                n9 = R$string.claimed;
                object = ((Context)object).getString(n9);
                textView.setText((CharSequence)object);
                object = null;
                textView.setEnabled(false);
                float f10 = 0.5f;
                textView.setAlpha(f10);
                return;
            }
        }
        n9 = this.g ? 1 : 0;
        n8 = 1065353216;
        f9 = 1.0f;
        boolean bl = true;
        if (n9 != 0) {
            object = textView.getContext();
            n9 = R$string.claim;
            object = ((Context)object).getString(n9);
            textView.setText((CharSequence)object);
            textView.setEnabled(bl);
            textView.setAlpha(f9);
            return;
        }
        object = ((MemberTaskItem)object).getButtonName();
        textView.setText((CharSequence)object);
        textView.setEnabled(bl);
        textView.setAlpha(f9);
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        return false;
    }

    public void G() {
    }

    public abstract void K(TextView var1, MemberTaskItem var2);

    public int m() {
        return R$layout.item_task_common;
    }

    public void z(BaseViewHolder object, MemberTaskItem memberTaskItem) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(memberTaskItem, "item");
        int n9 = R$id.icon;
        Object object2 = (ImageView)((BaseViewHolder)object).getView(n9);
        Object object3 = ej.f.a;
        Object object4 = ((View)object2).getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object4, string2);
        object3 = ((f$a)object3).m((Context)object4);
        object4 = memberTaskItem.getIcon();
        object3 = ((f$b)object3).g((String)object4);
        int n10 = R$mipmap.ic_earn_points;
        ((f$b)object3).i(n10).d((ImageView)object2);
        n9 = R$id.member_item_task_points_icon;
        object3 = memberTaskItem.getRewardType();
        n10 = this.f;
        n8 = object3 != null && (n8 = ((Integer)object3).intValue()) == n10 ? R$mipmap.ic_member_small : R$mipmap.ic_points;
        ((BaseViewHolder)object).setImageResource(n9, n8);
        n9 = R$id.member_item_task_points_text;
        object3 = memberTaskItem.getRewardAmount();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("+");
        ((StringBuilder)object4).append(object3);
        ((StringBuilder)object4).append(" points");
        object3 = ((StringBuilder)object4).toString();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
        n9 = R$id.member_item_task_title;
        object2 = (TextView)((BaseViewHolder)object).getView(n9);
        object3 = this.D(memberTaskItem);
        ((TextView)object2).setText((CharSequence)object3);
        n8 = this.C();
        ((TextView)object2).setGravity(n8);
        n9 = R$id.member_item_task_button;
        object = (TextView)((BaseViewHolder)object).getView(n9);
        this.E((TextView)object, memberTaskItem);
        object2 = new a(this, memberTaskItem);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.H(memberTaskItem);
    }
}

