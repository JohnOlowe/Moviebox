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
import androidx.appcompat.app.w;
import androidx.fragment.app.FragmentManager;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.dialog.LocalFileErrorDialog$a;
import com.transsnet.downloader.dialog.d0;
import com.transsnet.downloader.dialog.e0;
import com.transsnet.downloader.dialog.f0;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import py.m;

public final class LocalFileErrorDialog
extends BaseDialog {
    public static final LocalFileErrorDialog$a g;
    private Function0 c;
    private Function1 d;
    private m e;
    private boolean f;

    static {
        LocalFileErrorDialog$a localFileErrorDialog$a;
        g = localFileErrorDialog$a = new LocalFileErrorDialog$a(null);
    }

    public LocalFileErrorDialog() {
        int n8 = R$layout.dialog_local_file_error;
        super(n8);
    }

    public static /* synthetic */ void n0(LocalFileErrorDialog localFileErrorDialog, View view) {
        LocalFileErrorDialog.t0(localFileErrorDialog, view);
    }

    public static /* synthetic */ void o0(LocalFileErrorDialog localFileErrorDialog, View view) {
        LocalFileErrorDialog.s0(localFileErrorDialog, view);
    }

    public static /* synthetic */ void p0(LocalFileErrorDialog localFileErrorDialog, View view) {
        LocalFileErrorDialog.r0(localFileErrorDialog, view);
    }

    private final void q0(View object) {
        View.OnClickListener onClickListener;
        this.e = object = m.a((View)object);
        if (object != null && (object = ((m)object).c) != null) {
            onClickListener = new d0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((m)object).b) != null) {
            onClickListener = new e0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((m)object).d) != null) {
            onClickListener = new f0(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void r0(LocalFileErrorDialog localFileErrorDialog, View hashMap) {
        hashMap = localFileErrorDialog.d;
        int n8 = 1;
        if (hashMap != null) {
            Integer n9 = n8;
            hashMap.invoke(n9);
        }
        hashMap = new HashMap<String, String>();
        hashMap.put("type", "download");
        localFileErrorDialog.u0(hashMap);
        localFileErrorDialog.f = n8;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    private static final void s0(LocalFileErrorDialog localFileErrorDialog, View object) {
        object = localFileErrorDialog.d;
        if (object != null) {
            int n8 = 2;
            Integer n9 = n8;
            object.invoke(n9);
        }
        object = new Object();
        object.put("type", "delete");
        localFileErrorDialog.u0((Map)object);
        localFileErrorDialog.f = true;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    private static final void t0(LocalFileErrorDialog localFileErrorDialog, View hashMap) {
        hashMap = new HashMap<String, String>();
        hashMap.put("type", "close");
        localFileErrorDialog.u0(hashMap);
        localFileErrorDialog.f = true;
        localFileErrorDialog.dismissAllowingStateLoss();
    }

    private final void u0(Map map2) {
        boolean bl = this.f;
        if (bl) {
            return;
        }
        i.a.p("local_file_do_not_exist", map2);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        w w8 = new w((Context)object, n8);
        Window window = w8.getWindow();
        if (window != null) {
            int n9;
            window.setGravity(17);
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n9 = a9.b((Context)object);
            n9 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        w8.setCancelable(false);
        w8.setCanceledOnTouchOutside(false);
        return w8;
    }

    public void onDestroyView() {
        super.onDestroyView();
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("type", "others");
        this.u0(hashMap);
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
        this.q0(view);
    }

    public void show(FragmentManager hashMap, String string2) {
        Intrinsics.h(hashMap, "manager");
        super.show((FragmentManager)((Object)hashMap), string2);
        hashMap = new HashMap();
        i.a.D("local_file_do_not_exist", hashMap);
    }

    public final void v0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.d = function1;
    }
}

