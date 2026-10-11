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
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenter.utils.q;
import com.transsion.rewardscenterapi.DrawResult;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.HashMap;
import jg.c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

/* compiled from: source */
public final class k extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final wp.a f59859e;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59860a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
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
                com.transsion.rewardscenter.prize.PrizeButtonState r1 = com.transsion.rewardscenter.prize.PrizeButtonState.CLAIMING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f59860a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.prize.k.a.<clinit>():void");
        }
    }

    public k(wp.a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f59859e = aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit A(PrizeButtonState prizeButtonState, Context context, k kVar, DrawResult drawResult, View view) {
        Intrinsics.h(view, "it");
        if (prizeButtonState == PrizeButtonState.ACTIVE) {
            if (!m.f34545a.e()) {
                String string = context.getString(R$string.no_network_toast);
                Intrinsics.g(string, "getString(...)");
                p.a(false, string);
            } else {
                RewardsCenterFragment rewardsCenterFragment = (RewardsCenterFragment) kVar.f59859e.a().get();
                if (rewardsCenterFragment != null) {
                    rewardsCenterFragment.u1(drawResult);
                }
                kVar.C(drawResult);
            }
        }
        return Unit.f74408a;
    }

    private final PrizeButtonState B(DrawResult drawResult) {
        if (Intrinsics.c(drawResult.getClaimStatus(), "CLAIM_STATUS_TOP_UP")) {
            return PrizeButtonState.CLAIMING;
        }
        if (Intrinsics.c(drawResult.getClaimStatus(), "CLAIM_STATUS_UNCLAIM") && Intrinsics.c(drawResult.getNeedFill(), "LOTTERY_NEED_FILL_YES") && Intrinsics.c(drawResult.getFillStatus(), "FILL_STATUS_NO")) {
            return PrizeButtonState.ACTIVE;
        }
        if (!Intrinsics.c(drawResult.getClaimStatus(), "CLAIM_STATUS_UNCLAIM") || !Intrinsics.c(drawResult.getNeedFill(), "LOTTERY_NEED_FILL_NO")) {
            return PrizeButtonState.CLAIMED;
        }
        return PrizeButtonState.ACTIVE;
    }

    private final void C(DrawResult drawResult) {
        HashMap hashMap = new HashMap();
        String prizeType = drawResult.getPrizeType();
        if (prizeType == null) {
            prizeType = "";
        }
        hashMap.put(EventConstants.KEY_SOURCE, prizeType);
        q.a("prize_list", hashMap);
    }

    public int l() {
        return PrizeItemType.ROW.getValue();
    }

    public int m() {
        return R$layout.prize_row_item;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.c) {
            DrawResult a11 = ((e.c) eVar).a();
            Context context = baseViewHolder.itemView.getContext();
            f.a aVar = f.f61182a;
            Intrinsics.e(context);
            aVar.m(context).g(a11.getImgUrl()).d((ImageView) baseViewHolder.getView(R$id.icon));
            int i11 = R$id.tv_title;
            String title = a11.getTitle();
            if (title == null) {
                title = "";
            }
            baseViewHolder.setText(i11, (CharSequence) title);
            baseViewHolder.setText(R$id.tv_count, (CharSequence) "x 1");
            TextView textView = (TextView) baseViewHolder.getView(R$id.btn_action);
            PrizeButtonState B = B(a11);
            int i12 = a.f59860a[B.ordinal()];
            if (i12 == 1) {
                textView.setBackgroundResource(R$mipmap.btn_claim_normal);
                textView.setText(context.getString(com.transsion.rewardscenter.R$string.prize_btn_claim));
                textView.setTextColor(context.getColor(R$color.white));
                textView.setEnabled(true);
                textView.setAlpha(1.0f);
            } else if (i12 == 2) {
                textView.setBackgroundResource(R$mipmap.btn_claim_done);
                textView.setText(context.getString(com.transsion.rewardscenter.R$string.prize_btn_claimed));
                textView.setTextColor(context.getColor(com.transsion.rewardscenter.R$color.prize_btn_claimed_text));
                textView.setEnabled(false);
                textView.setAlpha(1.0f);
            } else if (i12 == 3) {
                textView.setBackgroundResource(R$mipmap.btn_claim_normal);
                textView.setText(context.getString(com.transsion.rewardscenter.R$string.prize_btn_Topping));
                textView.setTextColor(context.getColor(R$color.white));
                textView.setEnabled(false);
                textView.setAlpha(0.5f);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            c.c(textView, 0, new j(B, context, this, a11), 1, (Object) null);
        }
    }
}
