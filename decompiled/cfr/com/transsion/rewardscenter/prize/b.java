/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.prize.PrizeButtonState;
import com.transsion.rewardscenter.prize.PrizeItemType;
import com.transsion.rewardscenter.prize.a;
import com.transsion.rewardscenter.prize.b$a;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.prize.e$a;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.DrawChance;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class b
extends BaseItemProvider {
    private final wp.a e;

    public b(wp.a a9) {
        Intrinsics.h(a9, "config");
        this.e = a9;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit A(boolean bl, Context context, b b9, boolean bl2, View object) {
        int n8;
        Object var1_4;
        String string2;
        Intrinsics.h(string2, "it");
        string2 = "getString(...)";
        if (bl) {
            Object object2 = m.a;
            boolean bl3 = ((m)object2).e();
            if (!bl3) {
                int n9 = com.tn.lib.widget.R$string.no_network_toast;
                object2 = var1_4.getString(n9);
                Intrinsics.g(object2, string2);
                p.a(false, (String)object2);
            } else {
                void var2_5;
                object2 = var2_5.e.c();
                var1_4 = null;
                n8 = 1;
                RewardsCenterModel.h((RewardsCenterModel)object2, null, n8 != 0, n8, null);
                super.D();
            }
        } else if (n8 != 0) {
            int n10 = R$string.prize_limit_tips;
            String string3 = var1_4.getString(n10);
            Intrinsics.g(string3, string2);
            p.a(false, string3);
        }
        return Unit.a;
    }

    private final void D() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("source", "draw_chance");
        q.a("prize_list", hashMap);
    }

    public static /* synthetic */ Unit y(boolean bl, Context context, b b9, boolean bl2, View view) {
        return b.A(bl, context, b9, bl2, view);
    }

    public final boolean B(DrawChance drawChance) {
        boolean bl;
        String string2 = "drawChance";
        Intrinsics.h(drawChance, string2);
        int n8 = drawChance.getRemain();
        if (n8 > 0 && (bl = drawChance.getTodayRemain()) > false) {
            bl = true;
        } else {
            bl = false;
            drawChance = null;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean C(DrawChance drawChance) {
        void var3_6;
        String string2 = "drawChance";
        Intrinsics.h(drawChance, string2);
        int bl = drawChance.getTodayRemain();
        if (bl <= 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            drawChance = null;
        }
        return (boolean)var3_6;
    }

    public int l() {
        return PrizeItemType.DRAW_CHANCE.getValue();
    }

    public int m() {
        return R$layout.prize_row_item;
    }

    public void z(BaseViewHolder object, e object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        boolean bl = object2 instanceof e$a;
        if (!bl) {
            return;
        }
        object2 = ((e$a)object2).a();
        object3 = ((RecyclerView$b0)object).itemView.getContext();
        Object object4 = f.a;
        Intrinsics.e(object3);
        object4 = ((f$a)object4).m((Context)object3);
        Object object5 = ((DrawChance)object2).getImgUrl();
        object4 = ((f$b)object4).g((String)object5);
        Object object6 = R$id.icon;
        object5 = (ImageView)((BaseViewHolder)object).getView((int)object6);
        ((f$b)object4).d((ImageView)object5);
        int n8 = R$id.tv_title;
        object5 = ((DrawChance)object2).getTitle();
        if (object5 == null) {
            object5 = "";
        }
        ((BaseViewHolder)object).setText(n8, (CharSequence)object5);
        n8 = R$id.tv_count;
        object6 = ((DrawChance)object2).getRemain();
        Object object7 = new StringBuilder();
        Object object8 = "x ";
        ((StringBuilder)object7).append((String)object8);
        ((StringBuilder)object7).append((int)object6);
        object5 = ((StringBuilder)object7).toString();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object5);
        n8 = R$id.btn_action;
        object4 = object = ((BaseViewHolder)object).getView(n8);
        object4 = (TextView)object;
        boolean bl2 = this.B((DrawChance)object2);
        boolean bl3 = this.C((DrawChance)object2);
        object5 = bl2 ? PrizeButtonState.ACTIVE : PrizeButtonState.CLAIMED;
        int n9 = bl2 ? R$string.prize_btn_claim : (bl3 ? R$string.prize_btn_limit : R$string.prize_btn_claimed);
        object7 = ((Context)object3).getString(n9);
        ((TextView)object4).setText((CharSequence)object7);
        object7 = b$a.a;
        object6 = ((Enum)object5).ordinal();
        object6 = object7[object6];
        n9 = 1;
        if (object6 != n9) {
            n9 = 2;
            if (object6 == n9) {
                object6 = R$mipmap.btn_claim_done;
                ((View)object4).setBackgroundResource((int)object6);
                object6 = R$color.prize_btn_claimed_text;
                object6 = ((Context)object3).getColor((int)object6);
                ((TextView)object4).setTextColor((int)object6);
                object6 = 0;
                object5 = null;
                ((TextView)object4).setEnabled(false);
            }
        } else {
            object6 = R$mipmap.btn_claim_normal;
            ((View)object4).setBackgroundResource((int)object6);
            object6 = com.tn.lib.widget.R$color.white;
            object6 = ((Context)object3).getColor((int)object6);
            ((TextView)object4).setTextColor((int)object6);
            ((TextView)object4).setEnabled(n9 != 0);
        }
        object8 = new a(bl2, (Context)object3, this, bl3);
        c.c((View)object4, 0L, (Function1)object8, 1, null);
    }
}

