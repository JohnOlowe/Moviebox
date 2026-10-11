/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.a;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsnet.downloader.dialog.o;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import com.transsnet.downloader.fragment.r1;
import com.transsnet.downloader.fragment.s1;
import com.transsnet.downloader.fragment.t1;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadEsHelper$a;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import f.h;
import f.j;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import my.b;
import my.f;
import uh.b$a;

public abstract class DownloadReDetectorBaseFragment
extends PageStatusFragment {
    private final String a;
    private DownloadResourcesDetectorViewModel b;
    private boolean c;
    private boolean d;
    private String e;
    private boolean f;
    private boolean g;
    private final Lazy h;
    private b i;
    private final androidx.activity.result.b j;
    private final androidx.activity.result.b k;

    public DownloadReDetectorBaseFragment() {
        Object object = this.getClass().getSimpleName();
        this.a = object;
        this.d = true;
        this.e = "";
        object = new r1();
        this.h = object = LazyKt.b((Function0)object);
        object = new h();
        Object object2 = new s1(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        object2 = "registerForActivityResult(...)";
        Intrinsics.g(object, (String)object2);
        this.j = object;
        object = new j();
        t1 t12 = new t1(this);
        object = this.registerForActivityResult((f.a)object, t12);
        Intrinsics.g(object, (String)object2);
        this.k = object;
    }

    private static final void A0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, Map object) {
        String string2;
        String string3;
        Object object2;
        Object object3;
        Object object4;
        String string4 = "permissions";
        Intrinsics.h(object, string4);
        object = ((Iterable)object.entrySet()).iterator();
        boolean bl = true;
        while (true) {
            boolean bl2 = object.hasNext();
            object4 = "TAG";
            if (!bl2) break;
            object3 = (Map.Entry)object.next();
            object2 = lg.a.a;
            string3 = downloadReDetectorBaseFragment.a;
            Intrinsics.g(string3, (String)object4);
            object4 = object3.getValue();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("registerForActivityResult Granted = ");
            charSequence.append(object4);
            charSequence = charSequence.toString();
            int n8 = 4;
            string2 = null;
            a$a.f((a$a)object2, string3, (String)charSequence, false, n8, null);
            bl2 = (Boolean)(object3 = (Boolean)object3.getValue());
            if (bl2) continue;
            bl = false;
            string4 = null;
        }
        if (bl) {
            object3 = lg.a.a;
            object = downloadReDetectorBaseFragment.a;
            Intrinsics.g(object, (String)object4);
            int n9 = 4;
            object2 = "\u6388\u6743\u6210\u529f";
            string3 = null;
            object4 = object;
            a$a.f((a$a)object3, (String)object, (String)object2, false, n9, null);
            downloadReDetectorBaseFragment.x0();
        } else {
            a$a a$a = lg.a.a;
            string2 = downloadReDetectorBaseFragment.a;
            Intrinsics.g(string2, (String)object4);
            int n10 = 4;
            String string5 = "\u6388\u6743\u5931\u8d25";
            a$a.f(a$a, string2, string5, false, n10, null);
            downloadReDetectorBaseFragment.w0();
        }
    }

    public static /* synthetic */ void j0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, ActivityResult activityResult) {
        DownloadReDetectorBaseFragment.z0(downloadReDetectorBaseFragment, activityResult);
    }

    public static /* synthetic */ void k0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, Map map2) {
        DownloadReDetectorBaseFragment.A0(downloadReDetectorBaseFragment, map2);
    }

    public static /* synthetic */ g l0() {
        return DownloadReDetectorBaseFragment.n0();
    }

    private static final g n0() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void z0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, ActivityResult parcelable) {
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
                Object object3 = downloadReDetectorBaseFragment.a;
                Intrinsics.g(object3, "TAG");
                object = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object);
                object = ((Intent)object).getData();
                Object object4 = new StringBuilder();
                ((StringBuilder)object4).append("onStoragePermissionGranted------- uri = ");
                ((StringBuilder)object4).append(object);
                object4 = ((StringBuilder)object4).toString();
                int n10 = 4;
                a$a.f((a$a)object2, (String)object3, (String)object4, false, n10, null);
                object = DocumentsUtils.a;
                object2 = Utils.a();
                object3 = downloadReDetectorBaseFragment.e;
                object4 = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object4);
                object4 = ((Intent)object4).getData();
                Intrinsics.e(object4);
                ((DocumentsUtils)object).m((Context)object2, (String)object3, (Uri)object4);
                object = downloadReDetectorBaseFragment.requireActivity();
                object2 = ((Context)downloadReDetectorBaseFragment.requireActivity()).getPackageName();
                object3 = ((ActivityResult)parcelable).getData();
                Intrinsics.e(object3);
                object3 = ((Intent)object3).getData();
                Intrinsics.e(object3);
                int n11 = 3;
                ((Context)object).grantUriPermission((String)object2, (Uri)object3, n11);
                object = ((Context)downloadReDetectorBaseFragment.requireActivity()).getContentResolver();
                parcelable = ((ActivityResult)parcelable).getData();
                Intrinsics.e(parcelable);
                parcelable = ((Intent)parcelable).getData();
                Intrinsics.e(parcelable);
                ((ContentResolver)object).takePersistableUriPermission((Uri)parcelable, n11);
                downloadReDetectorBaseFragment.g = bl = true;
                downloadReDetectorBaseFragment.v0();
                return;
            }
        }
        boolean bl = false;
        parcelable = null;
        downloadReDetectorBaseFragment.g = false;
    }

    protected final void B0(b b9) {
        this.i = b9;
    }

    protected final void C0(boolean bl) {
        this.d = bl;
    }

    protected final void D0(boolean bl) {
        this.c = bl;
    }

    protected final void E0(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        this.b = downloadResourcesDetectorViewModel;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected final void F0() {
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
                    String string2 = this.e;
                    object2 = new File(string2);
                    object = o.a((StorageManager)object, (File)object2);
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
            object = this.k;
            ((androidx.activity.result.b)object).a(intent);
            return;
        }
        throwable2.printStackTrace();
    }

    protected final boolean G0() {
        int bl = Build.VERSION.SDK_INT;
        boolean bl2 = this.f;
        boolean bl3 = true;
        if (bl2) {
            return this.g ^ bl3;
        }
        this.f = bl3;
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
                this.e = string2 = ((f)object).b();
            }
            object2 = lg.a.a;
            Object object3 = this.a;
            String string3 = "TAG";
            Intrinsics.g(object3, string3);
            object = new StringBuilder();
            ((StringBuilder)object).append("onStoragePermissionGranted\uff0c1  sdRootPath = ");
            ((StringBuilder)object).append(string2);
            String string4 = ((StringBuilder)object).toString();
            int n10 = 4;
            object = object2;
            a$a.f((a$a)object2, (String)object3, string4, false, n10, null);
            n9 = string2.length();
            if (n9 > 0) {
                object = DocumentsUtils.a;
                object3 = Utils.a();
                Intrinsics.g(object3, "getApp(...)");
                boolean bl5 = ((DocumentsUtils)object).d((Context)object3, string2);
                object3 = this.a;
                Intrinsics.g(object3, string3);
                object = new StringBuilder();
                ((StringBuilder)object).append(" check other permission, showOpenDocumentTree = ");
                ((StringBuilder)object).append(bl5);
                string4 = ((StringBuilder)object).toString();
                n10 = 4;
                object = object2;
                a$a.f((a$a)object2, (String)object3, string4, false, n10, null);
                if (bl5) {
                    this.g = false;
                    return bl3;
                }
            }
        }
        this.g = bl3;
        return false;
    }

    protected final String getTAG() {
        return this.a;
    }

    public void m0() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof DownloadReDetectorMainDialog;
        fragment = bl ? (DownloadReDetectorMainDialog)fragment : null;
        if (fragment != null) {
            ((DialogFragment)fragment).dismissAllowingStateLoss();
        }
    }

    public int o0() {
        DisplayMetrics displayMetrics = this.getResources().getDisplayMetrics();
        int n8 = displayMetrics.heightPixels;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 0;
        int n11 = 35;
        int n12 = n9 >= n11 ? com.blankj.utilcode.util.d.c() : 0;
        if (n9 >= n11) {
            n10 = com.blankj.utilcode.util.d.a();
        }
        n8 = n8 - n12 - n10;
        n9 = y.e() * 9 / 16;
        return n8 - n9;
    }

    public void onCreate(Bundle bundle) {
        boolean bl;
        super.onCreate(bundle);
        this.d = bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("download_root_path_permission_first", true);
    }

    public void onStart() {
        super.onStart();
        boolean bl = this.c;
        if (bl) {
            bl = false;
            this.c = false;
            this.y0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        Object object = this.getParentFragment();
        boolean bl = object instanceof DownloadReDetectorMainDialog;
        object = bl ? (DownloadReDetectorMainDialog)object : null;
        if (object != null) {
            v0 v02 = new v0((y0)object);
            this.b = object = (DownloadResourcesDetectorViewModel)v02.a(DownloadResourcesDetectorViewModel.class);
        }
        super.onViewCreated(view, bundle);
    }

    protected final g p0() {
        return (g)this.h.getValue();
    }

    public int q0() {
        int n8 = this.o0();
        int n9 = a0.a(116.0f);
        return n8 - n9;
    }

    protected final androidx.activity.result.b r0() {
        return this.j;
    }

    protected final DownloadResourcesDetectorViewModel s0() {
        return this.b;
    }

    protected final boolean t0() {
        return this.d;
    }

    public boolean u0(long l8) {
        long l9;
        Object object = this.i;
        if (object == null) {
            object = DownloadEsHelper.m;
            DownloadEsHelper downloadEsHelper = ((DownloadEsHelper$a)object).a();
            downloadEsHelper.i();
            object = ((DownloadEsHelper$a)object).a().t();
            int n8 = object.length();
            if (n8 == 0) {
                return false;
            }
            try {
                l9 = n.j((String)object);
            }
            catch (Throwable throwable) {
                return false;
            }
        } else {
            Intrinsics.e(object);
            l9 = ((b)object).a();
        }
        object = this.p0().y();
        long l10 = object != null ? (Long)object : 0L;
        long l11 = (l8 += l10) - l9;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0) {
            Object object2 = uh.b.a;
            int n9 = R$string.insufficient_storage_available;
            ((b$a)object2).d(n9);
            object2 = lg.a.a;
            boolean bl = true;
            ((a$a)object2).o("--- \u53ef\u7528\u5b58\u50a8\u7a7a\u95f4\u4e0d\u8db3\uff0c\u91ca\u653e\u7a7a\u95f4\u5e76\u91cd\u8bd5 ---", bl);
            return bl;
        }
        return false;
    }

    public void v0() {
    }

    public void w0() {
    }

    public void x0() {
    }

    public void y0() {
    }
}

