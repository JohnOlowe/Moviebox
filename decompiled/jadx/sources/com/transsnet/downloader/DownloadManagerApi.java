package com.transsnet.downloader;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import com.transsnet.downloader.fragment.DownloadReDetectorMainDialog;
import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.manager.f;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import hj.i;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import uh.b;
import zg.c;

/* compiled from: source */
public final class DownloadManagerApi implements IDownloadApiProvider {

    /* renamed from: j  reason: collision with root package name */
    public static final a f2153j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final Lazy f2154k = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new q());

    /* renamed from: a  reason: collision with root package name */
    private final Set f2155a = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Set f2156b = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final Set f2157c = new CopyOnWriteArraySet();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f2158d = LazyKt.b(new l());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public DownloadBean f2159e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f2160f = LazyKt.b(new m());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f2161g = LazyKt.b(new n());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f2162h = LazyKt.b(new o());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f2163i = LazyKt.b(new p());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadManagerApi a() {
            return (DownloadManagerApi) DownloadManagerApi.f2154k.getValue();
        }

        private a() {
        }
    }

    public static /* synthetic */ void B0(DownloadManagerApi downloadManagerApi, String str, String str2, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        downloadManagerApi.A0(str, str2, z10, z13, z12);
    }

    /* access modifiers changed from: private */
    public static final qy.a C0() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    private final void D0(FragmentActivity fragmentActivity, int i11, String str, DownloadBean downloadBean, boolean z10, String str2) {
        if (((FrameLayout) fragmentActivity.findViewById(16908290)) != null) {
            a.C0299a aVar = lg.a.f27369a;
            Long size = downloadBean.getSize();
            a.C0299a.f(aVar, "downloadAna", "downloadBean.size = " + size + "， formatSize = " + str + ", fileCount = " + i11, false, 4, (Object) null);
            if (z10) {
                boolean z11 = ((ViewGroup) fragmentActivity.getWindow().getDecorView().findViewById(16908290)).getChildAt(0) instanceof ViewGroup;
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new e(downloadBean, str2, i11, fragmentActivity), 300);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(DownloadBean downloadBean, String str, int i11, FragmentActivity fragmentActivity) {
        downloadBean.setPageFrom(str);
        DownloadingTipsDialogFragment a11 = DownloadingTipsDialogFragment.f71952k.a(i11);
        a11.O0(downloadBean);
        a11.k0(fragmentActivity, "DownloadingTipsDialogFragment");
    }

    private final void G(FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, int i11, boolean z11) {
        Integer type;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        String i12 = i.f61672a.i();
        ResourceDetectors resourceDetector = subject.getResourceDetector();
        if (resourceDetector == null || (type = resourceDetector.getType()) == null || type.intValue() != 1) {
            String str8 = str;
            s sVar = r0;
            f a11 = f.f2247a.a();
            s sVar2 = new s(str, i12, subject, str2, str3, str4, str5, str6, i11, z11, supportFragmentManager, this, fragmentActivity);
            a11.j(fragmentActivity2, subject, sVar);
            return;
        }
        DownloadReDetectorMainDialog a12 = DownloadReDetectorMainDialog.f71001v.a(str, i12, subject, str2, str3, str4, str5, str6, i11, z11);
        a12.show(supportFragmentManager, "download");
        a12.z0(new r(this, fragmentActivity2, str));
    }

    /* access modifiers changed from: private */
    public static final Unit H(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, int i11, String str2, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str2, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, i11, str2, downloadBean, z10, str);
        a.C0299a.f(lg.a.f27369a, "downloadAna", "group get success, show anima", false, 4, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit I(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, String str7, int i11, boolean z10, FragmentManager fragmentManager, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity) {
        DownloadReDetectorMainDialog a11 = DownloadReDetectorMainDialog.f71001v.a(str, str2, subject, str3, str4, str5, str6, str7, i11, z10);
        a11.show(fragmentManager, "download_anima");
        String str8 = str;
        a11.z0(new g(downloadManagerApi, fragmentActivity, str));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, int i11, String str2, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str2, "formatSize");
        Intrinsics.h(downloadBean, "bean");
        downloadManagerApi.D0(fragmentActivity, i11, str2, downloadBean, z10, str);
        return Unit.f74408a;
    }

    public static /* synthetic */ void M(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, int i11, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z11;
        int i12 = i11;
        if ((i12 & 8) != 0) {
            str8 = "";
        } else {
            str8 = str2;
        }
        if ((i12 & 64) != 0) {
            str9 = "";
        } else {
            str9 = str5;
        }
        if ((i12 & 128) != 0) {
            str10 = null;
        } else {
            str10 = str6;
        }
        if ((i12 & 256) != 0) {
            str11 = null;
        } else {
            str11 = str7;
        }
        if ((i12 & 512) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        downloadManagerApi.K(fragmentActivity, subject, str, str8, str3, str4, str9, str10, str11, z11);
    }

    public static /* synthetic */ void N(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, int i11, boolean z11, int i12, Object obj) {
        int i13 = i12;
        downloadManagerApi.L(fragmentActivity, subject, str, (i13 & 8) != 0 ? "" : str2, str3, str4, (i13 & 64) != 0 ? "" : str5, (i13 & 128) != 0 ? null : str6, (i13 & 256) != 0 ? null : str7, (i13 & 512) != 0 ? false : z10, (i13 & 1024) != 0 ? 0 : i11, (i13 & 2048) != 0 ? true : z11);
    }

    public static /* synthetic */ void P(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, String str2, String str3, Subject subject, String str4, int i11, Object obj) {
        Subject subject2;
        String str5;
        if ((i11 & 32) != 0) {
            subject2 = null;
        } else {
            subject2 = subject;
        }
        if ((i11 & 64) != 0) {
            str5 = null;
        } else {
            str5 = str4;
        }
        downloadManagerApi.O(fragmentActivity, downloadBean, str, str2, str3, subject2, str5);
    }

    /* access modifiers changed from: private */
    public static final Unit Q(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        downloadManagerApi.X(fragmentActivity, new c(downloadManagerApi, fragmentActivity, downloadBean, str, objectRef, str2, str3));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit R(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        downloadManagerApi.i0(fragmentActivity, downloadBean, str, (String) objectRef.element, str2, str3);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit S(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        downloadManagerApi.i0(fragmentActivity, downloadBean, str, (String) objectRef.element, str2, str3);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5) {
        Z(downloadManagerApi, fragmentActivity, subject, str, str2, str3, str4, str5, (String) null, 128, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final jj.a W() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    private final void X(FragmentActivity fragmentActivity, Function0 function0) {
        function0.invoke();
    }

    private final void Y(FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6) {
        X(fragmentActivity, new i(fragmentActivity, str, str2, subject, str3, str4, str5, str6, this));
    }

    static /* synthetic */ void Z(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        String str7;
        String str8;
        int i12 = i11;
        if ((i12 & 64) != 0) {
            str7 = null;
        } else {
            str7 = str5;
        }
        if ((i12 & 128) != 0) {
            str8 = null;
        } else {
            str8 = str6;
        }
        downloadManagerApi.Y(fragmentActivity, subject, str, str2, str3, str4, str7, str8);
    }

    /* access modifiers changed from: private */
    public static final Unit a0(FragmentActivity fragmentActivity, String str, String str2, Subject subject, String str3, String str4, String str5, String str6, DownloadManagerApi downloadManagerApi) {
        String i11 = i.f61672a.i();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        DownloadReDetectorMainDialog b11 = DownloadReDetectorMainDialog.f71001v.b(str, str2, i11, subject, str3, str4, str5);
        b11.show(supportFragmentManager, "download_anima");
        FragmentActivity fragmentActivity2 = fragmentActivity;
        String str7 = str2;
        b11.z0(new j(downloadManagerApi, fragmentActivity, str2));
        DownloadListManager.f2287m.a().p(DownloadUtil.f2283a.j(subject, str2, i11, str3, "", str6));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, int i11, String str2, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str2, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, i11, str2, downloadBean, z10, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final g c0() {
        return p.f71502a.a(Utils.a());
    }

    public static /* synthetic */ void e0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, boolean z10, Subject subject, String str5, Boolean bool, int i11, Object obj) {
        String str6;
        String str7;
        boolean z11;
        Subject subject2;
        String str8;
        Boolean bool2;
        int i12 = i11;
        if ((i12 & 4) != 0) {
            str6 = "";
        } else {
            str6 = str2;
        }
        if ((i12 & 16) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i12 & 32) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i12 & 64) != 0) {
            subject2 = null;
        } else {
            subject2 = subject;
        }
        if ((i12 & 128) != 0) {
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i12 & 256) != 0) {
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        downloadManagerApi.d0(fragmentActivity, str, str6, str3, str7, z11, subject2, str8, bool2);
    }

    public static /* synthetic */ void g0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, Function4 function4, int i11, Object obj) {
        int i12 = i11;
        Function4 function42 = null;
        String str11 = (i12 & 2) != 0 ? null : str;
        String str12 = (i12 & 4) != 0 ? null : str2;
        String str13 = (i12 & 8) != 0 ? null : str3;
        String str14 = (i12 & 16) != 0 ? null : str4;
        String str15 = (i12 & 32) != 0 ? null : str5;
        String str16 = (i12 & 64) != 0 ? null : str6;
        String str17 = (i12 & 128) != 0 ? null : str7;
        String str18 = (i12 & 256) != 0 ? null : str8;
        String str19 = (i12 & 512) != 0 ? null : str9;
        String str20 = (i12 & 1024) != 0 ? null : str10;
        boolean z11 = (i12 & 2048) != 0 ? false : z10;
        if ((i12 & 4096) == 0) {
            function42 = function4;
        }
        downloadManagerApi.f0(fragmentActivity, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, z11, function42);
    }

    /* access modifiers changed from: private */
    public static final Unit h0(Function4 function4, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, int i11, String str2, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str2, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        if (function4 != null) {
            function4.invoke(Integer.valueOf(i11), str2, downloadBean, Boolean.valueOf(z10));
        } else {
            downloadManagerApi.D0(fragmentActivity, i11, str2, downloadBean, z10, str);
        }
        return Unit.f74408a;
    }

    private final void i0(FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, String str2, String str3, String str4) {
        String str5;
        g a11 = p.f71502a.a(Utils.a());
        if (downloadBean != null) {
            str5 = downloadBean.getResourceId();
        } else {
            str5 = null;
        }
        a11.s(str5, new f(fragmentActivity, str3, str4, downloadBean, this, str, str2));
    }

    /* access modifiers changed from: private */
    public static final Unit j0(FragmentActivity fragmentActivity, String str, String str2, DownloadBean downloadBean, DownloadManagerApi downloadManagerApi, String str3, String str4, DownloadBean downloadBean2) {
        if (downloadBean2 != null) {
            b.f35468a.d(R$string.already_in_downloads);
        } else {
            String i11 = i.f61672a.i();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
            DownloadReDetectorMainDialog d11 = DownloadReDetectorMainDialog.f71001v.d(str, str2);
            d11.show(supportFragmentManager, "download_anima");
            d11.z0(new h(downloadManagerApi, fragmentActivity, str3));
            if (downloadBean != null) {
                downloadBean.setPageFrom(str3);
                downloadBean.setLastPageFrom(i11);
                downloadBean.setOps(str4);
                DownloadListManager.f2287m.a().p(downloadBean);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str, int i11, String str2, DownloadBean downloadBean, boolean z10) {
        Intrinsics.h(str2, "formatSize");
        Intrinsics.h(downloadBean, "downloadBean");
        downloadManagerApi.D0(fragmentActivity, i11, str2, downloadBean, z10, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final jj.a m0() {
        return (jj.a) this.f2163i.getValue();
    }

    /* access modifiers changed from: private */
    public final g n0() {
        return (g) this.f2160f.getValue();
    }

    /* access modifiers changed from: private */
    public final IAudioApi o0() {
        return (IAudioApi) this.f2161g.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi p0() {
        return (IFloatingApi) this.f2162h.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi q0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi r0() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final DownloadManagerApi u() {
        Object d11 = TheRouter.d(IDownloadApiProvider.class, new Object[0]);
        Intrinsics.f(d11, "null cannot be cast to non-null type com.transsnet.downloader.DownloadManagerApi");
        return (DownloadManagerApi) d11;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x009b, code lost:
        if (r1.isCompleted() == true) goto L_0x009f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u0(android.content.Context r6, java.lang.String r7) {
        /*
            r5 = this;
            com.transsion.baselib.db.download.DownloadBean r0 = r5.f2159e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            com.transsnet.downloader.manager.g r0 = r5.n0()
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            kotlin.jvm.internal.Intrinsics.e(r1)
            r0.k(r1)
            com.transsnet.downloader.manager.p$a r0 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r0 = r0.a(r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            kotlin.jvm.internal.Intrinsics.e(r1)
            java.lang.String r0 = r0.h(r1)
            java.lang.String r1 = "/video/detail"
            com.therouter.router.Navigator r1 = com.therouter.TheRouter.c(r1)
            com.transsion.baselib.db.download.DownloadBean r2 = r5.f2159e
            r3 = 0
            if (r2 == 0) goto L_0x0034
            java.lang.String r2 = r2.getPath()
            goto L_0x0035
        L_0x0034:
            r2 = r3
        L_0x0035:
            java.lang.String r4 = "extra_local_path"
            com.therouter.router.Navigator r1 = r1.K(r4, r2)
            com.transsion.baselib.db.download.DownloadBean r2 = r5.f2159e
            if (r2 == 0) goto L_0x0044
            java.lang.String r2 = r2.getUrl()
            goto L_0x0045
        L_0x0044:
            r2 = r3
        L_0x0045:
            java.lang.String r4 = "extra_url"
            com.therouter.router.Navigator r1 = r1.K(r4, r2)
            java.lang.String r2 = "extra_proxy_url"
            com.therouter.router.Navigator r0 = r1.K(r2, r0)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            if (r1 == 0) goto L_0x005a
            java.lang.String r1 = r1.getResourceId()
            goto L_0x005b
        L_0x005a:
            r1 = r3
        L_0x005b:
            java.lang.String r2 = "extra_resource_id"
            com.therouter.router.Navigator r0 = r0.K(r2, r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            if (r1 == 0) goto L_0x006a
            java.lang.String r1 = r1.getSubjectId()
            goto L_0x006b
        L_0x006a:
            r1 = r3
        L_0x006b:
            java.lang.String r2 = "extra_subject_id"
            com.therouter.router.Navigator r0 = r0.K(r2, r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            if (r1 == 0) goto L_0x007a
            java.lang.String r1 = r1.getName()
            goto L_0x007b
        L_0x007a:
            r1 = r3
        L_0x007b:
            java.lang.String r2 = "extra_name"
            com.therouter.router.Navigator r0 = r0.K(r2, r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            if (r1 == 0) goto L_0x008a
            java.lang.String r1 = r1.getPostId()
            goto L_0x008b
        L_0x008a:
            r1 = r3
        L_0x008b:
            java.lang.String r2 = "extra_post_id"
            com.therouter.router.Navigator r0 = r0.K(r2, r1)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            r2 = 0
            if (r1 == 0) goto L_0x009e
            boolean r1 = r1.isCompleted()
            r4 = 1
            if (r1 != r4) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r4 = r2
        L_0x009f:
            java.lang.String r1 = "extra_completed"
            com.therouter.router.Navigator r0 = r0.z(r1, r4)
            com.transsion.baselib.db.download.DownloadBean r1 = r5.f2159e
            if (r1 == 0) goto L_0x00ad
            boolean r2 = r1.isSeries()
        L_0x00ad:
            java.lang.String r1 = "extra_is_series"
            com.therouter.router.Navigator r0 = r0.z(r1, r2)
            java.lang.String r1 = "extra_page_from"
            com.therouter.router.Navigator r7 = r0.K(r1, r7)
            r0 = 2
            com.therouter.router.Navigator.x(r7, r6, r3, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.DownloadManagerApi.u0(android.content.Context, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public final void v0(Context context) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerApi$opnAudio$1(this, context, (Continuation<? super DownloadManagerApi$opnAudio$1>) null), 3, (Object) null);
    }

    public static /* synthetic */ boolean x0(DownloadManagerApi downloadManagerApi, String str, String str2, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return downloadManagerApi.w0(str, str2, z10, z11);
    }

    public static /* synthetic */ void z0(DownloadManagerApi downloadManagerApi, String str, Context context, String str2, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        downloadManagerApi.y0(str, context, str2, str3);
    }

    public final void A0(String str, String str2, boolean z10, boolean z11, boolean z12) {
        TypeIntrinsics.a(this.f2155a).remove(str2);
        TypeIntrinsics.a(this.f2156b).remove(str);
        if (z11) {
            AddToDownloadEvent addToDownloadEvent = new AddToDownloadEvent(str, str2, false, z10);
            String name = AddToDownloadEvent.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, addToDownloadEvent, 0);
        }
        if (z12) {
            Object unused = j.b((CoroutineContext) null, new DownloadManagerApi$removePlayAvailable$1(str, this, z11, str2, z10, (Continuation<? super DownloadManagerApi$removePlayAvailable$1>) null), 1, (Object) null);
        }
    }

    public final void K(FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10) {
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Intrinsics.h(fragmentActivity2, "activity");
        String str8 = str4;
        Intrinsics.h(str8, "resource");
        N(this, fragmentActivity2, subject, str, str2, str3, str8, str5, str6, str7, z10, 0, false, 2048, (Object) null);
    }

    public final void L(FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, int i11, boolean z11) {
        int i12;
        String str8;
        String str9;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str4, "resource");
        if (subject != null) {
            com.transsion.baseui.util.c cVar = com.transsion.baseui.util.c.f52699a;
            String subjectId = subject.getSubjectId();
            if (subjectId != null) {
                i12 = subjectId.hashCode();
            } else {
                i12 = 9527;
            }
            if (!cVar.a(i12, 2000)) {
                if (str3 == null || str3.length() == 0) {
                    Bundle extras = fragmentActivity.getIntent().getExtras();
                    if (extras != null) {
                        str9 = extras.getString("ops");
                    } else {
                        str9 = null;
                    }
                    str8 = str9;
                } else {
                    str8 = str3;
                }
                if (!m.f34545a.e()) {
                    b.f35468a.d(R$string.no_network_toast);
                } else {
                    G(fragmentActivity, subject, str, str2, str8, str4, str5, str6, str7, z10, i11, z11);
                }
            }
        }
    }

    public final void O(FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, String str2, String str3, Subject subject, String str4) {
        int i11;
        String resourceId;
        T t11;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        String str5 = str2;
        Subject subject2 = subject;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str3, "resource");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str5;
        CharSequence charSequence = str5;
        if (charSequence == null || charSequence.length() == 0) {
            Bundle extras = fragmentActivity.getIntent().getExtras();
            if (extras != null) {
                t11 = extras.getString("ops");
            } else {
                t11 = null;
            }
            objectRef.element = t11;
        }
        com.transsion.baseui.util.c cVar = com.transsion.baseui.util.c.f52699a;
        if (downloadBean == null || (resourceId = downloadBean.getResourceId()) == null) {
            i11 = 9526;
        } else {
            i11 = resourceId.hashCode();
        }
        if (!cVar.a(i11, 2000)) {
            if (!m.f34545a.e()) {
                b.f35468a.d(R$string.no_network_toast);
            } else if (subject2 != null) {
                f.f2247a.a().j(fragmentActivity, subject2, new a(this, fragmentActivity, downloadBean, str, objectRef, str3, str4));
            } else {
                X(fragmentActivity, new k(this, fragmentActivity, downloadBean, str, objectRef, str3, str4));
            }
        }
    }

    public final void T(String str, String str2, boolean z10, int i11, boolean z11, boolean z12) {
        String str3 = str;
        String str4 = str2;
        boolean z13 = z10;
        if (z12 && str3 != null) {
            this.f2157c.add(str);
        }
        Class<AddToDownloadEvent> cls = AddToDownloadEvent.class;
        Class cls2 = FlowEventBus.class;
        if (z13) {
            if (str4 != null) {
                this.f2155a.add(str2);
                AddToDownloadEvent addToDownloadEvent = new AddToDownloadEvent((String) null, str2, true, z10);
                String name = cls.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name, addToDownloadEvent, 0);
            }
            if (!CollectionsKt.b0(this.f2156b, str) || z11) {
                Unit unit = (Unit) j.b((CoroutineContext) null, new DownloadManagerApi$addPlayAvailable$1(str, i11, this, z11, str2, (Continuation<? super DownloadManagerApi$addPlayAvailable$1>) null), 1, (Object) null);
            }
        } else if (str4 != null) {
            this.f2155a.add(str2);
            if (str3 != null) {
                this.f2156b.add(str);
            }
            if (z11) {
                AddToDownloadEvent addToDownloadEvent2 = new AddToDownloadEvent(str, str2, true, z10);
                String name2 = cls.getName();
                Intrinsics.g(name2, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name2, addToDownloadEvent2, 0);
            }
        }
    }

    public final void U(FragmentActivity fragmentActivity, Subject subject, String str, String str2, String str3, String str4, String str5) {
        int i11;
        Bundle extras;
        String subjectId;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Subject subject2 = subject;
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str, "linkUrl");
        Intrinsics.h(str4, "resource");
        com.transsion.baseui.util.c cVar = com.transsion.baseui.util.c.f52699a;
        if (subject2 == null || (subjectId = subject.getSubjectId()) == null) {
            i11 = 9528;
        } else {
            i11 = subjectId.hashCode();
        }
        if (!cVar.a(i11, 2000)) {
            if ((str3 == null || str3.length() == 0) && (extras = fragmentActivity.getIntent().getExtras()) != null) {
                extras.getString("ops");
            }
            if (!m.f34545a.e()) {
                b.f35468a.d(R$string.no_network_toast);
            } else if (subject2 != null) {
                f.f2247a.a().j(fragmentActivity, subject, new b(this, fragmentActivity, subject, str, str2, str3, str4, str5));
            } else {
                Z(this, fragmentActivity, subject, str, str2, str3, str4, str5, (String) null, 128, (Object) null);
            }
        }
    }

    public Fragment a() {
        return TransferInnerMainFragment.f71151v.a();
    }

    public final void d0(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, boolean z10, Subject subject, String str5, Boolean bool) {
        String str6;
        String ops;
        Intrinsics.h(fragmentActivity, "activity");
        Integer num = null;
        if (str3 == null || str3.length() == 0) {
            Bundle extras = fragmentActivity.getIntent().getExtras();
            str6 = extras != null ? extras.getString("ops") : null;
        } else {
            str6 = str3;
        }
        String subjectId = subject != null ? subject.getSubjectId() : null;
        String str7 = (subject == null || (ops = subject.getOps()) == null) ? str6 : ops;
        if (subject != null) {
            num = subject.getSubjectType();
        }
        ns.a.f76053a.a(fragmentActivity, str, str3, str4, z10, new com.transsion.shorttv.bean.Subject(subjectId, num, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, str7, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, (PlayUrl) null, 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -524292, 1073741823, (DefaultConstructorMarker) null), str5, bool);
    }

    public final void f0(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z10, Function4 function4) {
        UGCDownloadDialog uGCDownloadDialog;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Intrinsics.h(fragmentActivity2, "activity");
        String i11 = i.f61672a.i();
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        if (str != null && str.length() != 0) {
            uGCDownloadDialog = UGCDownloadDialog.f71610v.a(str, str3, str4, str5, i11, str6, str7, str2, str8, str9, str10, z10);
        } else if (str2 == null || str2.length() == 0) {
            return;
        } else {
            uGCDownloadDialog = UGCDownloadDialog.f71610v.b(str2, str4, str5, i11, str6, str7, str8, str9, str10, z10);
        }
        uGCDownloadDialog.s1(new d(function4, this, fragmentActivity2, str5));
        uGCDownloadDialog.show(supportFragmentManager, "download_anima");
    }

    public final Object l0(Continuation continuation) {
        return kotlinx.coroutines.i.g(y0.b(), new DownloadManagerApi$fetchLatestDownloadData$2((Continuation<? super DownloadManagerApi$fetchLatestDownloadData$2>) null), continuation);
    }

    public final void s0(FragmentActivity fragmentActivity, DownloadBean downloadBean, String str) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(downloadBean, "downloadBean");
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = downloadBean.getUrl();
        }
        t0(fragmentActivity, resourceId, str);
    }

    public final void t0(FragmentActivity fragmentActivity, String str, String str2) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(str, "resourceId");
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerApi$openDownloadVideo$1(str, str2, fragmentActivity, (Continuation<? super DownloadManagerApi$openDownloadVideo$1>) null), 3, (Object) null);
    }

    public final boolean w0(String str, String str2, boolean z10, boolean z11) {
        boolean z12;
        if (CollectionsKt.b0(this.f2155a, str2) || CollectionsKt.b0(this.f2156b, str)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z10) {
            if (str != null) {
                return this.f2156b.contains(str);
            }
            return z12;
        } else if (!z11 || str == null) {
            return z12;
        } else {
            return this.f2157c.contains(str);
        }
    }

    public final void y0(String str, Context context, String str2, String str3) {
        Intrinsics.h(context, "context");
        Object unused = j.b((CoroutineContext) null, new DownloadManagerApi$playNow$1(str, this, context, str2, str3, (Continuation<? super DownloadManagerApi$playNow$1>) null), 1, (Object) null);
    }
}
