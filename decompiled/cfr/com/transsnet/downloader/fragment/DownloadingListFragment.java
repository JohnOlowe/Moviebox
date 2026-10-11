/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.w;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.danikula.videocache.q;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.f;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog;
import com.transsnet.downloader.fragment.DownloadListBaseFragment;
import com.transsnet.downloader.fragment.DownloadingListFragment$a;
import com.transsnet.downloader.fragment.DownloadingListFragment$b;
import com.transsnet.downloader.fragment.DownloadingListFragment$c;
import com.transsnet.downloader.fragment.DownloadingListFragment$d;
import com.transsnet.downloader.fragment.DownloadingListFragment$e;
import com.transsnet.downloader.fragment.DownloadingListFragment$openAudio$1;
import com.transsnet.downloader.fragment.p5;
import com.transsnet.downloader.fragment.q5;
import com.transsnet.downloader.fragment.r5;
import com.transsnet.downloader.fragment.s5;
import com.transsnet.downloader.fragment.t5;
import com.transsnet.downloader.fragment.u5;
import com.transsnet.downloader.fragment.v5;
import com.transsnet.downloader.fragment.w5;
import com.transsnet.downloader.fragment.x5;
import com.transsnet.downloader.fragment.y5;
import com.transsnet.downloader.fragment.z5;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.g$a;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.d;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hj.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import py.b1;
import py.v;
import ti.n;
import uh.b$a;

