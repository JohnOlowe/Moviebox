/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.dialog.NoSubtitleTipDialog$a;
import com.transsion.postdetail.ui.dialog.i;
import com.transsion.postdetail.ui.dialog.j;
import com.transsion.postdetail.ui.dialog.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.h;

public final class NoSubtitleTipDialog
extends BaseDialog {
    public static final NoSubtitleTipDialog$a f;
    private Function0 c;
    private h d;
    private boolean e;

    static {
        NoSubtitleTipDialog$a noSubtitleTipDialog$a;
        f = noSubtitleTipDialog$a = new NoSubtitleTipDialog$a(null);
    }

    public NoSubtitleTipDialog() {
        int n8 = R$layout.dialog_no_subtitle_tip_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        NoSubtitleTipDialog.q0(noSubtitleTipDialog, view);
    }

    public static /* synthetic */ void o0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        NoSubtitleTipDialog.r0(noSubtitleTipDialog, view);
    }

    public static /* synthetic */ void p0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        NoSubtitleTipDialog.s0(noSubtitleTipDialog, view);
    }

    private static final void q0(NoSubtitleTipDialog noSubtitleTipDialog, View view) {
        noSubtitleTipDialog.dismissAllowingStateLoss();
    }

    private static final void r0(NoSubtitleTipDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((NoSubtitleTipDialog)object).c;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private static final void s0(NoSubtitleTipDialog noSubtitleTipDialog, View object) {
        boolean bl;
        object = noSubtitleTipDialog.d;
        if (object != null && (object = ((h)object).b) != null) {
            boolean bl2 = noSubtitleTipDialog.e ^ true;
            ((ImageView)object).setSelected(bl2);
        }
        noSubtitleTipDialog.e = bl = noSubtitleTipDialog.e ^ true;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
        int n8 = R$style.NormalDialogThemeTrans;
        this.setStyle(0, n8);
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        boolean bl = this.e;
        if (bl) {
            object = b.a.b();
            string2 = "no_subtitle_tip_again";
            ((MMKV)object).putBoolean(string2, false);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("no_subtitle_tip_again", true);
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.d = object = h.a((View)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = -2;
            ((Window)object).setLayout(n8, n8);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = 17;
            ((Window)object).setGravity(n8);
        }
        if ((object = this.d) != null && (object = ((h)object).d) != null) {
            object2 = new i(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((h)object).e) != null) {
            object2 = new j(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((h)object).c) != null) {
            object2 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

