/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$a;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1;
import com.transsion.postdetail.shorttv_pugc.factory.c;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;
import st.j;

public final class PugcShortTvDownloadProvider
implements st.c {
    private final Lazy a;
    private j b;
    private final m0 c;

    public PugcShortTvDownloadProvider() {
        Object object = new c();
        this.a = object = LazyKt.b((Function0)object);
        this.c = object = new PugcShortTvDownloadProvider$a(this);
    }

    public static /* synthetic */ g f() {
        return PugcShortTvDownloadProvider.h();
    }

    public static final /* synthetic */ j g(PugcShortTvDownloadProvider pugcShortTvDownloadProvider) {
        return pugcShortTvDownloadProvider.b;
    }

    private static final g h() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g i() {
        return (g)this.a.getValue();
    }

    private final ShorttvModel$UGCVideo j(DownloadBean downloadBean) {
        Object object;
        ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo;
        Serializable serializable;
        Serializable serializable2;
        ShorttvModel$UGCVideo shorttvModel$UGCVideo;
        Object object2 = shorttvModel$UGCVideo;
        Object object3 = downloadBean.videoUGCId();
        String string2 = downloadBean.getTitleName();
        Cover cover = serializable2;
        String string3 = downloadBean.getUrl();
        Object object4 = downloadBean.getThumbnail();
        serializable2 = new Cover(null, null, null, string3, null, (String)object4, null, null, null, 471, null);
        Long l8 = downloadBean.getDuration();
        String string4 = downloadBean.getUgcVideoType();
        serializable2 = serializable;
        serializable = new ShorttvModel$UGCVideoCreator(null, null, null, null, 15, null);
        serializable = shorttvModel$UGCVideoInteractiveInfo;
        shorttvModel$UGCVideoInteractiveInfo = new ShorttvModel$UGCVideoInteractiveInfo(null, null, null, null, null, null, null, 127, null);
        int n8 = downloadBean.videoUGCPosition();
        string3 = downloadBean.getUgcVideoCollectionId();
        ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection = object;
        object4 = n8;
        object = new ShorttvModel$UGCVideoCollection(string3, null, (Integer)object4, null, 10, null);
        object = downloadBean.getOps();
        shorttvModel$UGCVideo = new ShorttvModel$UGCVideo((String)object3, string2, null, null, cover, null, l8, null, null, null, string4, null, (ShorttvModel$UGCVideoCreator)serializable2, shorttvModel$UGCVideoInteractiveInfo, shorttvModel$UGCVideoCollection, (String)object, null, null, null, null, 0, false, null, false, 16714668, null);
        object2 = downloadBean.getPath();
        object3 = shorttvModel$UGCVideo;
        shorttvModel$UGCVideo.setPlayUrl((String)object2);
        return shorttvModel$UGCVideo;
    }

    public void a(FragmentActivity fragmentActivity, String string2, String string3, String string4, String string5, String string6, String string7) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(string2, "collectionId");
        DownloadManagerApi downloadManagerApi = DownloadManagerApi.j.a();
        String string8 = UGCVideoType.SHORT_TV.getValue();
        DownloadManagerApi.g0(downloadManagerApi, fragmentActivity, string2, null, string3, string8, string5, string6, string7, null, null, null, false, null, 7940, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public Object b(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof PugcShortTvDownloadProvider$fetchDownloadList$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 /* !! */  = var2_2;
        var4_4 /* !! */  = (PugcShortTvDownloadProvider$fetchDownloadList$1)var2_2;
        var5_5 = var4_4 /* !! */ .label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4 /* !! */ .label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 /* !! */  = new PugcShortTvDownloadProvider$fetchDownloadList$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4 /* !! */ .result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4 /* !! */ .label;
        var7_7 = 0;
        var9_9 = null;
        var10_10 = 1;
        if (var6_6 == 0) ** GOTO lbl24
        if (var6_6 == var10_10) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl24:
            // 1 sources

            ResultKt.b(var2_2);
            if (var1_1 == null) {
                return null;
            }
            var2_2 = DownloadEsHelper.m.a();
            var4_4 /* !! */ .label = var10_10;
            if ((var2_2 = var2_2.P((String)var1_1, var4_4 /* !! */ )) == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (List)var2_2;
        if (var2_2 != null) {
            var2_2 = (Iterable)var2_2;
            var1_1 = new ArrayList();
            var2_2 = var2_2.iterator();
            while (var3_3 = var2_2.hasNext()) {
                var4_4 /* !! */  = var2_2.next();
                var8_8 = var4_4 /* !! */ ;
                var8_8 = (DownloadBean)var4_4 /* !! */ ;
                var5_5 = (int)var8_8.isCompleted();
                if (var5_5 == 0) continue;
                var1_1.add(var4_4 /* !! */ );
            }
            var11_11 = CollectionsKt.v(var1_1, 10);
            var9_9 = new ArrayList<Object>(var11_11);
            var1_1 = var1_1.iterator();
            while ((var11_11 = (int)var1_1.hasNext()) != 0) {
                var2_2 = (DownloadBean)var1_1.next();
                var2_2 = this.j((DownloadBean)var2_2);
                var9_9.add(var2_2);
            }
        }
        return var9_9;
    }

    public void c() {
        g g9 = this.i();
        m0 m02 = this.c;
        g9.x(m02);
        this.b = null;
    }

    public void d(j object) {
        Intrinsics.h(object, "listener");
        this.b = object;
        object = this.i();
        m0 m02 = this.c;
        object.e(m02);
    }

    /*
     * Unable to fully structure code
     */
    public Object e(String var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof PugcShortTvDownloadProvider$getDownloadUGCVideo$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (PugcShortTvDownloadProvider$getDownloadUGCVideo$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new PugcShortTvDownloadProvider$getDownloadUGCVideo$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 0;
        var9_9 = null;
        var10_10 = 1;
        if (var6_6 == 0) ** GOTO lbl24
        if (var6_6 == var10_10) {
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl24:
            // 1 sources

            ResultKt.b(var2_2);
            if (var1_1 == null) {
                return null;
            }
            var2_2 = DownloadEsHelper.m.a();
            var4_4.label = var10_10;
            if ((var2_2 = var2_2.R((String)var1_1, var4_4)) == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (DownloadBean)var2_2;
        if (var2_2 != null) {
            var9_9 = this.j((DownloadBean)var2_2);
        }
        return var9_9;
    }
}

