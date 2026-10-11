package com.transsion.usercenter.me.adapter;

import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.g;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.toast.core.h;
import com.transsion.share.R$string;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import com.transsion.web.api.WebConstants;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends BaseItemProvider {
    /* access modifiers changed from: private */
    public static final Unit A(MineNoticeConfig mineNoticeConfig, View view) {
        Intrinsics.h(view, "it");
        g.a(mineNoticeConfig.getLink());
        h.f33286a.k(R$string.player_copy_link_success);
        u.f69151a.b("copy_link");
        return Unit.f74408a;
    }

    public int l() {
        return 9;
    }

    public int m() {
        return R$layout.mine_item_bottom_layout;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        MineNoticeConfig mineNoticeConfig;
        boolean z10;
        int i11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(meItemInfo, WebConstants.FIELD_ITEM);
        Object data = meItemInfo.getData();
        if (data instanceof MineNoticeConfig) {
            mineNoticeConfig = (MineNoticeConfig) data;
        } else {
            mineNoticeConfig = null;
        }
        if (mineNoticeConfig != null) {
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            String bottomContent = mineNoticeConfig.getBottomContent();
            boolean z11 = true;
            int i12 = 0;
            if (bottomContent == null || bottomContent.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            ((TextView) baseViewHolder.getView(R$id.titleTv)).setText(mineNoticeConfig.getBottomContent());
            TextView textView = (TextView) baseViewHolder.getView(R$id.copyTv);
            String link = mineNoticeConfig.getLink();
            if (!(link == null || link.length() == 0)) {
                z11 = false;
            }
            if (z11) {
                i12 = 8;
            }
            textView.setVisibility(i12);
            c.c(textView, 0, new a(mineNoticeConfig), 1, (Object) null);
        }
    }
}
