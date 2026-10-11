/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.transsion.shorttv.base.dialog.BaseViewBindingDialog;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog$a;
import com.transsion.shorttv.ui.dialog.ShortTvAlertDialog$bindingInflater$1;
import com.transsion.shorttv.ui.dialog.a;
import com.transsion.shorttv.ui.dialog.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import ms.r;

public final class ShortTvAlertDialog
extends BaseViewBindingDialog {
    public static final ShortTvAlertDialog$a e;
    private Function0 c;
    private Function0 d;

    static {
        ShortTvAlertDialog$a shortTvAlertDialog$a;
        e = shortTvAlertDialog$a = new ShortTvAlertDialog$a(null);
    }

    public static /* synthetic */ void n0(ShortTvAlertDialog shortTvAlertDialog, View view) {
        ShortTvAlertDialog.r0(shortTvAlertDialog, view);
    }

    public static /* synthetic */ void o0(ShortTvAlertDialog shortTvAlertDialog, View view) {
        ShortTvAlertDialog.s0(shortTvAlertDialog, view);
    }

    public static final /* synthetic */ void p0(ShortTvAlertDialog shortTvAlertDialog, Function0 function0) {
        shortTvAlertDialog.c = function0;
    }

    public static final /* synthetic */ void q0(ShortTvAlertDialog shortTvAlertDialog, Function0 function0) {
        shortTvAlertDialog.d = function0;
    }

    private static final void r0(ShortTvAlertDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((ShortTvAlertDialog)object).c;
        if (object != null) {
            object.invoke();
        }
    }

    private static final void s0(ShortTvAlertDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((ShortTvAlertDialog)object).d;
        if (object != null) {
            object.invoke();
        }
    }

    public Function3 l0() {
        return ShortTvAlertDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setStyle(1, 0);
        this.setCancelable(false);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            ColorDrawable colorDrawable = new ColorDrawable(0);
            window.setBackgroundDrawable(colorDrawable);
            window.addFlags(2);
            window.setDimAmount(0.5f);
            int n8 = 17;
            window.setGravity(n8);
        }
        return object;
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object = (r)this.m0();
        if (object == null) {
            return;
        }
        object2 = this.getArguments();
        if (object2 == null) {
            return;
        }
        object3 = ((r)object).e;
        String string2 = "";
        Object object4 = ((BaseBundle)object2).getString("title", string2);
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ((r)object).d;
        object4 = ((BaseBundle)object2).getString("message", string2);
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ((r)object).b;
        object4 = ((BaseBundle)object2).getString("primary_btn_text", string2);
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ((r)object).b;
        object4 = new a(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        object3 = "secondary_btn_text";
        object2 = ((BaseBundle)object2).getString((String)object3);
        if (object2 != null && (n8 = object2.length()) != 0) {
            object3 = ((r)object).c;
            object4 = null;
            ((View)object3).setVisibility(0);
            object3 = ((r)object).c;
            ((TextView)object3).setText((CharSequence)object2);
            object = ((r)object).c;
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

