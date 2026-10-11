/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.redeem.RedeemType;
import com.transsion.rewardscenter.redeem.SkuItemProvider$redeem$1$1;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.redeem.e$b;
import com.transsion.rewardscenter.redeem.f;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import java.math.BigDecimal;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import nh.m;
import wp.a;

public final class SkuItemProvider
extends BaseItemProvider {
    private final a e;

    public SkuItemProvider(a a9) {
        Intrinsics.h(a9, "config");
        this.e = a9;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit B(boolean var0, SkuItemProvider var1_1, e var2_2, SkuPoint var3_3, View var4_4) {
        var5_5 = "it";
        Intrinsics.h(var4_4, var5_5);
        if (!var0) {
            return Unit.a;
        }
        var6_6 = m.a;
        var0 = var6_6.e();
        if (!var0) {
            var6_6 = var1_1.k();
            var7_7 = com.tn.lib.widget.R$string.no_network_toast;
            var6_6 = var6_6.getString(var7_7);
            Intrinsics.g(var6_6, "getString(...)");
            p.a(false, (String)var6_6);
            return Unit.a;
        }
        var6_6 = (Lottery)var1_1.e.c().p().f();
        if (var6_6 != null) {
            var6_6 = var6_6.getActivityId();
        } else {
            var0 = false;
            var6_6 = null;
        }
        var4_4 = "0";
        var0 = Intrinsics.c(var6_6, var4_4);
        if (var0) ** GOTO lbl-1000
        var6_6 = var2_2;
        var6_6 = (e$b)var2_2;
        var0 = var6_6.a();
        if (!var0) {
            var6_6 = var1_1.e;
            var3_3 /* !! */  = TopUpType.REDEEM;
            var4_4 = var6_6.c().l();
            com.transsion.rewardscenter.utils.f.c((a)var6_6, (TopUpType)var3_3 /* !! */ , (SkuPoint)var4_4);
        } else lbl-1000:
        // 2 sources

        {
            var1_1.C(var3_3 /* !! */ );
        }
        var0 = ((e$b)var2_2).a();
        var1_1.D(var0);
        return Unit.a;
    }

    private final void C(SkuPoint object) {
        block3: {
            int n8;
            block2: {
                if ((object = ((SkuPoint)object).getSkuId()) == null) break block2;
                kotlinx.coroutines.n0 n02 = this.e.b();
                n8 = 0;
                SkuItemProvider$redeem$1$1 skuItemProvider$redeem$1$1 = new SkuItemProvider$redeem$1$1(this, (String)object, null);
                int n9 = 3;
                if ((object = i.d(n02, null, null, skuItemProvider$redeem$1$1, n9, null)) != null) break block3;
            }
            object = this.k();
            n8 = R$string.redeem_failed_tips;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, "getString(...)");
            n8 = 0;
            p.a(false, (String)object);
            object = Unit.a;
        }
    }

    private final void D(boolean bl) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = bl ? "1" : "0";
        hashMap.put("has_paid", string2);
        hashMap.put("source", "sku");
        q.a("redeem_rewards", hashMap);
    }

    public static /* synthetic */ Unit y(boolean bl, SkuItemProvider skuItemProvider, e e9, SkuPoint skuPoint, View view) {
        return SkuItemProvider.B(bl, skuItemProvider, e9, skuPoint, view);
    }

    public static final /* synthetic */ a z(SkuItemProvider skuItemProvider) {
        return skuItemProvider.e;
    }

    /*
     * WARNING - void declaration
     */
    public void A(BaseViewHolder object, e e9) {
        Intrinsics.h(object, "helper");
        Object object2 = "item";
        Intrinsics.h(e9, (String)object2);
        boolean bl = e9 instanceof e$b;
        if (bl) {
            void var5_13;
            void var5_9;
            object2 = e9;
            object2 = ((e$b)e9).b();
            int bl2 = R$id.title;
            Object object3 = ((SkuPoint)object2).getDescription();
            ((BaseViewHolder)object).setText(bl2, (CharSequence)object3);
            int n8 = R$id.point;
            double d9 = ((SkuPoint)object2).getPrice();
            CharSequence charSequence = String.valueOf(d9);
            object3 = new BigDecimal((String)charSequence);
            object3 = n0.a((BigDecimal)object3).toPlainString();
            charSequence = new StringBuilder();
            Object object4 = "-";
            ((StringBuilder)charSequence).append((String)object4);
            ((StringBuilder)charSequence).append((String)object3);
            object3 = ((StringBuilder)charSequence).toString();
            ((BaseViewHolder)object).setText(n8, (CharSequence)object3);
            User user = this.e.c().w();
            int n9 = 0;
            object3 = null;
            if (user != null) {
                int n10 = user.getPoint();
            } else {
                boolean bl3 = false;
                user = null;
            }
            d9 = (double)var5_9;
            double d10 = ((SkuPoint)object2).getPrice();
            double d11 = d9 == d10 ? 0 : (d9 > d10 ? 1 : -1);
            boolean bl4 = true;
            if (d11 >= 0) {
                boolean bl5 = bl4;
            } else {
                boolean bl6 = false;
                user = null;
            }
            int n11 = R$id.action;
            object4 = object = ((BaseViewHolder)object).getView(n11);
            object4 = (TextView)object;
            if (var5_13 != false) {
                ((TextView)object4).setEnabled(bl4);
                int n12 = R$mipmap.ic_redeem_btn_bg_orange;
                ((View)object4).setBackgroundResource(n12);
                ((View)object4).setBackgroundTintList(null);
                object = this.k();
                n9 = com.tn.lib.widget.R$color.white;
                n12 = ((Context)object).getColor(n9);
                ((TextView)object4).setTextColor(n12);
            } else {
                ((TextView)object4).setEnabled(false);
                int n13 = R$drawable.shape_r6_tint;
                ((View)object4).setBackgroundResource(n13);
                object = this.k();
                n9 = R$color.redeem_disable_bg;
                object = ColorStateList.valueOf(((Context)object).getColor(n9));
                ((View)object4).setBackgroundTintList((ColorStateList)object);
                object = this.k();
                n9 = com.tn.lib.widget.R$color.white_80;
                n13 = ((Context)object).getColor(n9);
                ((TextView)object4).setTextColor(n13);
            }
            f f9 = new f((boolean)var5_13, this, e9, (SkuPoint)object2);
            int n14 = 1;
            long l8 = 0L;
            d10 = 0.0;
            c.c((View)object4, l8, f9, n14, null);
        }
    }

    public int l() {
        return RedeemType.SKU.getValue();
    }

    public int m() {
        return R$layout.redeem_sku_item;
    }
}

