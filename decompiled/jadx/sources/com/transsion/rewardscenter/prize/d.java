package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.prize.e;
import com.transsion.web.api.WebConstants;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Function0 f59845e;

    public d(Function0 function0) {
        Intrinsics.h(function0, "onToggle");
        this.f59845e = function0;
    }

    /* access modifiers changed from: private */
    public static final Unit A(d dVar, View view) {
        Intrinsics.h(view, "it");
        dVar.f59845e.invoke();
        return Unit.f74408a;
    }

    public int l() {
        return PrizeItemType.FOOTER.getValue();
    }

    public int m() {
        return R$layout.prize_footer_item;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.b) {
            Context context = baseViewHolder.itemView.getContext();
            if (((e.b) eVar).a()) {
                baseViewHolder.setText(R$id.tv_toggle, (CharSequence) context.getString(R$string.prize_hide));
                baseViewHolder.setImageResource(R$id.iv_arrow, R$drawable.ic_arrow_up);
            } else {
                baseViewHolder.setText(R$id.tv_toggle, (CharSequence) context.getString(R$string.prize_view_more));
                baseViewHolder.setImageResource(R$id.iv_arrow, R$drawable.ic_arrow_down);
            }
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.c(view, 0, new c(this), 1, (Object) null);
        }
    }
}
