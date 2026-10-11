/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.order.b$a;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog$a;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTvDownloadReBaseFragment;
import com.transsion.shorttv.ui.fragment.download.y;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import ss.b;

public final class ShortTVDownloadReFragment$d
implements com.transsion.shorttv.order.b {
    final /* synthetic */ ShortTVDownloadReFragment a;
    final /* synthetic */ Subject b;
    final /* synthetic */ int c;
    final /* synthetic */ Context d;
    final /* synthetic */ String e;

    ShortTVDownloadReFragment$d(ShortTVDownloadReFragment shortTVDownloadReFragment, Subject subject, int n8, Context context, String string2) {
        this.a = shortTVDownloadReFragment;
        this.b = subject;
        this.c = n8;
        this.d = context;
        this.e = string2;
    }

    public static /* synthetic */ Unit c(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2, Subject subject, int n8) {
        return ShortTVDownloadReFragment$d.d(shortTVDownloadReFragment, string2, subject, n8);
    }

    private static final Unit d(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2, Subject subject, int n8) {
        ShortTVDownloadReFragment.G0(shortTVDownloadReFragment, string2, subject, n8);
        return Unit.a;
    }

    public void a(String string2, String string3) {
        Intrinsics.h(string2, "errorCode");
        Intrinsics.h(string3, "errorMsg");
        b$a.a(this, string2, string3);
        a$a a$a = lg.a.a;
        Object object = this.a.getTAG();
        Intrinsics.g(object, "<get-TAG>(...)");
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
        ((b)object2).j((Subject)object3, n8, "fail", string3, string2, "download");
        object = ShortTvAlertDialog.e;
        object2 = this.d;
        int n9 = R$string.short_tv_pay_failed_title;
        string4 = ((Context)object2).getString(n9);
        object2 = "getString(...)";
        Intrinsics.g(string4, (String)object2);
        object3 = this.d;
        n8 = R$string.short_tv_pay_failed_message;
        String string5 = ((Context)object3).getString(n8);
        Intrinsics.g(string5, (String)object2);
        object3 = this.d;
        n8 = R$string.short_tv_payment_retry;
        String string6 = ((Context)object3).getString(n8);
        Intrinsics.g(string6, (String)object2);
        object2 = this.a;
        object3 = this.e;
        Subject subject = this.b;
        int n10 = this.c;
        y y8 = new y((ShortTVDownloadReFragment)object2, (String)object3, subject, n10);
        object2 = this.d;
        n9 = R$string.short_tv_payment_cancel;
        String string7 = ((Context)object2).getString(n9);
        object2 = ShortTvAlertDialog$a.b((ShortTvAlertDialog$a)object, string4, string5, string6, y8, string7, null, 32, null);
        object3 = this.d;
        ((BaseDialog)object2).i0((Context)object3, "ShortTvAlertDialog");
    }

    /*
     * Enabled aggressive block sorting
     */
    public void b(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity) {
        String string2;
        int n8;
        int n9;
        Object object;
        ShortTVDownloadReFragment$d shortTVDownloadReFragment$d = this;
        b$a.b(this, getPaynicornOrderStatusRespEntity);
        object = getPaynicornOrderStatusRespEntity != null && (object = getPaynicornOrderStatusRespEntity.getOrderStatus()) != null ? StringsKt.v((String)object) : null;
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 2)) {
            b b9 = ss.b.a;
            Subject subject = shortTVDownloadReFragment$d.b;
            int n10 = shortTVDownloadReFragment$d.c;
            String string3 = "0";
            String string4 = "download";
            String string5 = "success";
            String string6 = "";
            b9.j(subject, n10, string5, string6, string3, string4);
            object = shortTVDownloadReFragment$d.a.h0();
            n9 = 1;
            if (object != null) {
                ((ShortTvDownloadViewModel)object).s(n9);
            }
            shortTVDownloadReFragment$d.a.g0().R0(n9);
            shortTVDownloadReFragment$d.a.g0().S0();
            ShortTVDownloadReFragment.P0(shortTVDownloadReFragment$d.a);
            object = shortTVDownloadReFragment$d.a;
            Object object2 = ((ShortTvDownloadReBaseFragment)object).h0();
            long l8 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            ShortTVDownloadReFragment.M0((ShortTVDownloadReFragment)object, l8);
            return;
        }
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 3)) {
            b b10 = ss.b.a;
            Subject subject = shortTVDownloadReFragment$d.b;
            int n11 = shortTVDownloadReFragment$d.c;
            String string7 = "0";
            String string8 = "download";
            String string9 = "cancel";
            String string10 = "";
            b10.j(subject, n11, string9, string10, string7, string8);
            return;
        }
        b b11 = ss.b.a;
        Subject subject = shortTVDownloadReFragment$d.b;
        int n12 = shortTVDownloadReFragment$d.c;
        if (getPaynicornOrderStatusRespEntity == null || (string2 = getPaynicornOrderStatusRespEntity.getDescription()) == null) {
            string2 = "";
        }
        String string11 = string2;
        if (object == null || (object = ((Integer)object).toString()) == null) {
            object = "-1";
        }
        String string12 = "download";
        String string13 = "fail";
        b11.j(subject, n12, string13, string11, (String)object, string12);
    }
}

