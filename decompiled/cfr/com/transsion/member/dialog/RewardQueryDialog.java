/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.a;
import com.transsion.member.dialog.RewardQueryDialog$a;
import com.transsion.member.dialog.g0;
import com.transsion.member.dialog.h0;
import kotlin.jvm.internal.Intrinsics;
import wm.e;

public final class RewardQueryDialog
extends BaseDialog {
    public static final RewardQueryDialog$a e;
    public static final int f;
    private e c;
    private String d;

    static {
        RewardQueryDialog$a rewardQueryDialog$a;
        e = rewardQueryDialog$a = new RewardQueryDialog$a(null);
        f = 8;
    }

    public RewardQueryDialog() {
        int n8 = R$layout.dialog_fragment_reward_query;
        super(n8);
    }

    public static /* synthetic */ void n0(RewardQueryDialog rewardQueryDialog, View view) {
        RewardQueryDialog.p0(rewardQueryDialog, view);
    }

    public static /* synthetic */ void o0(RewardQueryDialog rewardQueryDialog, View view) {
        RewardQueryDialog.q0(rewardQueryDialog, view);
    }

    private static final void p0(RewardQueryDialog rewardQueryDialog, View view) {
        rewardQueryDialog.dismissAllowingStateLoss();
    }

    private static final void q0(RewardQueryDialog rewardQueryDialog, View view) {
        rewardQueryDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        a a9 = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        a9.a(string2);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        String string2 = this.d;
        bundle.putString("title", string2);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int bl = -1;
            int n8 = -2;
            ((Window)object2).setLayout(bl, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = false;
            string2 = null;
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.c = object = wm.e.a((View)object);
        if (object != null && (object = ((e)object).f) != null) {
            object2 = new g0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((e)object).g) != null) {
            object2 = this.d;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.c) != null && (object = ((e)object).d) != null) {
            object2 = new h0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

