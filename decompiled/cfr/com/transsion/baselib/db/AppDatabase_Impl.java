/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase_Impl$a;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baselib.db.member.g;
import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.db.video.d;
import com.transsion.baselib.db.video.d1;
import com.transsion.baselib.db.video.e1;
import com.transsion.baselib.db.video.f1;
import com.transsion.baselib.db.video.h;
import com.transsion.baselib.db.video.n0;
import com.transsion.baselib.db.video.o0;
import com.transsion.baselib.db.video.p0;
import com.transsion.baselib.db.video.q;
import com.transsion.baselib.db.video.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jj.j;
import kj.a;
import kj.b;
import lj.c;
import lj.c1;
import lj.h1;
import lj.l0;
import lj.r0;
import lj.t0;
import lj.u0;
import lj.v0;
import rj.e;

public final class AppDatabase_Impl
extends AppDatabase {
    private volatile v0 A0;
    private volatile lj.n0 B0;
    private volatile e1 C0;
    private volatile ShortTVPlayDao D0;
    private volatile lj.d1 E0;
    private volatile IShortTvFavoriteStateDao F0;
    private volatile VideoDetailPlayDao G0;
    private volatile PlaybackRecordDao H0;
    private volatile oj.a I0;
    private volatile PlaceDao J0;
    private volatile UGCVideoDetailPlayDao K0;
    private volatile UGCCollectionVideoGroupDao L0;
    private volatile MemberResolutionDao M0;
    private volatile mj.a N0;
    private volatile jj.a x0;
    private volatile c y0;
    private volatile rj.a z0;

    static /* synthetic */ void F1(AppDatabase_Impl appDatabase_Impl, z3.b b9) {
        appDatabase_Impl.Q(b9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public lj.d1 A1() {
        lj.d1 d12 = this.E0;
        if (d12 != null) {
            return this.E0;
        }
        synchronized (this) {
            try {
                d12 = this.E0;
                if (d12 != null) return this.E0;
                this.E0 = d12 = new h1(this);
                return this.E0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public UGCCollectionVideoGroupDao B1() {
        UGCCollectionVideoGroupDao uGCCollectionVideoGroupDao = this.L0;
        if (uGCCollectionVideoGroupDao != null) {
            return this.L0;
        }
        synchronized (this) {
            try {
                uGCCollectionVideoGroupDao = this.L0;
                if (uGCCollectionVideoGroupDao != null) return this.L0;
                this.L0 = uGCCollectionVideoGroupDao = new u(this);
                return this.L0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public Set C() {
        HashSet hashSet = new HashSet();
        return hashSet;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public UGCVideoDetailPlayDao C1() {
        UGCVideoDetailPlayDao uGCVideoDetailPlayDao = this.K0;
        if (uGCVideoDetailPlayDao != null) {
            return this.K0;
        }
        synchronized (this) {
            try {
                uGCVideoDetailPlayDao = this.K0;
                if (uGCVideoDetailPlayDao != null) return this.K0;
                this.K0 = uGCVideoDetailPlayDao = new n0(this);
                return this.K0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public VideoDetailPlayDao D1() {
        VideoDetailPlayDao videoDetailPlayDao = this.G0;
        if (videoDetailPlayDao != null) {
            return this.G0;
        }
        synchronized (this) {
            try {
                videoDetailPlayDao = this.G0;
                if (videoDetailPlayDao != null) return this.G0;
                this.G0 = videoDetailPlayDao = new d1(this);
                return this.G0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public e1 E1() {
        e1 e12 = this.C0;
        if (e12 != null) {
            return this.C0;
        }
        synchronized (this) {
            try {
                e12 = this.C0;
                if (e12 != null) return this.C0;
                this.C0 = e12 = new f1(this);
                return this.C0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    protected Map F() {
        HashMap<Class, List> hashMap = new HashMap<Class, List>();
        List list2 = jj.j.q();
        hashMap.put(jj.a.class, list2);
        list2 = l0.q0();
        hashMap.put(c.class, list2);
        list2 = p0.a();
        hashMap.put(o0.class, list2);
        list2 = u0.a();
        hashMap.put(t0.class, list2);
        list2 = e.g();
        hashMap.put(rj.a.class, list2);
        list2 = c1.m();
        hashMap.put(v0.class, list2);
        list2 = qj.d.a();
        hashMap.put(qj.c.class, list2);
        list2 = qj.b.a();
        hashMap.put(qj.a.class, list2);
        list2 = b.a();
        hashMap.put(a.class, list2);
        list2 = pj.b.a();
        hashMap.put(pj.a.class, list2);
        list2 = nj.b.a();
        hashMap.put(nj.a.class, list2);
        list2 = r0.g();
        hashMap.put(lj.n0.class, list2);
        list2 = f1.a();
        hashMap.put(e1.class, list2);
        list2 = q.r();
        hashMap.put(ShortTVPlayDao.class, list2);
        list2 = h1.g();
        hashMap.put(lj.d1.class, list2);
        list2 = d.h();
        hashMap.put(IShortTvFavoriteStateDao.class, list2);
        list2 = d1.E();
        hashMap.put(VideoDetailPlayDao.class, list2);
        list2 = h.h();
        hashMap.put(PlaybackRecordDao.class, list2);
        list2 = oj.h.m();
        hashMap.put(oj.a.class, list2);
        list2 = com.transsion.baselib.db.place.d.h();
        hashMap.put(PlaceDao.class, list2);
        list2 = n0.P();
        hashMap.put(UGCVideoDetailPlayDao.class, list2);
        list2 = u.j();
        hashMap.put(UGCCollectionVideoGroupDao.class, list2);
        list2 = g.m();
        hashMap.put(MemberResolutionDao.class, list2);
        list2 = mj.d.e();
        hashMap.put(mj.a.class, list2);
        return hashMap;
    }

    protected d0 G1() {
        AppDatabase_Impl$a appDatabase_Impl$a = new AppDatabase_Impl$a(this, 59, "af048d25b4883d8a347dd58538827738", "94e36e9c0bfc9353da5431720d60a683");
        return appDatabase_Impl$a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public jj.a o1() {
        jj.a a9 = this.x0;
        if (a9 != null) {
            return this.x0;
        }
        synchronized (this) {
            try {
                a9 = this.x0;
                if (a9 != null) return this.x0;
                this.x0 = a9 = new j(this);
                return this.x0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public c p1() {
        c c9 = this.y0;
        if (c9 != null) {
            return this.y0;
        }
        synchronized (this) {
            try {
                c9 = this.y0;
                if (c9 != null) return this.y0;
                this.y0 = c9 = new l0(this);
                return this.y0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    protected InvalidationTracker q() {
        HashMap hashMap = new HashMap(0);
        HashMap hashMap2 = new HashMap(0);
        String[] stringArray = new String[]{"audio", "download_table", "video", "download_thread_info", "room_table", "permanent_msg", "download_subtitle_table", "msg", "consume_bean", "download_thread_range", "video_land_ad", "subtitle_language_map_table", "non_ad_plans", "local_mcc", "short_tv_play", "ShortTvFavoriteState", "video_detail_play", "music_liked", "place_list", "ugc_video_detail_play", "ugc_collection_video_group", "member_resolution", "home_preferences_interval_time", "playback_record_table"};
        InvalidationTracker invalidationTracker = new InvalidationTracker(this, hashMap, hashMap2, stringArray);
        return invalidationTracker;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public lj.n0 q1() {
        lj.n0 n02 = this.B0;
        if (n02 != null) {
            return this.B0;
        }
        synchronized (this) {
            try {
                n02 = this.B0;
                if (n02 != null) return this.B0;
                this.B0 = n02 = new r0(this);
                return this.B0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public mj.a r1() {
        mj.a a9 = this.N0;
        if (a9 != null) {
            return this.N0;
        }
        synchronized (this) {
            try {
                a9 = this.N0;
                if (a9 != null) return this.N0;
                this.N0 = a9 = new mj.d(this);
                return this.N0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public MemberResolutionDao s1() {
        MemberResolutionDao memberResolutionDao = this.M0;
        if (memberResolutionDao != null) {
            return this.M0;
        }
        synchronized (this) {
            try {
                memberResolutionDao = this.M0;
                if (memberResolutionDao != null) return this.M0;
                this.M0 = memberResolutionDao = new g(this);
                return this.M0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public oj.a t1() {
        oj.a a9 = this.I0;
        if (a9 != null) {
            return this.I0;
        }
        synchronized (this) {
            try {
                a9 = this.I0;
                if (a9 != null) return this.I0;
                this.I0 = a9 = new oj.h(this);
                return this.I0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PlaceDao u1() {
        PlaceDao placeDao = this.J0;
        if (placeDao != null) {
            return this.J0;
        }
        synchronized (this) {
            try {
                placeDao = this.J0;
                if (placeDao != null) return this.J0;
                this.J0 = placeDao = new com.transsion.baselib.db.place.d(this);
                return this.J0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public List v(Map arrayList) {
        arrayList = new ArrayList();
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PlaybackRecordDao v1() {
        PlaybackRecordDao playbackRecordDao = this.H0;
        if (playbackRecordDao != null) {
            return this.H0;
        }
        synchronized (this) {
            try {
                playbackRecordDao = this.H0;
                if (playbackRecordDao != null) return this.H0;
                this.H0 = playbackRecordDao = new h(this);
                return this.H0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public rj.a w1() {
        rj.a a9 = this.z0;
        if (a9 != null) {
            return this.z0;
        }
        synchronized (this) {
            try {
                a9 = this.z0;
                if (a9 != null) return this.z0;
                this.z0 = a9 = new e(this);
                return this.z0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ShortTVPlayDao x1() {
        ShortTVPlayDao shortTVPlayDao = this.D0;
        if (shortTVPlayDao != null) {
            return this.D0;
        }
        synchronized (this) {
            try {
                shortTVPlayDao = this.D0;
                if (shortTVPlayDao != null) return this.D0;
                this.D0 = shortTVPlayDao = new q(this);
                return this.D0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public IShortTvFavoriteStateDao y1() {
        IShortTvFavoriteStateDao iShortTvFavoriteStateDao = this.F0;
        if (iShortTvFavoriteStateDao != null) {
            return this.F0;
        }
        synchronized (this) {
            try {
                iShortTvFavoriteStateDao = this.F0;
                if (iShortTvFavoriteStateDao != null) return this.F0;
                this.F0 = iShortTvFavoriteStateDao = new d(this);
                return this.F0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public v0 z1() {
        v0 v02 = this.A0;
        if (v02 != null) {
            return this.A0;
        }
        synchronized (this) {
            try {
                v02 = this.A0;
                if (v02 != null) return this.A0;
                this.A0 = v02 = new c1(this);
                return this.A0;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }
}

