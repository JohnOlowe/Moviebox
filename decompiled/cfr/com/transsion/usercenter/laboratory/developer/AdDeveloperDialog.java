/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory.developer;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.developer.AdDeveloperDialog$a;
import fw.q;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qw.a;
import qw.b;
import qw.c;
import ti.m;
import ti.p;

public final class AdDeveloperDialog
extends BaseDialog {
    private Function0 c;

    public AdDeveloperDialog() {
        int n8 = R$layout.ad_dialog_developer;
        super(n8);
    }

    public static /* synthetic */ void n0(AdDeveloperDialog adDeveloperDialog, View view) {
        AdDeveloperDialog.p0(adDeveloperDialog, view);
    }

    public static /* synthetic */ void o0(q q8, AdDeveloperDialog adDeveloperDialog, View view) {
        AdDeveloperDialog.q0(q8, adDeveloperDialog, view);
    }

    private static final void p0(AdDeveloperDialog adDeveloperDialog, View view) {
        adDeveloperDialog.dismissAllowingStateLoss();
    }

    private static final void q0(q object, AdDeveloperDialog object2, View object3) {
        object3 = ((q)object).d.getText().toString();
        Object object4 = Locale.ROOT;
        object3 = ((String)object3).toLowerCase((Locale)object4);
        Intrinsics.g(object3, "toLowerCase(...)");
        object4 = m.a;
        c c9 = qw.c.a;
        String string2 = c9.a();
        boolean bl = ((m)object4).d((String)object3, string2);
        if (bl) {
            object = object2.c;
            if (object != null) {
                object.invoke();
            }
            object = p.a.c();
            c9.c((String)object);
            object2.dismissAllowingStateLoss();
        } else {
            object2 = new Object[]{};
            object3 = "\u5bc6\u7801\u9519\u8bef\uff0c\u8bf7\u91cd\u65b0\u8f93\u5165\uff01";
            ToastUtils.s((String)object3, object2);
            object = ((q)object).d;
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setCancelable(false);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = q.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = ((q)object).b;
        Object object3 = new a(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((q)object).c;
        object3 = new b((q)object, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        ((q)object).e.setBoxBackgroundColor(0);
        object2 = ((q)object).d;
        Intrinsics.g(object2, "etPwd");
        object3 = new AdDeveloperDialog$a((q)object);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
    }

    public final AdDeveloperDialog r0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.c = function0;
        return this;
    }
}

