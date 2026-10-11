/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import ak.k;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$a;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$opnAudio$1;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment$showAd$1;
import com.transsnet.downloader.view.b;
import com.transsnet.downloader.view.c;
import com.transsnet.downloader.view.d;
import com.transsnet.downloader.view.e;
import com.transsnet.downloader.view.f;
import com.transsnet.downloader.view.g;
import com.transsnet.downloader.view.h;
import com.transsnet.downloader.view.i;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import py.r;

public final class DownloadingTipsDialogFragment
extends BaseDialog {
    public static final DownloadingTipsDialogFragment$a k;
    private BiddingNativeManager c;
    private r d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private Integer i;
    private DownloadBean j;

    static {
        DownloadingTipsDialogFragment$a downloadingTipsDialogFragment$a;
        k = downloadingTipsDialogFragment$a = new DownloadingTipsDialogFragment$a(null);
    }

    public DownloadingTipsDialogFragment() {
        int n8 = R$layout.downloading_tips_dialog_fragment_layout;
        super(n8);
        Object object = new f();
        this.e = object = LazyKt.b((Function0)object);
        object = new g();
        this.f = object = LazyKt.b((Function0)object);
        object = new h();
        this.g = object = LazyKt.b((Function0)object);
        object = new i();
        this.h = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ r A0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.d;
    }

    public static final /* synthetic */ BiddingNativeManager B0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.c;
    }

    public static final /* synthetic */ void C0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, BiddingNativeManager biddingNativeManager) {
        downloadingTipsDialogFragment.c = biddingNativeManager;
    }

    private static final jj.a D0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private static final com.transsnet.downloader.manager.g E0() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final jj.a F0() {
        return (jj.a)this.h.getValue();
    }

    private final com.transsnet.downloader.manager.g G0() {
        return (com.transsnet.downloader.manager.g)this.e.getValue();
    }

    private final int H0() {
        return y.c() / 2;
    }

    private static final void I0() {
        NoticePermissionFrom noticePermissionFrom;
        Object object;
        boolean bl;
        boolean bl2;
        Object object2 = com.blankj.utilcode.util.a.b();
        if (object2 != null && !(bl2 = ((Activity)object2).isFinishing()) && !(bl2 = ((Activity)object2).isDestroyed()) && (bl2 = object2 instanceof FragmentActivity) && !(bl = ((tp.e)(object = tp.e.a)).f((FragmentActivity)(object2 = (FragmentActivity)object2), noticePermissionFrom = NoticePermissionFrom.DOWNLOAD_RES))) {
            object2 = com.transsnet.downloader.util.d.a;
            object = "download";
            ((com.transsnet.downloader.util.d)object2).i((String)object);
        }
    }

    private final void J0() {
        Object object = this.j;
        if (object != null) {
            int n8;
            int n9;
            int n10 = 2;
            Object object2 = "ops";
            Object object3 = "id";
            if (object != null && (n9 = ((DownloadBean)object).isUGCVideo()) == (n8 = 1)) {
                Object object4 = TheRouter.c("/ugc_video/detail");
                String string2 = ((DownloadBean)object).getUgcVideoId();
                object3 = ((Navigator)object4).K((String)object3, string2);
                object4 = "collection_id";
                string2 = ((DownloadBean)object).getUgcVideoCollectionId();
                object3 = ((Navigator)object3).K((String)object4, string2);
                object = ((DownloadBean)object).getOps();
                object = ((Navigator)object3).K((String)object2, (String)object).z("ugc_without_history", n8 != 0);
                object2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
                object3 = "videoStyle";
                object = ((Navigator)object).K((String)object3, (String)object2);
                object2 = this.getActivity();
                Navigator.x((Navigator)object, (Context)object2, null, n10, null);
            } else {
                Object object5 = TheRouter.c(ls.a.a.b());
                String string3 = ((DownloadBean)object).getSubjectId();
                object3 = ((Navigator)object5).K((String)object3, string3);
                n9 = ((DownloadBean)object).getEp();
                string3 = "ep";
                object3 = ((Navigator)object3).F(string3, n9);
                object5 = ((DownloadBean)object).getOps();
                object2 = ((Navigator)object3).K((String)object2, (String)object5);
                object3 = "ms";
                long l8 = ((DownloadBean)object).getReadProgress();
                object2 = ((Navigator)object2).G((String)object3, l8);
                int n11 = ((DownloadBean)object).getEp();
                object = ((Navigator)object2).F(string3, n11);
                object2 = this.getContext();
                Navigator.x((Navigator)object, (Context)object2, null, n10, null);
            }
        }
    }

    private final void K0() {
        int n8;
        boolean bl;
        boolean bl2;
        Object object = this.j;
        Object object2 = "id";
        String string2 = null;
        if (object != null && (bl2 = ((DownloadBean)object).isUGCVideo()) == (bl = true)) {
            object = this.j;
            String string3 = "ops";
            if (object != null && (bl2 = ((DownloadBean)object).getUgcVideoIsVertical()) == bl) {
                object = TheRouter.c("/ugc_video/detail");
                Object object3 = this.j;
                object3 = object3 != null ? ((DownloadBean)object3).getUgcVideoId() : null;
                object = ((Navigator)object).K((String)object2, (String)object3);
                object2 = this.j;
                object2 = object2 != null ? ((DownloadBean)object2).getUgcVideoCollectionId() : null;
                object3 = "collection_id";
                object = ((Navigator)object).K((String)object3, (String)object2);
                object2 = this.j;
                if (object2 != null) {
                    string2 = ((DownloadBean)object2).getOps();
                }
                object = ((Navigator)object).K(string3, string2).z("ugc_without_history", bl);
                object2 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
                string2 = "videoStyle";
                object = ((Navigator)object).K(string2, (String)object2);
                ak.k.p((Navigator)object);
            } else {
                object = TheRouter.c("/ugc_video/local_detail");
                Object object4 = this.j;
                if (object4 != null) {
                    object4 = ((DownloadBean)object4).getUgcVideoId();
                } else {
                    bl = false;
                    object4 = null;
                }
                object = ((Navigator)object).K((String)object2, (String)object4);
                object2 = this.j;
                object2 = object2 != null ? ((DownloadBean)object2).getResourceId() : null;
                object4 = "resource_id";
                object = ((Navigator)object).K((String)object4, (String)object2);
                object2 = this.j;
                object2 = object2 != null ? ((DownloadBean)object2).getUgcVideoType() : null;
                object4 = "ugcCategory";
                object = ((Navigator)object).K((String)object4, (String)object2);
                object2 = this.j;
                if (object2 != null) {
                    string2 = ((DownloadBean)object2).getOps();
                }
                object = ((Navigator)object).K(string3, string2);
                ak.k.p((Navigator)object);
            }
            return;
        }
        object = this.j;
        bl = false;
        Object var8_11 = null;
        if (object != null) {
            bl2 = ((DownloadBean)object).isCompleted();
        } else {
            bl2 = false;
            object = null;
        }
        Object object5 = this.G0();
        Object object6 = this.j;
        Intrinsics.e(object6);
        object5.k((DownloadBean)object6);
        if (bl2) {
            object5 = null;
        } else {
            object5 = p.a;
            object6 = Utils.a();
            object5 = ((p$a)object5).a((Context)object6);
            object6 = this.j;
            Intrinsics.e(object6);
            object5 = object5.h((DownloadBean)object6);
        }
        object6 = TheRouter.c("/video/detail");
        Object object7 = this.j;
        if (object7 != null) {
            object7 = ((DownloadBean)object7).getPath();
        } else {
            n8 = 0;
            object7 = null;
        }
        String string4 = "extra_local_path";
        object6 = ((Navigator)object6).K(string4, (String)object7);
        object7 = this.j;
        if (object7 != null) {
            object7 = ((DownloadBean)object7).getUrl();
        } else {
            n8 = 0;
            object7 = null;
        }
        string4 = "extra_url";
        object6 = ((Navigator)object6).K(string4, (String)object7);
        object7 = this.j;
        int n9 = 2;
        n8 = object7 != null ? ((DownloadBean)object7).getType() : n9;
        String string5 = "subject_type";
        object6 = ((Navigator)object6).F(string5, n8);
        object7 = this.j;
        if (object7 != null) {
            object7 = ((DownloadBean)object7).getSubjectId();
        } else {
            n8 = 0;
            object7 = null;
        }
        object2 = ((Navigator)object6).K((String)object2, (String)object7);
        object6 = "extra_proxy_url";
        object2 = ((Navigator)object2).K((String)object6, (String)object5);
        object5 = this.j;
        object5 = object5 != null ? ((DownloadBean)object5).getResourceId() : null;
        object6 = "extra_resource_id";
        object2 = ((Navigator)object2).K((String)object6, (String)object5);
        object5 = this.j;
        object5 = object5 != null ? ((DownloadBean)object5).getSubjectId() : null;
        object6 = "extra_subject_id";
        object2 = ((Navigator)object2).K((String)object6, (String)object5);
        object5 = this.j;
        object5 = object5 != null ? ((DownloadBean)object5).getName() : null;
        object6 = "extra_name";
        object2 = ((Navigator)object2).K((String)object6, (String)object5);
        object5 = this.j;
        object5 = object5 != null ? ((DownloadBean)object5).getPostId() : null;
        object6 = "extra_post_id";
        object2 = ((Navigator)object2).K((String)object6, (String)object5);
        object5 = "extra_completed";
        object = ((Navigator)object2).z((String)object5, bl2);
        object2 = this.j;
        if (object2 != null) {
            bl = ((DownloadBean)object2).isSeries();
        }
        object = ((Navigator)object).z("extra_is_series", bl);
        object2 = this.j;
        object2 = object2 != null ? ((DownloadBean)object2).getPageFrom() : null;
        object = ((Navigator)object).K("extra_page_from", (String)object2);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, n9, null);
    }

    private final void L0() {
        n0 n02 = o0.a(y0.c());
        DownloadingTipsDialogFragment$opnAudio$1 downloadingTipsDialogFragment$opnAudio$1 = new DownloadingTipsDialogFragment$opnAudio$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadingTipsDialogFragment$opnAudio$1, 3, null);
    }

    private final void M0() {
        boolean bl;
        boolean bl2;
        Object object = this.j;
        if (object == null) {
            return;
        }
        if (object != null && (bl2 = ((DownloadBean)object).isVideo()) == (bl = true)) {
            object = this.j;
            if (object != null && (bl2 = ((DownloadBean)object).isShotTV()) == bl) {
                this.J0();
            } else {
                object = com.blankj.utilcode.util.a.b();
                String string2 = object.getClass().getSimpleName();
                String string3 = "getSimpleName(...)";
                Intrinsics.g(string2, string3);
                int n8 = 2;
                String string4 = "VideoDetailActivity";
                bl = StringsKt.c0(string2, string4, false, n8, null);
                if (bl) {
                    ((Activity)object).finish();
                }
                this.K0();
            }
        } else {
            this.L0();
        }
    }

    private final void N0(boolean bl) {
        Object object = this.j;
        if (object != null && (object = ((DownloadBean)object).getPageFrom()) != null) {
            hj.i i8 = hj.i.a;
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
            String string2 = "dialog_name";
            String string3 = "download_tips";
            linkedHashMap.put(string2, string3);
            Object object2 = bl ? "play" : "view";
            string2 = "action";
            linkedHashMap.put(string2, (String)object2);
            object2 = Unit.a;
            i8.p((String)object, linkedHashMap);
        }
    }

    private final void P0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        DownloadingTipsDialogFragment$showAd$1 downloadingTipsDialogFragment$showAd$1 = new DownloadingTipsDialogFragment$showAd$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, downloadingTipsDialogFragment$showAd$1, 3, null);
    }

    private final void Q0() {
        Object object;
        Object object2;
        Object object3 = this.d;
        if (object3 != null) {
            object2 = ((r)object3).d;
            object = new b(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
            object2 = ((r)object3).f;
            object = new c(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
            object3 = ((r)object3).g;
            object2 = new d(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = this.d) != null && (object3 = ((r)object3).i) != null) {
            object2 = new StringBuilder();
            object = " ";
            ((StringBuilder)object2).append((String)object);
            String string2 = String.valueOf(this.i);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object);
            object2 = ((StringBuilder)object2).toString();
            ((TextView)object3).setText((CharSequence)object2);
        }
    }

    private static final void R0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    private static final void S0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View object) {
        boolean bl;
        boolean bl2;
        object = null;
        downloadingTipsDialogFragment.N0(false);
        Object object2 = downloadingTipsDialogFragment.j;
        int n8 = 2;
        if (object2 != null && (bl2 = ((DownloadBean)object2).isUGCVideo()) == (bl = true)) {
            object2 = TheRouter.c("/download/ugc_my_downloads");
            String string2 = "main_tab_index";
            object = ((Navigator)object2).F(string2, 0);
            object2 = downloadingTipsDialogFragment.getContext();
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        } else {
            object2 = TheRouter.c("/download/panel_activity");
            String string3 = "extra_page_index";
            object = ((Navigator)object2).F(string3, 0);
            object2 = downloadingTipsDialogFragment.getContext();
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    private static final void T0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        downloadingTipsDialogFragment.N0(true);
        downloadingTipsDialogFragment.M0();
        downloadingTipsDialogFragment.dismissAllowingStateLoss();
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi)this.f.getValue();
    }

    private final IFloatingApi getMFloatApi() {
        return (IFloatingApi)this.g.getValue();
    }

    private static final IAudioApi mAudioApi_delegate$lambda$1() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi mFloatApi_delegate$lambda$2() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    public static /* synthetic */ IAudioApi n0() {
        return DownloadingTipsDialogFragment.mAudioApi_delegate$lambda$1();
    }

    public static /* synthetic */ IFloatingApi o0() {
        return DownloadingTipsDialogFragment.mFloatApi_delegate$lambda$2();
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g p0() {
        return DownloadingTipsDialogFragment.E0();
    }

    public static /* synthetic */ void q0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        DownloadingTipsDialogFragment.T0(downloadingTipsDialogFragment, view);
    }

    public static /* synthetic */ jj.a r0() {
        return DownloadingTipsDialogFragment.D0();
    }

    public static /* synthetic */ void s0() {
        DownloadingTipsDialogFragment.I0();
    }

    public static /* synthetic */ void t0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        DownloadingTipsDialogFragment.S0(downloadingTipsDialogFragment, view);
    }

    public static /* synthetic */ void u0(DownloadingTipsDialogFragment downloadingTipsDialogFragment, View view) {
        DownloadingTipsDialogFragment.R0(downloadingTipsDialogFragment, view);
    }

    public static final /* synthetic */ jj.a v0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.F0();
    }

    public static final /* synthetic */ DownloadBean w0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.j;
    }

    public static final /* synthetic */ com.transsnet.downloader.manager.g x0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.G0();
    }

    public static final /* synthetic */ IAudioApi y0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.getMAudioApi();
    }

    public static final /* synthetic */ IFloatingApi z0(DownloadingTipsDialogFragment downloadingTipsDialogFragment) {
        return downloadingTipsDialogFragment.getMFloatApi();
    }

    public final void O0(DownloadBean downloadBean) {
        boolean bl;
        boolean bl2;
        Object object = "downloadBean";
        Intrinsics.h(downloadBean, (String)object);
        this.j = downloadBean;
        if (downloadBean == null || (bl2 = downloadBean.isShotTV()) != (bl = true)) {
            object = DownloadManagerApi.j;
            DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object).a();
            String string2 = downloadBean.getSubjectId();
            String string3 = downloadBean.getResourceId();
            boolean bl3 = downloadBean.isSeries();
            int n8 = downloadBean.getTotalEpisode();
            boolean bl4 = true;
            boolean bl5 = downloadBean.isMultiresolution();
            downloadManagerApi.T(string2, string3, bl3, n8, bl4, bl5);
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = 0;
        int n9 = R$style.BottomDialogTheme;
        this.setStyle(0, n9);
        object = this.getArguments();
        if (object != null) {
            String string2 = "arguments_file_size";
            n8 = ((BaseBundle)object).getInt(string2);
            this.i = object = Integer.valueOf(n8);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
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
            layoutParams.height = n10 = this.H0();
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.c;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.c = null;
    }

    public void onDismiss(DialogInterface object) {
        Intrinsics.h(object, "dialog");
        super.onDismiss((DialogInterface)object);
        Object object2 = Looper.getMainLooper();
        object = new Handler((Looper)object2);
        object2 = new e();
        ((Handler)object).postDelayed((Runnable)object2, 1000L);
    }

    public void onViewCreated(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, bundle);
        this.d = object = r.a((View)object);
        this.Q0();
        this.P0();
    }
}