public final class DownloadingListFragment
extends DownloadListBaseFragment {
    public static final DownloadingListFragment$a m;
    private b1 d;
    private final Lazy e;
    private int f;
    private String g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;
    private final DownloadingListFragment$b l;

    static {
        DownloadingListFragment$a downloadingListFragment$a;
        m = downloadingListFragment$a = new DownloadingListFragment$a(null);
    }

    public DownloadingListFragment() {
        Object object = new v5();
        this.e = object = LazyKt.b((Function0)object);
        this.g = "";
        object = new w5();
        this.h = object = LazyKt.b((Function0)object);
        object = new x5();
        this.i = object = LazyKt.b((Function0)object);
        object = new y5();
        this.j = object = LazyKt.b((Function0)object);
        object = new z5();
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new DownloadingListFragment$b(this);
    }

    public static /* synthetic */ void E0(DownloadingListFragment downloadingListFragment, View view) {
        DownloadingListFragment.f1(downloadingListFragment, view);
    }

    public static /* synthetic */ Unit F0(DownloadingListFragment downloadingListFragment, my.a a9) {
        return DownloadingListFragment.a1(downloadingListFragment, a9);
    }

    public static /* synthetic */ void G0(DownloadingListFragment downloadingListFragment, boolean bl, boolean bl2, View view) {
        DownloadingListFragment.c1(downloadingListFragment, bl, bl2, view);
    }

    public static /* synthetic */ void H0(DownloadingListFragment downloadingListFragment, View view) {
        DownloadingListFragment.e1(downloadingListFragment, view);
    }

    public static /* synthetic */ Unit I0(DownloadingListFragment downloadingListFragment) {
        return DownloadingListFragment.m1(downloadingListFragment);
    }

    public static /* synthetic */ IAudioApi J0() {
        return DownloadingListFragment.j1();
    }

    public static /* synthetic */ Handler K0() {
        return DownloadingListFragment.mHandler_delegate$lambda$0();
    }

    public static /* synthetic */ g L0() {
        return DownloadingListFragment.W0();
    }

    public static /* synthetic */ Unit M0(DownloadingListFragment downloadingListFragment, List list2) {
        return DownloadingListFragment.g1(downloadingListFragment, list2);
    }

    public static /* synthetic */ a N0() {
        return DownloadingListFragment.V0();
    }

    public static /* synthetic */ IFloatingApi O0() {
        return DownloadingListFragment.k1();
    }

    public static final /* synthetic */ a P0(DownloadingListFragment downloadingListFragment) {
        return downloadingListFragment.X0();
    }

    public static final /* synthetic */ g Q0(DownloadingListFragment downloadingListFragment) {
        return downloadingListFragment.Y0();
    }

    public static final /* synthetic */ IAudioApi R0(DownloadingListFragment downloadingListFragment) {
        return downloadingListFragment.getMAudioApi();
    }

    public static final /* synthetic */ IFloatingApi S0(DownloadingListFragment downloadingListFragment) {
        return downloadingListFragment.getMFloatApi();
    }

    public static final /* synthetic */ Handler T0(DownloadingListFragment downloadingListFragment) {
        return downloadingListFragment.getMHandler();
    }

    public static final /* synthetic */ void U0(DownloadingListFragment downloadingListFragment) {
        downloadingListFragment.u1();
    }

    private static final a V0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private static final g W0() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final a X0() {
        return (a)this.k.getValue();
    }

    private final g Y0() {
        return (g)this.h.getValue();
    }

    private final void Z0() {
        p5 p52 = new p5(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = my.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, p52);
    }

    private static final Unit a1(DownloadingListFragment object, my.a a9) {
        String string2 = "it";
        Intrinsics.h(a9, string2);
        object = ((DownloadListBaseFragment)object).s0();
        try {
            ((DownloadViewModel)object).P();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return Unit.a;
    }

    private final void b1() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            boolean bl2;
            d d9 = com.transsnet.downloader.util.d.a;
            Object object = this.requireContext();
            Intrinsics.g(object, "requireContext(...)");
            bl = d9.j((Context)object);
            int n8 = 0;
            Object object2 = null;
            Object object3 = new Object[]{};
            object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object3);
            if (object != null) {
                bl2 = object.B();
            } else {
                bl2 = false;
                object = null;
            }
            object3 = this.d;
            if (object3 != null && (object3 = ((b1)object3).g) != null) {
                boolean bl3 = bl2 || !bl;
                if (!bl3) {
                    n8 = 8;
                }
                ((View)object3).setVisibility(n8);
            }
            if ((object2 = this.d) != null && (object2 = ((b1)object2).g) != null) {
                object3 = new u5(this, bl, bl2);
                ((View)object2).setOnClickListener((View.OnClickListener)object3);
            }
        }
    }

    private static final void c1(DownloadingListFragment downloadingListFragment, boolean bl, boolean bl2, View view) {
        downloadingListFragment.l1(bl, bl2);
    }

    private final void d1() {
        View.OnClickListener onClickListener;
        Object object = this.d;
        if (object != null && (object = ((b1)object).c) != null) {
            onClickListener = new s5(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.d) != null && (object = ((b1)object).e) != null) {
            onClickListener = new t5(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        this.u1();
    }

    private static final void e1(DownloadingListFragment downloadingListFragment, View view) {
        downloadingListFragment.r1();
        downloadingListFragment.t1();
    }

    private static final void f1(DownloadingListFragment downloadingListFragment, View view) {
        downloadingListFragment.r1();
        downloadingListFragment.t1();
    }

    private static final Unit g1(DownloadingListFragment downloadingListFragment, List list2) {
        int n8;
        if (list2 == null) {
            list2 = CollectionsKt.l();
        }
        downloadingListFragment.f = n8 = list2.size();
        downloadingListFragment.u1();
        n8 = list2.isEmpty() ? 1 : 0;
        if (n8 != 0) {
            return Unit.a;
        }
        downloadingListFragment.v1(list2);
        downloadingListFragment.D0(list2);
        return Unit.a;
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.i.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi)this.j.getValue();
    }

    private final Handler getMHandler() {
        return (Handler)this.e.getValue();
    }

    private final boolean h1(DownloadBean object) {
        long l8;
        int n8;
        Object object2 = ((DownloadBean)object).getRootPath();
        if (object2 != null && (n8 = object2.length()) > 0) {
            try {
                object2 = ((DownloadBean)object).getRootPath();
            }
            catch (Throwable throwable) {
                return false;
            }
            l8 = com.blankj.utilcode.util.n.j((String)object2);
        } else {
            l8 = w.a();
        }
        object2 = ((DownloadBean)object).getSize();
        long l9 = object2 != null ? (Long)object2 : 0L;
        long l10 = ((DownloadBean)object).getProgress();
        long l11 = (l9 -= l10) - l8;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0) {
            object = uh.b.a;
            n8 = com.transsion.baseui.R$string.insufficient_storage_available;
            ((b$a)object).d(n8);
            return true;
        }
        return false;
    }

    private final boolean i1() {
        boolean bl = false;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.u();
        }
        return bl;
    }

    private static final IAudioApi j1() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi k1() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void l1(boolean bl, boolean bl2) {
        DownloadTaskControlManagerDialog downloadTaskControlManagerDialog = new DownloadTaskControlManagerDialog(bl, bl2);
        Object object = new q5(this);
        downloadTaskControlManagerDialog.s0((Function0)object);
        object = com.blankj.utilcode.util.a.b();
        downloadTaskControlManagerDialog.k0((Context)object, "DownloadTaskControlManagerDialog");
        bl = false;
        object = new Object[]{};
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        object = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.b();
        }
    }

    private static final Unit m1(DownloadingListFragment downloadingListFragment) {
        downloadingListFragment.b1();
        return Unit.a;
    }

    private static final Handler mHandler_delegate$lambda$0() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private final void n1(DownloadBean object, View view, int n8) {
        Object object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        object2 = new PopupManager(n8, (DownloadBean)object);
        ((PopupManager)object2).J(view, 2);
        object = new DownloadingListFragment$c();
        ((PopupManager)object2).B((u0$b)object);
    }

    private final void o1(DownloadBean downloadBean) {
        n0 n02 = o0.a(y0.c());
        DownloadingListFragment$openAudio$1 downloadingListFragment$openAudio$1 = new DownloadingListFragment$openAudio$1(this, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadingListFragment$openAudio$1, 3, null);
    }

    private final void p1(DownloadBean object, View object2, int n8) {
        object2 = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)object).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string2)) != null) {
            object = object2;
        }
        boolean bl = ((DownloadBean)object).isVideo();
        if (bl) {
            this.q1((DownloadBean)object);
        } else {
            this.o1((DownloadBean)object);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void q1(DownloadBean var1_1) {
        block11: {
            var2_2 = var1_1.isShotTV();
            var3_3 = "id";
            var4_4 = 2;
            if (var2_2) {
                var5_5 = TheRouter.c(ls.a.a.b());
                var6_8 = var1_1.getSubjectId();
                var5_5 = var5_5.K((String)var3_3, var6_8);
                var7_11 = var1_1.getEp();
                var5_5 = var5_5.F("ep", var7_11);
                var6_8 = var1_1.getOps();
                var5_5 = var5_5.K("ops", var6_8);
                var8_14 = var1_1.getReadProgress();
                var1_1 = var5_5.G("ms", var8_14);
                var5_5 = this.getContext();
                Navigator.x((Navigator)var1_1, (Context)var5_5, null, var4_4, null);
                return;
            }
            var2_2 = var1_1.isShorts();
            if (!var2_2) break block11;
            var5_6 = this.getView();
            if (var5_6 != null) {
                var5_6 = var5_6.getContext();
            } else {
                var2_2 = false;
                var5_6 = null;
            }
            var7_12 = var5_6 instanceof AppCompatActivity;
            if (var7_12) {
                var5_6 = (AppCompatActivity)var5_6;
            } else {
                var2_2 = false;
                var5_6 = null;
            }
            if (var5_6 == null) {
                return;
            }
            var6_9 = (List)this.s0().O().f();
            if (var6_9 == null) ** GOTO lbl-1000
            var6_9 = (Iterable)var6_9;
            var10_15 = new ArrayList<T>();
            var6_9 = var6_9.iterator();
            while ((var11_17 = var6_9.hasNext()) != 0) {
                var12_18 /* !! */  = var6_9.next();
                var13_20 = var12_18 /* !! */ ;
                var13_20 = (DownloadBean)var12_18 /* !! */ ;
                var14_21 = var13_20.isShorts();
                if (!var14_21 || (var13_20 = var13_20.getPostId()) == null || (var15_22 = var13_20.length()) == 0) continue;
                var10_15.add(var12_18 /* !! */ );
            }
            var6_9 = new Object();
            if ((var6_9 = CollectionsKt.I0(var10_15, (Comparator)var6_9)) != null) {
                var6_9 = (Iterable)var6_9;
                var11_17 = CollectionsKt.v((Iterable)var6_9, 10);
                var10_15 = new ArrayList<T>(var11_17);
                var6_9 = var6_9.iterator();
                while ((var11_17 = (int)var6_9.hasNext()) != 0) {
                    var12_18 /* !! */  = (DownloadBean)var6_9.next();
                    var13_20 = DownloadUtil.a;
                    var12_18 /* !! */  = var13_20.l((DownloadBean)var12_18 /* !! */ );
                    var10_15.add(var12_18 /* !! */ );
                }
            } else lbl-1000:
            // 2 sources

            {
                var10_15 = CollectionsKt.l();
            }
            var6_9 = TheRouter.c("/post/detailVideo");
            var1_1 = var1_1.getPostId();
            var1_1 = var6_9.K((String)var3_3, (String)var1_1).K("page_from", "download_list");
            var7_12 = true;
            var1_1 = var1_1.z("video_load_more", var7_12);
            var10_15 = var10_15;
            var3_3 = new Object(var10_15);
            Navigator.x(var1_1.J("downloaded_shorts_list", (Serializable)var3_3).z("prioritize_downloaded", var7_12), (Context)var5_6, null, var4_4, null);
            return;
        }
        this.Y0().k((DownloadBean)var1_1);
        var5_7 = this.Y0().h((DownloadBean)var1_1);
        var3_3 = new Object();
        var6_10 = "proxyUrl = ";
        var3_3.append((String)var6_10);
        var3_3.append((String)var5_7);
        q.a(var3_3.toString());
        var3_3 = this.getView();
        var3_3 = var3_3 != null ? var3_3.getContext() : null;
        var7_13 = var3_3 instanceof AppCompatActivity;
        var3_3 = var7_13 != false ? (AppCompatActivity)var3_3 : null;
        if (var3_3 == null) {
            return;
        }
        var6_10 = TheRouter.c("/video/detail");
        var12_19 = var1_1.getPath();
        var6_10 = var6_10.K("extra_local_path", var12_19);
        var12_19 = var1_1.getUrl();
        var5_7 = var6_10.K("extra_url", var12_19).K("extra_proxy_url", (String)var5_7);
        var10_16 = var1_1.getResourceId();
        var5_7 = var5_7.K("extra_resource_id", var10_16);
        var10_16 = var1_1.getSubjectId();
        var5_7 = var5_7.K("extra_subject_id", var10_16);
        var10_16 = var1_1.getName();
        var5_7 = var5_7.K("extra_name", var10_16);
        var10_16 = var1_1.getPostId();
        var5_7 = var5_7.K("extra_post_id", var10_16).z("extra_completed", false);
        var16_23 = var1_1.isSeries();
        var5_7 = var5_7.z("extra_is_series", (boolean)var16_23);
        var6_10 = DownloadPageType.DOWNLOAD.getPageName();
        var5_7 = var5_7.K("extra_page_from", (String)var6_10);
        var16_23 = var1_1.getVideoHeight();
        var5_7 = var5_7.F("extra_height", var16_23);
        var17_24 = var1_1.getVideoWidth();
        Navigator.x(var5_7.F("extra_width", var17_24), var3_3, null, var4_4, null);
    }

    private final void r1() {
        f f9 = com.transsion.baselib.helper.f.a;
        String string2 = DownloadPageType.DOWNLOAD.getPageName();
        String string3 = this.g;
        f9.f(string2, "downloads/vip_banner", string3, "", 2);
    }

    private final void s1() {
        String string2;
        this.g = string2 = n.a.b();
        f f9 = com.transsion.baselib.helper.f.a;
        String string3 = DownloadPageType.DOWNLOAD.getPageName();
        String string4 = this.g;
        f9.h(string3, "downloads/vip_banner", string4, "", 2);
    }

    private final void t1() {
        Context context = this.getContext();
        if (context != null) {
            Object object = new Object[]{};
            Class<IPremiumApi> clazz = IPremiumApi.class;
            if ((object = (IPremiumApi)TheRouter.d(clazz, object)) != null) {
                clazz = new DownloadingListFragment$e(this);
                String string2 = this.g;
                int n8 = 4;
                String string3 = "downloadpage";
                String string4 = "downloads/vip_banner";
                String string5 = "";
                IPremiumApi$a.b((IPremiumApi)object, context, (zm.f)((Object)clazz), null, string3, string2, string4, string5, n8, null);
            }
        }
    }

    private final void u1() {
        boolean bl;
        int n8 = this.f;
        int n9 = 1;
        int n10 = 0;
        n8 = n8 > 0 && (n8 = (int)(this.i1() ? 1 : 0)) == 0 ? n9 : 0;
        Object object = new Object[]{};
        IMemberApi iMemberApi = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object);
        if (iMemberApi != null) {
            bl = iMemberApi.f();
        } else {
            bl = false;
            iMemberApi = null;
        }
        object = this.d;
        if (object != null && (object = ((b1)object).c) != null) {
            if (n8 == 0 || !bl) {
                n9 = 0;
            }
            if (n9 == 0) {
                n10 = 8;
            }
            ((View)object).setVisibility(n10);
        }
        if (n8 != 0 && bl) {
            this.s1();
        }
    }

    private final void v1(List object) {
        Object object2 = this.d;
        if (object2 != null && (object2 = ((b1)object2).f) != null) {
            Application application = Utils.a();
            int n8 = R$string.downloading_title_count;
            int n9 = object.size();
            object = n9;
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            object = application.getString(n8, objectArray);
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public void A0(k object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(view, string2);
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        int n9 = view.getId();
        int n10 = R$id.iv_more;
        if (n9 == n10) {
            this.n1((DownloadBean)object, view, n8);
        } else {
            n10 = R$id.iv_cover;
            if (n9 == n10) {
                this.p1((DownloadBean)object, view, n8);
            }
        }
    }

    public void B0(k object, View object2, int n8) {
        int n9;
        Intrinsics.h(object, "adapter");
        String string2 = "view";
        Intrinsics.h(object2, string2);
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        object2 = DownloadEsHelper.m.a();
        String string3 = ((DownloadBean)object).getResourceId();
        if (string3 == null) {
            string3 = ((DownloadBean)object).getUrl();
        }
        if ((object2 = ((DownloadEsHelper)object2).q(string3)) != null) {
            object = object2;
        }
        int n10 = ((DownloadBean)object).getStatus();
        n8 = 1;
        if (n10 != n8 && n10 != (n8 = 2) && n10 != (n9 = 3)) {
            n10 = this.h1((DownloadBean)object) ? 1 : 0;
            if (n10 == 0) {
                object2 = this.Y0();
                n9 = 0;
                string2 = null;
                g$a.a((g)object2, (DownloadBean)object, false, n8, null);
            }
        } else {
            object2 = this.Y0();
            object2.G((DownloadBean)object);
        }
    }

    public void C0(k object, View view, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(view, "view");
        object = (DownloadBean)((BaseQuickAdapter)object).getItem(n8);
        this.n1((DownloadBean)object, view, n8);
    }

    public String getPageName() {
        return "";
    }

    public void initListener() {
        super.initListener();
        g g9 = this.Y0();
        DownloadingListFragment$b downloadingListFragment$b = this.l;
        g9.e(downloadingListFragment$b);
        this.Z0();
    }

    public void initViewData() {
        Object object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.layout_downloading_title;
        object = ((LayoutInflater)object).inflate(n8, null);
        Object object2 = b1.a((View)object);
        this.d = object2;
        object2 = (v)this.getMViewBinding();
        if (object2 != null && (object2 = ((v)object2).d) != null) {
            ((ViewGroup)object2).addView((View)object, 0);
        }
        super.initViewData();
        this.b1();
        this.d1();
    }

    public void initViewModel() {
        super.initViewModel();
        b0 b02 = this.s0().Q();
        r5 r52 = new r5(this);
        DownloadingListFragment$d downloadingListFragment$d = new DownloadingListFragment$d(r52);
        b02.j(this, downloadingListFragment$d);
    }

    public b newLogViewConfig() {
        return null;
    }

    public void o0(k k8) {
        Intrinsics.h(k8, "adapter");
        int n8 = R$id.iv_more;
        int n9 = R$id.iv_cover;
        int[] nArray = new int[]{n8, n9};
        k8.l(nArray);
    }

    public void onDestroy() {
        super.onDestroy();
        this.getMHandler().removeCallbacksAndMessages(null);
        g g9 = this.Y0();
        DownloadingListFragment$b downloadingListFragment$b = this.l;
        g9.x(downloadingListFragment$b);
    }
}

