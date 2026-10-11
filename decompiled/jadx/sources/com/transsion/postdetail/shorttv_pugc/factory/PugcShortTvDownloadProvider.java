package com.transsion.postdetail.shorttv_pugc.factory;

import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.GifBean;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;
import st.c;
import st.j;

/* compiled from: source */
public final class PugcShortTvDownloadProvider implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f58186a = LazyKt.b(new c());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public j f58187b;

    /* renamed from: c  reason: collision with root package name */
    private final m0 f58188c = new a(this);

    /* compiled from: source */
    public static final class a extends lj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PugcShortTvDownloadProvider f58189a;

        a(PugcShortTvDownloadProvider pugcShortTvDownloadProvider) {
            this.f58189a = pugcShortTvDownloadProvider;
        }

        public void e(DownloadBean downloadBean, String str) {
            int i11;
            Intrinsics.h(downloadBean, "bean");
            j g11 = this.f58189a.f58187b;
            if (g11 != null) {
                String ugcVideoId = downloadBean.getUgcVideoId();
                Integer ugcVideoPosition = downloadBean.getUgcVideoPosition();
                if (ugcVideoPosition != null) {
                    i11 = ugcVideoPosition.intValue();
                } else {
                    i11 = downloadBean.getEp();
                }
                g11.a(ugcVideoId, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final g h() {
        return p.f71502a.a(Utils.a());
    }

    private final g i() {
        return (g) this.f58186a.getValue();
    }

    private final ShorttvModel.UGCVideo j(DownloadBean downloadBean) {
        String videoUGCId = downloadBean.videoUGCId();
        String titleName = downloadBean.getTitleName();
        Cover cover = r13;
        Cover cover2 = new Cover((Integer) null, (Integer) null, (Integer) null, downloadBean.getUrl(), (String) null, downloadBean.getThumbnail(), (GifBean) null, (String) null, (String) null, 471, (DefaultConstructorMarker) null);
        Long duration = downloadBean.getDuration();
        String ugcVideoType = downloadBean.getUgcVideoType();
        ShorttvModel.UGCVideoCreator uGCVideoCreator = r14;
        ShorttvModel.UGCVideoCreator uGCVideoCreator2 = new ShorttvModel.UGCVideoCreator((String) null, (String) null, (String) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
        ShorttvModel.UGCVideoInteractiveInfo uGCVideoInteractiveInfo = r21;
        ShorttvModel.UGCVideoInteractiveInfo uGCVideoInteractiveInfo2 = new ShorttvModel.UGCVideoInteractiveInfo((String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
        ShorttvModel.UGCVideoCollection uGCVideoCollection = r16;
        ShorttvModel.UGCVideoCollection uGCVideoCollection2 = new ShorttvModel.UGCVideoCollection(downloadBean.getUgcVideoCollectionId(), (Integer) null, Integer.valueOf(downloadBean.videoUGCPosition()), (String) null, 10, (DefaultConstructorMarker) null);
        ShorttvModel.UGCVideo uGCVideo = r0;
        ShorttvModel.UGCVideo uGCVideo2 = new ShorttvModel.UGCVideo(videoUGCId, titleName, (String) null, (List) null, cover, (String) null, duration, (String) null, (String) null, (Long) null, ugcVideoType, (List) null, uGCVideoCreator, uGCVideoInteractiveInfo, uGCVideoCollection, downloadBean.getOps(), (List) null, (String) null, (ShorttvModel.UGCVideoResourceInfo) null, (String) null, 0, false, (List) null, false, 16714668, (DefaultConstructorMarker) null);
        ShorttvModel.UGCVideo uGCVideo3 = uGCVideo;
        uGCVideo3.setPlayUrl(downloadBean.getPath());
        return uGCVideo3;
    }

    public void a(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, String str5, String str6) {
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Intrinsics.h(fragmentActivity2, "activity");
        String str7 = str;
        Intrinsics.h(str7, "collectionId");
        DownloadManagerApi.g0(DownloadManagerApi.f2153j.a(), fragmentActivity2, str7, (String) null, str2, UGCVideoType.SHORT_TV.getValue(), str4, str5, str6, (String) null, (String) null, (String) null, false, (Function4) null, 7940, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1 r0 = (com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1 r0 = new com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$fetchDownloadList$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r4) goto L_0x002a
            kotlin.ResultKt.b(r7)
            goto L_0x0047
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            kotlin.ResultKt.b(r7)
            if (r6 != 0) goto L_0x0038
            return r3
        L_0x0038:
            com.transsnet.downloader.manager.DownloadEsHelper$a r7 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r7 = r7.a()
            r0.label = r4
            java.lang.Object r7 = r7.P(r6, r0)
            if (r7 != r1) goto L_0x0047
            return r1
        L_0x0047:
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L_0x0090
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x0056:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x006d
            java.lang.Object r0 = r7.next()
            r1 = r0
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            boolean r1 = r1.isCompleted()
            if (r1 == 0) goto L_0x0056
            r6.add(r0)
            goto L_0x0056
        L_0x006d:
            java.util.ArrayList r3 = new java.util.ArrayList
            r7 = 10
            int r7 = kotlin.collections.CollectionsKt.v(r6, r7)
            r3.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        L_0x007c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0090
            java.lang.Object r7 = r6.next()
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r7 = r5.j(r7)
            r3.add(r7)
            goto L_0x007c
        L_0x0090:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void c() {
        i().x(this.f58188c);
        this.f58187b = null;
    }

    public void d(j jVar) {
        Intrinsics.h(jVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f58187b = jVar;
        i().e(this.f58188c);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object e(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1 r0 = (com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1 r0 = new com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider$getDownloadUGCVideo$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r4) goto L_0x002a
            kotlin.ResultKt.b(r7)
            goto L_0x0047
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            kotlin.ResultKt.b(r7)
            if (r6 != 0) goto L_0x0038
            return r3
        L_0x0038:
            com.transsnet.downloader.manager.DownloadEsHelper$a r7 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r7 = r7.a()
            r0.label = r4
            java.lang.Object r7 = r7.R(r6, r0)
            if (r7 != r1) goto L_0x0047
            return r1
        L_0x0047:
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            if (r7 == 0) goto L_0x004f
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r3 = r5.j(r7)
        L_0x004f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
