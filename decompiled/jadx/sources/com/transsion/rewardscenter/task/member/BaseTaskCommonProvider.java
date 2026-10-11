package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.config.utils.XLogUtil;
import com.transsion.baseui.util.c;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import wp.a;

/* compiled from: source */
public abstract class BaseTaskCommonProvider extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final a f60044e;

    /* renamed from: f  reason: collision with root package name */
    private final int f60045f = 1;

    /* renamed from: g  reason: collision with root package name */
    private boolean f60046g;

    public BaseTaskCommonProvider(a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f60044e = aVar;
    }

    /* access modifiers changed from: private */
    public static final void A(BaseTaskCommonProvider baseTaskCommonProvider, MemberTaskItem memberTaskItem, View view) {
        if (!c.f52699a.a(R$id.member_item_task_button, 2000)) {
            if (baseTaskCommonProvider.F(memberTaskItem)) {
                baseTaskCommonProvider.J(memberTaskItem);
            } else {
                Intrinsics.f(view, "null cannot be cast to non-null type android.widget.TextView");
                baseTaskCommonProvider.K((TextView) view, memberTaskItem);
            }
            baseTaskCommonProvider.I(memberTaskItem);
        }
    }

    private final int C() {
        Locale locale = Locale.getDefault();
        Intrinsics.g(locale, "getDefault(...)");
        if (TextUtils.getLayoutDirectionFromLocale(locale) == 1) {
            return GravityCompat.END;
        }
        return GravityCompat.START;
    }

    private final void H(MemberTaskItem memberTaskItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "task_browse");
        String taskId = memberTaskItem.getTaskId();
        if (taskId == null) {
            taskId = "";
        }
        hashMap.put("taskId", taskId);
        hashMap.put("taskSubType", String.valueOf(memberTaskItem.getTaskSubType()));
        hashMap.put("rewardType", String.valueOf(memberTaskItem.getRewardType()));
        hashMap.put("rewardAmount", String.valueOf(memberTaskItem.getRewardAmount()));
        hashMap.put("showClaim", String.valueOf(this.f60046g));
        com.transsion.baselib.helper.a.f52514a.a("rewards_center", hashMap);
    }

    private final void I(MemberTaskItem memberTaskItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "task_click");
        String taskId = memberTaskItem.getTaskId();
        if (taskId == null) {
            taskId = "";
        }
        hashMap.put("taskId", taskId);
        hashMap.put("taskSubType", String.valueOf(memberTaskItem.getTaskSubType()));
        hashMap.put("rewardType", String.valueOf(memberTaskItem.getRewardType()));
        hashMap.put("rewardAmount", String.valueOf(memberTaskItem.getRewardAmount()));
        hashMap.put("showClaim", String.valueOf(this.f60046g));
        com.transsion.baselib.helper.a.f52514a.b("rewards_center", hashMap);
    }

    private final void J(MemberTaskItem memberTaskItem) {
        RewardsCenterFragment rewardsCenterFragment = (RewardsCenterFragment) this.f60044e.a().get();
        if (rewardsCenterFragment != null) {
            rewardsCenterFragment.showLoading();
        }
        t1 unused = k.d(this.f60044e.b(), (CoroutineContext) null, (CoroutineStart) null, new BaseTaskCommonProvider$startClaim$1(memberTaskItem, this, (Continuation<? super BaseTaskCommonProvider$startClaim$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final a B() {
        return this.f60044e;
    }

    public String D(MemberTaskItem memberTaskItem) {
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        String title = memberTaskItem.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public void E(TextView textView, MemberTaskItem memberTaskItem) {
        Intrinsics.h(textView, "button");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        this.f60046g = F(memberTaskItem);
        Integer status = memberTaskItem.getStatus();
        if (status != null && status.intValue() == 3) {
            textView.setText(k().getString(R$string.claimed));
            textView.setEnabled(false);
            textView.setAlpha(0.5f);
        } else if (this.f60046g) {
            textView.setText(textView.getContext().getString(R$string.claim));
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
        } else {
            textView.setText(memberTaskItem.getButtonName());
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
        }
    }

    public boolean F(MemberTaskItem memberTaskItem) {
        return false;
    }

    public abstract void K(TextView textView, MemberTaskItem memberTaskItem);

    public int m() {
        return R$layout.item_task_common;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, MemberTaskItem memberTaskItem) {
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.icon);
        f.a aVar = f.f61182a;
        Context context = imageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        aVar.m(context).g(memberTaskItem.getIcon()).i(R$mipmap.ic_earn_points).d(imageView);
        int i12 = R$id.member_item_task_points_icon;
        Integer rewardType = memberTaskItem.getRewardType();
        int i13 = this.f60045f;
        if (rewardType != null && rewardType.intValue() == i13) {
            i11 = R$mipmap.ic_member_small;
        } else {
            i11 = R$mipmap.ic_points;
        }
        baseViewHolder.setImageResource(i12, i11);
        int i14 = R$id.member_item_task_points_text;
        Integer rewardAmount = memberTaskItem.getRewardAmount();
        baseViewHolder.setText(i14, (CharSequence) "+" + rewardAmount + " points");
        TextView textView = (TextView) baseViewHolder.getView(R$id.member_item_task_title);
        textView.setText(D(memberTaskItem));
        textView.setGravity(C());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.member_item_task_button);
        E(textView2, memberTaskItem);
        textView2.setOnClickListener(new a(this, memberTaskItem));
        H(memberTaskItem);
    }

    public void G() {
    }
}
