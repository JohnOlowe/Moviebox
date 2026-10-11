/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.a;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.CircleProgressBar;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.n;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog$a;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog$b;
import com.transsnet.downloader.dialog.o;
import com.transsnet.downloader.dialog.p;
import com.transsnet.downloader.dialog.q;
import com.transsnet.downloader.dialog.r;
import com.transsnet.downloader.dialog.s;
import com.transsnet.downloader.dialog.t;
import com.transsnet.downloader.dialog.u;
import com.transsnet.downloader.dialog.v;
import com.transsnet.downloader.dialog.w;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import f.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import my.b;
import my.f;
import p6.d;
import py.c0;
import py.z0;

public final class DownloadReDetectorSaveDialog
extends BaseDialog {
    public static final DownloadReDetectorSaveDialog$a t;
    private c0 c;
    private String d;
    private String e;
    private String f;
    private n g;
    private int h;
    private b i;
    private int j;
    private Function1 k;
    private Function0 l;
    private boolean m;
    private boolean n;
    private py.j o;
    private boolean p;
    private boolean q;
    private String r;
    private final androidx.activity.result.b s;

    static {
        DownloadReDetectorSaveDialog$a downloadReDetectorSaveDialog$a;
        t = downloadReDetectorSaveDialog$a = new DownloadReDetectorSaveDialog$a(null);
    }

    public DownloadReDetectorSaveDialog() {
        int n8 = R$layout.fragment_download_res_path_save;
        super(n8);
        Object object = Utils.a();
        int n9 = R$string.download_save_to;
        object = ((Context)object).getString(n9);
        Object object2 = "getString(...)";
        Intrinsics.g(object, (String)object2);
        this.d = object;
        object = Utils.a();
        int n10 = R$string.download_move_to;
        object = ((Context)object).getString(n10);
        Intrinsics.g(object, (String)object2);
        this.e = object;
        this.f = object = lj.b.a.e();
        this.h = n8 = -1;
        this.j = n8;
        this.r = "";
        object = new j();
        object2 = new q(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.s = object;
    }

    private static final void A0(DownloadReDetectorSaveDialog object, View object2) {
        boolean bl;
        object2 = ((DownloadReDetectorSaveDialog)object).c;
        if (object2 != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).h) != null) {
            float f9 = ((View)object2).getAlpha();
            object2 = Float.valueOf(f9);
        } else {
            bl = false;
            float f10 = 0.0f;
            object2 = null;
        }
        int n8 = 1065353216;
        float f11 = 1.0f;
        bl = Intrinsics.b((Float)object2, f11);
        if (!bl) {
            return;
        }
        bl = ((DownloadReDetectorSaveDialog)object).m;
        if (bl) {
            return;
        }
        object2 = ((DownloadReDetectorSaveDialog)object).i;
        if (object2 != null) {
            ((DownloadReDetectorSaveDialog)object).m = true;
            n8 = 0;
            f11 = 0.0f;
            ((DialogFragment)object).setCancelable(false);
            Function1 function1 = ((DownloadReDetectorSaveDialog)object).k;
            if (function1 != null) {
                function1.invoke(object2);
            }
            if ((object2 = ((DownloadReDetectorSaveDialog)object).c) != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).m) != null) {
                ((View)object2).setVisibility(0);
            }
            if ((object2 = ((DownloadReDetectorSaveDialog)object).c) != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).b) != null) {
                ((View)object2).setVisibility(0);
            }
            if (bl = ((DownloadReDetectorSaveDialog)object).n) {
                object2 = ((DownloadReDetectorSaveDialog)object).c;
                if (object2 != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).j) != null) {
                    n8 = R$string.download_moving;
                    object = ((Fragment)object).getString(n8);
                    ((TextView)object2).setText((CharSequence)object);
                }
            } else {
                object2 = ((DownloadReDetectorSaveDialog)object).c;
                if (object2 != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).j) != null) {
                    n8 = R$string.download_saving;
                    object = ((Fragment)object).getString(n8);
                    ((TextView)object2).setText((CharSequence)object);
                }
            }
        }
    }

    private static final void B0(DownloadReDetectorSaveDialog object, View object2) {
        ((DownloadReDetectorSaveDialog)object).m = false;
        boolean bl = true;
        ((DialogFragment)object).setCancelable(bl);
        object2 = ((DownloadReDetectorSaveDialog)object).c;
        int n8 = 8;
        if (object2 != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).b) != null) {
            ((View)object2).setVisibility(n8);
        }
        if ((object2 = ((DownloadReDetectorSaveDialog)object).c) != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).m) != null) {
            ((View)object2).setVisibility(n8);
        }
        if ((object = ((DownloadReDetectorSaveDialog)object).l) != null) {
            object.invoke();
        }
    }

    private final void C0() {
        Object object = new ArrayList();
        int n8 = 1;
        Object object2 = new n(n8 != 0, (List)object);
        object = new s(this);
        ((BaseQuickAdapter)object2).w1((d)object);
        this.g = object2;
        object2 = this.c;
        if (object2 != null && (object2 = ((c0)object2).b) != null && (object2 = ((z0)object2).g) != null) {
            object = ((View)object2).getLayoutParams();
            if (object != null) {
                ((ViewGroup.LayoutParams)object).height = n8 = this.x0();
            }
            Context context = ((View)object2).getContext();
            object = new NpaLinearLayoutManager(context);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
            object = this.g;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object);
        }
    }

    private static final void D0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, BaseQuickAdapter object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "<unused var>");
        object = ((BaseQuickAdapter)object).f0(n8);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.bean.DownloadSDCardPathInfo");
        object = (b)object;
        downloadReDetectorSaveDialog.y0((b)object, n8);
    }

    private final void E0(View object) {
        boolean bl;
        String string2;
        Object object2 = this.getArguments();
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string2 = "extra_download_save_path")) == null) {
            object2 = lj.b.a.e();
        }
        this.f = object2;
        this.c = object = c0.a((View)object);
        object = this.getArguments();
        if (object != null) {
            object2 = "extra_check_transfer_failed";
            bl = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            bl = false;
            object = null;
        }
        this.n = bl;
        object2 = "\u2026";
        if (bl) {
            object = this.c;
            if (object != null && (object = ((c0)object).b) != null && (object = ((z0)object).k) != null) {
                string2 = this.e;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                ((TextView)object).setText((CharSequence)object2);
            }
        } else {
            object = this.c;
            if (object != null && (object = ((c0)object).b) != null && (object = ((z0)object).k) != null) {
                string2 = this.d;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                ((TextView)object).setText((CharSequence)object2);
            }
        }
    }

    private static final Unit F0(DownloadReDetectorSaveDialog object, List collection) {
        boolean bl;
        float f9;
        Iterator iterator = lg.a.a;
        int n8 = collection.size();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("path size = ");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(" ");
        object2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        float f10 = 5.6E-45f;
        Object object3 = "DownloadReDetectorSaveDialog";
        int n10 = 0;
        a$a.v((a$a)((Object)iterator), (String)object3, (String)object2, false, n9, null);
        iterator = ((DownloadReDetectorSaveDialog)object).c;
        if (iterator != null && (iterator = ((c0)((Object)iterator)).b) != null && (iterator = ((z0)((Object)iterator)).h) != null) {
            n8 = 0x3F000000;
            f9 = 0.5f;
            ((View)((Object)iterator)).setAlpha(f9);
        }
        Intrinsics.e(collection);
        iterator = collection;
        iterator = ((Iterable)collection).iterator();
        n8 = 0;
        f9 = 0.0f;
        object3 = null;
        while (bl = iterator.hasNext()) {
            object2 = iterator.next();
            n10 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            if ((n9 = (int)(((b)(object2 = (b)object2)).f() ? 1 : 0)) != 0) {
                ((DownloadReDetectorSaveDialog)object).h = n8;
                ((DownloadReDetectorSaveDialog)object).j = n8;
                object3 = ((DownloadReDetectorSaveDialog)object).c;
                if (object3 != null && (object3 = ((c0)object3).b) != null && (object3 = ((z0)object3).h) != null) {
                    n9 = 1065353216;
                    f10 = 1.0f;
                    ((View)object3).setAlpha(f10);
                }
                ((DownloadReDetectorSaveDialog)object).i = object2;
            }
            n8 = n10;
        }
        object = ((DownloadReDetectorSaveDialog)object).g;
        if (object != null) {
            collection = collection;
            ((BaseQuickAdapter)object).n1(collection);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void G0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, ActivityResult parcelable) {
        Object object = "it";
        Intrinsics.h(parcelable, (String)object);
        int n8 = ((ActivityResult)parcelable).getResultCode();
        int n9 = -1;
        if (n8 != n9) return;
        object = ((ActivityResult)parcelable).getData();
        if (object != null) {
            object = ((ActivityResult)parcelable).getData();
            Intrinsics.e(object);
            object = ((Intent)object).getData();
            if (object != null) {
                boolean bl;
                Object object2 = lg.a.a;
                object = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object);
                object = ((Intent)object).getData();
                Object object3 = new StringBuilder();
                ((StringBuilder)object3).append("onStoragePermissionGranted------- uri = ");
                ((StringBuilder)object3).append(object);
                Object object4 = ((StringBuilder)object3).toString();
                int n10 = 4;
                a$a.f((a$a)object2, "DownloadReDetectorSaveDialog", (String)object4, false, n10, null);
                object = DocumentsUtils.a;
                object2 = Utils.a();
                object3 = downloadReDetectorSaveDialog.r;
                object4 = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object4);
                object4 = ((Intent)object4).getData();
                Intrinsics.e(object4);
                ((DocumentsUtils)object).m((Context)object2, (String)object3, (Uri)object4);
                object = downloadReDetectorSaveDialog.requireActivity();
                object2 = ((Context)downloadReDetectorSaveDialog.requireActivity()).getPackageName();
                object3 = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object3);
                object3 = ((Intent)object3).getData();
                Intrinsics.e(object3);
                int n11 = 3;
                ((Context)object).grantUriPermission((String)object2, (Uri)object3, n11);
                object = ((Context)downloadReDetectorSaveDialog.requireActivity()).getContentResolver();
                parcelable = ((ActivityResult)parcelable).getData();
                Intrinsics.e(parcelable);
                parcelable = ((Intent)parcelable).getData();
                Intrinsics.e(parcelable);
                ((ContentResolver)object).takePersistableUriPermission((Uri)parcelable, n11);
                downloadReDetectorSaveDialog.q = bl = true;
                downloadReDetectorSaveDialog.v0();
                return;
            }
        }
        boolean bl = false;
        parcelable = null;
        downloadReDetectorSaveDialog.q = false;
    }

    private final void K0() {
        Object object;
        boolean bl;
        Object object2 = this.o;
        if (object2 == null && (object2 = this.c) != null && (object2 = ((c0)object2).c) != null && (object2 = ((ViewStub)object2).inflate()) != null && (bl = (object = ((View)object2).getParent()) instanceof ViewGroup)) {
            object2 = py.j.a((View)object2);
            object = ((py.j)object2).d;
            Object object3 = new r(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
            object = ((py.j)object2).c;
            int n8 = this.n;
            n8 = n8 != 0 ? R$string.download_allow_access_to_move_tips : R$string.download_allow_access_to_save_tips;
            object3 = this.getString(n8);
            ((TextView)object).setText((CharSequence)object3);
            this.o = object2;
        }
        if ((object2 = this.o) != null && (object2 = ((py.j)object2).b()) != null) {
            jg.c.k((View)object2);
        }
    }

    private static final void L0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        downloadReDetectorSaveDialog.w0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void M0() {
        Throwable throwable2;
        block4: {
            Object object;
            Intent intent;
            block3: {
                try {
                    int n8 = Build.VERSION.SDK_INT;
                    int n9 = 24;
                    intent = null;
                    if (n8 < n9) break block3;
                    object = this.getActivity();
                    Intrinsics.e(object);
                    Object object2 = StorageManager.class;
                    object = ((Context)object).getSystemService(object2);
                    object = (StorageManager)object;
                    String string2 = this.r;
                    object2 = new File(string2);
                    object = com.transsnet.downloader.dialog.o.a((StorageManager)object, (File)object2);
                    if (object == null) break block3;
                    intent = com.transsnet.downloader.dialog.p.a((StorageVolume)object, null);
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            if (intent == null) {
                object = "android.intent.action.OPEN_DOCUMENT_TREE";
                intent = new Intent((String)object);
            }
            object = this.s;
            ((androidx.activity.result.b)object).a(intent);
            return;
        }
        throwable2.printStackTrace();
    }

    private final boolean N0() {
        int bl = Build.VERSION.SDK_INT;
        boolean bl2 = this.p;
        boolean bl3 = true;
        if (bl2) {
            return this.q ^ bl3;
        }
        this.p = bl3;
        int n8 = 28;
        if (bl <= n8) {
            Object object;
            int n9;
            Object object2 = DownloadSDCardUtil.a.b().iterator();
            String string2 = "";
            while ((n9 = object2.hasNext()) != 0) {
                object = (f)object2.next();
                boolean bl4 = ((f)object).c();
                if (!bl4) continue;
                this.r = string2 = ((f)object).b();
            }
            object2 = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("onStoragePermissionGranted\uff0c1  sdRootPath = ");
            ((StringBuilder)object).append(string2);
            String string3 = ((StringBuilder)object).toString();
            int n10 = 4;
            Object object3 = "DownloadReDetectorSaveDialog";
            object = object2;
            a$a.f((a$a)object2, (String)object3, string3, false, n10, null);
            n9 = string2.length();
            if (n9 > 0) {
                object = DocumentsUtils.a;
                object3 = Utils.a();
                Intrinsics.g(object3, "getApp(...)");
                boolean bl5 = ((DocumentsUtils)object).d((Context)object3, string2);
                object = new StringBuilder();
                ((StringBuilder)object).append(" check other permission, showOpenDocumentTree = ");
                ((StringBuilder)object).append(bl5);
                string3 = ((StringBuilder)object).toString();
                n10 = 4;
                object3 = "DownloadReDetectorSaveDialog";
                object = object2;
                a$a.f((a$a)object2, (String)object3, string3, false, n10, null);
                if (bl5) {
                    this.q = false;
                    return bl3;
                }
            }
        }
        this.q = bl3;
        return false;
    }

    public static /* synthetic */ void n0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        DownloadReDetectorSaveDialog.z0(downloadReDetectorSaveDialog, view);
    }

    public static /* synthetic */ void o0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadReDetectorSaveDialog.D0(downloadReDetectorSaveDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit p0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, List list2) {
        return DownloadReDetectorSaveDialog.F0(downloadReDetectorSaveDialog, list2);
    }

    public static /* synthetic */ void q0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        DownloadReDetectorSaveDialog.L0(downloadReDetectorSaveDialog, view);
    }

    public static /* synthetic */ void r0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        DownloadReDetectorSaveDialog.B0(downloadReDetectorSaveDialog, view);
    }

    public static /* synthetic */ void s0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        DownloadReDetectorSaveDialog.A0(downloadReDetectorSaveDialog, view);
    }

    public static /* synthetic */ void t0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, ActivityResult activityResult) {
        DownloadReDetectorSaveDialog.G0(downloadReDetectorSaveDialog, activityResult);
    }

    private final void u0() {
        DownloadUtil downloadUtil = DownloadUtil.a;
        boolean bl = downloadUtil.D();
        if (bl && !(bl = this.N0())) {
            this.v0();
        } else {
            this.K0();
        }
    }

    private final void v0() {
        Object object = this.o;
        if (object != null && (object = ((py.j)object).b()) != null) {
            jg.c.g((View)object);
        }
    }

    private final void w0() {
        DownloadUtil downloadUtil = DownloadUtil.a;
        boolean bl = downloadUtil.D();
        if (bl) {
            bl = this.N0();
            if (bl) {
                this.M0();
            }
            return;
        }
        com.transsnet.downloader.viewmodel.a0.a.x();
    }

    private final int x0() {
        int n8 = this.getResources().getDisplayMetrics().heightPixels;
        int n9 = n8 / 3;
        n8 -= n9;
        n9 = a0.a(116.0f);
        return n8 - n9;
    }

    private final void y0(b object, int n8) {
        int n9 = this.m;
        if (n9) {
            return;
        }
        Object object2 = lg.a.a;
        n9 = this.h;
        Object object3 = ((b)object).d();
        String string2 = ((b)object).b();
        String string3 = ((b)object).c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n            path\uff0c handleItemClick, position = ");
        stringBuilder.append(n8);
        stringBuilder.append(", selectedPosition = ");
        stringBuilder.append(n9);
        stringBuilder.append(" \n                pathName =  ");
        stringBuilder.append((String)object3);
        stringBuilder.append(" ,downloadPath =  ");
        stringBuilder.append(string2);
        stringBuilder.append(" ,downloadShowPath =  ");
        stringBuilder.append(string3);
        stringBuilder.append("\n        ");
        Object object4 = stringBuilder.toString();
        string2 = StringsKt.n((String)object4);
        int n10 = 4;
        object3 = "DownloadReDetectorSaveDialog";
        string3 = null;
        a$a.f((a$a)object2, (String)object3, string2, false, n10, null);
        n9 = this.h;
        if (n9 == n8) {
            return;
        }
        if (n9 >= 0) {
            int n11;
            object2 = this.g;
            if (object2 != null) {
                object4 = (b)((BaseQuickAdapter)object2).f0(n9);
            } else {
                n9 = 0;
                object4 = null;
            }
            if (object4 != null) {
                n11 = 0;
                object2 = null;
                ((b)object4).g(false);
            }
            if ((object4 = this.g) != null) {
                n11 = this.h;
                object3 = Boolean.FALSE;
                ((RecyclerView$Adapter)object4).notifyItemChanged(n11, object3);
            }
        }
        this.h = n8;
        n9 = 1;
        ((b)object).g(n9 != 0);
        object4 = this.g;
        if (object4 != null) {
            object2 = Boolean.TRUE;
            ((RecyclerView$Adapter)object4).notifyItemChanged(n8, object2);
        }
        this.i = object;
        object = this.c;
        if (object != null && (object = ((c0)object).b) != null && (object = ((z0)object).h) != null) {
            n8 = 1065353216;
            float f9 = 1.0f;
            ((View)object).setAlpha(f9);
        }
    }

    private static final void z0(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, View view) {
        boolean bl = downloadReDetectorSaveDialog.m;
        if (bl) {
            return;
        }
        downloadReDetectorSaveDialog.dismissAllowingStateLoss();
    }

    public final void H0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.l = function0;
    }

    public final void I0(Function1 function1) {
        Intrinsics.h(function1, "listener");
        this.k = function1;
    }

    public final void J0(int n8) {
        Object object = this.c;
        if (object != null && (object = ((c0)object).b) != null && (object = ((z0)object).f) != null) {
            ((CircleProgressBar)object).setProgress(n8);
        }
        if ((object = this.c) != null && (object = ((c0)object).b) != null && (object = ((z0)object).i) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n8);
            stringBuilder.append("%");
            String string2 = stringBuilder.toString();
            ((TextView)object).setText(string2);
        }
    }

    public final void initListener() {
        View.OnClickListener onClickListener;
        Object object = this.c;
        if (object != null && (object = ((c0)object).b) != null && (object = ((z0)object).c) != null) {
            onClickListener = new t(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.c) != null && (object = ((c0)object).b) != null && (object = ((z0)object).h) != null) {
            onClickListener = new u(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.c) != null && (object = ((c0)object).b) != null && (object = ((z0)object).d) != null) {
            onClickListener = new v(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public final void initViewModel() {
        Object object = lg.a.a;
        Object object2 = new String[]{"initViewModel "};
        a$a.r((a$a)object, "DownloadReDetectorSaveDialog", object2, false, 4, null);
        object = new v0(this);
        object = (DownloadResourcesDetectorViewModel)((v0)object).a(DownloadResourcesDetectorViewModel.class);
        Object object3 = ((DownloadResourcesDetectorViewModel)object).x();
        object2 = new w(this);
        DownloadReDetectorSaveDialog$b downloadReDetectorSaveDialog$b = new DownloadReDetectorSaveDialog$b((Function1)object2);
        ((LiveData)object3).j(this, downloadReDetectorSaveDialog$b);
        object3 = this.f;
        ((DownloadResourcesDetectorViewModel)object).l((String)object3);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n8);
        object = c9.getWindow();
        if (object != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            ((Window)object).setWindowAnimations(n8);
        }
        if ((object = c9.getWindow()) != null) {
            ((Window)object).setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            ((Window)object).setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            ((Window)object).setBackgroundDrawable(null);
            ((Window)object).setAttributes(layoutParams);
        }
        return c9;
    }

    public void onResume() {
        super.onResume();
        this.u0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.E0(view);
        this.initListener();
        this.C0();
        this.initViewModel();
    }
}

