package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r0 extends BaseItemProvider {
    /* access modifiers changed from: private */
    public static final void C(OperateItem operateItem, View view) {
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            k.h(deepLink, (String) null, 1, (Object) null);
        }
    }

    /* renamed from: A */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        baseViewHolder.itemView.setTag("TrendingTitle");
        baseViewHolder.setText(R$id.sub_operation_title_text, (CharSequence) operateItem.getTitle());
        baseViewHolder.setGone(R$id.sub_operation_title_more, true);
        baseViewHolder.itemView.setOnClickListener(new p0());
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null && deepLink.length() != 0) {
            baseViewHolder.setVisible(R$id.sub_operation_title_more, true);
            baseViewHolder.itemView.setOnClickListener(new q0(operateItem));
        }
    }

    public int l() {
        return PostItemType.FEEDS_TITLE.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_title;
    }

    /* access modifiers changed from: private */
    public static final void B(View view) {
    }
}
