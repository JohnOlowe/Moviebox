/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.shorttv.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.DownloadManagerApi$addPlayAvailable$1;
import com.transsnet.downloader.DownloadManagerApi$fetchLatestDownloadData$2;
import com.transsnet.downloader.DownloadManagerApi$openDownloadVideo$1;
import com.transsnet.downloader.DownloadManagerApi$opnAudio$1;
import com.transsnet.downloader.DownloadManagerApi$playNow$1;
import com.transsnet.downloader.DownloadManagerApi$removePlayAvailable$1;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.a;
import com.transsnet.downloader.b;
import com.transsnet.downloader.c;
import com.transsnet.downloader.d;
import com.transsnet.downloader.e;
import com.transsnet.downloader.f;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog$a;
import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.g;
import com.transsnet.downloader.h;
import com.transsnet.downloader.i;
import com.transsnet.downloader.j;
import com.transsnet.downloader.k;
import com.transsnet.downloader.l;
import com.transsnet.downloader.m;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.n;
import com.transsnet.downloader.o;
import com.transsnet.downloader.p;
import com.transsnet.downloader.q;
import com.transsnet.downloader.r;
import com.transsnet.downloader.s;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$a;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.io.Serializable;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import uh.b$a;

public final class DownloadManagerApi
implements IDownloadApiProvider {
    public static final DownloadManagerApi$a j;
    private static final Lazy k;
    private final Set a;
    private final Set b;
    private final Set c;
    private final Lazy d;
    private DownloadBean e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;

    static {
        Object object;
        j = object = new DownloadManagerApi$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        q q8 = new q();
        k = LazyKt.a((LazyThreadSafetyMode)((Object)object), q8);
    }

    public DownloadManagerApi() {
        Object object = new CopyOnWriteArraySet();
        this.a = object;
        object = new CopyOnWriteArraySet();
        this.b = object;
        object = new CopyOnWriteArraySet();
        this.c = object;
        object = new l();
        this.d = object = LazyKt.b((Function0)object);
        object = new m();
        this.f = object = LazyKt.b((Function0)object);
        object = new n();
        this.g = object = LazyKt.b((Function0)object);
        object = new o();
        this.h = object = LazyKt.b((Function0)object);
        object = new p();
        this.i = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ Lazy A() {
        return k;
    }

    public static final /* synthetic */ IAudioApi B(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.o0();
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void B0(DownloadManagerApi downloadManagerApi, String string2, String string3, boolean bl, boolean bl2, boolean bl3, int n8, Object object) {
        boolean bl4;
        boolean bl5;
        void var6_8;
        int n9 = var6_8 & 8;
        if (n9 != 0) {
            bl5 = true;
        }
        void var9_11 = bl5;
        int n10 = var6_8 & 0x10;
        if (n10 != 0) {
            bl4 = false;
        }
        downloadManagerApi.A0(string2, string3, bl, (boolean)var9_11, bl4);
    }

    public static final /* synthetic */ IFloatingApi C(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.p0();
    }

    private static final qy.a C0() {
        return (qy.a)zg.c.e.a().h(qy.a.class);
    }

    public static final /* synthetic */ void D(DownloadManagerApi downloadManagerApi, Context context, String string2) {
        downloadManagerApi.u0(context, string2);
    }

    private final void D0(FragmentActivity callback, int n8, String object, DownloadBean downloadBean, boolean bl, String string2) {
        int n9 = 0x1020002;
        Object object2 = (FrameLayout)((Activity)callback).findViewById(n9);
        if (object2 != null) {
            a$a a$a = lg.a.a;
            object2 = downloadBean.getSize();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("downloadBean.size = ");
            charSequence.append(object2);
            object2 = "\uff0c formatSize = ";
            charSequence.append((String)object2);
            charSequence.append((String)object);
            object = ", fileCount = ";
            charSequence.append((String)object);
            charSequence.append(n8);
            String string3 = charSequence.toString();
            int n10 = 4;
            charSequence = "downloadAna";
            a$a.f(a$a, (String)charSequence, string3, false, n10, null);
            if (bl) {
                callback = (ViewGroup)((Activity)callback).getWindow().getDecorView().findViewById(n9);
                n8 = 0;
                callback = ((ViewGroup)callback).getChildAt(0);
                boolean cfr_ignored_0 = callback instanceof ViewGroup;
            } else {
                Object object3 = Looper.getMainLooper();
                object = new Handler((Looper)object3);
                object3 = new e(downloadBean, string2, n8, (FragmentActivity)callback);
                long l8 = 300L;
                ((Handler)object).postDelayed((Runnable)object3, l8);
            }
        }
    }

    public static final /* synthetic */ void E(DownloadManagerApi downloadManagerApi, Context context) {
        downloadManagerApi.v0(context);
    }

    private static final void E0(DownloadBean downloadBean, String object, int n8, FragmentActivity fragmentActivity) {
        downloadBean.setPageFrom((String)object);
        object = DownloadingTipsDialogFragment.k.a(n8);
        ((DownloadingTipsDialogFragment)object).O0(downloadBean);
        ((BaseDialog)object).k0(fragmentActivity, "DownloadingTipsDialogFragment");
    }

    public static final /* synthetic */ void F(DownloadManagerApi downloadManagerApi, DownloadBean downloadBean) {
        downloadManagerApi.e = downloadBean;
    }

    private final void G(FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl, int n8, boolean bl2) {
        int n9;
        int n10;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(fragmentManager, "getSupportFragmentManager(...)");
        String string9 = hj.i.a.i();
        Object object = subject.getResourceDetector();
        if (object != null && (object = ((ResourceDetectors)object).getType()) != null && (n10 = ((Integer)object).intValue()) == (n9 = 1)) {
            object = DownloadReDetectorMainDialog.v.a(string2, string9, subject, string3, string4, string5, string6, string7, n8, bl2);
            ((DownloadReDetectorMainDialog)object).show(fragmentManager, "download");
            DownloadManagerApi downloadManagerApi = this;
            r r8 = new r(this, fragmentActivity, string2);
            ((DownloadReDetectorMainDialog)object).z0(r8);
        } else {
            DownloadManagerApi downloadManagerApi;
            Object object2 = this;
            Object object3 = com.transsnet.downloader.manager.f.a.a();
            object = downloadManagerApi;
            Object object4 = string2;
            object2 = downloadManagerApi;
            downloadManagerApi = this;
            com.transsnet.downloader.manager.f f9 = object3;
            object3 = fragmentActivity;
            ((s)object)(string2, string9, subject, string3, string4, string5, string6, string7, n8, bl2, fragmentManager, this, fragmentActivity);
            object = subject;
            object4 = f9;
            f9.j(fragmentActivity2, subject, (Function0)object2);
        }
    }

    private static final Unit H(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string3, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, n8, string3, downloadBean, bl, string2);
        a$a.f(lg.a.a, "downloadAna", "group get success, show anima", false, 4, null);
        return Unit.a;
    }

    private static final Unit I(String string2, String string3, com.transsion.moviedetailapi.bean.Subject subject, String string4, String string5, String string6, String string7, String string8, int n8, boolean bl, FragmentManager fragmentManager, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity) {
        Object object = DownloadReDetectorMainDialog.v;
        Object object2 = string2;
        object = ((DownloadReDetectorMainDialog$a)object).a(string2, string3, subject, string4, string5, string6, string7, string8, n8, bl);
        ((DownloadReDetectorMainDialog)object).show(fragmentManager, "download_anima");
        object2 = new g(downloadManagerApi, fragmentActivity, string2);
        ((DownloadReDetectorMainDialog)object).z0((Function4)object2);
        return Unit.a;
    }

    private static final Unit J(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string3, "formatSize");
        Intrinsics.h(downloadBean, "bean");
        downloadManagerApi.D0(fragmentActivity, n8, string3, downloadBean, bl, string2);
        return Unit.a;
    }

    public static /* synthetic */ void M(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl, int n8, Object object) {
        boolean bl2;
        int n9 = n8;
        int n10 = n8 & 8;
        String string9 = "";
        String string10 = n10 != 0 ? string9 : string3;
        n10 = n9 & 0x40;
        String string11 = n10 != 0 ? string9 : string6;
        n10 = n9 & 0x80;
        string9 = null;
        String string12 = n10 != 0 ? null : string7;
        n10 = n9 & 0x100;
        String string13 = n10 != 0 ? null : string8;
        if ((n9 &= 0x200) != 0) {
            n9 = 0;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        downloadManagerApi.K(fragmentActivity, subject, string2, string10, string4, string5, string11, string12, string13, bl2);
    }

    public static /* synthetic */ void N(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl, int n8, boolean n9, int n10, Object object) {
        int n11 = n10;
        int n12 = n10 & 8;
        String string9 = "";
        String string10 = n12 != 0 ? string9 : string3;
        n12 = n11 & 0x40;
        String string11 = n12 != 0 ? string9 : string6;
        n12 = n11 & 0x80;
        string9 = null;
        String string12 = n12 != 0 ? null : string7;
        n12 = n11 & 0x100;
        String string13 = n12 != 0 ? null : string8;
        n12 = n11 & 0x200;
        string9 = null;
        boolean bl2 = n12 != 0 ? false : bl;
        n12 = n11 & 0x400;
        int n13 = n12 != 0 ? 0 : n8;
        int n14 = (n11 &= 0x800) != 0 ? (n11 = 1) : n9;
        downloadManagerApi.L(fragmentActivity, subject, string2, string10, string4, string5, string11, string12, string13, bl2, n13, n14 != 0);
    }

    public static /* synthetic */ void P(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, String string3, String string4, com.transsion.moviedetailapi.bean.Subject subject, String string5, int n8, Object object) {
        int n9 = n8 & 0x20;
        com.transsion.moviedetailapi.bean.Subject subject2 = n9 != 0 ? null : subject;
        n9 = n8 & 0x40;
        String string6 = n9 != 0 ? null : string5;
        downloadManagerApi.O(fragmentActivity, downloadBean, string2, string3, string4, subject2, string6);
    }

    private static final Unit Q(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef ref$ObjectRef, String string3, String string4) {
        c c9 = new c(downloadManagerApi, fragmentActivity, downloadBean, string2, ref$ObjectRef, string3, string4);
        downloadManagerApi.X(fragmentActivity, c9);
        return Unit.a;
    }

    private static final Unit R(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef object, String string3, String string4) {
        Object object2 = object = ((Ref$ObjectRef)object).element;
        object2 = (String)object;
        downloadManagerApi.i0(fragmentActivity, downloadBean, string2, (String)object2, string3, string4);
        return Unit.a;
    }

    private static final Unit S(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef object, String string3, String string4) {
        Object object2 = object = ((Ref$ObjectRef)object).element;
        object2 = (String)object;
        downloadManagerApi.i0(fragmentActivity, downloadBean, string2, (String)object2, string3, string4);
        return Unit.a;
    }

    private static final Unit V(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6) {
        DownloadManagerApi.Z(downloadManagerApi, fragmentActivity, subject, string2, string3, string4, string5, string6, null, 128, null);
        return Unit.a;
    }

    private static final jj.a W() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private final void X(FragmentActivity fragmentActivity, Function0 function0) {
        function0.invoke();
    }

    private final void Y(FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7) {
        i i8 = new i(fragmentActivity, string2, string3, subject, string4, string5, string6, string7, this);
        this.X(fragmentActivity, i8);
    }

    static /* synthetic */ void Z(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, int n8, Object object) {
        int n9 = n8;
        int n10 = n8 & 0x40;
        String string8 = n10 != 0 ? null : string6;
        String string9 = (n9 &= 0x80) != 0 ? null : string7;
        downloadManagerApi.Y(fragmentActivity, subject, string2, string3, string4, string5, string8, string9);
    }

    private static final Unit a0(FragmentActivity fragmentActivity, String string2, String string3, com.transsion.moviedetailapi.bean.Subject subject, String string4, String string5, String string6, String string7, DownloadManagerApi downloadManagerApi) {
        Object object = hj.i.a.i();
        FragmentManager fragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(fragmentManager, "getSupportFragmentManager(...)");
        Object object2 = DownloadReDetectorMainDialog.v;
        Object object3 = string2;
        Object object4 = string6;
        object2 = ((DownloadReDetectorMainDialog$a)object2).b(string2, string3, (String)object, subject, string4, string5, string6);
        ((DownloadReDetectorMainDialog)object2).show(fragmentManager, "download_anima");
        object3 = new j(downloadManagerApi, fragmentActivity, string3);
        ((DownloadReDetectorMainDialog)object2).z0((Function4)object3);
        object4 = DownloadListManager.m.a();
        object2 = DownloadUtil.a;
        object3 = subject;
        object = ((DownloadUtil)object2).j(subject, string3, (String)object, string4, "", string7);
        ((DownloadListManager)object4).p((DownloadBean)object);
        return Unit.a;
    }

    public static /* synthetic */ Unit b(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        return DownloadManagerApi.J(downloadManagerApi, fragmentActivity, string2, n8, string3, downloadBean, bl);
    }

    private static final Unit b0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string3, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, n8, string3, downloadBean, bl, string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit c(FragmentActivity fragmentActivity, String string2, String string3, com.transsion.moviedetailapi.bean.Subject subject, String string4, String string5, String string6, String string7, DownloadManagerApi downloadManagerApi) {
        return DownloadManagerApi.a0(fragmentActivity, string2, string3, subject, string4, string5, string6, string7, downloadManagerApi);
    }

    private static final com.transsnet.downloader.manager.g c0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    public static /* synthetic */ Unit d(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        return DownloadManagerApi.H(downloadManagerApi, fragmentActivity, string2, n8, string3, downloadBean, bl);
    }

    public static /* synthetic */ Unit e(String string2, String string3, com.transsion.moviedetailapi.bean.Subject subject, String string4, String string5, String string6, String string7, String string8, int n8, boolean bl, FragmentManager fragmentManager, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity) {
        return DownloadManagerApi.I(string2, string3, subject, string4, string5, string6, string7, string8, n8, bl, fragmentManager, downloadManagerApi, fragmentActivity);
    }

    public static /* synthetic */ void e0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, String string3, String string4, String string5, boolean bl, com.transsion.moviedetailapi.bean.Subject subject, String string6, Boolean bl2, int n8, Object object) {
        Boolean bl3;
        boolean bl4;
        String string7;
        int n9 = n8;
        int n10 = n8 & 4;
        String string8 = n10 != 0 ? (string7 = "") : string3;
        n10 = n9 & 0x10;
        String string9 = n10 != 0 ? null : string5;
        n10 = n9 & 0x20;
        if (n10 != 0) {
            n10 = 0;
            string7 = null;
            bl4 = false;
        } else {
            bl4 = bl;
        }
        n10 = n9 & 0x40;
        com.transsion.moviedetailapi.bean.Subject subject2 = n10 != 0 ? null : subject;
        n10 = n9 & 0x80;
        String string10 = n10 != 0 ? null : string6;
        Boolean bl5 = (n9 &= 0x100) != 0 ? (bl3 = Boolean.FALSE) : bl2;
        downloadManagerApi.d0(fragmentActivity, string2, string8, string4, string9, bl4, subject2, string10, bl5);
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g f() {
        return DownloadManagerApi.c0();
    }

    public static /* synthetic */ Unit g(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef ref$ObjectRef, String string3, String string4) {
        return DownloadManagerApi.R(downloadManagerApi, fragmentActivity, downloadBean, string2, ref$ObjectRef, string3, string4);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void g0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String object, String object2, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, boolean bl, Function4 object3, int n8, Object object4) {
        void var38_42;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        Object object5;
        Object object6;
        int n9 = n8;
        int n10 = n8 & 2;
        Object object7 = null;
        if (n10 != 0) {
            n10 = 0;
            object6 = null;
        } else {
            object6 = object;
        }
        int n11 = n9 & 4;
        if (n11 != 0) {
            n11 = 0;
            object5 = null;
        } else {
            object5 = object2;
        }
        int n12 = n9 & 8;
        if (n12 != 0) {
            n12 = 0;
            string17 = null;
        } else {
            string17 = string2;
        }
        int n13 = n9 & 0x10;
        if (n13 != 0) {
            n13 = 0;
            string16 = null;
        } else {
            string16 = string3;
        }
        int n14 = n9 & 0x20;
        if (n14 != 0) {
            n14 = 0;
            string15 = null;
        } else {
            string15 = string4;
        }
        int n15 = n9 & 0x40;
        if (n15 != 0) {
            n15 = 0;
            string14 = null;
        } else {
            string14 = string5;
        }
        int n16 = n9 & 0x80;
        if (n16 != 0) {
            n16 = 0;
            string13 = null;
        } else {
            string13 = string6;
        }
        int n17 = n9 & 0x100;
        if (n17 != 0) {
            n17 = 0;
            string12 = null;
        } else {
            string12 = string7;
        }
        int n18 = n9 & 0x200;
        if (n18 != 0) {
            n18 = 0;
            string11 = null;
        } else {
            string11 = string8;
        }
        int n19 = n9 & 0x400;
        if (n19 != 0) {
            n19 = 0;
            string10 = null;
        } else {
            string10 = string9;
        }
        int n20 = n9 & 0x800;
        if (n20 != 0) {
            boolean bl2 = false;
        } else {
            boolean bl3 = bl;
        }
        if ((n9 &= 0x1000) == 0) {
            object7 = object3;
        }
        object = downloadManagerApi;
        object2 = fragmentActivity;
        string2 = object6;
        string3 = object5;
        string4 = string17;
        string5 = string16;
        string6 = string15;
        string7 = string14;
        string8 = string13;
        string9 = string12;
        object3 = string10;
        void var14_15 = var38_42;
        downloadManagerApi.f0(fragmentActivity, (String)object6, (String)object5, string17, string16, string15, string14, string13, string12, string11, string10, (boolean)var38_42, (Function4)object7);
    }

    public static /* synthetic */ Unit h(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef ref$ObjectRef, String string3, String string4) {
        return DownloadManagerApi.S(downloadManagerApi, fragmentActivity, downloadBean, string2, ref$ObjectRef, string3, string4);
    }

    private static final Unit h0(Function4 function4, DownloadManagerApi object, FragmentActivity object2, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string3, "formatSize");
        Object object3 = "downloadBean";
        Intrinsics.h(downloadBean, (String)object3);
        if (function4 != null) {
            object = n8;
            object2 = bl;
            function4.invoke(object, string3, downloadBean, object2);
        } else {
            object3 = object;
            super.D0((FragmentActivity)object2, n8, string3, downloadBean, bl, string2);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit i(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6) {
        return DownloadManagerApi.V(downloadManagerApi, fragmentActivity, subject, string2, string3, string4, string5, string6);
    }

    private final void i0(FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, String string3, String string4, String string5) {
        Object object = com.transsnet.downloader.manager.p.a;
        Object object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        object2 = downloadBean != null ? downloadBean.getResourceId() : null;
        f f9 = new f(fragmentActivity, string4, string5, downloadBean, this, string2, string3);
        object.s((String)object2, f9);
    }

    public static /* synthetic */ void j(DownloadBean downloadBean, String string2, int n8, FragmentActivity fragmentActivity) {
        DownloadManagerApi.E0(downloadBean, string2, n8, fragmentActivity);
    }

    private static final Unit j0(FragmentActivity object, String object2, String object3, DownloadBean downloadBean, DownloadManagerApi downloadManagerApi, String string2, String string3, DownloadBean object4) {
        if (object4 != null) {
            object = uh.b.a;
            int n8 = R$string.already_in_downloads;
            ((b$a)object).d(n8);
        } else {
            object4 = hj.i.a.i();
            FragmentManager fragmentManager = ((FragmentActivity)object).getSupportFragmentManager();
            Intrinsics.g(fragmentManager, "getSupportFragmentManager(...)");
            DownloadReDetectorMainDialog$a downloadReDetectorMainDialog$a = DownloadReDetectorMainDialog.v;
            object2 = downloadReDetectorMainDialog$a.d((String)object2, (String)object3);
            ((DownloadReDetectorMainDialog)object2).show(fragmentManager, "download_anima");
            object3 = new h(downloadManagerApi, (FragmentActivity)object, string2);
            ((DownloadReDetectorMainDialog)object2).z0((Function4)object3);
            if (downloadBean != null) {
                downloadBean.setPageFrom(string2);
                downloadBean.setLastPageFrom((String)object4);
                downloadBean.setOps(string3);
                object = DownloadListManager.m.a();
                ((DownloadListManager)object).p(downloadBean);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit k(Function4 function4, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        return DownloadManagerApi.h0(function4, downloadManagerApi, fragmentActivity, string2, n8, string3, downloadBean, bl);
    }

    private static final Unit k0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        Intrinsics.h(string3, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, n8, string3, downloadBean, bl, string2);
        return Unit.a;
    }

    public static /* synthetic */ jj.a l() {
        return DownloadManagerApi.W();
    }

    public static /* synthetic */ Unit m(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        return DownloadManagerApi.b0(downloadManagerApi, fragmentActivity, string2, n8, string3, downloadBean, bl);
    }

    private final jj.a m0() {
        return (jj.a)this.i.getValue();
    }

    public static /* synthetic */ Unit n(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2, int n8, String string3, DownloadBean downloadBean, boolean bl) {
        return DownloadManagerApi.k0(downloadManagerApi, fragmentActivity, string2, n8, string3, downloadBean, bl);
    }

    private final com.transsnet.downloader.manager.g n0() {
        return (com.transsnet.downloader.manager.g)this.f.getValue();
    }

    public static /* synthetic */ DownloadManagerApi o() {
        return DownloadManagerApi.u();
    }

    private final IAudioApi o0() {
        return (IAudioApi)this.g.getValue();
    }

    public static /* synthetic */ IAudioApi p() {
        return DownloadManagerApi.q0();
    }

    private final IFloatingApi p0() {
        return (IFloatingApi)this.h.getValue();
    }

    public static /* synthetic */ qy.a q() {
        return DownloadManagerApi.C0();
    }

    private static final IAudioApi q0() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    public static /* synthetic */ Unit r(FragmentActivity fragmentActivity, String string2, String string3, DownloadBean downloadBean, DownloadManagerApi downloadManagerApi, String string4, String string5, DownloadBean downloadBean2) {
        return DownloadManagerApi.j0(fragmentActivity, string2, string3, downloadBean, downloadManagerApi, string4, string5, downloadBean2);
    }

    private static final IFloatingApi r0() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    public static /* synthetic */ Unit s(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, Ref$ObjectRef ref$ObjectRef, String string3, String string4) {
        return DownloadManagerApi.Q(downloadManagerApi, fragmentActivity, downloadBean, string2, ref$ObjectRef, string3, string4);
    }

    public static /* synthetic */ IFloatingApi t() {
        return DownloadManagerApi.r0();
    }

    private static final DownloadManagerApi u() {
        Object object = new Object[]{};
        object = TheRouter.d(IDownloadApiProvider.class, object);
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.downloader.DownloadManagerApi");
        return (DownloadManagerApi)object;
    }

    private final void u0(Context context, String string2) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        Object object = this.e;
        if (object == null) {
            return;
        }
        object = this.n0();
        Object object2 = this.e;
        Intrinsics.e(object2);
        object.k((DownloadBean)object2);
        object = com.transsnet.downloader.manager.p.a;
        object2 = Utils.a();
        object = ((p$a)object).a((Context)object2);
        object2 = this.e;
        Intrinsics.e(object2);
        object = object.h((DownloadBean)object2);
        object2 = TheRouter.c("/video/detail");
        Object object3 = this.e;
        if (object3 != null) {
            object3 = ((DownloadBean)object3).getPath();
        } else {
            bl3 = false;
            object3 = null;
        }
        String string3 = "extra_local_path";
        object2 = ((Navigator)object2).K(string3, (String)object3);
        object3 = this.e;
        if (object3 != null) {
            object3 = ((DownloadBean)object3).getUrl();
        } else {
            bl3 = false;
            object3 = null;
        }
        string3 = "extra_url";
        object2 = ((Navigator)object2).K(string3, (String)object3);
        object3 = "extra_proxy_url";
        object = ((Navigator)object2).K((String)object3, (String)object);
        object2 = this.e;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getResourceId();
        } else {
            bl2 = false;
            object2 = null;
        }
        object3 = "extra_resource_id";
        object = ((Navigator)object).K((String)object3, (String)object2);
        object2 = this.e;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getSubjectId();
        } else {
            bl2 = false;
            object2 = null;
        }
        object3 = "extra_subject_id";
        object = ((Navigator)object).K((String)object3, (String)object2);
        object2 = this.e;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getName();
        } else {
            bl2 = false;
            object2 = null;
        }
        object3 = "extra_name";
        object = ((Navigator)object).K((String)object3, (String)object2);
        object2 = this.e;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getPostId();
        } else {
            bl2 = false;
            object2 = null;
        }
        object = ((Navigator)object).K("extra_post_id", (String)object2);
        object2 = this.e;
        bl3 = false;
        object3 = null;
        if (object2 == null || (bl2 = ((DownloadBean)object2).isCompleted()) != (bl = true)) {
            bl = false;
            string3 = null;
        }
        object = ((Navigator)object).z("extra_completed", bl);
        object2 = this.e;
        if (object2 != null) {
            bl3 = ((DownloadBean)object2).isSeries();
        }
        Navigator.x(((Navigator)object).z("extra_is_series", bl3).K("extra_page_from", string2), context, null, 2, null);
    }

    public static final /* synthetic */ jj.a v(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.m0();
    }

    private final void v0(Context context) {
        n0 n02 = o0.a(y0.c());
        DownloadManagerApi$opnAudio$1 downloadManagerApi$opnAudio$1 = new DownloadManagerApi$opnAudio$1(this, context, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerApi$opnAudio$1, 3, null);
    }

    public static final /* synthetic */ DownloadBean w(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.e;
    }

    public static final /* synthetic */ Set x(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.c;
    }

    public static /* synthetic */ boolean x0(DownloadManagerApi downloadManagerApi, String string2, String string3, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 8) != 0) {
            bl2 = false;
        }
        return downloadManagerApi.w0(string2, string3, bl, bl2);
    }

    public static final /* synthetic */ Set y(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.b;
    }

    public static final /* synthetic */ com.transsnet.downloader.manager.g z(DownloadManagerApi downloadManagerApi) {
        return downloadManagerApi.n0();
    }

    public static /* synthetic */ void z0(DownloadManagerApi downloadManagerApi, String string2, Context context, String string3, String string4, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        downloadManagerApi.y0(string2, context, string3, string4);
    }

    public final void A0(String string2, String string3, boolean bl, boolean bl2, boolean bl3) {
        String string4;
        Object object;
        TypeIntrinsics.a(this.a).remove(string3);
        Object object2 = TypeIntrinsics.a(this.b);
        object2.remove(string2);
        if (bl2) {
            object2 = new AddToDownloadEvent(string2, string3, false, bl);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string5 = AddToDownloadEvent.class.getName();
            string4 = "getName(...)";
            Intrinsics.g(string5, string4);
            long l8 = 0L;
            ((FlowEventBus)object).postEvent(string5, object2, l8);
        }
        if (bl3) {
            DownloadManagerApi$removePlayAvailable$1 downloadManagerApi$removePlayAvailable$1;
            string4 = null;
            object2 = downloadManagerApi$removePlayAvailable$1;
            object = this;
            downloadManagerApi$removePlayAvailable$1 = new DownloadManagerApi$removePlayAvailable$1(string2, this, bl2, string3, bl, null);
            int n8 = 1;
            kotlinx.coroutines.i.f(null, downloadManagerApi$removePlayAvailable$1, n8, null);
        }
    }

    public final void K(FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string5, "resource");
        DownloadManagerApi.N(this, fragmentActivity, subject, string2, string3, string4, string5, string6, string7, string8, bl, 0, false, 2048, null);
    }

    public final void L(FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl, int n8, boolean bl2) {
        Object object;
        int n9;
        long l8;
        Intrinsics.h(fragmentActivity, "activity");
        Object object2 = "resource";
        Intrinsics.h(string5, (String)object2);
        if (subject == null) {
            return;
        }
        object2 = com.transsion.baseui.util.c.a;
        Object object3 = subject.getSubjectId();
        int n92 = object3 != null ? ((String)object3).hashCode() : 9527;
        boolean n10 = ((com.transsion.baseui.util.c)object2).a(n92, l8 = 2000L);
        if (n10) {
            return;
        }
        if (string4 != null && (n9 = string4.length()) != 0) {
            object = string4;
        } else {
            object2 = fragmentActivity.getIntent().getExtras();
            if (object2 != null) {
                object3 = "ops";
                object2 = ((BaseBundle)object2).getString((String)object3);
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            object = object2;
        }
        object2 = nh.m.a;
        boolean bl4 = ((nh.m)object2).e();
        if (!bl4) {
            object2 = uh.b.a;
            n92 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n92);
            return;
        }
        object3 = this;
        this.G(fragmentActivity, subject, string2, string3, (String)object, string5, string6, string7, string8, bl, n8, bl2);
    }

    public final void O(FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2, String string3, String string4, com.transsion.moviedetailapi.bean.Subject subject, String string5) {
        long l8;
        int n8;
        int n9;
        Object object = string3;
        Object object2 = subject;
        Intrinsics.h(fragmentActivity, "activity");
        Object object3 = "resource";
        Intrinsics.h(string4, (String)object3);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = string3;
        object = string3;
        if (object == null || (n9 = object.length()) == 0) {
            object = fragmentActivity.getIntent().getExtras();
            if (object != null) {
                object3 = "ops";
                object = ((BaseBundle)object).getString((String)object3);
            } else {
                n9 = 0;
                object = null;
            }
            ref$ObjectRef.element = object;
        }
        if ((n9 = (int)(((com.transsion.baseui.util.c)(object = com.transsion.baseui.util.c.a)).a(n8 = downloadBean != null && (object3 = downloadBean.getResourceId()) != null ? ((String)object3).hashCode() : 9526, l8 = 2000L) ? 1 : 0)) != 0) {
            return;
        }
        object = nh.m.a;
        n9 = ((nh.m)object).e() ? 1 : 0;
        if (n9 == 0) {
            object = uh.b.a;
            n8 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object).d(n8);
            return;
        }
        if (object2 != null) {
            a a9;
            com.transsnet.downloader.manager.f f9 = com.transsnet.downloader.manager.f.a.a();
            object = a9;
            object3 = this;
            a9 = new a(this, fragmentActivity, downloadBean, string2, ref$ObjectRef, string4, string5);
            f9.j(fragmentActivity, (com.transsion.moviedetailapi.bean.Subject)object2, a9);
            object = this;
        } else {
            object = object2;
            object3 = this;
            object2 = new k(this, fragmentActivity, downloadBean, string2, ref$ObjectRef, string4, string5);
            object = this;
            this.X(fragmentActivity, (Function0)object2);
        }
    }

    public final void T(String string2, String string3, boolean bl, int n8, boolean bl2, boolean bl3) {
        Object object;
        DownloadManagerApi downloadManagerApi = this;
        String string4 = string2;
        String string5 = string3;
        boolean bl4 = bl;
        if (bl3 && string2 != null) {
            object = this.c;
            object.add(string2);
        }
        object = "getName(...)";
        Object object2 = AddToDownloadEvent.class;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        long l8 = 0L;
        int n9 = 1;
        if (bl4) {
            DownloadManagerApi$addPlayAvailable$1 downloadManagerApi$addPlayAvailable$1;
            Object object3;
            AddToDownloadEvent addToDownloadEvent;
            if (string5 != null) {
                downloadManagerApi.a.add(string3);
                addToDownloadEvent = new AddToDownloadEvent(null, string3, n9 != 0, bl);
                object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz);
                object2 = ((Class)object2).getName();
                Intrinsics.g(object2, (String)object);
                ((FlowEventBus)object3).postEvent((String)object2, addToDownloadEvent, l8);
            }
            if ((bl4 = CollectionsKt.b0((Iterable)(object3 = (Iterable)downloadManagerApi.b), string2)) && !bl2) {
                return;
            }
            addToDownloadEvent = null;
            object3 = downloadManagerApi$addPlayAvailable$1;
            string4 = string2;
            object2 = this;
            string5 = string3;
            downloadManagerApi$addPlayAvailable$1 = new DownloadManagerApi$addPlayAvailable$1(string2, n8, this, bl2, string3, null);
            object3 = (Unit)kotlinx.coroutines.i.f(null, downloadManagerApi$addPlayAvailable$1, n9, null);
        } else if (string5 != null) {
            Object object4 = downloadManagerApi.a;
            object4.add(string3);
            if (string4 != null) {
                object4 = downloadManagerApi.b;
                object4.add(string2);
            }
            if (bl2) {
                object4 = new AddToDownloadEvent(string2, string3, n9 != 0, bl);
                FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(clazz);
                string4 = ((Class)object2).getName();
                Intrinsics.g(string4, (String)object);
                flowEventBus.postEvent(string4, object4, l8);
            }
        }
    }

    public final void U(FragmentActivity fragmentActivity, com.transsion.moviedetailapi.bean.Subject subject, String string2, String string3, String string4, String string5, String string6) {
        boolean bl;
        int n8;
        Object object;
        com.transsion.moviedetailapi.bean.Subject subject2 = subject;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "linkUrl");
        Intrinsics.h(string5, "resource");
        Object object2 = com.transsion.baseui.util.c.a;
        int n82 = subject != null && (object = subject.getSubjectId()) != null ? ((String)object).hashCode() : 9528;
        long l8 = 2000L;
        boolean n9 = ((com.transsion.baseui.util.c)object2).a(n82, l8);
        if (n9) {
            return;
        }
        if ((string4 == null || (n8 = string4.length()) == 0) && (object2 = fragmentActivity.getIntent().getExtras()) != null) {
            object = "ops";
            ((BaseBundle)object2).getString((String)object);
        }
        if (!(bl = ((nh.m)(object2 = nh.m.a)).e())) {
            object2 = uh.b.a;
            n82 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n82);
            return;
        }
        if (subject2 != null) {
            b b9;
            com.transsnet.downloader.manager.f f9 = com.transsnet.downloader.manager.f.a.a();
            object2 = b9;
            object = this;
            b9 = new b(this, fragmentActivity, subject, string2, string3, string4, string5, string6);
            f9.j(fragmentActivity, subject, b9);
        } else {
            int n10 = 128;
            Object var16_18 = null;
            object2 = this;
            object = fragmentActivity;
            subject2 = null;
            DownloadManagerApi.Z(this, fragmentActivity, subject, string2, string3, string4, string5, string6, null, n10, null);
        }
    }

    public Fragment a() {
        return TransferInnerMainFragment.v.a();
    }

    public final void d0(FragmentActivity fragmentActivity, String string2, String string3, String string4, String string5, boolean bl, com.transsion.moviedetailapi.bean.Subject subject, String string6, Boolean bl2) {
        String string7;
        Object object;
        int n8;
        Intrinsics.h(fragmentActivity, "activity");
        Serializable serializable = null;
        if (string4 != null && (n8 = string4.length()) != 0) {
            object = string4;
        } else {
            object = fragmentActivity.getIntent().getExtras();
            if (object != null) {
                string7 = "ops";
                object = ((BaseBundle)object).getString(string7);
            } else {
                n8 = 0;
                object = null;
            }
        }
        String string8 = subject != null ? (string7 = subject.getSubjectId()) : null;
        Object object2 = subject != null && (string7 = subject.getOps()) != null ? string7 : object;
        if (subject != null) {
            serializable = subject.getSubjectType();
        }
        Integer n9 = serializable;
        serializable = new Subject(string8, n9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (String)object2, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, false, null, null, 0, 0, null, 0, null, 0, null, -524292, -1 >>> 2, null);
        object = ns.a.a;
        string7 = string2;
        string8 = string5;
        ((ns.a)object).a(fragmentActivity, string2, string4, string5, bl, (Subject)serializable, string6, bl2);
    }

    public final void f0(FragmentActivity fragmentActivity, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, boolean bl, Function4 function4) {
        block4: {
            Object object;
            FragmentManager fragmentManager;
            Object object2;
            Object object3;
            block3: {
                int n8;
                block2: {
                    object3 = fragmentActivity;
                    Intrinsics.h(fragmentActivity, "activity");
                    object2 = hj.i.a.i();
                    fragmentManager = fragmentActivity.getSupportFragmentManager();
                    object = "getSupportFragmentManager(...)";
                    Intrinsics.g(fragmentManager, (String)object);
                    if (string2 == null || (n8 = string2.length()) == 0) break block2;
                    object = UGCDownloadDialog.v;
                    object2 = ((UGCDownloadDialog$a)object).a(string2, string4, string5, string6, (String)object2, string7, string8, string3, string9, string10, string11, bl);
                    break block3;
                }
                if (string3 == null || (n8 = string3.length()) == 0) break block4;
                object = UGCDownloadDialog.v;
                object2 = ((UGCDownloadDialog$a)object).b(string3, string5, string6, (String)object2, string7, string8, string9, string10, string11, bl);
            }
            object = new d(function4, this, (FragmentActivity)object3, string6);
            ((UGCDownloadDialog)object2).s1((Function4)object);
            object3 = "download_anima";
            ((BaseDialog)object2).show(fragmentManager, (String)object3);
        }
    }

    public final Object l0(Continuation continuation) {
        i0 i02 = y0.b();
        DownloadManagerApi$fetchLatestDownloadData$2 downloadManagerApi$fetchLatestDownloadData$2 = new DownloadManagerApi$fetchLatestDownloadData$2(null);
        return kotlinx.coroutines.i.g(i02, downloadManagerApi$fetchLatestDownloadData$2, continuation);
    }

    public final void s0(FragmentActivity fragmentActivity, DownloadBean downloadBean, String string2) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(downloadBean, "downloadBean");
        String string3 = downloadBean.getResourceId();
        if (string3 == null) {
            string3 = downloadBean.getUrl();
        }
        this.t0(fragmentActivity, string3, string2);
    }

    public final void t0(FragmentActivity fragmentActivity, String string2, String string3) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "resourceId");
        n0 n02 = o0.a(y0.c());
        DownloadManagerApi$openDownloadVideo$1 downloadManagerApi$openDownloadVideo$1 = new DownloadManagerApi$openDownloadVideo$1(string2, string3, fragmentActivity, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadManagerApi$openDownloadVideo$1, 3, null);
    }

    public final boolean w0(String string2, String object, boolean bl, boolean bl2) {
        Iterable iterable = this.a;
        boolean bl3 = CollectionsKt.b0(iterable, object);
        if (!bl3 && !(bl3 = CollectionsKt.b0((Iterable)(object = (Iterable)this.b), string2))) {
            bl3 = false;
            object = null;
        } else {
            bl3 = true;
        }
        if (bl) {
            if (string2 != null) {
                object = this.b;
                bl3 = object.contains(string2);
            }
        } else if (bl2 && string2 != null) {
            object = this.c;
            bl3 = object.contains(string2);
        }
        return bl3;
    }

    public final void y0(String string2, Context context, String string3, String string4) {
        Intrinsics.h(context, "context");
        DownloadManagerApi$playNow$1 downloadManagerApi$playNow$1 = new DownloadManagerApi$playNow$1(string2, this, context, string3, string4, null);
        kotlinx.coroutines.i.f(null, downloadManagerApi$playNow$1, 1, null);
    }
}

