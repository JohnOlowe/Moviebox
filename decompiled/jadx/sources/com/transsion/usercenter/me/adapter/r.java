package com.transsion.usercenter.me.adapter;

import ak.k;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import com.transsion.web.api.WebConstants;
import java.util.Locale;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f69099e = "open_account";

    /* access modifiers changed from: private */
    public static final Unit A(MineNoticeConfig mineNoticeConfig, r rVar, View view) {
        String str;
        Intrinsics.h(view, "it");
        String noticeDeepLink = mineNoticeConfig.getNoticeDeepLink();
        if (noticeDeepLink == null || noticeDeepLink.length() == 0) {
            return Unit.f74408a;
        }
        u.f69151a.b("notice");
        String noticeDeepLink2 = mineNoticeConfig.getNoticeDeepLink();
        if (noticeDeepLink2 != null) {
            str = noticeDeepLink2.toLowerCase(Locale.ROOT);
            Intrinsics.g(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        if (Intrinsics.c(str, rVar.f69099e)) {
            String e11 = KidsAccountManager.f52538a.e();
            if (e11 == null || e11.length() == 0) {
                CreateKidsProfileDialog.a.b(CreateKidsProfileDialog.f68879h, false, false, false, 7, (Object) null).X(rVar.k(), "CreateKidsProfileDialog");
            } else {
                AccountSwitchDialog.a.b(AccountSwitchDialog.f68872g, false, 1, (Object) null).X(rVar.k(), "AccountSwitchDialog");
            }
        } else {
            String noticeDeepLink3 = mineNoticeConfig.getNoticeDeepLink();
            if (noticeDeepLink3 != null) {
                k.h(noticeDeepLink3, (String) null, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    public int l() {
        return 8;
    }

    public int m() {
        return R$layout.mine_item_notice_layout;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        MineNoticeConfig mineNoticeConfig;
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
            if (mineNoticeConfig.getNoticeEnable()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
            ((TextView) baseViewHolder.getView(R$id.titleTv)).setText(mineNoticeConfig.getNoticeContent());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.arrowIV);
            String noticeDeepLink = mineNoticeConfig.getNoticeDeepLink();
            if (noticeDeepLink == null || noticeDeepLink.length() == 0) {
                c.g(imageView);
            } else {
                c.k(imageView);
            }
            View view2 = baseViewHolder.itemView;
            Intrinsics.g(view2, "itemView");
            c.c(view2, 0, new q(mineNoticeConfig, this), 1, (Object) null);
        }
    }
}
