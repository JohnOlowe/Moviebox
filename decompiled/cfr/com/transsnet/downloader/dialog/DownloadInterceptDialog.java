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
import com.transsnet.downloader.dialog.DownloadInterceptDialog$a;
import com.transsnet.downloader.dialog.g;
import com.transsnet.downloader.dialog.h;
import com.transsnet.downloader.dialog.i;
import com.transsnet.downloader.manager.f;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadInterceptDialog
extends BaseDialog {
    public static final DownloadInterceptDialog$a g;
    private Function0 c;
    private Function1 d;
    private py.g e;
    private boolean f;

    static {
        DownloadInterceptDialog$a downloadInterceptDialog$a;
        g = downloadInterceptDialog$a = new DownloadInterceptDialog$a(null);
    }

    public DownloadInterceptDialog() {
        int n8 = R$layout.dialog_download_intercept;
        super(n8);
    }

    public static /* synthetic */ void n0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.t0(downloadInterceptDialog, view);
    }

    public static /* synthetic */ void o0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.s0(downloadInterceptDialog, view);
    }

    public static /* synthetic */ void p0(DownloadInterceptDialog downloadInterceptDialog, View view) {
        DownloadInterceptDialog.r0(downloadInterceptDialog, view);
    }

    private final void q0(View object) {
        View.OnClickListener onClickListener;
        this.e = object = py.g.a((View)object);
        if (object != null && (object = ((py.g)object).c) != null) {
            onClickListener = new g(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((py.g)object).b) != null) {
            onClickListener = new h(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.e) != null && (object = ((py.g)object).f) != null) {
            onClickListener = new i(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void r0(DownloadInterceptDialog downloadInterceptDialog, View object) {
        object = downloadInterceptDialog.d;
        if (object != null) {
            int n8 = com.transsnet.downloader.manager.f.a.d();
            Integer n9 = n8;
            object.invoke(n9);
        }
        object = new Object();
        object.put("type", "watch_ad");
        downloadInterceptDialog.u0((Map)object);
        downloadInterceptDialog.f = true;
    }

    private static final void s0(DownloadInterceptDialog downloadInterceptDialog, View object) {
        object = downloadInterceptDialog.d;
        if (object != null) {
            int n8 = com.transsnet.downloader.manager.f.a.c();
            Integer n9 = n8;
            object.invoke(n9);
        }
        object = new Object();
        object.put("type", "share");
        downloadInterceptDialog.u0((Map)object);
        downloadInterceptDialog.f = true;
        downloadInterceptDialog.dismissAllowingStateLoss();
    }

    private static final void t0(DownloadInterceptDialog downloadInterceptDialog, View hashMap) {
        hashMap = new HashMap<String, String>();
        hashMap.put("type", "back");
        downloadInterceptDialog.u0(hashMap);
        downloadInterceptDialog.f = true;
        downloadInterceptDialog.dismissAllowingStateLoss();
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
        hj.i.a.D("download_intercept", hashMap);
    }

    public final void u0(Map map2) {
        String string2 = "map";
        Intrinsics.h(map2, string2);
        boolean bl = this.f;
        if (bl) {
            return;
        }
        hj.i.a.p("download_intercept", map2);
    }
}

