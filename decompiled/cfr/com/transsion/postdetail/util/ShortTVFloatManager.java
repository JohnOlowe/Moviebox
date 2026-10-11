/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1;
import com.transsion.postdetail.util.ShortTVFloatManager$saveHistoryInner$1;
import com.transsion.postdetail.util.i;
import com.transsion.postdetail.util.j;
import com.transsion.postdetail.util.k;
import com.transsion.postdetail.util.l;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lo.f;
import os.a;
import zg.c;

public final class ShortTVFloatManager
extends b {
    public static final ShortTVFloatManager b;
    private static final a c;
    private static final Lazy d;
    private static final Lazy e;

    static {
        Object object = new ShortTVFloatManager();
        b = object;
        c = (a)zg.c.e.a().h(a.class);
        object = new i();
        d = LazyKt.b((Function0)object);
        object = new j();
        e = LazyKt.b((Function0)object);
    }

    private ShortTVFloatManager() {
    }

    public static /* synthetic */ ShortTVPlayDao b() {
        return ShortTVFloatManager.x();
    }

    public static /* synthetic */ Unit c(px.a a9) {
        return ShortTVFloatManager.q(a9);
    }

    public static /* synthetic */ Unit d(px.a a9, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        return ShortTVFloatManager.s(a9, shortTvInfoEpisodeList);
    }

    public static /* synthetic */ g e() {
        return ShortTVFloatManager.i();
    }

    public static final /* synthetic */ g f(ShortTVFloatManager shortTVFloatManager) {
        return shortTVFloatManager.j();
    }

    public static final /* synthetic */ ShortTVPlayDao g(ShortTVFloatManager shortTVFloatManager) {
        return shortTVFloatManager.l();
    }

    public static final /* synthetic */ a h() {
        return c;
    }

    private static final g i() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g j() {
        return (g)d.getValue();
    }

    private final ShortTVPlayDao l() {
        return (ShortTVPlayDao)e.getValue();
    }

    private final void m(String string2, int n8, Function1 function1) {
        n0 n02 = o0.a(y0.b());
        ShortTVFloatManager$getShortTvEpisodeList$1 shortTVFloatManager$getShortTvEpisodeList$1 = new ShortTVFloatManager$getShortTvEpisodeList$1(n8, string2, function1, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTVFloatManager$getShortTvEpisodeList$1, 3, null);
    }

    private final void n(px.a a9, List object) {
        block10: {
            int n8;
            if (object == null) break block10;
            object = ((Iterable)object).iterator();
            while ((n8 = object.hasNext()) != 0) {
                String string2;
                Object object2;
                int n9;
                Object object3;
                boolean bl;
                int n10;
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                block11: {
                    block9: {
                        int n11;
                        object7 = (ShortTVItem)object.next();
                        object6 = ((Iterable)b.a()).iterator();
                        do {
                            bl = object6.hasNext();
                            object3 = null;
                            if (!bl) break block9;
                            object5 = object4 = object6.next();
                        } while ((n11 = (object5 = (js.k)object4) instanceof js.e) == 0 || (n10 = ((js.e)(object5 = (js.e)object5)).c()) != (n11 = ((ShortTVItem)object7).getEp()));
                        break block11;
                    }
                    bl = false;
                    object4 = null;
                }
                object4 = (js.k)object4;
                if (object4 != null && (n9 = object4 instanceof js.e) != 0) {
                    object6 = ((js.e)(object4 = (js.e)object4)).d();
                    if (object6 != null) {
                        object6 = ((ShortTVItem)object6).getId();
                    } else {
                        n9 = 0;
                        object6 = null;
                    }
                    if (object6 != null && (n10 = object6.length()) != 0) {
                        ((ShortTVItem)object7).setId((String)object6);
                    }
                    object2 = lg.a.a;
                    n9 = ((ShortTVItem)object7).getEp();
                    object5 = new StringBuilder();
                    ((StringBuilder)object5).append("handleNewData----\u8bbe\u7f6e\u64ad\u653e\u6570\u636e  ep:");
                    ((StringBuilder)object5).append(n9);
                    String string3 = ((StringBuilder)object5).toString();
                    int n12 = 4;
                    string2 = "VideoFloat";
                    a$a.f((a$a)object2, string2, string3, false, n12, null);
                    ((js.e)object4).h((ShortTVItem)object7);
                }
                if ((object6 = ((ShortTVItem)object7).toMediaSource()) == null) continue;
                object4 = a9.f();
                n10 = object4 instanceof f;
                if (n10 != 0) {
                    object3 = object4;
                    object3 = (f)object4;
                }
                if (object3 != null && (object4 = object3.a()) != null) {
                    object3 = ((e)object6).e();
                    bl = object4.containsKey(object3);
                } else {
                    bl = false;
                    object4 = null;
                }
                object3 = lg.a.a;
                n8 = ((ShortTVItem)object7).getEp();
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("addDataSource----updateShortTvInfoList  ep:");
                ((StringBuilder)object5).append(n8);
                object7 = ",inPlayerList:";
                ((StringBuilder)object5).append((String)object7);
                ((StringBuilder)object5).append(bl);
                object2 = ((StringBuilder)object5).toString();
                int n13 = 4;
                object5 = "VideoFloat";
                string2 = null;
                a$a.f((a$a)object3, (String)object5, (String)object2, false, n13, null);
                if (bl) continue;
                object7 = a9.f();
                object7.addDataSource((e)object6);
            }
        }
    }

    private static final Unit q(px.a object) {
        Integer n8;
        b.o();
        Intent intent = new Intent("android.intent.action.VIEW");
        Long l8 = null;
        String string2 = object != null ? ((px.a)object).r() : null;
        if (object != null) {
            int n9 = ((px.a)object).c();
            n8 = n9;
        } else {
            boolean bl = false;
            n8 = null;
        }
        if (object != null) {
            long l9 = ((px.a)object).n();
            l8 = l9;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("oneroom://com.community.oneroom?type=/shorts/detail&id=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append("&ep=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append("&ms=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append("&channel=video_float");
        object = Uri.parse(((StringBuilder)object).toString());
        intent.setData((Uri)object);
        intent.setFlags(0x10000000);
        ((Context)Utils.a()).startActivity(intent);
        return Unit.a;
    }

    private static final Unit s(px.a a9, ShortTvInfoEpisodeList object) {
        if (object != null) {
            ShortTVFloatManager shortTVFloatManager = b;
            object = ((ShortTvInfoEpisodeList)object).getItems();
            shortTVFloatManager.n(a9, (List)object);
        }
        return Unit.a;
    }

    private final void u(px.a a9, Function0 function0) {
        n0 n02 = o0.a(y0.b());
        ShortTVFloatManager$saveHistoryInner$1 shortTVFloatManager$saveHistoryInner$1 = new ShortTVFloatManager$saveHistoryInner$1(a9, function0, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTVFloatManager$saveHistoryInner$1, 3, null);
    }

    static /* synthetic */ void v(ShortTVFloatManager shortTVFloatManager, px.a a9, Function0 function0, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            function0 = null;
        }
        shortTVFloatManager.u(a9, function0);
    }

    private static final ShortTVPlayDao x() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).x1();
    }

    public final String k(String string2) {
        Intrinsics.h(string2, "subjectId");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SHORT_TV");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public void o() {
        this.a().clear();
    }

    public void p(px.a a9) {
        l l8 = new l(a9);
        this.u(a9, l8);
    }

    public boolean r(px.a object) {
        Integer n8;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        int n10;
        int n11;
        Object object5;
        int n12;
        ShortTVFloatManager shortTVFloatManager;
        boolean bl2;
        Object object6;
        block18: {
            int n13;
            block17: {
                object6 = this.a().iterator();
                bl2 = false;
                shortTVFloatManager = null;
                n12 = 0;
                object5 = null;
                while (true) {
                    n11 = object6.hasNext();
                    n10 = 0;
                    object4 = null;
                    if (n11 == 0) break;
                    object3 = (js.k)object6.next();
                    n13 = object3 instanceof js.e;
                    if (n13 != 0) {
                        object3 = (js.e)object3;
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    if (object3 != null) {
                        n11 = ((js.e)object3).c();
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
                    break block17;
                    break;
                }
                n12 = -1;
            }
            object6 = this.a();
            n9 = object6.size();
            object3 = null;
            for (n11 = 0; n11 < n9; ++n11) {
                boolean bl;
                object2 = (js.k)this.a().get(n11);
                if (n11 <= n12 || !(bl = object2 instanceof js.e)) {
                    continue;
                }
                break block18;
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
        Object object7 = object2;
        object7 = (js.e)object2;
        if (object7 != null) {
            n10 = ((js.e)object7).c();
            object4 = n10;
        }
        object7 = new StringBuilder();
        String string2 = "shorttv-----playNext, size:";
        ((StringBuilder)object7).append(string2);
        ((StringBuilder)object7).append(n12);
        ((StringBuilder)object7).append(", ep:");
        ((StringBuilder)object7).append(n8);
        ((StringBuilder)object7).append(" nextEp:");
        ((StringBuilder)object7).append(object4);
        object5 = ((StringBuilder)object7).toString();
        object4 = "VideoFloat";
        boolean bl = true;
        ((a$a)object6).c((String)object4, (String)object5, bl);
        if (object2 == null) {
            return false;
        }
        object6 = this.a();
        n9 = object6.size();
        if (n9 > (n11 += 5) && (bl2 = (object6 = (js.k)this.a().get(n11)) instanceof js.e) && (bl2 = js.l.b((js.e)(object6 = (js.e)object6))) && object != null) {
            shortTVFloatManager = b;
            object5 = ((px.a)object).r();
            n9 = ((js.e)object6).c();
            object3 = new k((px.a)object);
            shortTVFloatManager.m((String)object5, n9, (Function1)object3);
        }
        if (object != null) {
            object2 = (js.e)object2;
            n9 = ((js.e)object2).c();
            ((px.a)object).z(n9);
            long l8 = 0L;
            ((px.a)object).F(l8);
            object5 = ((px.a)object).f();
            object3 = ((js.e)object2).d();
            if (object3 == null || (object3 = ((ShortTVItem)object3).getId()) == null) {
                object3 = "";
            }
            object5.seekTo((String)object3, l8);
            object = ((px.a)object).f();
            object.play();
        }
        return bl;
    }

    public void t(px.a a9) {
        ShortTVFloatManager.v(this, a9, null, 2, null);
    }

    public void w(List collection) {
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

