/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.AccountSwitchDialog$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import com.transsion.usercenter.me.adapter.q;
import com.transsion.usercenter.me.u;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNoticeConfig;
import java.util.Locale;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class r
extends BaseItemProvider {
    private final String e;

    public r() {
        this.e = "open_account";
    }

    private static final Unit A(MineNoticeConfig object, r object2, View object3) {
        int n8;
        Object object4 = "it";
        Intrinsics.h(object3, (String)object4);
        object3 = ((MineNoticeConfig)object).getNoticeDeepLink();
        if (object3 != null && (n8 = object3.length()) != 0) {
            Object object5;
            u.a.b("notice");
            object3 = ((MineNoticeConfig)object).getNoticeDeepLink();
            object4 = null;
            if (object3 != null) {
                object5 = Locale.ROOT;
                object3 = ((String)object3).toLowerCase((Locale)object5);
                object5 = "toLowerCase(...)";
                Intrinsics.g(object3, (String)object5);
            } else {
                n8 = 0;
                object3 = null;
            }
            object5 = ((r)object2).e;
            n8 = Intrinsics.c(object3, object5) ? 1 : 0;
            int n9 = 1;
            if (n8 != 0) {
                int n10;
                object = KidsAccountManager.a.e();
                if (object != null && (n10 = object.length()) != 0) {
                    object = AccountSwitchDialog.g;
                    n8 = 0;
                    object = AccountSwitchDialog$a.b((AccountSwitchDialog$a)object, false, n9, null);
                    object2 = ((BaseItemProvider)object2).k();
                    object3 = "AccountSwitchDialog";
                    ((BaseDialog)object).X((Context)object2, (String)object3);
                } else {
                    object4 = CreateKidsProfileDialog.h;
                    int n11 = 7;
                    n9 = 0;
                    object5 = null;
                    object = CreateKidsProfileDialog$a.b((CreateKidsProfileDialog$a)object4, false, false, false, n11, null);
                    object2 = ((BaseItemProvider)object2).k();
                    object3 = "CreateKidsProfileDialog";
                    ((BaseDialog)object).X((Context)object2, (String)object3);
                }
            } else if ((object = ((MineNoticeConfig)object).getNoticeDeepLink()) != null) {
                k.h((String)object, null, n9, null);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit y(MineNoticeConfig mineNoticeConfig, r r8, View view) {
        return r.A(mineNoticeConfig, r8, view);
    }

    public int l() {
        return 8;
    }

    public int m() {
        return R$layout.mine_item_notice_layout;
    }

    /*
     * WARNING - void declaration
     */
    public void z(BaseViewHolder baseViewHolder, MeItemInfo object) {
        int n8;
        void var6_9;
        String string2;
        Intrinsics.h(baseViewHolder, "helper");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        object = ((MeItemInfo)object).getData();
        int n82 = object instanceof MineNoticeConfig;
        object = n82 != 0 ? (MineNoticeConfig)object : null;
        if (object == null) {
            return;
        }
        object2 = baseViewHolder.itemView;
        String string3 = "itemView";
        Intrinsics.g(object2, string3);
        boolean n9 = ((MineNoticeConfig)object).getNoticeEnable();
        if (n9) {
            boolean bl = false;
            string2 = null;
        } else {
            int n10 = 8;
        }
        ((View)object2).setVisibility((int)var6_9);
        n82 = R$id.titleTv;
        object2 = (TextView)baseViewHolder.getView(n82);
        string2 = ((MineNoticeConfig)object).getNoticeContent();
        ((TextView)object2).setText(string2);
        n82 = R$id.arrowIV;
        object2 = (ImageView)baseViewHolder.getView(n82);
        string2 = ((MineNoticeConfig)object).getNoticeDeepLink();
        if (string2 != null && (n8 = string2.length()) != 0) {
            c.k((View)object2);
        } else {
            c.g((View)object2);
        }
        View view = baseViewHolder.itemView;
        Intrinsics.g(view, string3);
        q q8 = new q((MineNoticeConfig)object, this);
        c.c(view, 0L, q8, 1, null);
    }
}

