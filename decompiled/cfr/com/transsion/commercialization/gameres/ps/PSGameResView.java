/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.gameres.GameResView;
import com.transsion.commercialization.gameres.ps.c;
import com.transsion.commercialization.pslink.PsLinkDownLoadButton;
import com.transsion.commercialization.pslink.PsLinkServiceHelper;
import com.transsion.memberapi.IMemberApi;
import kotlin.jvm.internal.Intrinsics;
import mk.a;
import nh.m;
import uh.b;
import uh.b$a;

public final class PSGameResView
extends GameResView {
    public PSGameResView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public PSGameResView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public PSGameResView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public static /* synthetic */ void h(PSGameResView pSGameResView, a a9, View view) {
        PSGameResView.k(pSGameResView, a9, view);
    }

    private final void i(a object) {
        Object object2;
        Object object3 = PsLinkServiceHelper.a;
        boolean bl = ((PsLinkServiceHelper)object3).k();
        if (bl) {
            ((PsLinkServiceHelper)object3).h();
        }
        RecommendInfo recommendInfo = ((a)object).i();
        Object object4 = qi.b.a;
        boolean n8 = false;
        object3 = null;
        if (recommendInfo != null) {
            object2 = recommendInfo.getPackageName();
        } else {
            bl = false;
            object2 = null;
        }
        bl = ((qi.b)object4).c((String)object2);
        if (bl) {
            boolean bl2;
            if (recommendInfo != null) {
                object3 = recommendInfo.getPackageName();
            }
            if (!(bl2 = ((qi.b)object4).o((String)object3))) {
                int n9 = 8;
                boolean bl3 = true;
                String string2 = "PSGame";
                qi.b.b((qi.b)object4, recommendInfo, bl3, string2, null, n9, null);
            }
            object3 = "open";
        } else {
            object3 = m.a;
            boolean bl4 = ((m)object3).e();
            if (!bl4) {
                object = b.a;
                int n10 = R$string.no_network_toast;
                ((b$a)object).d(n10);
                return;
            }
            int n11 = 8;
            boolean bl5 = true;
            String string3 = "PSGame";
            qi.b.b((qi.b)object4, recommendInfo, bl5, string3, null, n11, null);
            this.j();
            object3 = "install";
        }
        object2 = nk.a.a;
        object4 = this.getGamePageStyle();
        ((nk.a)object2).e((a)object, (String)object4, (String)object3);
    }

    private final void j() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.v();
        }
    }

    private static final void k(PSGameResView pSGameResView, a a9, View view) {
        pSGameResView.i(a9);
    }

    public void setContent(a a9) {
        Intrinsics.h(a9, "info");
        super.setContent(a9);
        PsLinkServiceHelper.a.h();
        Object object = this.getViewBinding().c;
        Intrinsics.g(object, "tvAhaBtn");
        jg.c.h((View)object);
        object = this.getViewBinding().e;
        Object object2 = "tvPsBtn";
        Intrinsics.g(object, (String)object2);
        jg.c.k((View)object);
        object = this.getViewBinding().e;
        Intrinsics.g(object, (String)object2);
        jg.c.k((View)object);
        object = a9.i();
        if (object != null) {
            object2 = this.getViewBinding().e;
            ((PsLinkDownLoadButton)object2).setItemInfo((RecommendInfo)object);
        }
        object = this.getViewBinding().e;
        object2 = new c(this, a9);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

