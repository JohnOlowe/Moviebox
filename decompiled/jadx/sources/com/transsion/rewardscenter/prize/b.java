package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.config.utils.XLogUtil;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$mipmap;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.DrawChance;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

/* compiled from: source */
public final class b extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final wp.a f59842e;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59843a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.rewardscenter.prize.PrizeButtonState[] r0 = com.transsion.rewardscenter.prize.PrizeButtonState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.rewardscenter.prize.PrizeButtonState r1 = com.transsion.rewardscenter.prize.PrizeButtonState.ACTIVE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.rewardscenter.prize.PrizeButtonState r1 = com.transsion.rewardscenter.prize.PrizeButtonState.CLAIMED     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f59843a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.prize.b.a.<clinit>():void");
        }
    }

    public b(wp.a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f59842e = aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit A(boolean z10, Context context, b bVar, boolean z11, View view) {
        Intrinsics.h(view, "it");
        if (z10) {
            if (!m.f34545a.e()) {
                String string = context.getString(R$string.no_network_toast);
                Intrinsics.g(string, "getString(...)");
                p.a(false, string);
            } else {
                RewardsCenterModel.h(bVar.f59842e.c(), (String) null, true, 1, (Object) null);
                bVar.D();
            }
        } else if (z11) {
            String string2 = context.getString(com.transsion.rewardscenter.R$string.prize_limit_tips);
            Intrinsics.g(string2, "getString(...)");
            p.a(false, string2);
        }
        return Unit.f74408a;
    }

    private final void D() {
        HashMap hashMap = new HashMap();
        hashMap.put(EventConstants.KEY_SOURCE, "draw_chance");
        q.a("prize_list", hashMap);
    }

    public final boolean B(DrawChance drawChance) {
        Intrinsics.h(drawChance, "drawChance");
        if (drawChance.getRemain() <= 0 || drawChance.getTodayRemain() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean C(DrawChance drawChance) {
        Intrinsics.h(drawChance, "drawChance");
        if (drawChance.getTodayRemain() <= 0) {
            return true;
        }
        return false;
    }

    public int l() {
        return PrizeItemType.DRAW_CHANCE.getValue();
    }

    public int m() {
        return R$layout.prize_row_item;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        PrizeButtonState prizeButtonState;
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.a) {
            DrawChance a11 = ((e.a) eVar).a();
            Context context = baseViewHolder.itemView.getContext();
            f.a aVar = f.f61182a;
            Intrinsics.e(context);
            aVar.m(context).g(a11.getImgUrl()).d((ImageView) baseViewHolder.getView(R$id.icon));
            int i12 = R$id.tv_title;
            String title = a11.getTitle();
            if (title == null) {
                title = "";
            }
            baseViewHolder.setText(i12, (CharSequence) title);
            int i13 = R$id.tv_count;
            int remain = a11.getRemain();
            baseViewHolder.setText(i13, (CharSequence) "x " + remain);
            TextView textView = (TextView) baseViewHolder.getView(R$id.btn_action);
            boolean B = B(a11);
            boolean C = C(a11);
            if (B) {
                prizeButtonState = PrizeButtonState.ACTIVE;
            } else {
                prizeButtonState = PrizeButtonState.CLAIMED;
            }
            if (B) {
                i11 = com.transsion.rewardscenter.R$string.prize_btn_claim;
            } else if (C) {
                i11 = com.transsion.rewardscenter.R$string.prize_btn_limit;
            } else {
                i11 = com.transsion.rewardscenter.R$string.prize_btn_claimed;
            }
            textView.setText(context.getString(i11));
            int i14 = a.f59843a[prizeButtonState.ordinal()];
            if (i14 == 1) {
                textView.setBackgroundResource(R$mipmap.btn_claim_normal);
                textView.setTextColor(context.getColor(R$color.white));
                textView.setEnabled(true);
            } else if (i14 == 2) {
                textView.setBackgroundResource(R$mipmap.btn_claim_done);
                textView.setTextColor(context.getColor(com.transsion.rewardscenter.R$color.prize_btn_claimed_text));
                textView.setEnabled(false);
            }
            c.c(textView, 0, new a(B, context, this, C), 1, (Object) null);
        }
    }
}
