/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.content.Context;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.order.b$a;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog$a;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.ui.widget.y0;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import ss.b;

public final class ShortTvVideoItemView$c
implements com.transsion.shorttv.order.b {
    final /* synthetic */ ShortTvVideoItemView a;
    final /* synthetic */ Subject b;
    final /* synthetic */ int c;
    final /* synthetic */ String d;

    ShortTvVideoItemView$c(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int n8, String string2) {
        this.a = shortTvVideoItemView;
        this.b = subject;
        this.c = n8;
        this.d = string2;
    }

    public static /* synthetic */ Unit c(ShortTvVideoItemView shortTvVideoItemView, String string2) {
        return ShortTvVideoItemView$c.d(shortTvVideoItemView, string2);
    }

    private static final Unit d(ShortTvVideoItemView shortTvVideoItemView, String string2) {
        ShortTvVideoItemView.access$callPayMethod(shortTvVideoItemView, string2);
        return Unit.a;
    }

    public void a(String string2, String string3) {
        Intrinsics.h(string2, "errorCode");
        Intrinsics.h(string3, "errorMsg");
        b$a.a(this, string2, string3);
        a$a a$a = lg.a.a;
        Object object = ShortTvVideoItemView.access$getTAG$p(this.a);
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("callPayMethod onPayFail, errorCode=");
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(", errorMsg=");
        ((StringBuilder)object2).append(string3);
        String string4 = ((StringBuilder)object2).toString();
        a$a.l(a$a, (String)object, string4, false, 4, null);
        object2 = ss.b.a;
        Object object3 = this.b;
        int n8 = this.c;
        ((b)object2).j((Subject)object3, n8, "fail", string3, string2, "play");
        object = ShortTvAlertDialog.e;
        object2 = this.a.getContext();
        int n9 = R$string.short_tv_pay_failed_title;
        string4 = ((Context)object2).getString(n9);
        object2 = "getString(...)";
        Intrinsics.g(string4, (String)object2);
        object3 = this.a.getContext();
        n8 = R$string.short_tv_pay_failed_message;
        String string5 = ((Context)object3).getString(n8);
        Intrinsics.g(string5, (String)object2);
        object3 = this.a.getContext();
        n8 = R$string.short_tv_payment_retry;
        String string6 = ((Context)object3).getString(n8);
        Intrinsics.g(string6, (String)object2);
        object2 = this.a;
        object3 = this.d;
        y0 y02 = new y0((ShortTvVideoItemView)object2, (String)object3);
        object2 = this.a.getContext();
        n9 = R$string.short_tv_payment_cancel;
        String string7 = ((Context)object2).getString(n9);
        object2 = ShortTvAlertDialog$a.b((ShortTvAlertDialog$a)object, string4, string5, string6, y02, string7, null, 32, null);
        object3 = this.a.getContext();
        ((BaseDialog)object2).i0((Context)object3, "ShortTvAlertDialog");
    }

    /*
     * Enabled aggressive block sorting
     */
    public void b(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
        int n8;
        int n9;
        ShortTvVideoItemView$c shortTvVideoItemView$c = this;
        Object object = getPaynicornOrderStatusRespEntity;
        b$a.b(this, getPaynicornOrderStatusRespEntity);
        Object object2 = lg.a.a;
        Object object3 = ShortTvVideoItemView.access$getTAG$p(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("callPayMethod onPurchase, orderStatus=");
        stringBuilder.append(getPaynicornOrderStatusRespEntity);
        String string2 = stringBuilder.toString();
        String[] stringArray = new String[]{string2};
        int n10 = 4;
        int n11 = 0;
        b b9 = null;
        a$a.r((a$a)object2, (String)object3, stringArray, false, n10, null);
        object2 = fs.b.a;
        object3 = this.a.getContext();
        int n12 = R$string.short_tv_pay_series_successfully;
        object3 = ((Context)object3).getString(n12);
        ((fs.b$a)object2).e((CharSequence)object3);
        if (getPaynicornOrderStatusRespEntity != null && (object2 = getPaynicornOrderStatusRespEntity.getOrderStatus()) != null) {
            object2 = StringsKt.v((String)object2);
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == (n12 = 2)) {
            b9 = ss.b.a;
            Subject subject = shortTvVideoItemView$c.b;
            n11 = shortTvVideoItemView$c.c;
            String string3 = "0";
            String string4 = "play";
            String string5 = "success";
            String string6 = "";
            b9.j(subject, n11, string5, string6, string3, string4);
            object = ShortTvVideoItemView.access$getMShortTvViewModel$p(shortTvVideoItemView$c.a);
            if (object != null) {
                n9 = 1;
                ((ShortTvViewModel)object).R0(n9);
            }
            object = shortTvVideoItemView$c.a;
            object2 = ShortTvVideoItemView.access$getOrPlayer$p((ShortTvVideoItemView)object);
            object3 = ShortTvVideoItemView.access$getOrPlayerView$p(shortTvVideoItemView$c.a);
            e e9 = ShortTvVideoItemView.access$getData$p(shortTvVideoItemView$c.a);
            ((ShortTvVideoItemView)object).updateShortTvInfo((g)object2, (ORPlayerView)object3, e9);
            return;
        }
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == (n12 = 3)) {
            b9 = ss.b.a;
            Subject subject = shortTvVideoItemView$c.b;
            n11 = shortTvVideoItemView$c.c;
            String string7 = "0";
            String string8 = "play";
            String string9 = "cancel";
            String string10 = "";
            b9.j(subject, n11, string9, string10, string7, string8);
            return;
        }
        b b10 = ss.b.a;
        Subject subject = shortTvVideoItemView$c.b;
        int n13 = shortTvVideoItemView$c.c;
        if (object == null || (object = getPaynicornOrderStatusRespEntity.getDescription()) == null) {
            object = "";
        }
        Object object4 = object;
        if (object2 == null || (object = ((Integer)object2).toString()) == null) {
            object = "-1";
        }
        String string11 = "play";
        String string12 = "fail";
        b10.j(subject, n13, string12, (String)object4, (String)object, string11);
    }
}

