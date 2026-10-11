/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getDownloadedList$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getDownloadingList$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getMovieRec$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getSeriesList$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getUGCCollectionList$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$getUGCSubjectList$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$1$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$saveTransferData2DB$2$1;
import com.transsnet.downloader.viewmodel.DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1;
import com.transsnet.downloader.viewmodel.k;
import com.transsnet.downloader.viewmodel.l;
import com.transsnet.downloader.viewmodel.m;
import com.transsnet.downloader.viewmodel.n;
import com.transsnet.downloader.viewmodel.o;
import com.transsnet.downloader.viewmodel.p;
import com.transsnet.downloader.viewmodel.q;
import com.transsnet.downloader.viewmodel.r;
import com.transsnet.downloader.viewmodel.s;
import com.transsnet.downloader.viewmodel.t;
import com.transsnet.downloader.viewmodel.u;
import com.transsnet.downloader.viewmodel.v;
import com.transsnet.downloader.viewmodel.w;
import com.transsnet.downloader.viewmodel.x;
import com.transsnet.downloader.viewmodel.y;
import com.transsnet.downloader.viewmodel.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import qy.a;
import zg.c;

public final class DownloadViewModel
extends t0 {
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private boolean d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;
    private final Lazy m;
    private final Map n;
    private final b0 o;
    private final b0 p;
    private final b0 q;
    private final b0 r;
    private final b0 s;
    private final Lazy t;
    private final Lazy u;
    private final Lazy v;
    private final Lazy w;
    private final Lazy x;

    public DownloadViewModel() {
        Object object = DownloadViewModel.class.getSimpleName();
        this.a = object;
        object = new k();
        this.b = object = LazyKt.b((Function0)object);
        object = new x();
        this.c = object = LazyKt.b((Function0)object);
        object = new y();
        this.e = object = LazyKt.b((Function0)object);
        object = new z();
        this.f = object = LazyKt.b((Function0)object);
        object = new l();
        this.g = object = LazyKt.b((Function0)object);
        object = new m();
        this.h = object = LazyKt.b((Function0)object);
        object = new n();
        this.i = object = LazyKt.b((Function0)object);
        object = new o();
        this.j = object = LazyKt.b((Function0)object);
        object = new p();
        this.k = object = LazyKt.b((Function0)object);
        object = new q();
        this.l = object = LazyKt.b((Function0)object);
        object = new r();
        this.m = object = LazyKt.b((Function0)object);
        object = new LinkedHashMap();
        this.n = object;
        this.o = object = new b0();
        this.p = object = new b0();
        this.q = object = new b0();
        this.r = object = new b0();
        this.s = object = new b0();
        object = new s();
        this.t = object = LazyKt.b((Function0)object);
        object = new t();
        this.u = object = LazyKt.b((Function0)object);
        object = new u();
        this.v = object = LazyKt.b((Function0)object);
        object = new v();
        this.w = object = LazyKt.b((Function0)object);
        object = new w();
        this.x = object = LazyKt.b((Function0)object);
    }

    public static final /* synthetic */ DownloadBean A(DownloadViewModel downloadViewModel, List list2) {
        return downloadViewModel.o0(list2);
    }

    private static final b0 A0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ void B(DownloadViewModel downloadViewModel, List list2) {
        downloadViewModel.p0(list2);
    }

    private static final b0 B0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ void C(DownloadViewModel downloadViewModel, boolean bl) {
        downloadViewModel.d = bl;
    }

    private static final b0 C0() {
        b0 b02 = new b0();
        return b02;
    }

    private final Map D(List object) {
        boolean bl;
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            boolean bl2;
            object2 = new Object();
            object = ((Iterable)object).iterator();
            while (bl2 = object.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)object.next();
                String string2 = this.X(downloadBean);
                Object object3 = object2.get(string2);
                if (object3 == null) {
                    object3 = new ArrayList();
                    object2.put(string2, object3);
                }
                object3 = (List)object3;
                object3.add((DownloadBean)downloadBean);
            }
            return this.t0((Map)object2);
        }
        return MapsKt.h();
    }

    private static final b0 D0() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 E() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 E0() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 F() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 G() {
        b0 b02 = new b0();
        return b02;
    }

    public static /* synthetic */ void N(DownloadViewModel downloadViewModel, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        downloadViewModel.M(bl);
    }

    private final a W() {
        return (a)this.b.getValue();
    }

    private final String X(DownloadBean object) {
        int n8;
        Object object2 = ((DownloadBean)object).getUgcVideoType();
        if (object2 != null && (n8 = object2.length()) != 0) {
            object = ((DownloadBean)object).getUgcVideoType();
            return this.Y((String)object);
        }
        int n9 = ((DownloadBean)object).getSubjectType();
        object2 = SubjectType.MOVIE;
        n8 = ((SubjectType)((Object)object2)).getValue();
        String string2 = "getString(...)";
        if (n9 == n8) {
            object = Utils.a();
            n8 = R$string.ugc_tab_movie;
            object = ((Context)object).getString(n8);
            Intrinsics.g(object, string2);
        } else {
            object2 = SubjectType.TV;
            n8 = ((SubjectType)((Object)object2)).getValue();
            if (n9 == n8) {
                object = Utils.a();
                n8 = R$string.ugc_tab_tv;
                object = ((Context)object).getString(n8);
                Intrinsics.g(object, string2);
            } else {
                object2 = SubjectType.VSHOW;
                n8 = ((SubjectType)((Object)object2)).getValue();
                if (n9 == n8) {
                    object = Utils.a();
                    n8 = R$string.ugc_tab_video;
                    object = ((Context)object).getString(n8);
                    Intrinsics.g(object, string2);
                } else {
                    object2 = SubjectType.AUDIO;
                    n8 = ((SubjectType)((Object)object2)).getValue();
                    if (n9 != n8 && n9 != (n8 = ((SubjectType)((Object)(object2 = SubjectType.MUSIC))).getValue())) {
                        object2 = SubjectType.EDUCATION;
                        n8 = ((SubjectType)((Object)object2)).getValue();
                        if (n9 == n8) {
                            object = Utils.a();
                            n8 = R$string.ugc_tab_education;
                            object = ((Context)object).getString(n8);
                            Intrinsics.g(object, string2);
                        } else {
                            object2 = SubjectType.SHORT_TV;
                            n8 = ((SubjectType)((Object)object2)).getValue();
                            if (n9 == n8) {
                                object = Utils.a();
                                n8 = R$string.ugc_tab_short_tv;
                                object = ((Context)object).getString(n8);
                                Intrinsics.g(object, string2);
                            } else {
                                object2 = SubjectType.SPORT;
                                n8 = ((SubjectType)((Object)object2)).getValue();
                                if (n9 == n8) {
                                    object = Utils.a();
                                    n8 = R$string.ugc_tab_sport;
                                    object = ((Context)object).getString(n8);
                                    Intrinsics.g(object, string2);
                                } else {
                                    object = Utils.a();
                                    n8 = R$string.ugc_tab_video;
                                    object = ((Context)object).getString(n8);
                                    Intrinsics.g(object, string2);
                                }
                            }
                        }
                    } else {
                        object = Utils.a();
                        n8 = R$string.ugc_tab_music;
                        object = ((Context)object).getString(n8);
                        Intrinsics.g(object, string2);
                    }
                }
            }
        }
        return object;
    }

    private final String Y(String object) {
        int n8;
        String string2 = "getString(...)";
        if (object != null && (n8 = object.length()) != 0) {
            String string3 = UGCVideoType.MOVIE.getValue();
            n8 = Intrinsics.c(object, string3) ? 1 : 0;
            if (n8 != 0) {
                object = Utils.a();
                n8 = R$string.ugc_tab_movie;
                object = ((Context)object).getString(n8);
                Intrinsics.g(object, string2);
            } else {
                string3 = UGCVideoType.TV.getValue();
                n8 = Intrinsics.c(object, string3) ? 1 : 0;
                if (n8 != 0) {
                    object = Utils.a();
                    n8 = R$string.ugc_tab_tv;
                    object = ((Context)object).getString(n8);
                    Intrinsics.g(object, string2);
                } else {
                    string3 = UGCVideoType.MUSIC.getValue();
                    n8 = Intrinsics.c(object, string3) ? 1 : 0;
                    if (n8 != 0) {
                        object = Utils.a();
                        n8 = R$string.ugc_tab_music;
                        object = ((Context)object).getString(n8);
                        Intrinsics.g(object, string2);
                    } else {
                        string3 = UGCVideoType.EDUCATION.getValue();
                        n8 = Intrinsics.c(object, string3) ? 1 : 0;
                        if (n8 != 0) {
                            object = Utils.a();
                            n8 = R$string.ugc_tab_education;
                            object = ((Context)object).getString(n8);
                            Intrinsics.g(object, string2);
                        } else {
                            string3 = UGCVideoType.SHORT_TV.getValue();
                            n8 = Intrinsics.c(object, string3) ? 1 : 0;
                            if (n8 != 0) {
                                object = Utils.a();
                                n8 = R$string.ugc_tab_short_tv;
                                object = ((Context)object).getString(n8);
                                Intrinsics.g(object, string2);
                            } else {
                                string3 = UGCVideoType.SPORT.getValue();
                                n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                if (n8 != 0) {
                                    object = Utils.a();
                                    n8 = R$string.ugc_tab_sport;
                                    object = ((Context)object).getString(n8);
                                    Intrinsics.g(object, string2);
                                } else {
                                    string3 = UGCVideoType.ROOM.getValue();
                                    n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                    if (n8 != 0) {
                                        object = Utils.a();
                                        n8 = R$string.ugc_tab_room;
                                        object = ((Context)object).getString(n8);
                                        Intrinsics.g(object, string2);
                                    } else {
                                        string3 = UGCVideoType.NOVEL.getValue();
                                        n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                        if (n8 != 0) {
                                            object = Utils.a();
                                            n8 = R$string.ugc_tab_novel;
                                            object = ((Context)object).getString(n8);
                                            Intrinsics.g(object, string2);
                                        } else {
                                            string3 = UGCVideoType.LIVE.getValue();
                                            n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                            if (n8 != 0) {
                                                object = Utils.a();
                                                n8 = R$string.ugc_tab_live;
                                                object = ((Context)object).getString(n8);
                                                Intrinsics.g(object, string2);
                                            } else {
                                                string3 = UGCVideoType.KIDS.getValue();
                                                n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                                if (n8 != 0) {
                                                    object = Utils.a();
                                                    n8 = R$string.ugc_tab_kids;
                                                    object = ((Context)object).getString(n8);
                                                    Intrinsics.g(object, string2);
                                                } else {
                                                    string3 = UGCVideoType.RECREATION.getValue();
                                                    n8 = Intrinsics.c(object, string3) ? 1 : 0;
                                                    if (n8 != 0) {
                                                        object = Utils.a();
                                                        n8 = R$string.ugc_tab_recreation;
                                                        object = ((Context)object).getString(n8);
                                                        Intrinsics.g(object, string2);
                                                    } else {
                                                        string3 = UGCVideoType.POST.getValue();
                                                        boolean bl = Intrinsics.c(object, string3);
                                                        if (bl) {
                                                            object = Utils.a();
                                                            n8 = R$string.ugc_tab_post;
                                                            object = ((Context)object).getString(n8);
                                                            Intrinsics.g(object, string2);
                                                        } else {
                                                            object = Utils.a();
                                                            n8 = R$string.ugc_tab_video;
                                                            object = ((Context)object).getString(n8);
                                                            Intrinsics.g(object, string2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return object;
        }
        object = Utils.a();
        n8 = R$string.ugc_tab_video;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, string2);
        return object;
    }

    private final List Z() {
        return (List)this.x.getValue();
    }

    public static /* synthetic */ b0 b() {
        return DownloadViewModel.E0();
    }

    public static /* synthetic */ b0 c() {
        return DownloadViewModel.x0();
    }

    public static /* synthetic */ b0 d() {
        return DownloadViewModel.A0();
    }

    public static /* synthetic */ b0 e() {
        return DownloadViewModel.F();
    }

    public static /* synthetic */ b0 f() {
        return DownloadViewModel.w0();
    }

    public static /* synthetic */ a g() {
        return DownloadViewModel.s0();
    }

    public static /* synthetic */ b0 h() {
        return DownloadViewModel.q0();
    }

    public static /* synthetic */ b0 i() {
        return DownloadViewModel.C0();
    }

    public static /* synthetic */ List j() {
        return DownloadViewModel.u0();
    }

    public static /* synthetic */ b0 k() {
        return DownloadViewModel.B0();
    }

    public static /* synthetic */ b0 l() {
        return DownloadViewModel.E();
    }

    public static /* synthetic */ b0 m() {
        return DownloadViewModel.z0();
    }

    public static /* synthetic */ b0 n() {
        return DownloadViewModel.D0();
    }

    public static /* synthetic */ b0 o() {
        return DownloadViewModel.y0();
    }

    private final DownloadBean o0(List list2) {
        boolean bl;
        Object object = (DownloadBean)CollectionsKt.i0(list2);
        String string2 = ((DownloadBean)object).getCover();
        long l8 = 0L;
        Long l9 = l8;
        Long l10 = ((DownloadBean)object).getUpdateTimeStamp();
        long l11 = ((DownloadBean)object).getCreateAt();
        char c9 = (char)-1;
        long l12 = 0L;
        int n8 = 0;
        Long l13 = null;
        int n9 = 0;
        int n10 = 0;
        long l14 = 0L;
        long l15 = 0L;
        long l16 = 0L;
        long l17 = 0L;
        long l18 = 0L;
        int n11 = -33312;
        int n12 = -1;
        Object object2 = new DownloadBean("series", "series", "", string2, l9, null, null, null, null, l10, l12, 0, 0, 0, l14, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l15, 0, 0, null, null, l16, null, null, l17, 0, l18, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n12, c9, null);
        int n13 = 10;
        DownloadBean downloadBean = object2;
        ((DownloadBean)object2).setStatus(n13);
        object2 = ((DownloadBean)object2).getSeriesList();
        Collection collection = list2;
        collection = list2;
        object2.addAll(collection);
        object2 = list2.iterator();
        int n14 = 0;
        collection = null;
        DownloadBean downloadBean2 = object;
        int n15 = 0;
        int n16 = 0;
        string2 = null;
        long l19 = l8;
        long l20 = l8;
        long l21 = l8;
        while (bl = object2.hasNext()) {
            DownloadBean downloadBean3 = (DownloadBean)object2.next();
            n8 = downloadBean3.getStatus();
            n10 = 14;
            n9 = 1;
            if (n8 == n10) {
                n15 = n9;
                continue;
            }
            n8 = downloadBean3.isTransferFailed() ? 1 : 0;
            if (n8 != 0) {
                n14 = n9;
            }
            if (n16 == 0 && (n8 = (int)(downloadBean3.isTransferFailed() ? 1 : 0)) == 0 && (n8 = (int)(downloadBean3.isFileExist() ? 1 : 0)) != 0) {
                downloadBean2 = downloadBean3;
                n16 = n9;
            }
            long l22 = (l13 = downloadBean3.getSize()) != null ? l13 : l8;
            l19 += l22;
            l13 = downloadBean3.getDuration();
            l22 = l13 != null ? l13 : l8;
            l20 += l22;
            long l23 = downloadBean3.getReadProgress();
            l21 += l23;
        }
        downloadBean.setTransferFailed(n14 != 0);
        object2 = ((DownloadBean)object).getThumbnail();
        downloadBean.setThumbnail((String)object2);
        n13 = list2.size() - n15;
        downloadBean.setCount(n13);
        object2 = l19;
        downloadBean.setSize((Long)object2);
        object2 = l20;
        downloadBean.setDuration((Long)object2);
        object2 = ((DownloadBean)object).getOps();
        downloadBean.setOps((String)object2);
        n13 = ((DownloadBean)object).getTotalEpisode();
        downloadBean.setTotalEpisode(n13);
        object2 = ((DownloadBean)object).getSubjectId();
        downloadBean.setSubjectId((String)object2);
        object2 = ((DownloadBean)object).getSubjectName();
        downloadBean.setSubjectName((String)object2);
        downloadBean.setReadProgress(l21);
        object2 = downloadBean2.getRootPath();
        downloadBean.setRootPath((String)object2);
        n13 = downloadBean2.getRootPathType();
        downloadBean.setRootPathType(n13);
        n13 = ((DownloadBean)object).getType();
        downloadBean.setType(n13);
        n13 = ((DownloadBean)object).getSubjectType();
        downloadBean.setSubjectType(n13);
        object2 = ((DownloadBean)object).getUgcVideoCollectionId();
        downloadBean.setUgcVideoCollectionId((String)object2);
        object2 = ((DownloadBean)object).getUgcVideoId();
        downloadBean.setUgcVideoId((String)object2);
        object2 = ((DownloadBean)object).getUgcVideoType();
        downloadBean.setUgcVideoType((String)object2);
        object = ((DownloadBean)object).getUgcVideoCollectionName();
        downloadBean.setUgcVideoCollectionName((String)object);
        return downloadBean;
    }

    public static /* synthetic */ b0 p() {
        return DownloadViewModel.v0();
    }

    private final void p0(List list2) {
        int n8;
        List list3 = list2;
        Object object = list2;
        object = list2;
        if (object != null && (n8 = object.isEmpty()) == 0) {
            int n9;
            object = (DownloadBean)CollectionsKt.k0(list2);
            if (object == null) {
                return;
            }
            int n10 = ((DownloadBean)object).getTotalEpisode();
            if (n10 > (n9 = list2.size())) {
                n8 = ((DownloadBean)object).getType();
                if (n8 == (n9 = 1)) {
                    object = ((Context)Utils.a()).getResources();
                    n9 = R$string.download_series_all_chapters;
                    object = ((Resources)object).getString(n9);
                } else {
                    object = ((Context)Utils.a()).getResources();
                    n9 = R$string.download_series_all_episodes;
                    object = ((Resources)object).getString(n9);
                }
                long l8 = 0L;
                Long l9 = l8;
                char c9 = (char)-1;
                long l10 = 0L;
                long l11 = 0L;
                long l12 = 0L;
                long l13 = 0L;
                long l14 = 0L;
                long l15 = 0L;
                long l16 = 0L;
                int n11 = -32;
                int n12 = -1;
                String string2 = "allEp";
                String string3 = "allEp";
                String string4 = "";
                DownloadBean downloadBean = new DownloadBean(string2, string3, (String)object, string4, l9, null, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n12, c9, null);
                n8 = 14;
                downloadBean.setStatus(n8);
                list3.add(downloadBean);
            }
        }
    }

    public static /* synthetic */ b0 q() {
        return DownloadViewModel.G();
    }

    private static final b0 q0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ Map r(DownloadViewModel downloadViewModel, List list2) {
        return downloadViewModel.D(list2);
    }

    public static final /* synthetic */ b0 s(DownloadViewModel downloadViewModel) {
        return downloadViewModel.s;
    }

    private static final a s0() {
        return (a)zg.c.e.a().h(a.class);
    }

    public static final /* synthetic */ b0 t(DownloadViewModel downloadViewModel) {
        return downloadViewModel.q;
    }

    private final Map t0(Map iterator) {
        iterator = iterator.entrySet();
        Object object = new DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1(this);
        iterator = CollectionsKt.I0((Iterable)((Object)iterator), (Comparator)object);
        int n8 = MapsKt.e(CollectionsKt.v((Iterable)((Object)iterator), 10));
        int n9 = 16;
        n8 = RangesKt.f(n8, n9);
        LinkedHashMap linkedHashMap = new LinkedHashMap(n8);
        iterator = iterator.iterator();
        while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            object = (Map.Entry)iterator.next();
            Object object2 = object.getKey();
            object = object.getValue();
            object = TuplesKt.a(object2, object);
            object2 = ((Pair)object).getFirst();
            object = ((Pair)object).getSecond();
            linkedHashMap.put(object2, object);
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ b0 u(DownloadViewModel downloadViewModel) {
        return downloadViewModel.p;
    }

    private static final List u0() {
        Application application = Utils.a();
        int n8 = R$string.ugc_tab_movie;
        String string2 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_tv;
        String string3 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_music;
        String string4 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_education;
        String string5 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_short_tv;
        String string6 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_sport;
        String string7 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_kids;
        String string8 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_post;
        String string9 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_room;
        String string10 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_recreation;
        String string11 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_live;
        String string12 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_novel;
        String string13 = application.getString(n8);
        application = Utils.a();
        n8 = R$string.ugc_tab_video;
        String string14 = application.getString(n8);
        return CollectionsKt.o(string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14);
    }

    public static final /* synthetic */ b0 v(DownloadViewModel downloadViewModel) {
        return downloadViewModel.o;
    }

    private static final b0 v0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ b0 w(DownloadViewModel downloadViewModel) {
        return downloadViewModel.r;
    }

    private static final b0 w0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ a x(DownloadViewModel downloadViewModel) {
        return downloadViewModel.W();
    }

    private static final b0 x0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ String y(DownloadViewModel downloadViewModel) {
        return downloadViewModel.a;
    }

    private static final b0 y0() {
        b0 b02 = new b0();
        return b02;
    }

    public static final /* synthetic */ List z(DownloadViewModel downloadViewModel) {
        return downloadViewModel.Z();
    }

    private static final b0 z0() {
        b0 b02 = new b0();
        return b02;
    }

    public final void H() {
        DownloadViewModel.N(this, false, 1, null);
        this.P();
    }

    public final b0 I() {
        return this.s;
    }

    public final b0 J() {
        return (b0)this.h.getValue();
    }

    public final b0 K() {
        return (b0)this.e.getValue();
    }

    public final b0 L() {
        return this.q;
    }

    public final void M(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getDownloadedList$1 downloadViewModel$getDownloadedList$1 = new DownloadViewModel$getDownloadedList$1(bl, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getDownloadedList$1, 2, null);
    }

    public final b0 O() {
        return this.p;
    }

    public final void P() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getDownloadingList$1 downloadViewModel$getDownloadingList$1 = new DownloadViewModel$getDownloadingList$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getDownloadingList$1, 2, null);
    }

    public final b0 Q() {
        return this.o;
    }

    public final b0 R() {
        return (b0)this.g.getValue();
    }

    public final void S(int n8, int n9) {
        boolean bl = this.d;
        if (bl) {
            return;
        }
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getMovieRec$1 downloadViewModel$getMovieRec$1 = new DownloadViewModel$getMovieRec$1(this, n8, n9, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getMovieRec$1, 2, null);
    }

    public final b0 T() {
        return (b0)this.c.getValue();
    }

    public final void U(String string2) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getSeriesList$1 downloadViewModel$getSeriesList$1 = new DownloadViewModel$getSeriesList$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getSeriesList$1, 2, null);
    }

    public final b0 V() {
        return this.r;
    }

    public final b0 a0() {
        return (b0)this.l.getValue();
    }

    public final b0 b0() {
        return (b0)this.t.getValue();
    }

    public final b0 c0() {
        return (b0)this.u.getValue();
    }

    public final b0 d0() {
        return (b0)this.w.getValue();
    }

    public final b0 e0() {
        return (b0)this.m.getValue();
    }

    public final b0 f0(int n8) {
        Object object;
        Object object2 = this.n;
        Object object3 = n8;
        boolean bl = object2.containsKey(object3);
        if (bl) {
            object2 = this.n;
            object = n8;
            object = (b0)object2.get(object);
        } else {
            object2 = new b0();
            object = n8;
            object3 = this.n;
            object3.put(object, object2);
            object = object2;
        }
        return object;
    }

    public final Map g0() {
        return this.n;
    }

    public final b0 h0() {
        return (b0)this.k.getValue();
    }

    public final b0 i0() {
        return (b0)this.v.getValue();
    }

    public final b0 j0() {
        return (b0)this.i.getValue();
    }

    public final b0 k0() {
        return (b0)this.j.getValue();
    }

    public final b0 l0() {
        return (b0)this.f.getValue();
    }

    public final void m0(String string2) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getUGCCollectionList$1 downloadViewModel$getUGCCollectionList$1 = new DownloadViewModel$getUGCCollectionList$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getUGCCollectionList$1, 2, null);
    }

    public final void n0(String string2) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        DownloadViewModel$getUGCSubjectList$1 downloadViewModel$getUGCSubjectList$1 = new DownloadViewModel$getUGCSubjectList$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, downloadViewModel$getUGCSubjectList$1, 2, null);
    }

    public final void r0(FileData fileData, Function0 function0) {
        Object object = fileData;
        Intrinsics.h(fileData, "data");
        Intrinsics.h(function0, "callback");
        Object object2 = lg.a.a;
        String[] stringArray = new StringBuilder();
        Object object3 = "\u4f20\u8f93\u5b8c\u6210\uff0c\u4fdd\u5b58\u5230\u6570\u636e\u5e93, data:";
        stringArray.append((String)object3);
        stringArray.append(fileData);
        stringArray = stringArray.toString();
        stringArray = new String[]{stringArray};
        int n8 = 1;
        Object object4 = "Transfer_d";
        ((a$a)object2).p((String)object4, stringArray, n8 != 0);
        object2 = fileData.getDownloadBean();
        stringArray = null;
        if (object2 != null) {
            object2 = fileData.getDownloadBean();
            Intrinsics.e(object2);
            n8 = 3;
            ((DownloadBean)object2).setFileType(n8);
            long l8 = System.currentTimeMillis();
            ((DownloadBean)object2).setCreateAt(l8);
            object3 = System.currentTimeMillis();
            ((DownloadBean)object2).setUpdateTimeStamp((Long)object3);
            object3 = fileData.getCoverFile().getAbsolutePath();
            ((DownloadBean)object2).setCover((String)object3);
            object = fileData.getFileReceiveCachePath();
            ((DownloadBean)object2).setPath((String)object);
            l8 = 0L;
            ((DownloadBean)object2).setProgress(l8);
            ((DownloadBean)object2).setStatus(5);
            object = SubjectType.OUTSIDE_FILE;
            int n9 = ((SubjectType)((Object)object)).getValue();
            ((DownloadBean)object2).setSubjectType(n9);
            object3 = u0.a(this);
            object4 = y0.b();
            DownloadViewModel$saveTransferData2DB$1$1 downloadViewModel$saveTransferData2DB$1$1 = new DownloadViewModel$saveTransferData2DB$1$1((DownloadBean)object2, function0, null);
            int n10 = 2;
            Object var14_14 = null;
            Object var15_16 = null;
            kotlinx.coroutines.i.d((n0)object3, (CoroutineContext)object4, null, downloadViewModel$saveTransferData2DB$1$1, n10, null);
        } else {
            String string2 = fileData.getCoverFile().getAbsolutePath();
            object4 = fileData.getFileReceiveCachePath();
            int n11 = fileData.getFileReceiveCachePath().hashCode();
            String string3 = String.valueOf(n11);
            String string4 = fileData.getFileName();
            long l9 = fileData.getFileSize();
            String string5 = fileData.getFileReceiveCachePath();
            long l10 = fileData.getFileSize();
            long l11 = System.currentTimeMillis();
            int n12 = SubjectType.OUTSIDE_FILE.getValue();
            object3 = object;
            Long l12 = l9;
            Long l13 = l11;
            char c9 = (char)-1;
            int n13 = 5;
            long l14 = 0L;
            long l15 = 0L;
            long l16 = 0L;
            int n14 = 3;
            long l17 = 0L;
            long l18 = 0L;
            long l19 = 0L;
            int n15 = -5792;
            int n16 = -65538;
            object = new DownloadBean((String)object4, string3, string4, string2, l12, null, null, string5, null, l13, l10, 0, n13, 0, l14, l15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l16, n14, 0, null, null, l17, null, null, l18, 0, l19, null, 0, null, null, false, false, n12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n15, n16, c9, null);
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            object2 = new DownloadViewModel$saveTransferData2DB$2$1((DownloadBean)object, function0, null);
            int n17 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, (Function2)object2, n17, null);
        }
    }
}

