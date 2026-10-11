/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil$openSubjectAudio$1;
import com.transsnet.downloader.ugc.util.a;
import com.transsnet.downloader.ugc.util.b;
import com.transsnet.downloader.ugc.util.c;
import com.transsnet.downloader.ugc.util.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class UGCDownloadOpenUtil {
    public static final UGCDownloadOpenUtil a;
    private static final Lazy b;
    private static final Lazy c;
    private static final Lazy d;
    private static final Lazy e;

    static {
        Object object = new UGCDownloadOpenUtil();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
        object = new b();
        c = LazyKt.b((Function0)object);
        object = new c();
        d = LazyKt.b((Function0)object);
        object = new d();
        e = LazyKt.b((Function0)object);
    }

    private UGCDownloadOpenUtil() {
    }

    public static /* synthetic */ IFloatingApi a() {
        return UGCDownloadOpenUtil.p();
    }

    public static /* synthetic */ IAudioApi b() {
        return UGCDownloadOpenUtil.o();
    }

    public static /* synthetic */ jj.a c() {
        return UGCDownloadOpenUtil.i();
    }

    public static /* synthetic */ g d() {
        return UGCDownloadOpenUtil.j();
    }

    public static final /* synthetic */ jj.a e(UGCDownloadOpenUtil uGCDownloadOpenUtil) {
        return uGCDownloadOpenUtil.k();
    }

    public static final /* synthetic */ g f(UGCDownloadOpenUtil uGCDownloadOpenUtil) {
        return uGCDownloadOpenUtil.l();
    }

    public static final /* synthetic */ IAudioApi g(UGCDownloadOpenUtil uGCDownloadOpenUtil) {
        return uGCDownloadOpenUtil.m();
    }

    public static final /* synthetic */ IFloatingApi h(UGCDownloadOpenUtil uGCDownloadOpenUtil) {
        return uGCDownloadOpenUtil.n();
    }

    private static final jj.a i() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private static final g j() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final jj.a k() {
        return (jj.a)e.getValue();
    }

    private final g l() {
        return (g)b.getValue();
    }

    private final IAudioApi m() {
        return (IAudioApi)c.getValue();
    }

    private final IFloatingApi n() {
        return (IFloatingApi)d.getValue();
    }

    private static final IAudioApi o() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi p() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void q(AppCompatActivity appCompatActivity, DownloadBean downloadBean) {
        n0 n02 = o0.a(y0.c());
        UGCDownloadOpenUtil$openSubjectAudio$1 uGCDownloadOpenUtil$openSubjectAudio$1 = new UGCDownloadOpenUtil$openSubjectAudio$1(downloadBean, appCompatActivity, null);
        i.d(n02, null, null, uGCDownloadOpenUtil$openSubjectAudio$1, 3, null);
    }

    public final void r(View object, String object2, int n8, DownloadBean object3) {
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "pageName");
        Object object4 = "bean";
        Intrinsics.h(object3, (String)object4);
        object = ((View)object).getContext();
        n8 = object instanceof AppCompatActivity;
        object = n8 != 0 ? (AppCompatActivity)object : null;
        if (object == null) {
            return;
        }
        n8 = ((DownloadBean)object3).isVideo() ? 1 : 0;
        if (n8 == 0) {
            this.q((AppCompatActivity)object, (DownloadBean)object3);
            return;
        }
        n8 = ((DownloadBean)object3).getUgcVideoIsVertical() ? 1 : 0;
        int n9 = 2;
        String string2 = "ops";
        String string3 = "collection_id";
        String string4 = "id";
        if (n8 == 0 && (n8 = (int)(((DownloadBean)object3).isShotTV() ? 1 : 0)) == 0) {
            Object object5 = lg.a.a;
            int n10 = 4;
            String string5 = "UGCVideoOpen";
            String string6 = "openUGCLocalVideoDetail other";
            a$a.f((a$a)object5, string5, string6, false, n10, null);
            object4 = TheRouter.c("/ugc_video/local_detail");
            object5 = ((DownloadBean)object3).getUgcVideoId();
            object4 = ((Navigator)object4).K(string4, (String)object5);
            object5 = ((DownloadBean)object3).getResourceId();
            object4 = ((Navigator)object4).K("resource_id", (String)object5);
            string4 = ((DownloadBean)object3).getUgcVideoCollectionId();
            object4 = ((Navigator)object4).K(string3, string4);
            object3 = ((DownloadBean)object3).getOps();
            object4 = ((Navigator)object4).K(string2, (String)object3);
            object3 = "page_from";
            object2 = ((Navigator)object4).K((String)object3, (String)object2);
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string7 = "UGCVideoOpen";
            String string8 = "openUGCLocalVideoDetail vertical video~";
            a$a.f(a$a, string7, string8, false, n11, null);
            object2 = TheRouter.c("/ugc_video/detail");
            object4 = ((DownloadBean)object3).getUgcVideoId();
            object2 = ((Navigator)object2).K(string4, (String)object4);
            object4 = ((DownloadBean)object3).getUgcVideoCollectionId();
            object2 = ((Navigator)object2).K(string3, (String)object4);
            object4 = ((DownloadBean)object3).getOps();
            object2 = ((Navigator)object2).K(string2, (String)object4);
            object4 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
            object3 = "videoStyle";
            object2 = ((Navigator)object2).K((String)object3, (String)object4);
            Navigator.x((Navigator)object2, (Context)object, null, n9, null);
        }
    }
}

