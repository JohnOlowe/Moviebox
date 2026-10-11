package com.transsnet.downloader.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLFrameLayout;
import com.tn.lib.view.CircleProgressBar;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.n;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.a0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import my.f;
import py.c0;
import py.j;
import py.z0;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0003J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u0003J!\u0010'\u001a\u00020\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0%¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u00020\t2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0)¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0003R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010AR$\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010OR\u0016\u0010Z\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010OR\u0016\u0010\\\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u00106R\"\u0010b\u001a\u0010\u0012\f\u0012\n _*\u0004\u0018\u00010^0^0]8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadReDetectorSaveDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "x0", "()I", "Landroid/view/View;", "view", "", "E0", "(Landroid/view/View;)V", "C0", "Lmy/b;", "info", "position", "y0", "(Lmy/b;I)V", "u0", "K0", "w0", "v0", "", "N0", "()Z", "M0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViewModel", "initListener", "Lkotlin/Function1;", "listener", "I0", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "H0", "(Lkotlin/jvm/functions/Function0;)V", "percent", "J0", "(I)V", "onResume", "Lpy/c0;", "c", "Lpy/c0;", "mViewBinding", "", "d", "Ljava/lang/String;", "downloadBtnSaveText", "e", "downloadTitleText", "f", "savedRootPath", "Lcom/transsnet/downloader/adapter/n;", "g", "Lcom/transsnet/downloader/adapter/n;", "listAdapter", "h", "I", "selectedPosition", "i", "Lmy/b;", "selectedInfo", "j", "savedPosition", "k", "Lkotlin/jvm/functions/Function1;", "saveListener", "l", "Lkotlin/jvm/functions/Function0;", "cancelListener", "m", "Z", "isTransferring", "n", "checkTransferFailed", "Lpy/j;", "o", "Lpy/j;", "downloadResPathSaveAllowAccessBinding", "p", "isDocumentTreePermissionChecked", "q", "isDocumentTreePermissionGranted", "r", "curSDRootPath", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "s", "Landroidx/activity/result/b;", "permissionDocumentBeforeQ", "t", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadReDetectorSaveDialog extends BaseDialog {

    /* renamed from: t  reason: collision with root package name */
    public static final a f70750t = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private c0 f70751c;

    /* renamed from: d  reason: collision with root package name */
    private String f70752d;

    /* renamed from: e  reason: collision with root package name */
    private String f70753e;

    /* renamed from: f  reason: collision with root package name */
    private String f70754f = lj.b.f62524a.e();

    /* renamed from: g  reason: collision with root package name */
    private n f70755g;

    /* renamed from: h  reason: collision with root package name */
    private int f70756h = -1;

    /* renamed from: i  reason: collision with root package name */
    private my.b f70757i;

    /* renamed from: j  reason: collision with root package name */
    private int f70758j = -1;

    /* renamed from: k  reason: collision with root package name */
    private Function1 f70759k;

    /* renamed from: l  reason: collision with root package name */
    private Function0 f70760l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f70761m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f70762n;

    /* renamed from: o  reason: collision with root package name */
    private j f70763o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70764p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f70765q;

    /* renamed from: r  reason: collision with root package name */
    private String f70766r = "";

    /* renamed from: s  reason: collision with root package name */
    private final androidx.activity.result.b f70767s;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorSaveDialog a(String str, boolean z10) {
            DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = new DownloadReDetectorSaveDialog();
            downloadReDetectorSaveDialog.setArguments(d.b(TuplesKt.a("extra_download_save_path", str), TuplesKt.a("extra_check_transfer_failed", Boolean.valueOf(z10))));
            return downloadReDetectorSaveDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements androidx.lifecycle.c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70768a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70768a = function1;
        }

        public final Function a() {
            return this.f70768a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f70768a.invoke(obj);
        }
    }

    public DownloadReDetectorSaveDialog() {
        super(R$layout.fragment_download_res_path_save);
        String string = Utils.a().getString(R$string.download_save_to);
        Intrinsics.g(string, "getString(...)");
        this.f70752d = string;
        String string2 = Utils.a().getString(R$string.download_move_to);
        Intrinsics.g(string2, "getString(...)");
        this.f70753e = string2;
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new f.j(), new q(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f70767s = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void A0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        Float f11;
        my.b bVar;
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        z0 z0Var2;
        AppCompatTextView appCompatTextView2;
        z0 z0Var3;
        BLFrameLayout bLFrameLayout;
        z0 z0Var4;
        View view2;
        z0 z0Var5;
        AppCompatTextView appCompatTextView3;
        c0 c0Var = downloadReDetectorSaveDialog.f70751c;
        if (c0Var == null || (z0Var5 = c0Var.f76348b) == null || (appCompatTextView3 = z0Var5.f76726h) == null) {
            f11 = null;
        } else {
            f11 = Float.valueOf(appCompatTextView3.getAlpha());
        }
        if (Intrinsics.b(f11, 1.0f) && !downloadReDetectorSaveDialog.f70761m && (bVar = downloadReDetectorSaveDialog.f70757i) != null) {
            downloadReDetectorSaveDialog.f70761m = true;
            downloadReDetectorSaveDialog.setCancelable(false);
            Function1 function1 = downloadReDetectorSaveDialog.f70759k;
            if (function1 != null) {
                function1.invoke(bVar);
            }
            c0 c0Var2 = downloadReDetectorSaveDialog.f70751c;
            if (!(c0Var2 == null || (z0Var4 = c0Var2.f76348b) == null || (view2 = z0Var4.f76731m) == null)) {
                view2.setVisibility(0);
            }
            c0 c0Var3 = downloadReDetectorSaveDialog.f70751c;
            if (!(c0Var3 == null || (z0Var3 = c0Var3.f76348b) == null || (bLFrameLayout = z0Var3.f76720b) == null)) {
                bLFrameLayout.setVisibility(0);
            }
            if (downloadReDetectorSaveDialog.f70762n) {
                c0 c0Var4 = downloadReDetectorSaveDialog.f70751c;
                if (c0Var4 != null && (z0Var2 = c0Var4.f76348b) != null && (appCompatTextView2 = z0Var2.f76728j) != null) {
                    appCompatTextView2.setText(downloadReDetectorSaveDialog.getString(R$string.download_moving));
                    return;
                }
                return;
            }
            c0 c0Var5 = downloadReDetectorSaveDialog.f70751c;
            if (c0Var5 != null && (z0Var = c0Var5.f76348b) != null && (appCompatTextView = z0Var.f76728j) != null) {
                appCompatTextView.setText(downloadReDetectorSaveDialog.getString(R$string.download_saving));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        z0 z0Var;
        View view2;
        z0 z0Var2;
        BLFrameLayout bLFrameLayout;
        downloadReDetectorSaveDialog.f70761m = false;
        downloadReDetectorSaveDialog.setCancelable(true);
        c0 c0Var = downloadReDetectorSaveDialog.f70751c;
        if (!(c0Var == null || (z0Var2 = c0Var.f76348b) == null || (bLFrameLayout = z0Var2.f76720b) == null)) {
            bLFrameLayout.setVisibility(8);
        }
        c0 c0Var2 = downloadReDetectorSaveDialog.f70751c;
        if (!(c0Var2 == null || (z0Var = c0Var2.f76348b) == null || (view2 = z0Var.f76731m) == null)) {
            view2.setVisibility(8);
        }
        Function0 function0 = downloadReDetectorSaveDialog.f70760l;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void C0() {
        z0 z0Var;
        RecyclerView recyclerView;
        n nVar = new n(true, new ArrayList());
        nVar.w1(new s(this));
        this.f70755g = nVar;
        c0 c0Var = this.f70751c;
        if (c0Var != null && (z0Var = c0Var.f76348b) != null && (recyclerView = z0Var.f76725g) != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = x0();
            }
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f70755g);
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object f02 = baseQuickAdapter.f0(i11);
        Intrinsics.f(f02, "null cannot be cast to non-null type com.transsnet.downloader.bean.DownloadSDCardPathInfo");
        downloadReDetectorSaveDialog.y0((my.b) f02, i11);
    }

    private final void E0(View view) {
        String str;
        boolean z10;
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        z0 z0Var2;
        AppCompatTextView appCompatTextView2;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("extra_download_save_path")) == null) {
            str = lj.b.f62524a.e();
        }
        this.f70754f = str;
        this.f70751c = c0.a(view);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z10 = arguments2.getBoolean("extra_check_transfer_failed");
        } else {
            z10 = false;
        }
        this.f70762n = z10;
        if (z10) {
            c0 c0Var = this.f70751c;
            if (c0Var != null && (z0Var2 = c0Var.f76348b) != null && (appCompatTextView2 = z0Var2.f76729k) != null) {
                String str2 = this.f70753e;
                appCompatTextView2.setText(str2 + "…");
                return;
            }
            return;
        }
        c0 c0Var2 = this.f70751c;
        if (c0Var2 != null && (z0Var = c0Var2.f76348b) != null && (appCompatTextView = z0Var.f76729k) != null) {
            String str3 = this.f70752d;
            appCompatTextView.setText(str3 + "…");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, List list) {
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        z0 z0Var2;
        AppCompatTextView appCompatTextView2;
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.v(aVar, "DownloadReDetectorSaveDialog", "path size = " + size + " ", false, 4, (Object) null);
        c0 c0Var = downloadReDetectorSaveDialog.f70751c;
        if (!(c0Var == null || (z0Var2 = c0Var.f76348b) == null || (appCompatTextView2 = z0Var2.f76726h) == null)) {
            appCompatTextView2.setAlpha(0.5f);
        }
        Intrinsics.e(list);
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            my.b bVar = (my.b) next;
            if (bVar.f()) {
                downloadReDetectorSaveDialog.f70756h = i11;
                downloadReDetectorSaveDialog.f70758j = i11;
                c0 c0Var2 = downloadReDetectorSaveDialog.f70751c;
                if (!(c0Var2 == null || (z0Var = c0Var2.f76348b) == null || (appCompatTextView = z0Var.f76726h) == null)) {
                    appCompatTextView.setAlpha(1.0f);
                }
                downloadReDetectorSaveDialog.f70757i = bVar;
            }
            i11 = i12;
        }
        n nVar = downloadReDetectorSaveDialog.f70755g;
        if (nVar != null) {
            nVar.n1(list);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void G0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() != null) {
                Intent data = activityResult.getData();
                Intrinsics.e(data);
                if (data.getData() != null) {
                    a.C0299a aVar = lg.a.f27369a;
                    Intent data2 = activityResult.getData();
                    Intrinsics.e(data2);
                    Uri data3 = data2.getData();
                    a.C0299a.f(aVar, "DownloadReDetectorSaveDialog", "onStoragePermissionGranted------- uri = " + data3, false, 4, (Object) null);
                    DocumentsUtils documentsUtils = DocumentsUtils.f71871a;
                    Application a11 = Utils.a();
                    String str = downloadReDetectorSaveDialog.f70766r;
                    Intent data4 = activityResult.getData();
                    Intrinsics.e(data4);
                    Uri data5 = data4.getData();
                    Intrinsics.e(data5);
                    documentsUtils.m(a11, str, data5);
                    FragmentActivity requireActivity = downloadReDetectorSaveDialog.requireActivity();
                    String packageName = downloadReDetectorSaveDialog.requireActivity().getPackageName();
                    Intent data6 = activityResult.getData();
                    Intrinsics.e(data6);
                    Uri data7 = data6.getData();
                    Intrinsics.e(data7);
                    requireActivity.grantUriPermission(packageName, data7, 3);
                    ContentResolver contentResolver = downloadReDetectorSaveDialog.requireActivity().getContentResolver();
                    Intent data8 = activityResult.getData();
                    Intrinsics.e(data8);
                    Uri data9 = data8.getData();
                    Intrinsics.e(data9);
                    contentResolver.takePersistableUriPermission(data9, 3);
                    downloadReDetectorSaveDialog.f70765q = true;
                    downloadReDetectorSaveDialog.v0();
                    return;
                }
            }
            downloadReDetectorSaveDialog.f70765q = false;
        }
    }

    private final void K0() {
        ConstraintLayout b11;
        c0 c0Var;
        ViewStub viewStub;
        View inflate;
        int i11;
        if (!(this.f70763o != null || (c0Var = this.f70751c) == null || (viewStub = c0Var.f76349c) == null || (inflate = viewStub.inflate()) == null || !(inflate.getParent() instanceof ViewGroup))) {
            j a11 = j.a(inflate);
            a11.f76485d.setOnClickListener(new r(this));
            AppCompatTextView appCompatTextView = a11.f76484c;
            if (this.f70762n) {
                i11 = R$string.download_allow_access_to_move_tips;
            } else {
                i11 = R$string.download_allow_access_to_save_tips;
            }
            appCompatTextView.setText(getString(i11));
            this.f70763o = a11;
        }
        j jVar = this.f70763o;
        if (jVar != null && (b11 = jVar.getRoot()) != null) {
            c.k(b11);
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        downloadReDetectorSaveDialog.w0();
    }

    private final void M0() {
        try {
            Intent intent = null;
            if (Build.VERSION.SDK_INT >= 24) {
                FragmentActivity activity = getActivity();
                Intrinsics.e(activity);
                StorageVolume a11 = ((StorageManager) activity.getSystemService(StorageManager.class)).getStorageVolume(new File(this.f70766r));
                if (a11 != null) {
                    intent = a11.createAccessIntent((String) null);
                }
            }
            if (intent == null) {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            }
            this.f70767s.a(intent);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private final boolean N0() {
        int i11 = Build.VERSION.SDK_INT;
        if (this.f70764p) {
            return !this.f70765q;
        }
        this.f70764p = true;
        if (i11 <= 28) {
            String str = "";
            for (f fVar : DownloadSDCardUtil.f2278a.b()) {
                if (fVar.c()) {
                    str = fVar.b();
                    this.f70766r = str;
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "DownloadReDetectorSaveDialog", "onStoragePermissionGranted，1  sdRootPath = " + str, false, 4, (Object) null);
            if (str.length() > 0) {
                DocumentsUtils documentsUtils = DocumentsUtils.f71871a;
                Application a11 = Utils.a();
                Intrinsics.g(a11, "getApp(...)");
                boolean d11 = documentsUtils.d(a11, str);
                a.C0299a.f(aVar, "DownloadReDetectorSaveDialog", " check other permission, showOpenDocumentTree = " + d11, false, 4, (Object) null);
                if (d11) {
                    this.f70765q = false;
                    return true;
                }
            }
        }
        this.f70765q = true;
        return false;
    }

    private final void u0() {
        if (!DownloadUtil.f2283a.D() || N0()) {
            K0();
        } else {
            v0();
        }
    }

    private final void v0() {
        ConstraintLayout b11;
        j jVar = this.f70763o;
        if (jVar != null && (b11 = jVar.getRoot()) != null) {
            c.g(b11);
        }
    }

    private final void w0() {
        if (!DownloadUtil.f2283a.D()) {
            a0.f72043a.x();
        } else if (N0()) {
            M0();
        }
    }

    private final int x0() {
        int i11 = getResources().getDisplayMetrics().heightPixels;
        return (i11 - (i11 / 3)) - com.blankj.utilcode.util.a0.a(116.0f);
    }

    private final void y0(my.b bVar, int i11) {
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        my.b bVar2;
        if (!this.f70761m) {
            a.C0299a aVar = lg.a.f27369a;
            int i12 = this.f70756h;
            String d11 = bVar.d();
            String b11 = bVar.b();
            String c11 = bVar.c();
            a.C0299a.f(aVar, "DownloadReDetectorSaveDialog", StringsKt.n("\n            path， handleItemClick, position = " + i11 + ", selectedPosition = " + i12 + " \n                pathName =  " + d11 + " ,downloadPath =  " + b11 + " ,downloadShowPath =  " + c11 + "\n        "), false, 4, (Object) null);
            int i13 = this.f70756h;
            if (i13 != i11) {
                if (i13 >= 0) {
                    n nVar = this.f70755g;
                    if (nVar != null) {
                        bVar2 = (my.b) nVar.f0(i13);
                    } else {
                        bVar2 = null;
                    }
                    if (bVar2 != null) {
                        bVar2.g(false);
                    }
                    n nVar2 = this.f70755g;
                    if (nVar2 != null) {
                        nVar2.notifyItemChanged(this.f70756h, Boolean.FALSE);
                    }
                }
                this.f70756h = i11;
                bVar.g(true);
                n nVar3 = this.f70755g;
                if (nVar3 != null) {
                    nVar3.notifyItemChanged(i11, Boolean.TRUE);
                }
                this.f70757i = bVar;
                c0 c0Var = this.f70751c;
                if (c0Var != null && (z0Var = c0Var.f76348b) != null && (appCompatTextView = z0Var.f76726h) != null) {
                    appCompatTextView.setAlpha(1.0f);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        if (!downloadReDetectorSaveDialog.f70761m) {
            downloadReDetectorSaveDialog.dismissAllowingStateLoss();
        }
    }

    public final void H0(Function0 function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70760l = function0;
    }

    public final void I0(Function1 function1) {
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70759k = function1;
    }

    public final void J0(int i11) {
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        z0 z0Var2;
        CircleProgressBar circleProgressBar;
        c0 c0Var = this.f70751c;
        if (!(c0Var == null || (z0Var2 = c0Var.f76348b) == null || (circleProgressBar = z0Var2.f76724f) == null)) {
            circleProgressBar.setProgress(i11);
        }
        c0 c0Var2 = this.f70751c;
        if (c0Var2 != null && (z0Var = c0Var2.f76348b) != null && (appCompatTextView = z0Var.f76727i) != null) {
            appCompatTextView.setText(i11 + "%");
        }
    }

    public final void initListener() {
        z0 z0Var;
        AppCompatImageView appCompatImageView;
        z0 z0Var2;
        AppCompatTextView appCompatTextView;
        z0 z0Var3;
        ImageView imageView;
        c0 c0Var = this.f70751c;
        if (!(c0Var == null || (z0Var3 = c0Var.f76348b) == null || (imageView = z0Var3.f76721c) == null)) {
            imageView.setOnClickListener(new t(this));
        }
        c0 c0Var2 = this.f70751c;
        if (!(c0Var2 == null || (z0Var2 = c0Var2.f76348b) == null || (appCompatTextView = z0Var2.f76726h) == null)) {
            appCompatTextView.setOnClickListener(new u(this));
        }
        c0 c0Var3 = this.f70751c;
        if (c0Var3 != null && (z0Var = c0Var3.f76348b) != null && (appCompatImageView = z0Var.f76722d) != null) {
            appCompatImageView.setOnClickListener(new v(this));
        }
    }

    public final void initViewModel() {
        a.C0299a.r(lg.a.f27369a, "DownloadReDetectorSaveDialog", new String[]{"initViewModel "}, false, 4, (Object) null);
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = (DownloadResourcesDetectorViewModel) new v0((y0) this).a(DownloadResourcesDetectorViewModel.class);
        downloadResourcesDetectorViewModel.x().j(this, new b(new w(this)));
        downloadResourcesDetectorViewModel.l(this.f70754f);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onResume() {
        super.onResume();
        u0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        E0(view);
        initListener();
        C0();
        initViewModel();
    }
}
