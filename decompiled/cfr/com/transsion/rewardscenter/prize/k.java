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
import com.transsion.rewardscenter.prize.PrizeButtonState;
import com.transsion.rewardscenter.prize.PrizeItemType;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.prize.e$c;
import com.transsion.rewardscenter.prize.j;
import com.transsion.rewardscenter.prize.k$a;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.DrawResult;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.HashMap;
import jg.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import wp.a;

public final class k
extends BaseItemProvider {
    private final a e;

    public k(a a9) {
        Intrinsics.h(a9, "config");
        this.e = a9;
    }

    private static final Unit A(PrizeButtonState object, Context context, k k8, DrawResult drawResult, View object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        object2 = PrizeButtonState.ACTIVE;
        if (object == object2) {
            object = m.a;
            boolean n8 = ((m)object).e();
            if (!n8) {
                int n9 = com.tn.lib.widget.R$string.no_network_toast;
                object = context.getString(n9);
                Intrinsics.g(object, "getString(...)");
                context = null;
                p.a(false, (String)object);
            } else {
                object = (RewardsCenterFragment)k8.e.a().get();
                if (object != null) {
                    ((RewardsCenterFragment)object).u1(drawResult);
                }
                k8.C(drawResult);
            }
        }
        return Unit.a;
    }

    private final PrizeButtonState B(DrawResult object) {
        boolean bl;
        String string2;
        String string3;
        String string4 = object.getClaimStatus();
        boolean bl2 = Intrinsics.c(string4, string3 = "CLAIM_STATUS_TOP_UP");
        object = bl2 ? PrizeButtonState.CLAIMING : ((bl2 = Intrinsics.c(string4 = object.getClaimStatus(), string3 = "CLAIM_STATUS_UNCLAIM")) && (bl2 = Intrinsics.c(string4 = object.getNeedFill(), string2 = "LOTTERY_NEED_FILL_YES")) && (bl2 = Intrinsics.c(string4 = object.getFillStatus(), string2 = "FILL_STATUS_NO")) ? PrizeButtonState.ACTIVE : ((bl2 = Intrinsics.c(string4 = object.getClaimStatus(), string3)) && (bl = Intrinsics.c(object = object.getNeedFill(), string4 = "LOTTERY_NEED_FILL_NO")) ? PrizeButtonState.ACTIVE : PrizeButtonState.CLAIMED));
        return object;
    }

    private final void C(DrawResult object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        if ((object = ((DrawResult)object).getPrizeType()) == null) {
            object = "";
        }
        hashMap.put("source", object);
        q.a("prize_list", hashMap);
    }

    public static /* synthetic */ Unit y(PrizeButtonState prizeButtonState, Context context, k k8, DrawResult drawResult, View view) {
        return k.A(prizeButtonState, context, k8, drawResult, view);
    }

    public int l() {
        return PrizeItemType.ROW.getValue();
    }

    public int m() {
        return R$layout.prize_row_item;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void z(BaseViewHolder object, e object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        boolean bl = object2 instanceof e$c;
        if (!bl) {
            return;
        }
        object2 = ((e$c)object2).a();
        object3 = ((RecyclerView$b0)object).itemView.getContext();
        Object object4 = f.a;
        Intrinsics.e(object3);
        object4 = ((f$a)object4).m((Context)object3);
        Object object5 = ((DrawResult)object2).getImgUrl();
        object4 = ((f$b)object4).g((String)object5);
        int n8 = R$id.icon;
        object5 = (ImageView)((BaseViewHolder)object).getView(n8);
        ((f$b)object4).d((ImageView)object5);
        int n9 = R$id.tv_title;
        object5 = ((DrawResult)object2).getTitle();
        if (object5 == null) {
            object5 = "";
        }
        ((BaseViewHolder)object).setText(n9, (CharSequence)object5);
        n9 = R$id.tv_count;
        ((BaseViewHolder)object).setText(n9, "x 1");
        n9 = R$id.btn_action;
        object4 = object = ((BaseViewHolder)object).getView(n9);
        object4 = (TextView)object;
        object = this.B((DrawResult)object2);
        object5 = k$a.a;
        int n10 = ((Enum)object).ordinal();
        Object object6 = object5[n10];
        n10 = 1065353216;
        float f9 = 1.0f;
        boolean bl2 = true;
        if (object6 != bl2) {
            int n11 = 2;
            if (object6 != n11) {
                n10 = 3;
                f9 = 4.2E-45f;
                if (object6 != n10) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                int n12 = R$mipmap.btn_claim_normal;
                ((View)object4).setBackgroundResource(n12);
                int n13 = R$string.prize_btn_Topping;
                object5 = ((Context)object3).getString(n13);
                ((TextView)object4).setText((CharSequence)object5);
                int n15 = com.tn.lib.widget.R$color.white;
                n15 = ((Context)object3).getColor(n15);
                ((TextView)object4).setTextColor(n15);
                ((TextView)object4).setEnabled(false);
                int n16 = 0x3F000000;
                float f10 = 0.5f;
                ((View)object4).setAlpha(f10);
            } else {
                int n17 = R$mipmap.btn_claim_done;
                ((View)object4).setBackgroundResource(n17);
                int n18 = R$string.prize_btn_claimed;
                object5 = ((Context)object3).getString(n18);
                ((TextView)object4).setText((CharSequence)object5);
                int n20 = R$color.prize_btn_claimed_text;
                n20 = ((Context)object3).getColor(n20);
                ((TextView)object4).setTextColor(n20);
                ((TextView)object4).setEnabled(false);
                ((View)object4).setAlpha(f9);
            }
        } else {
            int n21 = R$mipmap.btn_claim_normal;
            ((View)object4).setBackgroundResource(n21);
            int n22 = R$string.prize_btn_claim;
            object5 = ((Context)object3).getString(n22);
            ((TextView)object4).setText((CharSequence)object5);
            int n24 = com.tn.lib.widget.R$color.white;
            n24 = ((Context)object3).getColor(n24);
            ((TextView)object4).setTextColor(n24);
            ((TextView)object4).setEnabled(bl2);
            ((View)object4).setAlpha(f9);
        }
        j j8 = new j((PrizeButtonState)((Object)object), (Context)object3, this, (DrawResult)object2);
        c.c((View)object4, 0L, j8, 1, null);
    }
}

