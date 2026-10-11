/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import cn.d;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.MaxHeightNestedScrollView;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.fragment.RestrictTipsDialog$a;
import com.transsion.moviedetail.fragment.h1;
import com.transsion.moviedetail.fragment.i1;
import com.transsion.moviedetail.fragment.j1;
import com.transsion.moviedetail.fragment.k1;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class RestrictTipsDialog
extends BaseDialog {
    public static final RestrictTipsDialog$a i;
    private d c;
    private String d;
    private String e;
    private String f;
    private Function1 g;
    private boolean h;

    static {
        RestrictTipsDialog$a restrictTipsDialog$a;
        i = restrictTipsDialog$a = new RestrictTipsDialog$a(null);
    }

    public RestrictTipsDialog() {
        int n8 = R$layout.dialog_restrict_tips;
        super(n8);
    }

    public static /* synthetic */ void n0(RestrictTipsDialog restrictTipsDialog, View view) {
        RestrictTipsDialog.u0(restrictTipsDialog, view);
    }

    public static /* synthetic */ void o0(RestrictTipsDialog restrictTipsDialog, View view) {
        RestrictTipsDialog.t0(restrictTipsDialog, view);
    }

    public static /* synthetic */ boolean p0(RestrictTipsDialog restrictTipsDialog, DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return RestrictTipsDialog.v0(restrictTipsDialog, dialogInterface, n8, keyEvent);
    }

    public static /* synthetic */ void q0(RestrictTipsDialog restrictTipsDialog, View view) {
        RestrictTipsDialog.s0(restrictTipsDialog, view);
    }

    private final void r0(View object) {
        Object object2;
        this.c = object = cn.d.a((View)object);
        if (object != null && (object = ((d)object).d) != null) {
            int n8 = a0.a(368.0f);
            float f9 = n8;
            ((MaxHeightNestedScrollView)object).setMaxHeight(f9);
        }
        if ((object = this.c) != null && (object = ((d)object).g) != null) {
            object2 = this.d;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).f) != null) {
            object2 = new i1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).e) != null) {
            object2 = new j1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).c) != null) {
            object2 = new k1(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    private static final void s0(RestrictTipsDialog restrictTipsDialog, View object) {
        restrictTipsDialog.w0("confirm");
        object = restrictTipsDialog.g;
        if (object != null) {
            Boolean bl = Boolean.TRUE;
            object.invoke(bl);
        }
        restrictTipsDialog.dismissAllowingStateLoss();
    }

    private static final void t0(RestrictTipsDialog restrictTipsDialog, View object) {
        restrictTipsDialog.w0("btn_back");
        restrictTipsDialog.h = false;
        object = restrictTipsDialog.g;
        if (object != null) {
            Boolean bl = Boolean.FALSE;
            object.invoke(bl);
        }
        restrictTipsDialog.dismissAllowingStateLoss();
    }

    private static final void u0(RestrictTipsDialog restrictTipsDialog, View object) {
        boolean bl;
        object = restrictTipsDialog.c;
        if (object != null && (object = ((d)object).b) != null) {
            boolean bl2 = restrictTipsDialog.h ^ true;
            ((ImageView)object).setSelected(bl2);
        }
        restrictTipsDialog.h = bl = restrictTipsDialog.h ^ true;
    }

    private static final boolean v0(RestrictTipsDialog restrictTipsDialog, DialogInterface object, int n8, KeyEvent object2) {
        int n9 = 4;
        if (n8 == n9 && (n9 = ((KeyEvent)object2).getAction()) == (n8 = 1)) {
            restrictTipsDialog.w0("action_back");
            restrictTipsDialog.h = false;
            object = restrictTipsDialog.g;
            if (object != null) {
                object2 = Boolean.FALSE;
                object.invoke(object2);
            }
            restrictTipsDialog.dismissAllowingStateLoss();
            return n8 != 0;
        }
        return false;
    }

    private final void w0(String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("opt_type", string2);
        boolean bl = this.h;
        string2 = String.valueOf(bl);
        hashMap.put("not_show_select", string2);
        string2 = this.f;
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        String string4 = "subject_id";
        hashMap.put(string4, string2);
        string2 = this.e;
        if (string2 != null) {
            string3 = string2;
        }
        hashMap.put("page_from", string3);
        hj.i.a.p("restrict_tips_dialog", hashMap);
    }

    private final void x0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = this.e;
        String string3 = "";
        if (string2 == null) {
            string2 = string3;
        }
        String string4 = "page_from";
        hashMap.put(string4, string2);
        string2 = this.f;
        if (string2 != null) {
            string3 = string2;
        }
        hashMap.put("subject_id", string3);
        hj.i.a.s("restrict_tips_dialog", "dialog_show", hashMap);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.setCancelable(false);
        int n8 = R$style.NormalDialogTheme;
        this.setStyle(0, n8);
        object = this.getArguments();
        if (object != null) {
            String string2;
            this.d = string2 = ((BaseBundle)object).getString("tips");
            this.e = string2 = ((BaseBundle)object).getString("page_from");
            string2 = "subject_id";
            this.f = object = ((BaseBundle)object).getString(string2);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        boolean bl = this.h;
        if (bl) {
            MMKV mMKV = b.a.b();
            String string2 = "restrict_tips_dialog_again";
            mMKV.putBoolean(string2, false);
        }
    }

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        int n8 = y.e();
        float f9 = 80.0f;
        int n9 = a0.a(f9);
        n8 -= n9;
        Object object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n10 = -2;
            ((Window)object2).setLayout(n8, n10);
            n8 = 17;
            ((Window)object2).setGravity(n8);
        }
        if ((object = this.getDialog()) != null) {
            object2 = new h1(this);
            ((Dialog)object).setOnKeyListener((DialogInterface.OnKeyListener)object2);
        }
        this.x0();
        this.r0(view);
    }

    public final void y0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.g = function1;
    }
}

