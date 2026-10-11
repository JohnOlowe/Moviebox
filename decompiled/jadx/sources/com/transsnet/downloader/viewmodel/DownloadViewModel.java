package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.internal.http2.Settings;
import qy.a;
import zg.c;

/* compiled from: source */
public final class DownloadViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f71999a = DownloadViewModel.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f72000b = LazyKt.b(new k());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f72001c = LazyKt.b(new x());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f72002d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f72003e = LazyKt.b(new y());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f72004f = LazyKt.b(new z());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f72005g = LazyKt.b(new l());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f72006h = LazyKt.b(new m());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f72007i = LazyKt.b(new n());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f72008j = LazyKt.b(new o());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f72009k = LazyKt.b(new p());

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f72010l = LazyKt.b(new q());

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f72011m = LazyKt.b(new r());

    /* renamed from: n  reason: collision with root package name */
    private final Map f72012n = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final b0 f72013o = new b0();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final b0 f72014p = new b0();
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final b0 f72015q = new b0();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final b0 f72016r = new b0();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final b0 f72017s = new b0();

    /* renamed from: t  reason: collision with root package name */
    private final Lazy f72018t = LazyKt.b(new s());

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f72019u = LazyKt.b(new t());

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f72020v = LazyKt.b(new u());

    /* renamed from: w  reason: collision with root package name */
    private final Lazy f72021w = LazyKt.b(new v());

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f72022x = LazyKt.b(new w());

    /* access modifiers changed from: private */
    public static final b0 A0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 B0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 C0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final Map D(List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return MapsKt.h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DownloadBean downloadBean = (DownloadBean) it.next();
            String X2 = X(downloadBean);
            Object obj = linkedHashMap.get(X2);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(X2, obj);
            }
            ((List) obj).add(downloadBean);
        }
        return t0(linkedHashMap);
    }

    /* access modifiers changed from: private */
    public static final b0 D0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 E() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 E0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 F() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 G() {
        return new b0();
    }

    public static /* synthetic */ void N(DownloadViewModel downloadViewModel, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        downloadViewModel.M(z10);
    }

    /* access modifiers changed from: private */
    public final a W() {
        return (a) this.f72000b.getValue();
    }

    private final String X(DownloadBean downloadBean) {
        String ugcVideoType = downloadBean.getUgcVideoType();
        if (ugcVideoType != null && ugcVideoType.length() != 0) {
            return Y(downloadBean.getUgcVideoType());
        }
        int subjectType = downloadBean.getSubjectType();
        if (subjectType == SubjectType.MOVIE.getValue()) {
            String string = Utils.a().getString(R$string.ugc_tab_movie);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (subjectType == SubjectType.TV.getValue()) {
            String string2 = Utils.a().getString(R$string.ugc_tab_tv);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else if (subjectType == SubjectType.VSHOW.getValue()) {
            String string3 = Utils.a().getString(R$string.ugc_tab_video);
            Intrinsics.g(string3, "getString(...)");
            return string3;
        } else if (subjectType == SubjectType.AUDIO.getValue() || subjectType == SubjectType.MUSIC.getValue()) {
            String string4 = Utils.a().getString(R$string.ugc_tab_music);
            Intrinsics.g(string4, "getString(...)");
            return string4;
        } else if (subjectType == SubjectType.EDUCATION.getValue()) {
            String string5 = Utils.a().getString(R$string.ugc_tab_education);
            Intrinsics.g(string5, "getString(...)");
            return string5;
        } else if (subjectType == SubjectType.SHORT_TV.getValue()) {
            String string6 = Utils.a().getString(R$string.ugc_tab_short_tv);
            Intrinsics.g(string6, "getString(...)");
            return string6;
        } else if (subjectType == SubjectType.SPORT.getValue()) {
            String string7 = Utils.a().getString(R$string.ugc_tab_sport);
            Intrinsics.g(string7, "getString(...)");
            return string7;
        } else {
            String string8 = Utils.a().getString(R$string.ugc_tab_video);
            Intrinsics.g(string8, "getString(...)");
            return string8;
        }
    }

    private final String Y(String str) {
        if (str == null || str.length() == 0) {
            String string = Utils.a().getString(R$string.ugc_tab_video);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (Intrinsics.c(str, UGCVideoType.MOVIE.getValue())) {
            String string2 = Utils.a().getString(R$string.ugc_tab_movie);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else if (Intrinsics.c(str, UGCVideoType.TV.getValue())) {
            String string3 = Utils.a().getString(R$string.ugc_tab_tv);
            Intrinsics.g(string3, "getString(...)");
            return string3;
        } else if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
            String string4 = Utils.a().getString(R$string.ugc_tab_music);
            Intrinsics.g(string4, "getString(...)");
            return string4;
        } else if (Intrinsics.c(str, UGCVideoType.EDUCATION.getValue())) {
            String string5 = Utils.a().getString(R$string.ugc_tab_education);
            Intrinsics.g(string5, "getString(...)");
            return string5;
        } else if (Intrinsics.c(str, UGCVideoType.SHORT_TV.getValue())) {
            String string6 = Utils.a().getString(R$string.ugc_tab_short_tv);
            Intrinsics.g(string6, "getString(...)");
            return string6;
        } else if (Intrinsics.c(str, UGCVideoType.SPORT.getValue())) {
            String string7 = Utils.a().getString(R$string.ugc_tab_sport);
            Intrinsics.g(string7, "getString(...)");
            return string7;
        } else if (Intrinsics.c(str, UGCVideoType.ROOM.getValue())) {
            String string8 = Utils.a().getString(R$string.ugc_tab_room);
            Intrinsics.g(string8, "getString(...)");
            return string8;
        } else if (Intrinsics.c(str, UGCVideoType.NOVEL.getValue())) {
            String string9 = Utils.a().getString(R$string.ugc_tab_novel);
            Intrinsics.g(string9, "getString(...)");
            return string9;
        } else if (Intrinsics.c(str, UGCVideoType.LIVE.getValue())) {
            String string10 = Utils.a().getString(R$string.ugc_tab_live);
            Intrinsics.g(string10, "getString(...)");
            return string10;
        } else if (Intrinsics.c(str, UGCVideoType.KIDS.getValue())) {
            String string11 = Utils.a().getString(R$string.ugc_tab_kids);
            Intrinsics.g(string11, "getString(...)");
            return string11;
        } else if (Intrinsics.c(str, UGCVideoType.RECREATION.getValue())) {
            String string12 = Utils.a().getString(R$string.ugc_tab_recreation);
            Intrinsics.g(string12, "getString(...)");
            return string12;
        } else if (Intrinsics.c(str, UGCVideoType.POST.getValue())) {
            String string13 = Utils.a().getString(R$string.ugc_tab_post);
            Intrinsics.g(string13, "getString(...)");
            return string13;
        } else {
            String string14 = Utils.a().getString(R$string.ugc_tab_video);
            Intrinsics.g(string14, "getString(...)");
            return string14;
        }
    }

    /* access modifiers changed from: private */
    public final List Z() {
        return (List) this.f72022x.getValue();
    }

    /* access modifiers changed from: private */
    public final DownloadBean o0(List list) {
        long j11;
        long j12;
        DownloadBean downloadBean = (DownloadBean) CollectionsKt.i0(list);
        DownloadBean downloadBean2 = r1;
        DownloadBean downloadBean3 = new DownloadBean("series", "series", "", downloadBean.getCover(), 0L, (String) null, (String) null, (String) null, (Long) null, downloadBean.getUpdateTimeStamp(), 0, 0, 0, 0, 0, downloadBean.getCreateAt(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -33312, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
        DownloadBean downloadBean4 = downloadBean2;
        downloadBean4.setStatus(10);
        downloadBean4.getSeriesList().addAll(list);
        Iterator it = list.iterator();
        boolean z10 = false;
        DownloadBean downloadBean5 = downloadBean;
        int i11 = 0;
        boolean z11 = false;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        while (it.hasNext()) {
            DownloadBean downloadBean6 = (DownloadBean) it.next();
            if (downloadBean6.getStatus() == 14) {
                i11 = 1;
            } else {
                if (downloadBean6.isTransferFailed()) {
                    z10 = true;
                }
                if (!z11 && !downloadBean6.isTransferFailed() && downloadBean6.isFileExist()) {
                    downloadBean5 = downloadBean6;
                    z11 = true;
                }
                Long size = downloadBean6.getSize();
                if (size != null) {
                    j11 = size.longValue();
                } else {
                    j11 = 0;
                }
                j13 += j11;
                Long duration = downloadBean6.getDuration();
                if (duration != null) {
                    j12 = duration.longValue();
                } else {
                    j12 = 0;
                }
                j14 += j12;
                j15 += downloadBean6.getReadProgress();
            }
        }
        downloadBean4.setTransferFailed(z10);
        downloadBean4.setThumbnail(downloadBean.getThumbnail());
        downloadBean4.setCount(list.size() - i11);
        downloadBean4.setSize(Long.valueOf(j13));
        downloadBean4.setDuration(Long.valueOf(j14));
        downloadBean4.setOps(downloadBean.getOps());
        downloadBean4.setTotalEpisode(downloadBean.getTotalEpisode());
        downloadBean4.setSubjectId(downloadBean.getSubjectId());
        downloadBean4.setSubjectName(downloadBean.getSubjectName());
        downloadBean4.setReadProgress(j15);
        downloadBean4.setRootPath(downloadBean5.getRootPath());
        downloadBean4.setRootPathType(downloadBean5.getRootPathType());
        downloadBean4.setType(downloadBean.getType());
        downloadBean4.setSubjectType(downloadBean.getSubjectType());
        downloadBean4.setUgcVideoCollectionId(downloadBean.getUgcVideoCollectionId());
        downloadBean4.setUgcVideoId(downloadBean.getUgcVideoId());
        downloadBean4.setUgcVideoType(downloadBean.getUgcVideoType());
        downloadBean4.setUgcVideoCollectionName(downloadBean.getUgcVideoCollectionName());
        return downloadBean4;
    }

    /* access modifiers changed from: private */
    public final void p0(List list) {
        DownloadBean downloadBean;
        String string;
        List list2 = list;
        Collection collection = list2;
        if (collection != null && !collection.isEmpty() && (downloadBean = (DownloadBean) CollectionsKt.k0(list)) != null && downloadBean.getTotalEpisode() > list.size()) {
            if (downloadBean.getType() == 1) {
                string = Utils.a().getResources().getString(R$string.download_series_all_chapters);
            } else {
                string = Utils.a().getResources().getString(R$string.download_series_all_episodes);
            }
            DownloadBean downloadBean2 = new DownloadBean("allEp", "allEp", string, "", 0L, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            downloadBean2.setStatus(14);
            list2.add(downloadBean2);
        }
    }

    /* access modifiers changed from: private */
    public static final b0 q0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final a s0() {
        return (a) c.f2522e.a().h(a.class);
    }

    private final Map t0(Map map) {
        Iterable<Map.Entry> I0 = CollectionsKt.I0(map.entrySet(), new DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1(this));
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(I0, 10)), 16));
        for (Map.Entry entry : I0) {
            Pair a11 = TuplesKt.a(entry.getKey(), entry.getValue());
            linkedHashMap.put(a11.getFirst(), a11.getSecond());
        }
        return linkedHashMap;
    }

    /* access modifiers changed from: private */
    public static final List u0() {
        return CollectionsKt.o(Utils.a().getString(R$string.ugc_tab_movie), Utils.a().getString(R$string.ugc_tab_tv), Utils.a().getString(R$string.ugc_tab_music), Utils.a().getString(R$string.ugc_tab_education), Utils.a().getString(R$string.ugc_tab_short_tv), Utils.a().getString(R$string.ugc_tab_sport), Utils.a().getString(R$string.ugc_tab_kids), Utils.a().getString(R$string.ugc_tab_post), Utils.a().getString(R$string.ugc_tab_room), Utils.a().getString(R$string.ugc_tab_recreation), Utils.a().getString(R$string.ugc_tab_live), Utils.a().getString(R$string.ugc_tab_novel), Utils.a().getString(R$string.ugc_tab_video));
    }

    /* access modifiers changed from: private */
    public static final b0 v0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 w0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 x0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 y0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 z0() {
        return new b0();
    }

    public final void H() {
        N(this, false, 1, (Object) null);
        P();
    }

    public final b0 I() {
        return this.f72017s;
    }

    public final b0 J() {
        return (b0) this.f72006h.getValue();
    }

    public final b0 K() {
        return (b0) this.f72003e.getValue();
    }

    public final b0 L() {
        return this.f72015q;
    }

    public final void M(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getDownloadedList$1(z10, this, (Continuation<? super DownloadViewModel$getDownloadedList$1>) null), 2, (Object) null);
    }

    public final b0 O() {
        return this.f72014p;
    }

    public final void P() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getDownloadingList$1(this, (Continuation<? super DownloadViewModel$getDownloadingList$1>) null), 2, (Object) null);
    }

    public final b0 Q() {
        return this.f72013o;
    }

    public final b0 R() {
        return (b0) this.f72005g.getValue();
    }

    public final void S(int i11, int i12) {
        if (!this.f72002d) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getMovieRec$1(this, i11, i12, (Continuation<? super DownloadViewModel$getMovieRec$1>) null), 2, (Object) null);
        }
    }

    public final b0 T() {
        return (b0) this.f72001c.getValue();
    }

    public final void U(String str) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getSeriesList$1(str, this, (Continuation<? super DownloadViewModel$getSeriesList$1>) null), 2, (Object) null);
    }

    public final b0 V() {
        return this.f72016r;
    }

    public final b0 a0() {
        return (b0) this.f72010l.getValue();
    }

    public final b0 b0() {
        return (b0) this.f72018t.getValue();
    }

    public final b0 c0() {
        return (b0) this.f72019u.getValue();
    }

    public final b0 d0() {
        return (b0) this.f72021w.getValue();
    }

    public final b0 e0() {
        return (b0) this.f72011m.getValue();
    }

    public final b0 f0(int i11) {
        if (this.f72012n.containsKey(Integer.valueOf(i11))) {
            return (b0) this.f72012n.get(Integer.valueOf(i11));
        }
        b0 b0Var = new b0();
        this.f72012n.put(Integer.valueOf(i11), b0Var);
        return b0Var;
    }

    public final Map g0() {
        return this.f72012n;
    }

    public final b0 h0() {
        return (b0) this.f72009k.getValue();
    }

    public final b0 i0() {
        return (b0) this.f72020v.getValue();
    }

    public final b0 j0() {
        return (b0) this.f72007i.getValue();
    }

    public final b0 k0() {
        return (b0) this.f72008j.getValue();
    }

    public final b0 l0() {
        return (b0) this.f72004f.getValue();
    }

    public final void m0(String str) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getUGCCollectionList$1(str, this, (Continuation<? super DownloadViewModel$getUGCCollectionList$1>) null), 2, (Object) null);
    }

    public final void n0(String str) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$getUGCSubjectList$1(str, this, (Continuation<? super DownloadViewModel$getUGCSubjectList$1>) null), 2, (Object) null);
    }

    public final void r0(FileData fileData, Function0 function0) {
        FileData fileData2 = fileData;
        Function0 function02 = function0;
        Intrinsics.h(fileData2, "data");
        Intrinsics.h(function02, "callback");
        a.C0299a aVar = lg.a.f27369a;
        aVar.p(TransferBottomToolsView.TAG, new String[]{"传输完成，保存到数据库, data:" + fileData2}, true);
        if (fileData.getDownloadBean() != null) {
            DownloadBean downloadBean = fileData.getDownloadBean();
            Intrinsics.e(downloadBean);
            downloadBean.setFileType(3);
            downloadBean.setCreateAt(System.currentTimeMillis());
            downloadBean.setUpdateTimeStamp(Long.valueOf(System.currentTimeMillis()));
            downloadBean.setCover(fileData.getCoverFile().getAbsolutePath());
            downloadBean.setPath(fileData.getFileReceiveCachePath());
            downloadBean.setProgress(0);
            downloadBean.setStatus(5);
            downloadBean.setSubjectType(SubjectType.OUTSIDE_FILE.getValue());
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$saveTransferData2DB$1$1(downloadBean, function02, (Continuation<? super DownloadViewModel$saveTransferData2DB$1$1>) null), 2, (Object) null);
            return;
        }
        String absolutePath = fileData.getCoverFile().getAbsolutePath();
        String fileReceiveCachePath = fileData.getFileReceiveCachePath();
        String valueOf = String.valueOf(fileData.getFileReceiveCachePath().hashCode());
        String fileName = fileData.getFileName();
        long fileSize = fileData.getFileSize();
        String fileReceiveCachePath2 = fileData.getFileReceiveCachePath();
        long fileSize2 = fileData.getFileSize();
        long currentTimeMillis = System.currentTimeMillis();
        t1 unused2 = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new DownloadViewModel$saveTransferData2DB$2$1(new DownloadBean(fileReceiveCachePath, valueOf, fileName, absolutePath, Long.valueOf(fileSize), (String) null, (String) null, fileReceiveCachePath2, (Long) null, Long.valueOf(currentTimeMillis), fileSize2, 0, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 3, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, SubjectType.OUTSIDE_FILE.getValue(), (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -5792, -65538, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null), function02, (Continuation<? super DownloadViewModel$saveTransferData2DB$2$1>) null), 2, (Object) null);
    }
}
