package com.transsion.postdetail.shorttv.factory;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.shorttv.bean.Audio;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.bean.FirstFrame;
import com.transsion.shorttv.bean.GifBean;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.Link;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.SubjectType;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.bean.Video;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;
import lj.s0;
import okhttp3.internal.http2.Settings;
import qs.d;
import qs.m;
import qs.n;

/* compiled from: source */
public final class ShortTvDownloadProvider implements d {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f58093a = LazyKt.b(new c());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public m f58094b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public n f58095c;

    /* renamed from: d  reason: collision with root package name */
    private final m0 f58096d = new a(this);

    /* renamed from: e  reason: collision with root package name */
    private final s0 f58097e = new b(this);

    /* renamed from: f  reason: collision with root package name */
    private DownloadBean f58098f;

    /* compiled from: source */
    public static final class a extends lj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvDownloadProvider f58099a;

        a(ShortTvDownloadProvider shortTvDownloadProvider) {
            this.f58099a = shortTvDownloadProvider;
        }

        public void e(DownloadBean downloadBean, String str) {
            Intrinsics.h(downloadBean, "bean");
            m o11 = this.f58099a.f58094b;
            if (o11 != null) {
                o11.a(downloadBean.getSubjectId(), downloadBean.getEp());
            }
        }
    }

    /* compiled from: source */
    public static final class b implements s0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvDownloadProvider f58100a;

        b(ShortTvDownloadProvider shortTvDownloadProvider) {
            this.f58100a = shortTvDownloadProvider;
        }

        private final ts.a d(DownloadBean downloadBean) {
            String subjectId = downloadBean.getSubjectId();
            String subjectId2 = downloadBean.getSubjectId();
            int ep2 = downloadBean.getEp();
            return new ts.a(subjectId, subjectId2 + "_" + ep2 + "short", downloadBean.getName(), downloadBean.getTitleName(), downloadBean.getResourceId(), downloadBean.getEp(), downloadBean.getSe(), downloadBean.getOps());
        }

        public void a(String str) {
            Intrinsics.h(str, "subtitleResId");
            n p11 = this.f58100a.f58095c;
            if (p11 != null) {
                p11.a(str);
            }
        }

        public void b(DownloadBean downloadBean) {
            String resourceId;
            n p11;
            Intrinsics.h(downloadBean, "bean");
            if (downloadBean.isShotTV() && downloadBean.isVideo() && !downloadBean.isMusic() && (resourceId = downloadBean.getResourceId()) != null && resourceId.length() != 0 && (p11 = this.f58100a.f58095c) != null) {
                p11.c(d(downloadBean));
            }
        }

        public void c(DownloadBean downloadBean, boolean z10) {
            String resourceId;
            n p11;
            Intrinsics.h(downloadBean, "bean");
            if (downloadBean.isShotTV() && (resourceId = downloadBean.getResourceId()) != null && resourceId.length() != 0 && (p11 = this.f58100a.f58095c) != null) {
                p11.b(d(downloadBean), z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q(DownloadItem downloadItem, int i11, FragmentActivity fragmentActivity) {
        DownloadBean q11;
        String resourceId = downloadItem.getResourceId();
        if (resourceId == null) {
            resourceId = downloadItem.getUrl();
        }
        if (resourceId != null && (q11 = DownloadEsHelper.f2194m.a().q(resourceId)) != null) {
            DownloadingTipsDialogFragment a11 = DownloadingTipsDialogFragment.f71952k.a(i11);
            a11.O0(q11);
            a11.k0(fragmentActivity, "DownloadingTipsDialogFragment");
        }
    }

    /* access modifiers changed from: private */
    public static final g r() {
        return p.f71502a.a(Utils.a());
    }

    private final g s() {
        return (g) this.f58093a.getValue();
    }

    private final ShortTVItem t(DownloadBean downloadBean) {
        Integer num;
        Integer valueOf = Integer.valueOf(downloadBean.getVideoHeight());
        Long size = downloadBean.getSize();
        if (size != null) {
            num = Integer.valueOf((int) size.longValue());
        } else {
            num = null;
        }
        return new ShortTVItem(downloadBean.getResourceId(), downloadBean.getSubjectId(), downloadBean.getSe(), downloadBean.getEp(), (String) null, new Media((List<Audio>) null, (Cover) null, (FirstFrame) null, (List<Image>) null, (String) null, (List<Video>) null, new Video((Integer) null, (Integer) null, (Integer) null, (Integer) null, valueOf, num, downloadBean.getPath(), Integer.valueOf(downloadBean.getVideoWidth()), (String) null), (List<Video>) null), (Link) null, (String) null, downloadBean.getReadProgress(), downloadBean.getStatus(), 0, 1232, (DefaultConstructorMarker) null);
    }

    private final Subject u(DownloadBean downloadBean) {
        Cover cover = r0;
        Cover cover2 = new Cover((Integer) null, (Integer) null, (Integer) null, downloadBean.getCover(), (String) null, downloadBean.getThumbnail(), (GifBean) null, (String) null, (String) null, 471, (DefaultConstructorMarker) null);
        String subjectId = downloadBean.getSubjectId();
        String subjectName = downloadBean.getSubjectName();
        int subjectType = downloadBean.getSubjectType();
        return new Subject(subjectId, Integer.valueOf(subjectType), subjectName, (String) null, cover, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, downloadBean.getOps(), (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, downloadBean.getTotalEpisode(), false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, (PlayUrl) null, 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -524312, 1073741815, (DefaultConstructorMarker) null);
    }

    private final DownloadBean v(DownloadListBean downloadListBean, Subject subject, String str, String str2, String str3, DownloadItem downloadItem) {
        String str4;
        String str5;
        String str6;
        String genre;
        String str7;
        String str8;
        String str9;
        String str10;
        List<DownloadItem> items;
        Integer totalEpisode;
        Cover cover;
        Cover cover2;
        Cover cover3;
        Cover cover4;
        String url;
        String url2 = downloadItem.getUrl();
        String str11 = url2 == null ? "" : url2;
        String resourceId = downloadItem.getResourceId();
        if (resourceId == null) {
            str4 = "";
        } else {
            str4 = resourceId;
        }
        String name = downloadItem.getName();
        if (name == null) {
            str5 = "";
        } else {
            str5 = name;
        }
        if (downloadListBean == null || (cover4 = downloadListBean.getCover()) == null || (url = cover4.getUrl()) == null) {
            str6 = "";
        } else {
            str6 = url;
        }
        DownloadBean downloadBean = r0;
        DownloadBean downloadBean2 = new DownloadBean(str11, str4, str5, str6, downloadItem.getSize(), (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
        Integer num = null;
        if (subject == null || (genre = subject.getGenre()) == null) {
            genre = downloadListBean != null ? downloadListBean.getGenre() : null;
        }
        DownloadBean downloadBean3 = downloadBean;
        downloadBean3.setGenre(genre);
        downloadBean3.setCreateAt(System.currentTimeMillis());
        if (subject == null || (cover3 = subject.getCover()) == null || (str7 = cover3.getThumbnail()) == null) {
            str7 = (downloadListBean == null || (cover2 = downloadListBean.getCover()) == null) ? null : cover2.getThumbnail();
            if (str7 == null) {
                str7 = "";
            }
        }
        downloadBean3.setThumbnail(str7);
        if (subject == null || (str8 = subject.getGenre()) == null) {
            str8 = downloadListBean != null ? downloadListBean.getReleaseDate() : null;
        }
        downloadBean3.setReleaseDate(str8);
        if (subject == null || (str9 = subject.getCountryName()) == null) {
            str9 = downloadListBean != null ? downloadListBean.getCountryName() : null;
        }
        downloadBean3.setCountryName(str9);
        downloadBean3.setRestrictLevel(subject != null ? subject.getRestrictLevel() : null);
        downloadBean3.setImdbRate(subject != null ? subject.getImdbRate() : null);
        downloadBean3.setSeNum(subject != null ? subject.getSeNum() : null);
        downloadBean3.setSubtitles(subject != null ? subject.getSubtitles() : null);
        downloadBean3.setDuration(downloadItem.getDuration());
        downloadBean3.setAverageHueLight((downloadListBean == null || (cover = downloadListBean.getCover()) == null) ? null : cover.getAverageHueLight());
        String uploadBy = downloadItem.getUploadBy();
        if (uploadBy == null) {
            uploadBy = "";
        }
        downloadBean3.setUploadBy(uploadBy);
        downloadBean3.setPostId(downloadItem.getPostId());
        Integer epse = downloadItem.getEpse();
        int i11 = 0;
        downloadBean3.setEpse(epse != null ? epse.intValue() : 0);
        downloadBean3.setEp(downloadItem.getEp());
        downloadBean3.setSe(downloadItem.getSe());
        Integer resolution = downloadItem.getResolution();
        if (resolution != null) {
            i11 = resolution.intValue();
        }
        downloadBean3.setResolution(i11);
        downloadBean3.setSubjectId(downloadListBean != null ? downloadListBean.getSubjectId() : null);
        if (downloadListBean == null || (str10 = downloadListBean.getTitle()) == null) {
            str10 = subject != null ? subject.getTitle() : null;
        }
        downloadBean3.setSubjectName(str10);
        downloadBean3.setPageFrom(str2);
        downloadBean3.setLastPageFrom(str3);
        downloadBean3.setOps(str);
        String sourceUrl = downloadItem.getSourceUrl();
        if (sourceUrl == null) {
            sourceUrl = "";
        }
        downloadBean3.setSourceUrl(sourceUrl);
        downloadBean3.setTaskId(downloadItem.getTaskId());
        downloadBean3.setRequireMemberType(downloadItem.getRequireMemberType());
        downloadBean3.setType(DownloadBean.Companion.c(downloadListBean != null ? Integer.valueOf(downloadListBean.getSubjectType()) : null));
        downloadBean3.setSubjectType(downloadListBean != null ? downloadListBean.getSubjectType() : SubjectType.SHORT_TV.getValue());
        downloadBean3.setSubjectDurationSeconds(downloadListBean != null ? downloadListBean.getDurationSeconds() : null);
        downloadBean3.setTotalEpisode((downloadListBean == null || (totalEpisode = downloadListBean.getTotalEpisode()) == null) ? 1 : totalEpisode.intValue());
        if (!(downloadListBean == null || (items = downloadListBean.getItems()) == null)) {
            num = Integer.valueOf(items.size());
        }
        Intrinsics.e(num);
        if (num.intValue() > downloadBean3.getTotalEpisode()) {
            downloadBean3.setMultiresolution(1);
        }
        return downloadBean3;
    }

    public Object a(String str, int i11, String str2, Continuation continuation) {
        return s().a(str, i11, str2, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005a A[LOOP:0: B:16:0x0054->B:18:0x005a, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1 r0 = (com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1 r0 = new com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$fetchDownloadList$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            r0.label = r3
            java.lang.Object r6 = r6.v(r5, r0)
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.v(r6, r0)
            r5.<init>(r0)
            java.util.Iterator r6 = r6.iterator()
        L_0x0054:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0068
            java.lang.Object r0 = r6.next()
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            com.transsion.shorttv.bean.ShortTVItem r0 = r4.t(r0)
            r5.add(r0)
            goto L_0x0054
        L_0x0068:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void c() {
        s().x(this.f58096d);
        this.f58094b = null;
    }

    public Object d(String str, int i11, long j11, Continuation continuation) {
        Object d02 = DownloadEsHelper.f2194m.a().d0(str, i11, j11, continuation);
        if (d02 == IntrinsicsKt.f()) {
            return d02;
        }
        return Unit.f74408a;
    }

    public boolean e(long j11) {
        long j12;
        DownloadEsHelper.a aVar = DownloadEsHelper.f2194m;
        aVar.a().i();
        String t11 = aVar.a().t();
        if (t11.length() == 0) {
            return false;
        }
        try {
            long j13 = com.blankj.utilcode.util.n.j(t11);
            Long y10 = s().y();
            if (y10 != null) {
                j12 = y10.longValue();
            } else {
                j12 = 0;
            }
            if (j11 + j12 >= j13) {
                uh.b.f35468a.d(R$string.insufficient_storage_available);
                lg.a.f27369a.o("--- 可用存储空间不足，释放空间并重试 ---", true);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void f(m mVar) {
        Intrinsics.h(mVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f58094b = mVar;
        s().e(this.f58096d);
    }

    public DownloadItem g(String str) {
        long j11;
        String str2 = str;
        DownloadItem downloadItem = null;
        if (!(str2 == null || str.length() == 0)) {
            DownloadBean q11 = DownloadEsHelper.f2194m.a().q(str2);
            if (q11 == null) {
                return null;
            }
            String resourceId = q11.getResourceId();
            if (resourceId == null) {
                resourceId = q11.getUrl();
            }
            String str3 = resourceId;
            String totalTitleName = q11.getTotalTitleName();
            String url = q11.getUrl();
            Long size = q11.getSize();
            if (size != null) {
                j11 = size.longValue();
            } else {
                j11 = 0;
            }
            downloadItem = new DownloadItem(str3, totalTitleName, url, 1, Long.valueOf(j11), q11.getUploadBy(), q11.getPostId(), Integer.valueOf(q11.getEpse()), q11.getSe(), q11.getEp(), q11.getStatus(), q11.getSourceUrl(), Integer.valueOf(q11.getResolution()), (Integer) null, (String) null);
            String taskId = q11.getTaskId();
            if (taskId == null) {
                taskId = "";
            }
            downloadItem.setTaskId(taskId);
        }
        return downloadItem;
    }

    public void h(DownloadListBean downloadListBean, Subject subject, String str, String str2, String str3, List list) {
        Intrinsics.h(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DownloadBean v11 = v(downloadListBean, subject, str, str2, str3, (DownloadItem) it.next());
            if (this.f58098f != null) {
                this.f58098f = v11;
            }
            arrayList.add(v11);
        }
        s().D(arrayList);
    }

    public void i(FragmentActivity fragmentActivity, DownloadItem downloadItem, int i11, String str) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(downloadItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(str, "formatSize");
        ((FrameLayout) fragmentActivity.findViewById(16908290)).postDelayed(new d(downloadItem, i11, fragmentActivity), 300);
    }

    public void j(n nVar) {
        Intrinsics.h(nVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f58095c = nVar;
        s().F(this.f58097e);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0052 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object k(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1 r0 = (com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1 r0 = new com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider$getDownloadSubject$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r6)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r6)
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            r0.label = r3
            java.lang.Object r6 = r6.v(r5, r0)
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = kotlin.collections.CollectionsKt.k0(r6)
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            if (r5 == 0) goto L_0x0052
            com.transsion.shorttv.bean.Subject r5 = r4.u(r5)
            goto L_0x0053
        L_0x0052:
            r5 = 0
        L_0x0053:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider.k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void l(FragmentActivity fragmentActivity, String str, int i11) {
        d.a.a(this, fragmentActivity, str, i11);
    }
}
