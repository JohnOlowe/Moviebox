/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.redeem.LotteryItemProvider$convert$1$1$1;
import com.transsion.rewardscenter.redeem.RedeemType;
import com.transsion.rewardscenter.redeem.a;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.rewardscenter.redeem.e$a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.f;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsion.rewardscenterapi.User;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import nh.m;

public final class LotteryItemProvider
extends BaseItemProvider {
    private final wp.a e;

    public LotteryItemProvider(wp.a a9) {
        Intrinsics.h(a9, "config");
        this.e = a9;
    }

    private static final Unit B(boolean bl, LotteryItemProvider lotteryItemProvider, e e9, LotteryPrize object, View object2) {
        block7: {
            Object object3;
            block5: {
                int n8;
                block6: {
                    String string2 = "it";
                    Intrinsics.h(object2, string2);
                    if (!bl) {
                        return Unit.a;
                    }
                    object3 = m.a;
                    bl = ((m)object3).e();
                    object2 = "getString(...)";
                    string2 = null;
                    if (!bl) {
                        object3 = lotteryItemProvider.k();
                        int n9 = com.tn.lib.widget.R$string.no_network_toast;
                        object3 = ((Context)object3).getString(n9);
                        Intrinsics.g(object3, (String)object2);
                        p.a(false, (String)object3);
                        return Unit.a;
                    }
                    bl = ((e$a)(e9 = (e$a)e9)).a();
                    if (!bl) break block5;
                    object3 = (RewardsCenterFragment)lotteryItemProvider.e.a().get();
                    if (object3 != null) {
                        ((RewardsCenterFragment)object3).showLoading();
                    }
                    if ((object3 = ((LotteryPrize)object).getActivityId()) == null) break block6;
                    n0 n02 = lotteryItemProvider.e.b();
                    n8 = 0;
                    object = null;
                    LotteryItemProvider$convert$1$1$1 lotteryItemProvider$convert$1$1$1 = new LotteryItemProvider$convert$1$1$1((String)object3, lotteryItemProvider, null);
                    int n10 = 3;
                    if ((object3 = i.d(n02, null, null, lotteryItemProvider$convert$1$1$1, n10, null)) != null) break block7;
                }
                object3 = lotteryItemProvider.e.c().o();
                object = Boolean.FALSE;
                ((b0)object3).n(object);
                object3 = lotteryItemProvider.k();
                n8 = R$string.redeem_failed_tips;
                object3 = ((Context)object3).getString(n8);
                Intrinsics.g(object3, (String)object2);
                p.a(false, (String)object3);
                object3 = Unit.a;
                break block7;
            }
            object3 = lotteryItemProvider.e;
            object = TopUpType.REDEEM;
            object2 = ((wp.a)object3).c().l();
            f.c((wp.a)object3, (TopUpType)((Object)object), (SkuPoint)object2);
            object3 = Unit.a;
        }
        bl = ((e$a)e9).a();
        lotteryItemProvider.C(bl);
        return Unit.a;
    }

    private final void C(boolean bl) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = bl ? "1" : "0";
        hashMap.put("has_paid", string2);
        hashMap.put("source", "lottery");
        q.a("redeem_rewards", hashMap);
    }

    public static /* synthetic */ Unit y(boolean bl, LotteryItemProvider lotteryItemProvider, e e9, LotteryPrize lotteryPrize, View view) {
        return LotteryItemProvider.B(bl, lotteryItemProvider, e9, lotteryPrize, view);
    }

    public static final /* synthetic */ wp.a z(LotteryItemProvider lotteryItemProvider) {
        return lotteryItemProvider.e;
    }

    public void A(BaseViewHolder object, e e9) {
        Intrinsics.h(object, "helper");
        Object object2 = "item";
        Intrinsics.h(e9, (String)object2);
        int n8 = e9 instanceof e$a;
        if (n8) {
            object2 = e9;
            object2 = (e$a)e9;
            LotteryPrize lotteryPrize = ((e$a)object2).b();
            int n9 = R$id.title;
            Object object3 = lotteryPrize.getPrizeName();
            ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
            n9 = R$id.point;
            int n10 = lotteryPrize.getPointCost();
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append("-");
            ((StringBuilder)object4).append(n10);
            object3 = ((StringBuilder)object4).toString();
            ((BaseViewHolder)object).setText(n9, (CharSequence)object3);
            n9 = R$id.icon;
            ImageView imageView = (ImageView)((BaseViewHolder)object).getView(n9);
            object3 = ej.f.a;
            object4 = imageView.getContext();
            Object object5 = "getContext(...)";
            Intrinsics.g(object4, (String)object5);
            object3 = ((f$a)object3).m((Context)object4);
            object2 = ((e$a)object2).b().getPrizeUrl();
            object2 = ((f$b)object3).g((String)object2);
            n10 = R$mipmap.ic_redeem_lottery;
            ((f$b)object2).i(n10).d(imageView);
            object2 = this.e.c().w();
            n9 = 0;
            imageView = null;
            if (object2 != null) {
                n8 = ((User)object2).getPoint();
            } else {
                n8 = 0;
                object2 = null;
            }
            n10 = lotteryPrize.getPointCost();
            int n11 = 1;
            if (n8 >= n10) {
                n8 = n11;
            } else {
                n8 = 0;
                object2 = null;
            }
            n10 = R$id.action;
            object5 = object = ((BaseViewHolder)object).getView(n10);
            object5 = (TextView)object;
            if (n8) {
                ((TextView)object5).setEnabled(n11 != 0);
                int n12 = R$mipmap.ic_redeem_btn_bg_orange;
                ((View)object5).setBackgroundResource(n12);
                ((View)object5).setBackgroundTintList(null);
                object = this.k();
                n9 = com.tn.lib.widget.R$color.white;
                n12 = ((Context)object).getColor(n9);
                ((TextView)object5).setTextColor(n12);
            } else {
                ((TextView)object5).setEnabled(false);
                int n13 = R$drawable.shape_r6_tint;
                ((View)object5).setBackgroundResource(n13);
                object = this.k();
                n9 = R$color.redeem_disable_bg;
                object = ColorStateList.valueOf(((Context)object).getColor(n9));
                ((View)object5).setBackgroundTintList((ColorStateList)object);
                object = this.k();
                n9 = com.tn.lib.widget.R$color.white_80;
                n13 = ((Context)object).getColor(n9);
                ((TextView)object5).setTextColor(n13);
            }
            a a9 = new a(n8 != 0, this, e9, lotteryPrize);
            int n14 = 1;
            long l8 = 0L;
            c.c((View)object5, l8, a9, n14, null);
        }
    }

    public int l() {
        return RedeemType.LOTTERY.getValue();
    }

    public int m() {
        return R$layout.redeem_lottery_item;
    }
}

