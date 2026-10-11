/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.ui;

import android.os.BaseBundle;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.MovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.text.b;
import au.c;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.subroom.ui.WarningMessageDialog$a;
import com.transsion.subroom.ui.WarningMessageDialog$bindingInflater$1;
import com.transsion.subroom.ui.a;
import com.transsion.usercenter.message.detail.CustomURLSpan;
import com.transsnet.downloader.R$style;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import oh.f;

public final class WarningMessageDialog
extends BaseViewBindingDialog {
    public static final WarningMessageDialog$a d;

    static {
        WarningMessageDialog$a warningMessageDialog$a;
        d = warningMessageDialog$a = new WarningMessageDialog$a(null);
    }

    public static /* synthetic */ void p0(WarningMessageDialog warningMessageDialog, View view) {
        WarningMessageDialog.q0(warningMessageDialog, view);
    }

    private static final void q0(WarningMessageDialog warningMessageDialog, View view) {
        warningMessageDialog.dismissAllowingStateLoss();
    }

    public Function3 n0() {
        return WarningMessageDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
        super.onCreate(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        int n8;
        WarningMessageDialog warningMessageDialog = this;
        int n9 = 1;
        int n10 = 0;
        Object object = null;
        Object object2 = view;
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        Object object3 = this.getArguments();
        object2 = "message";
        Object object4 = null;
        object3 = object3 != null ? ((BaseBundle)object3).getString((String)object2) : null;
        Pair[] pairArray = "";
        if (object3 == null) {
            object3 = pairArray;
        }
        Object object5 = this.getArguments();
        String string2 = "reason";
        if (object5 != null) {
            object5 = object5.getString(string2);
        } else {
            n8 = 0;
            object5 = null;
        }
        if (object5 != null) {
            pairArray = object5;
        }
        object5 = b.a((String)object3, 0);
        Intrinsics.g(object5, "fromHtml(...)");
        SpannableString spannableString = new SpannableString((CharSequence)object5);
        n8 = spannableString.length();
        object5 = spannableString.getSpans(0, n8, URLSpan.class);
        String string3 = "getSpans(...)";
        Intrinsics.g(object5, string3);
        int n11 = ((URLSpan[])object5).length;
        for (int i8 = 0; i8 < n11; i8 += n9) {
            Object object6 = object5[i8];
            int n12 = spannableString.getSpanStart(object6);
            int n13 = spannableString.getSpanEnd(object6);
            spannableString.removeSpan(object6);
            int n14 = -1;
            if (n12 != n14 && n13 != n14) {
                object6 = ((URLSpan)object6).getURL();
                object = "getURL(...)";
                Intrinsics.g(object6, (String)object);
                CustomURLSpan customURLSpan = new CustomURLSpan((String)object6);
                n10 = 33;
                spannableString.setSpan(customURLSpan, n12, n13, n10);
            }
            n10 = 0;
            object = null;
        }
        object = (c)this.o0();
        if (object != null && (object = ((c)object).c) != null) {
            ((TextView)object).setText(spannableString);
        }
        if ((object = (c)this.o0()) != null && (object = ((c)object).c) != null) {
            object5 = new f(null);
            ((TextView)object).setMovementMethod((MovementMethod)object5);
        }
        if ((object = (c)this.o0()) != null && (object = ((c)object).b) != null) {
            object4 = new a(warningMessageDialog);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
        }
        warningMessageDialog.setCancelable(false);
        object4 = i.a;
        object3 = TuplesKt.a(object2, object3);
        object2 = TuplesKt.a(string2, pairArray);
        pairArray = new Pair[2];
        pairArray[0] = object3;
        pairArray[n9] = object2;
        Map map2 = MapsKt.l(pairArray);
        ((i)object4).r("app_warning_dialog", map2);
    }
}

