/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.dialog.DownloadMoreDialog$a;
import com.transsnet.downloader.dialog.j;
import com.transsnet.downloader.dialog.k;
import com.transsnet.downloader.dialog.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p6.d;
import py.h;

public final class DownloadMoreDialog
extends BaseDialog {
    public static final DownloadMoreDialog$a h;
    private h c;
    private l d;
    private Function3 e;
    private Function0 f;
    private List g;

    static {
        DownloadMoreDialog$a downloadMoreDialog$a;
        h = downloadMoreDialog$a = new DownloadMoreDialog$a(null);
    }

    public DownloadMoreDialog() {
        ArrayList arrayList;
        int n8 = R$layout.dialog_download_more;
        super(n8);
        this.g = arrayList = new ArrayList();
    }

    private final void initAdapter() {
        Object object;
        Object object2 = this.g;
        int n8 = CollectionsKt.v((Iterable)object2, 10);
        Object object3 = new ArrayList(n8);
        object2 = object2.iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            object = (String)((Pair)object2.next()).getFirst();
            object3.add(object);
        }
        object2 = CollectionsKt.U0(object3);
        object3 = new l((List)object2);
        object2 = new j(this);
        ((BaseQuickAdapter)object3).w1((d)object2);
        this.d = object3;
        object2 = this.c;
        if (object2 != null && (object2 = ((h)object2).b) != null) {
            object = ((View)object2).getContext();
            object3 = new LinearLayoutManager((Context)object);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            object3 = this.d;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
    }

    public static /* synthetic */ void n0(DownloadMoreDialog downloadMoreDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadMoreDialog.q0(downloadMoreDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void o0(DownloadMoreDialog downloadMoreDialog, View view) {
        DownloadMoreDialog.s0(downloadMoreDialog, view);
    }

    private final void p0(Window window) {
        WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(-1 << -1);
        window.clearFlags(0xC000000);
        window.setStatusBarColor(0);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            com.gyf.immersionbar.h.a(window, false);
            com.cloud.tmc.miniapp.dialog.l.a(window, false);
        }
    }

    private static final void q0(DownloadMoreDialog object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Object object4 = "view";
        Intrinsics.h(object3, (String)object4);
        ((DialogFragment)object).dismissAllowingStateLoss();
        object3 = ((DownloadMoreDialog)object).e;
        if (object3 != null) {
            object4 = n8;
            object2 = ((BaseQuickAdapter)object2).getItem(n8);
            String string2 = "null cannot be cast to non-null type kotlin.String";
            Intrinsics.f(object2, string2);
            object2 = (String)object2;
            object = ((Pair)((DownloadMoreDialog)object).g.get(n8)).getSecond();
            object3.invoke(object4, object2, object);
        }
    }

    private final void r0(View object) {
        this.c = object = py.h.a((View)object);
        if (object != null && (object = ((h)object).c) != null) {
            k k8 = new k(this);
            ((View)object).setOnClickListener(k8);
        }
    }

    private static final void s0(DownloadMoreDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((DownloadMoreDialog)object).f;
        if (object != null) {
            object.invoke();
        }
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
            this.p0(window);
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

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        object = this.getArguments();
        Object object2 = null;
        if (object != null) {
            String string2 = "contents";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            object = null;
        }
        boolean bl = TypeIntrinsics.l(object);
        if (bl) {
            object2 = object;
            object2 = (List)object;
        }
        if (object2 != null) {
            this.g.clear();
            object = this.g;
            object2 = (Collection)object2;
            object.addAll(object2);
        }
        this.r0(view);
        this.initAdapter();
    }

    public final void t0(Function3 function3) {
        Intrinsics.h(function3, "call");
        this.e = function3;
    }
}

