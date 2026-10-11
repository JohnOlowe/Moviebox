/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.fragment.DownloadedShortsDialog$a;
import com.transsnet.downloader.fragment.n5;
import com.transsnet.downloader.fragment.o5;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class DownloadedShortsDialog
extends BaseDialog {
    public static final DownloadedShortsDialog$a e;
    private final Handler c;
    private final Runnable d;

    static {
        DownloadedShortsDialog$a downloadedShortsDialog$a;
        e = downloadedShortsDialog$a = new DownloadedShortsDialog$a(null);
    }

    public DownloadedShortsDialog() {
        int n8 = R$layout.dialog_download_shorts_downloaded;
        super(n8);
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.c = object;
        this.d = object = new n5(this);
    }

    public static /* synthetic */ void n0(DownloadedShortsDialog downloadedShortsDialog, View view) {
        DownloadedShortsDialog.q0(downloadedShortsDialog, view);
    }

    public static /* synthetic */ void o0(DownloadedShortsDialog downloadedShortsDialog) {
        DownloadedShortsDialog.p0(downloadedShortsDialog);
    }

    private static final void p0(DownloadedShortsDialog downloadedShortsDialog) {
        block4: {
            boolean bl = downloadedShortsDialog.isAdded();
            if (!bl) break block4;
            bl = downloadedShortsDialog.isResumed();
            if (!bl) break block4;
            try {
                downloadedShortsDialog.dismissAllowingStateLoss();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private static final void q0(DownloadedShortsDialog downloadedShortsDialog, View object) {
        downloadedShortsDialog.r0();
        object = downloadedShortsDialog.getArguments();
        Object object2 = "extra_target_resource_id";
        object = object != null ? ((BaseBundle)object).getString((String)object2) : null;
        object = TheRouter.c("/download/panel_activity").F("extra_page_index", 0).K((String)object2, (String)object);
        object2 = downloadedShortsDialog.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
        downloadedShortsDialog.dismissAllowingStateLoss();
    }

    private final void r0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "short_download_view");
        hashMap.put("module_name", "view");
        i.a.p("", hashMap);
    }

    public boolean b0() {
        return true;
    }

    public void onPause() {
        super.onPause();
        Handler handler = this.c;
        Runnable runnable2 = this.d;
        handler.removeCallbacks(runnable2);
    }

    public void onResume() {
        super.onResume();
        Handler handler = this.c;
        Runnable runnable2 = this.d;
        handler.removeCallbacks(runnable2);
        handler = this.c;
        runnable2 = this.d;
        handler.postDelayed(runnable2, 5000L);
    }

    public void onStart() {
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            int n9 = 0;
            float f9 = 0.0f;
            Object object2 = new ColorDrawable(0);
            ((Window)object).setBackgroundDrawable((Drawable)object2);
            int n10 = 2;
            ((Window)object).clearFlags(n10);
            ((Window)object).addFlags(8);
            int n11 = 32;
            ((Window)object).addFlags(n11);
            ((Window)object).getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.gravity = 49;
            Object object3 = new DisplayMetrics();
            Object object4 = this.requireContext().getSystemService("window");
            String string2 = "null cannot be cast to non-null type android.view.WindowManager";
            Intrinsics.f(object4, string2);
            object4 = ((WindowManager)object4).getDefaultDisplay();
            ((Display)object4).getMetrics((DisplayMetrics)object3);
            layoutParams.width = n8 = a0.a(336.0f);
            layoutParams.height = -2;
            object3 = this.getResources().getConfiguration();
            n8 = ((Configuration)object3).orientation;
            if (n8 == n10) {
                n9 = 1;
                f9 = Float.MIN_VALUE;
            }
            object2 = h.a;
            object3 = this.requireContext();
            object4 = "requireContext(...)";
            Intrinsics.g(object3, (String)object4);
            if (n9 != 0) {
                n9 = 1103101952;
                f9 = 24.0f;
            } else {
                n9 = 1092616192;
                f9 = 10.0f;
            }
            layoutParams.y = n10 = ((h)object2).a((Context)object3, f9);
            ((Window)object).setAttributes(layoutParams);
        }
    }

    public void onViewCreated(View view, Bundle object) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.btn_view;
        view = (TextView)view.findViewById(n8);
        if (view != null) {
            object = new o5(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

