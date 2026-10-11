/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.postdetail.util.UGCShortTVFloatManager$saveHistoryInner$1;
import com.transsion.postdetail.util.p;
import com.transsion.postdetail.util.q;
import com.transsion.postdetail.util.r;
import com.transsion.postdetail.util.s;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p$a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import os.a;
import pv.b;
import zg.c;

public final class UGCShortTVFloatManager
extends com.transsion.videofloat.manager.b {
    public static final UGCShortTVFloatManager b;
    private static final a c;
    private static final Lazy d;
    private static final Lazy e;
    private static final Lazy f;

    static {
        Object object = new UGCShortTVFloatManager();
        b = object;
        c = (a)zg.c.e.a().h(a.class);
        object = new p();
        d = LazyKt.b((Function0)object);
        object = new q();
        e = LazyKt.b((Function0)object);
        object = new r();
        f = LazyKt.b((Function0)object);
    }

    private UGCShortTVFloatManager() {
    }

    public static /* synthetic */ UGCVideoDetailPlayDao b() {
        return UGCShortTVFloatManager.s();
    }

    public static /* synthetic */ g c() {
        return UGCShortTVFloatManager.g();
    }

    public static /* synthetic */ ShortTVPlayDao d() {
        return UGCShortTVFloatManager.r();
    }

    public static /* synthetic */ Unit e(px.a a9) {
        return UGCShortTVFloatManager.l(a9);
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao f(UGCShortTVFloatManager uGCShortTVFloatManager) {
        return uGCShortTVFloatManager.i();
    }

    private static final g g() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final UGCVideoDetailPlayDao i() {
        return (UGCVideoDetailPlayDao)e.getValue();
    }

    private static final Unit l(px.a object) {
        UGCShortTVFloatManager uGCShortTVFloatManager = b;
        uGCShortTVFloatManager.j();
        if (object != null && (object = ((px.a)object).v()) != null) {
            int n8 = 1;
            pv.b.b((UGCVideo)object, null, n8, null);
        }
        return Unit.a;
    }

    private final void o(px.a a9, Function0 function0) {
        n0 n02 = o0.a(y0.b());
        UGCShortTVFloatManager$saveHistoryInner$1 uGCShortTVFloatManager$saveHistoryInner$1 = new UGCShortTVFloatManager$saveHistoryInner$1(a9, function0, null);
        i.d(n02, null, null, uGCShortTVFloatManager$saveHistoryInner$1, 3, null);
    }

    static /* synthetic */ void p(UGCShortTVFloatManager uGCShortTVFloatManager, px.a a9, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function0 = null;
        }
        uGCShortTVFloatManager.o(a9, function0);
    }

    private static final ShortTVPlayDao r() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).x1();
    }

    private static final UGCVideoDetailPlayDao s() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public final String h(String string2) {
        Intrinsics.h(string2, "ugcVideoId");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SHORT_TV");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public void j() {
        this.a().clear();
    }

    public void k(px.a a9) {
        s s8 = new s(a9);
        this.o(a9, s8);
    }

    public boolean m(px.a object) {
        Integer n8;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        int n10;
        int n11;
        Object object5;
        int n12;
        boolean bl2;
        Object object6;
        block17: {
            int n13;
            block16: {
                object6 = this.a().iterator();
                bl2 = false;
                n12 = 0;
                object5 = null;
                while (true) {
                    n11 = object6.hasNext();
                    n10 = 0;
                    object4 = null;
                    if (n11 == 0) break;
                    object3 = (ShorttvModel$UGCVideo)object6.next();
                    n13 = object3 instanceof ShorttvModel$UGCVideo;
                    if (n13 == 0) {
                        n11 = 0;
                        object3 = null;
                    }
                    if (object3 != null) {
                        n11 = ((ShorttvModel$UGCVideo)object3).getEp();
                        object3 = n11;
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    if (object != null) {
                        n13 = ((px.a)object).c();
                        object2 = n13;
                    } else {
                        n13 = 0;
                        object2 = null;
                    }
                    n11 = Intrinsics.c(object3, object2) ? 1 : 0;
                    if (n11 == 0) {
                        ++n12;
                        continue;
                    }
                    break block16;
                    break;
                }
                n12 = -1;
            }
            object6 = this.a();
            n9 = object6.size();
            object3 = null;
            for (n11 = 0; n11 < n9; ++n11) {
                boolean bl;
                object2 = (ShorttvModel$UGCVideo)this.a().get(n11);
                if (n11 <= n12 || !(bl = object2 instanceof ShorttvModel$UGCVideo)) {
                    continue;
                }
                break block17;
            }
            n11 = 0;
            object3 = null;
            n13 = 0;
            object2 = null;
        }
        object6 = lg.a.a;
        object5 = this.a();
        n12 = object5.size();
        if (object != null) {
            int n13 = ((px.a)object).c();
            n8 = n13;
        } else {
            boolean bl = false;
            n8 = null;
        }
        if (object2 != null) {
            n10 = ((ShorttvModel$UGCVideo)object2).getEp();
            object4 = n10;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "shorttv-----playNext, size:";
        stringBuilder.append(string2);
        stringBuilder.append(n12);
        stringBuilder.append(", ep:");
        stringBuilder.append(n8);
        stringBuilder.append(" nextEp:");
        stringBuilder.append(object4);
        object5 = stringBuilder.toString();
        object4 = "VideoFloat";
        boolean bl = true;
        ((a$a)object6).c((String)object4, (String)object5, bl);
        if (object2 == null) {
            return false;
        }
        object6 = this.a();
        n9 = object6.size();
        if (n9 > (n11 += 5) && (bl2 = (object6 = (ShorttvModel$UGCVideo)this.a().get(n11)) instanceof ShorttvModel$UGCVideo)) {
            ((ShorttvModel$UGCVideo)object6).isDataNotComplete();
        }
        if (object != null) {
            n9 = ((ShorttvModel$UGCVideo)object2).getEp();
            ((px.a)object).z(n9);
            long l8 = 0L;
            ((px.a)object).F(l8);
            object5 = ((px.a)object).f();
            object3 = ((ShorttvModel$UGCVideo)object2).getPlayUrl();
            if (object3 == null) {
                object3 = "";
            }
            object5.seekTo((String)object3, l8);
            object = ((px.a)object).f();
            object.play();
        }
        return bl;
    }

    public void n(px.a a9) {
        UGCShortTVFloatManager.p(this, a9, null, 2, null);
    }

    public void q(List collection) {
        Intrinsics.h(collection, "list");
        a$a a$a = lg.a.a;
        int n8 = collection.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("shorttv-----setPlayList:");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "VideoFloat", string2, false, 4, null);
        this.a().clear();
        List list2 = this.a();
        collection = collection;
        list2.addAll(collection);
    }
}

