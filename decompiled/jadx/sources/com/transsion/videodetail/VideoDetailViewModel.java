package com.transsion.videodetail;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import zg.c;

/* compiled from: source */
public final class VideoDetailViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final b0 f69747a = new b0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f69748b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f69749c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f69750d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f69751e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f69752f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f69753g = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f69754h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f69755i = LazyKt.b(new b1());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f69756j = LazyKt.b(new c1());

    /* renamed from: k  reason: collision with root package name */
    private String f69757k;

    /* renamed from: l  reason: collision with root package name */
    private t1 f69758l;

    /* access modifiers changed from: private */
    public final b A() {
        return (b) this.f69756j.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao B() {
        return (VideoDetailPlayDao) this.f69755i.getValue();
    }

    /* access modifiers changed from: private */
    public static final b E() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao F() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public final String o(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        if (1 > i11 || i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }

    /* access modifiers changed from: private */
    public final void p(String str, List list) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new VideoDetailViewModel$fetchEpisodeMediaList$1(this, list, str, (Continuation<? super VideoDetailViewModel$fetchEpisodeMediaList$1>) null), 3, (Object) null);
    }

    public final void C(VideoDetailMediaSource videoDetailMediaSource) {
        if (!Intrinsics.c(videoDetailMediaSource, this.f69752f.f())) {
            this.f69752f.q(videoDetailMediaSource);
        }
    }

    public final void D() {
        this.f69748b.q((Object) null);
        this.f69749c.q((Object) null);
        this.f69750d.q(new ArrayList());
        this.f69751e.q(new LinkedHashMap());
        this.f69752f.q((Object) null);
    }

    public final void n() {
        this.f69754h.q((Object) null);
    }

    public final void q(String str) {
        Intrinsics.h(str, "subjectId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new VideoDetailViewModel$fetchHistory$1(this, str, (Continuation<? super VideoDetailViewModel$fetchHistory$1>) null), 3, (Object) null);
    }

    public final void r(String str) {
        Intrinsics.h(str, "subjectId");
        if (this.f69748b.f() == null) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new VideoDetailViewModel$fetchSeason$1(str, this, (Continuation<? super VideoDetailViewModel$fetchSeason$1>) null), 3, (Object) null);
        }
    }

    public final LiveData s() {
        return this.f69750d;
    }

    public final LiveData t() {
        return this.f69751e;
    }

    public final LiveData u() {
        return this.f69754h;
    }

    public final void v(VideoDetailMediaSource videoDetailMediaSource) {
        String str;
        String str2;
        String str3;
        String str4;
        String l11;
        String l12;
        VideoDetailMediaSource videoDetailMediaSource2 = videoDetailMediaSource;
        a.C0299a aVar = a.f27369a;
        a.C0299a.v(aVar, "VideoDetailEpisode", "--------getPlayInfo:" + videoDetailMediaSource2, false, 4, (Object) null);
        if (videoDetailMediaSource2 != null) {
            String subjectId = videoDetailMediaSource.getSubjectId();
            int se2 = videoDetailMediaSource.getSe();
            int ep2 = videoDetailMediaSource.getEp();
            String str5 = subjectId + "-" + se2 + "-" + ep2;
            t1 t1Var = this.f69758l;
            if (t1Var != null && t1Var.isActive()) {
                if (Intrinsics.c(this.f69757k, str5)) {
                    a.C0299a.f(aVar, "CommonInfo", "正在请求中 key：" + str5, false, 4, (Object) null);
                    return;
                }
                t1 t1Var2 = this.f69758l;
                if (t1Var2 != null) {
                    t1.a.b(t1Var2, (CancellationException) null, 1, (Object) null);
                }
            }
            VideoDetailStreamList videoDetailStreamList = (VideoDetailStreamList) this.f69753g.get(str5);
            if (videoDetailStreamList != null) {
                this.f69749c.q(videoDetailStreamList);
                return;
            }
            DownloadBean downloadBean = videoDetailMediaSource.getDownloadBean();
            if (downloadBean != null) {
                String resourceId = downloadBean.getResourceId();
                if (resourceId == null) {
                    str = "";
                } else {
                    str = resourceId;
                }
                String path = downloadBean.getPath();
                if (path == null) {
                    str2 = "";
                } else {
                    str2 = path;
                }
                String valueOf = String.valueOf(downloadBean.getResolution());
                Long size = downloadBean.getSize();
                if (size == null || (l12 = size.toString()) == null) {
                    str3 = "0";
                } else {
                    str3 = l12;
                }
                Long duration = downloadBean.getDuration();
                if (duration == null || (l11 = duration.toString()) == null) {
                    str4 = "0";
                } else {
                    str4 = l11;
                }
                List emptyList = Collections.emptyList();
                Intrinsics.g(emptyList, "emptyList(...)");
                VideoDetailStream videoDetailStream = new VideoDetailStream("DEFAULT", str, str2, valueOf, str3, str4, "", emptyList);
                b0 b0Var = this.f69749c;
                VideoDetailStreamList videoDetailStreamList2 = new VideoDetailStreamList(CollectionsKt.h(videoDetailStream), 0, 0, (String) null, 14, (DefaultConstructorMarker) null);
                videoDetailStreamList2.setEp(ep2);
                videoDetailStreamList2.setSe(se2);
                b0Var.q(videoDetailStreamList2);
                return;
            }
            this.f69757k = str5;
            this.f69758l = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new VideoDetailViewModel$getPlayInfo$2(this, subjectId, se2, ep2, videoDetailMediaSource, str5, (Continuation<? super VideoDetailViewModel$getPlayInfo$2>) null), 3, (Object) null);
        }
    }

    public final LiveData w() {
        return this.f69749c;
    }

    public final LiveData x() {
        return this.f69752f;
    }

    public final b0 y() {
        return this.f69747a;
    }

    public final LiveData z() {
        return this.f69748b;
    }
}
