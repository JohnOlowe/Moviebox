/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.dialog.RequestAuthorizationDialog$a;
import com.transsnet.downloader.dialog.g0;
import com.transsnet.downloader.dialog.h0;
import com.transsnet.downloader.util.d;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import py.n;

public final class RequestAuthorizationDialog
extends BaseDialog {
    public static final RequestAuthorizationDialog$a g;
    private Function0 c;
    private Function0 d;
    private n e;
    private boolean f;

    static {
        RequestAuthorizationDialog$a requestAuthorizationDialog$a;
        g = requestAuthorizationDialog$a = new RequestAuthorizationDialog$a(null);
    }

    public RequestAuthorizationDialog() {
        int n8 = R$layout.dialog_request_authorization;
        super(n8);
    }

    public static /* synthetic */ void n0(RequestAuthorizationDialog requestAuthorizationDialog, View view) {
        RequestAuthorizationDialog.r0(requestAuthorizationDialog, view);
    }

    public static /* synthetic */ void o0(RequestAuthorizationDialog requestAuthorizationDialog, View view) {
        RequestAuthorizationDialog.q0(requestAuthorizationDialog, view);
    }

    private final void p0(View object) {
        View.OnClickListener onClickListener;
        this.e = object = n.a((View)object);
        if (object != null && (object = ((n)object).b) != null) {
            onClickListener = new g0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((n)object).c) != null) {
            onClickListener = new h0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void q0(RequestAuthorizationDialog requestAuthorizationDialog, View object) {
        object = requestAuthorizationDialog.d;
        if (object != null) {
            object.invoke();
        }
        object = new Object();
        object.put("type", "allow");
        requestAuthorizationDialog.s0((Map)object);
        requestAuthorizationDialog.f = true;
        requestAuthorizationDialog.dismissAllowingStateLoss();
    }

    private static final void r0(RequestAuthorizationDialog requestAuthorizationDialog, View hashMap) {
        hashMap = new HashMap<String, String>();
        hashMap.put("type", "back");
        requestAuthorizationDialog.s0(hashMap);
        requestAuthorizationDialog.f = true;
        requestAuthorizationDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        c c9 = new c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onDestroyView() {
        super.onDestroyView();
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("type", "others");
        this.s0(hashMap);
        this.f = false;
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.c;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.p0(view);
    }

    public final void s0(Map map2) {
        String string2 = "map";
        Intrinsics.h(map2, string2);
        boolean bl = this.f;
        if (bl) {
            return;
        }
        i.a.p("download_authorization", map2);
    }

    public void show(FragmentManager hashMap, String string2) {
        Intrinsics.h(hashMap, "manager");
        super.show((FragmentManager)((Object)hashMap), string2);
        hashMap = new HashMap<String, String>();
        hashMap.put("action", "show");
        i.a.D("download_authorization", hashMap);
        com.transsnet.downloader.util.d.a.d();
    }

    public final void t0(Function0 function0) {
        Intrinsics.h(function0, "call");
        this.d = function0;
    }
}

