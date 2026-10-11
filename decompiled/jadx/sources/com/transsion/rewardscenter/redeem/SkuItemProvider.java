package com.transsion.rewardscenter.redeem;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.config.utils.XLogUtil;
import com.cloud.hisavana.sdk.common.util.n0;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.utils.f;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import com.transsion.web.api.WebConstants;
import java.math.BigDecimal;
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
public final class SkuItemProvider extends BaseItemProvider {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final a f59864e;

    public SkuItemProvider(a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f59864e = aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit B(boolean z10, SkuItemProvider skuItemProvider, e eVar, SkuPoint skuPoint, View view) {
        String str;
        Intrinsics.h(view, "it");
        if (!z10) {
            return Unit.f74408a;
        }
        if (!m.f34545a.e()) {
            String string = skuItemProvider.k().getString(R$string.no_network_toast);
            Intrinsics.g(string, "getString(...)");
            p.a(false, string);
            return Unit.f74408a;
        }
        Lottery lottery = (Lottery) skuItemProvider.f59864e.c().p().f();
        if (lottery != null) {
            str = lottery.getActivityId();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "0") || ((e.b) eVar).a()) {
            skuItemProvider.C(skuPoint);
        } else {
            a aVar = skuItemProvider.f59864e;
            f.c(aVar, TopUpType.REDEEM, aVar.c().l());
        }
        skuItemProvider.D(((e.b) eVar).a());
        return Unit.f74408a;
    }

    private final void C(SkuPoint skuPoint) {
        String skuId = skuPoint.getSkuId();
        if (skuId == null || k.d(this.f59864e.b(), (CoroutineContext) null, (CoroutineStart) null, new SkuItemProvider$redeem$1$1(this, skuId, (Continuation<? super SkuItemProvider$redeem$1$1>) null), 3, (Object) null) == null) {
            String string = k().getString(com.transsion.rewardscenter.R$string.redeem_failed_tips);
            Intrinsics.g(string, "getString(...)");
            p.a(false, string);
            Unit unit = Unit.f74408a;
        }
    }

    private final void D(boolean z10) {
        String str;
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "1";
        } else {
            str = "0";
        }
        hashMap.put("has_paid", str);
        hashMap.put(EventConstants.KEY_SOURCE, "sku");
        q.a("redeem_rewards", hashMap);
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        int i11;
        boolean z10;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.b) {
            SkuPoint b11 = ((e.b) eVar).b();
            baseViewHolder.setText(R$id.title, (CharSequence) b11.getDescription());
            baseViewHolder.setText(R$id.point, (CharSequence) "-" + n0.a(new BigDecimal(String.valueOf(b11.getPrice()))).toPlainString());
            User w11 = this.f59864e.c().w();
            if (w11 != null) {
                i11 = w11.getPoint();
            } else {
                i11 = 0;
            }
            if (((double) i11) >= b11.getPrice()) {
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
            c.c(textView, 0, new f(z10, this, eVar, b11), 1, (Object) null);
        }
    }

    public int l() {
        return RedeemType.SKU.getValue();
    }

    public int m() {
        return R$layout.redeem_sku_item;
    }
}
