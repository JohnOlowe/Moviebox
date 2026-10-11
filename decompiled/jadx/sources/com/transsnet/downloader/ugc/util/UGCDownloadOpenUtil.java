package com.transsnet.downloader.ugc.util;

import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class UGCDownloadOpenUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final UGCDownloadOpenUtil f71823a = new UGCDownloadOpenUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f71824b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f71825c = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f71826d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f71827e = LazyKt.b(new d());

    private UGCDownloadOpenUtil() {
    }

    /* access modifiers changed from: private */
    public static final a i() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    /* access modifiers changed from: private */
    public static final g j() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final a k() {
        return (a) f71827e.getValue();
    }

    /* access modifiers changed from: private */
    public final g l() {
        return (g) f71824b.getValue();
    }

    /* access modifiers changed from: private */
    public final IAudioApi m() {
        return (IAudioApi) f71825c.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi n() {
        return (IFloatingApi) f71826d.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi o() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi p() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    private final void q(AppCompatActivity appCompatActivity, DownloadBean downloadBean) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new UGCDownloadOpenUtil$openSubjectAudio$1(downloadBean, appCompatActivity, (Continuation<? super UGCDownloadOpenUtil$openSubjectAudio$1>) null), 3, (Object) null);
    }

    public final void r(View view, String str, int i11, DownloadBean downloadBean) {
        AppCompatActivity appCompatActivity;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(downloadBean, "bean");
        Context context = view.getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            if (!downloadBean.isVideo()) {
                q(appCompatActivity, downloadBean);
            } else if (downloadBean.getUgcVideoIsVertical() || downloadBean.isShotTV()) {
                a.C0299a.f(lg.a.f27369a, "UGCVideoOpen", "openUGCLocalVideoDetail vertical video~", false, 4, (Object) null);
                Navigator.x(TheRouter.c("/ugc_video/detail").K("id", downloadBean.getUgcVideoId()).K("collection_id", downloadBean.getUgcVideoCollectionId()).K("ops", downloadBean.getOps()).K("videoStyle", UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue()), appCompatActivity, (c) null, 2, (Object) null);
            } else {
                a.C0299a.f(lg.a.f27369a, "UGCVideoOpen", "openUGCLocalVideoDetail other", false, 4, (Object) null);
                Navigator.x(TheRouter.c("/ugc_video/local_detail").K("id", downloadBean.getUgcVideoId()).K("resource_id", downloadBean.getResourceId()).K("collection_id", downloadBean.getUgcVideoCollectionId()).K("ops", downloadBean.getOps()).K(WebConstants.PAGE_FROM, str), appCompatActivity, (c) null, 2, (Object) null);
            }
        }
    }
}
