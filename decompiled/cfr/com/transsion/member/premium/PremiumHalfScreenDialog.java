/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import bk.g;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.premium.l;
import com.transsion.member.premium.m;
import com.transsion.member.premium.n;
import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.MemberSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumHalfScreenDialog
extends BaseDialog {
    private g c;
    private String d;
    private String e;
    private String f;
    private String g;

    public PremiumHalfScreenDialog() {
        String string2;
        int n8 = R$layout.premium_half_screen_dialog_layout;
        super(n8);
        this.d = string2 = "";
        this.e = string2;
        this.f = string2;
        this.g = string2;
    }

    public static /* synthetic */ Unit n0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        return PremiumHalfScreenDialog.r0(premiumHalfScreenDialog);
    }

    public static /* synthetic */ Unit o0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        return PremiumHalfScreenDialog.q0(premiumHalfScreenDialog);
    }

    public static /* synthetic */ void p0(PremiumHalfScreenDialog premiumHalfScreenDialog, View view) {
        PremiumHalfScreenDialog.s0(premiumHalfScreenDialog, view);
    }

    private static final Unit q0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    private static final Unit r0(PremiumHalfScreenDialog premiumHalfScreenDialog) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    private static final void s0(PremiumHalfScreenDialog premiumHalfScreenDialog, View view) {
        premiumHalfScreenDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Object object3;
        int n8;
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        m m8 = null;
        if (object2 != null) {
            ((Dialog)object2).setCancelable(false);
        }
        if ((object2 = this.getDialog()) != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = 0;
            object3 = null;
            ((Window)object2).setDimAmount(0.0f);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = -1;
            ((Window)object2).setLayout(n8, n8);
        }
        this.c = object = bk.g.a((View)object);
        object = this.getContext();
        if (object != null) {
            Context context = this.requireContext();
            Intrinsics.g(context, "requireContext(...)");
            int n9 = 6;
            object3 = object;
            object = new MemberLayoutView(context, null, 0, n9, null);
            object2 = this.g;
            object3 = "";
            if (object2 == null) {
                object2 = object3;
            }
            ((MemberLayoutView)object).setPageName((String)object2);
            object2 = this.e;
            if (object2 == null) {
                object2 = object3;
            }
            ((MemberLayoutView)object).setTraceId((String)object2);
            object2 = this.d;
            if (object2 == null) {
                object2 = object3;
            }
            ((MemberLayoutView)object).setSceneId((String)object2);
            object2 = this.f;
            if (object2 != null) {
                object3 = object2;
            }
            ((MemberLayoutView)object).setSubjectId((String)object3);
            ((MemberLayoutView)object).setScreenState(0);
            object2 = new l(this);
            m8 = new m(this);
            object3 = MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG;
            context = null;
            ((MemberLayoutView)object).init((Function0)object2, m8, (MemberSource)object3, null);
            object2 = this.c;
            if (object2 != null && (object2 = ((g)object2).c) != null) {
                ((ViewGroup)object2).addView((View)object);
            }
        }
        if ((object = this.c) != null && (object = ((g)object).b) != null) {
            object2 = new n(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void t0(String string2) {
        this.g = string2;
    }

    public final void u0(String string2) {
        this.d = string2;
    }

    public final void v0(String string2) {
        this.f = string2;
    }

    public final void w0(String string2) {
        this.e = string2;
    }
}

