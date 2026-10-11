/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.videodetail.VideoDetailViewModel$fetchEpisodeMediaList$1;
import com.transsion.videodetail.VideoDetailViewModel$fetchHistory$1;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1;
import com.transsion.videodetail.VideoDetailViewModel$getPlayInfo$2;
import com.transsion.videodetail.b;
import com.transsion.videodetail.b1;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
import com.transsion.videodetail.c1;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import lg.a;
import lg.a$a;
import zg.c;

public final class VideoDetailViewModel
extends t0 {
    private final b0 a;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final HashMap g;
    private final b0 h;
    private final Lazy i;
    private final Lazy j;
    private String k;
    private t1 l;

    public VideoDetailViewModel() {
        Object object = new b0();
        this.a = object;
        object = new b0();
        this.b = object;
        object = new b0();
        this.c = object;
        object = new b0();
        this.d = object;
        object = new b0();
        this.e = object;
        object = new b0();
        this.f = object;
        object = new HashMap();
        this.g = object;
        this.h = object = new b0();
        object = new b1();
        this.i = object = LazyKt.b((Function0)object);
        object = new c1();
        this.j = object = LazyKt.b((Function0)object);
    }

    private final b A() {
        return (b)this.j.getValue();
    }

    private final VideoDetailPlayDao B() {
        return (VideoDetailPlayDao)this.i.getValue();
    }

    private static final b E() {
        return (b)zg.c.e.a().h(b.class);
    }

    private static final VideoDetailPlayDao F() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ b b() {
        return VideoDetailViewModel.E();
    }

    public static /* synthetic */ VideoDetailPlayDao c() {
        return VideoDetailViewModel.F();
    }

    public static final /* synthetic */ String d(VideoDetailViewModel videoDetailViewModel, Integer n8) {
        return videoDetailViewModel.o(n8);
    }

    public static final /* synthetic */ void e(VideoDetailViewModel videoDetailViewModel, String string2, List list2) {
        videoDetailViewModel.p(string2, list2);
    }

    public static final /* synthetic */ b0 f(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.d;
    }

    public static final /* synthetic */ b0 g(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.e;
    }

    public static final /* synthetic */ b0 h(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.h;
    }

    public static final /* synthetic */ b0 i(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.c;
    }

    public static final /* synthetic */ HashMap j(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.g;
    }

    public static final /* synthetic */ b0 k(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.b;
    }

    public static final /* synthetic */ b l(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.A();
    }

    public static final /* synthetic */ VideoDetailPlayDao m(VideoDetailViewModel videoDetailViewModel) {
        return videoDetailViewModel.B();
    }

    private final String o(Integer object) {
        int n8;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (n9 <= n8 && n8 < (n9 = 10)) {
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "0";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object = stringBuilder.toString();
        } else {
            object = String.valueOf(n8);
        }
        return object;
    }

    private final void p(String string2, List list2) {
        n0 n02 = u0.a(this);
        VideoDetailViewModel$fetchEpisodeMediaList$1 videoDetailViewModel$fetchEpisodeMediaList$1 = new VideoDetailViewModel$fetchEpisodeMediaList$1(this, list2, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, videoDetailViewModel$fetchEpisodeMediaList$1, 3, null);
    }

    public final void C(VideoDetailMediaSource videoDetailMediaSource) {
        Object object = this.f.f();
        boolean bl = Intrinsics.c(videoDetailMediaSource, object);
        if (bl) {
            return;
        }
        this.f.q(videoDetailMediaSource);
    }

    public final void D() {
        this.b.q(null);
        this.c.q(null);
        b0 b02 = this.d;
        Cloneable cloneable = new Cloneable();
        b02.q(cloneable);
        b02 = this.e;
        cloneable = new Cloneable();
        b02.q(cloneable);
        this.f.q(null);
    }

    public final void n() {
        this.h.q(null);
    }

    public final void q(String string2) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        VideoDetailViewModel$fetchHistory$1 videoDetailViewModel$fetchHistory$1 = new VideoDetailViewModel$fetchHistory$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, videoDetailViewModel$fetchHistory$1, 3, null);
    }

    public final void r(String string2) {
        Intrinsics.h(string2, "subjectId");
        Object object = this.b.f();
        if (object == null) {
            n0 n02 = u0.a(this);
            object = null;
            VideoDetailViewModel$fetchSeason$1 videoDetailViewModel$fetchSeason$1 = new VideoDetailViewModel$fetchSeason$1(string2, this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, videoDetailViewModel$fetchSeason$1, n8, null);
        }
    }

    public final LiveData s() {
        return this.d;
    }

    public final LiveData t() {
        return this.e;
    }

    public final LiveData u() {
        return this.h;
    }

    public final void v(VideoDetailMediaSource videoDetailMediaSource) {
        VideoDetailViewModel$getPlayInfo$2 videoDetailViewModel$getPlayInfo$2;
        int n8;
        VideoDetailViewModel videoDetailViewModel = this;
        Object object = videoDetailMediaSource;
        int n9 = 1;
        Object object2 = lg.a.a;
        Object object3 = new StringBuilder();
        String string2 = "--------getPlayInfo:";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(videoDetailMediaSource);
        Object object4 = ((StringBuilder)object3).toString();
        int n10 = 4;
        Object object5 = null;
        Object object6 = "VideoDetailEpisode";
        Object object7 = null;
        a$a.v((a$a)object2, (String)object6, (String)object4, false, n10, null);
        if (videoDetailMediaSource == null) {
            return;
        }
        object3 = videoDetailMediaSource.getSubjectId();
        int n11 = videoDetailMediaSource.getSe();
        int n12 = videoDetailMediaSource.getEp();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object3);
        Object object8 = "-";
        charSequence.append((String)object8);
        charSequence.append(n11);
        charSequence.append((String)object8);
        charSequence.append(n12);
        charSequence = charSequence.toString();
        object8 = this.l;
        if (object8 != null && (n8 = object8.isActive()) == n9) {
            object8 = this.k;
            n8 = Intrinsics.c(object8, charSequence);
            if (n8 != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("\u6b63\u5728\u8bf7\u6c42\u4e2d key\uff1a");
                stringBuilder.append((String)charSequence);
                string2 = stringBuilder.toString();
                a$a.f((a$a)object2, "CommonInfo", string2, false, 4, null);
                return;
            }
            object2 = this.l;
            if (object2 != null) {
                n8 = 0;
                object8 = null;
                t1$a.b((t1)object2, null, n9, null);
            }
        }
        if ((object2 = (VideoDetailStreamList)videoDetailViewModel.g.get(charSequence)) != null) {
            videoDetailViewModel.c.q(object2);
            return;
        }
        object2 = videoDetailMediaSource.getDownloadBean();
        if (object2 != null) {
            object = ((DownloadBean)object2).getResourceId();
            charSequence = "";
            object4 = object == null ? charSequence : object;
            object = ((DownloadBean)object2).getPath();
            object7 = object == null ? charSequence : object;
            int n13 = ((DownloadBean)object2).getResolution();
            String string3 = String.valueOf(n13);
            object = ((DownloadBean)object2).getSize();
            charSequence = "0";
            object5 = object != null && (object = ((Long)object).toString()) != null ? object : charSequence;
            object2 = ((DownloadBean)object2).getDuration();
            Object object9 = object2 != null && (object2 = ((Long)object2).toString()) != null ? object2 : charSequence;
            object2 = Collections.emptyList();
            Intrinsics.g(object2, "emptyList(...)");
            object3 = new VideoDetailStream("DEFAULT", (String)object4, (String)object7, string3, (String)object5, (String)object9, "", (List)object2);
            object2 = videoDetailViewModel.c;
            Object[] objectArray = new VideoDetailStream[n9];
            objectArray[0] = object3;
            object6 = CollectionsKt.h(objectArray);
            object = new VideoDetailStreamList((List)object6, 0, 0, null, 14, null);
            ((VideoDetailStreamList)object).setEp(n12);
            ((VideoDetailStreamList)object).setSe(n11);
            ((b0)object2).q(object);
            return;
        }
        videoDetailViewModel.k = charSequence;
        n0 n02 = u0.a(this);
        Object object10 = videoDetailViewModel$getPlayInfo$2;
        object2 = this;
        object = videoDetailMediaSource;
        videoDetailViewModel$getPlayInfo$2 = new VideoDetailViewModel$getPlayInfo$2(this, (String)object3, n11, n12, videoDetailMediaSource, (String)charSequence, null);
        videoDetailViewModel.l = object10 = kotlinx.coroutines.i.d(n02, null, null, videoDetailViewModel$getPlayInfo$2, 3, null);
    }

    public final LiveData w() {
        return this.c;
    }

    public final LiveData x() {
        return this.f;
    }

    public final b0 y() {
        return this.a;
    }

    public final LiveData z() {
        return this.b;
    }
}

