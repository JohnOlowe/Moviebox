package com.transsion.rewardscenter.redeem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.f;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import nh.m;
import wp.a;

/* compiled from: source */
public final class LotteryItemProvider extends BaseItemProvider {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final a f59861e;

    public LotteryItemProvider(a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f59861e = aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit B(boolean z10, LotteryItemProvider lotteryItemProvider, e eVar, LotteryPrize lotteryPrize, View view) {
        Intrinsics.h(view, "it");
        if (!z10) {
            return Unit.f74408a;
        }
        if (!m.f34545a.e()) {
            String string = lotteryItemProvider.k().getString(R$string.no_network_toast);
            Intrinsics.g(string, "getString(...)");
            p.a(false, string);
            return Unit.f74408a;
        }
        e.a aVar = (e.a) eVar;
        if (aVar.a()) {
            RewardsCenterFragment rewardsCenterFragment = (RewardsCenterFragment) lotteryItemProvider.f59861e.a().get();
            if (rewardsCenterFragment != null) {
                rewardsCenterFragment.showLoading();
            }
            String activityId = lotteryPrize.getActivityId();
            if (activityId == null || k.d(lotteryItemProvider.f59861e.b(), (CoroutineContext) null, (CoroutineStart) null, new LotteryItemProvider$convert$1$1$1(activityId, lotteryItemProvider, (Continuation<? super LotteryItemProvider$convert$1$1$1>) null), 3, (Object) null) == null) {
                lotteryItemProvider.f59861e.c().o().n(Boolean.FALSE);
                String string2 = lotteryItemProvider.k().getString(com.transsion.rewardscenter.R$string.redeem_failed_tips);
                Intrinsics.g(string2, "getString(...)");
                p.a(false, string2);
                Unit unit = Unit.f74408a;
            }
        } else {
            a aVar2 = lotteryItemProvider.f59861e;
            f.c(aVar2, TopUpType.REDEEM, aVar2.c().l());
            Unit unit2 = Unit.f74408a;
        }
        lotteryItemProvider.C(aVar.a());
        return Unit.f74408a;
    }

    private final void C(boolean z10) {
        String str;
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "1";
        } else {
            str = "0";
        }
        hashMap.put("has_paid", str);
        hashMap.put(EventConstants.KEY_SOURCE, "lottery");
        q.a("redeem_rewards", hashMap);
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        int i11;
        boolean z10;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.a) {
            e.a aVar = (e.a) eVar;
            LotteryPrize b11 = aVar.b();
            baseViewHolder.setText(R$id.title, (CharSequence) b11.getPrizeName());
            baseViewHolder.setText(R$id.point, (CharSequence) "-" + b11.getPointCost());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.icon);
            f.a aVar2 = ej.f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar2.m(context).g(aVar.b().getPrizeUrl()).i(R$mipmap.ic_redeem_lottery).d(imageView);
            User w11 = this.f59861e.c().w();
            if (w11 != null) {
                i11 = w11.getPoint();
            } else {
                i11 = 0;
            }
            if (i11 >= b11.getPointCost()) {
                z10 = true;
            } else {
                z10 = false;
            }
            TextView textView = (TextView) baseViewHolder.getView(R$id.action);
            if (z10) {
                textView.setEnabled(true);
                textView.setBackgroundResource(R$mipmap.ic_redeem_btn_bg_orange);
                textView.setBackgroundTintList((ColorStateList) null);
                textView.setTextColor(k().getColor(R$color.white));
            } else {
                textView.setEnabled(false);
                textView.setBackgroundResource(R$drawable.shape_r6_tint);
                textView.setBackgroundTintList(ColorStateList.valueOf(k().getColor(com.transsion.rewardscenter.R$color.redeem_disable_bg)));
                textView.setTextColor(k().getColor(R$color.white_80));
            }
            c.c(textView, 0, new a(z10, this, eVar, b11), 1, (Object) null);
        }
    }

    public int l() {
        return RedeemType.LOTTERY.getValue();
    }

    public int m() {
        return R$layout.redeem_lottery_item;
    }
}
