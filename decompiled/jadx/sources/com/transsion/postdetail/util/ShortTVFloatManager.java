package com.transsion.postdetail.util;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import java.util.Iterator;
import java.util.List;
import js.e;
import js.k;
import js.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;
import os.a;
import zg.c;

/* compiled from: source */
public final class ShortTVFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final ShortTVFloatManager f59037b = new ShortTVFloatManager();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final a f59038c = ((a) c.f2522e.a().h(a.class));

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f59039d = LazyKt.b(new i());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f59040e = LazyKt.b(new j());

    private ShortTVFloatManager() {
    }

    /* access modifiers changed from: private */
    public static final g i() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final g j() {
        return (g) f59039d.getValue();
    }

    /* access modifiers changed from: private */
    public final ShortTVPlayDao l() {
        return (ShortTVPlayDao) f59040e.getValue();
    }

    private final void m(String str, int i11, Function1 function1) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTVFloatManager$getShortTvEpisodeList$1(i11, str, function1, (Continuation<? super ShortTVFloatManager$getShortTvEpisodeList$1>) null), 3, (Object) null);
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [com.transsion.player.orplayer.g] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n(px.a r12, java.util.List r13) {
        /*
            r11 = this;
            if (r13 == 0) goto L_0x00d9
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L_0x0008:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L_0x00d9
            java.lang.Object r0 = r13.next()
            com.transsion.shorttv.bean.ShortTVItem r0 = (com.transsion.shorttv.bean.ShortTVItem) r0
            com.transsion.postdetail.util.ShortTVFloatManager r1 = f59037b
            java.util.List r1 = r1.a()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0020:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x003f
            java.lang.Object r2 = r1.next()
            r4 = r2
            js.k r4 = (js.k) r4
            boolean r5 = r4 instanceof js.e
            if (r5 == 0) goto L_0x0020
            js.e r4 = (js.e) r4
            int r4 = r4.c()
            int r5 = r0.getEp()
            if (r4 != r5) goto L_0x0020
            goto L_0x0040
        L_0x003f:
            r2 = r3
        L_0x0040:
            js.k r2 = (js.k) r2
            if (r2 == 0) goto L_0x0084
            boolean r1 = r2 instanceof js.e
            if (r1 == 0) goto L_0x0084
            js.e r2 = (js.e) r2
            com.transsion.shorttv.bean.ShortTVItem r1 = r2.d()
            if (r1 == 0) goto L_0x0055
            java.lang.String r1 = r1.getId()
            goto L_0x0056
        L_0x0055:
            r1 = r3
        L_0x0056:
            if (r1 == 0) goto L_0x0062
            int r4 = r1.length()
            if (r4 != 0) goto L_0x005f
            goto L_0x0062
        L_0x005f:
            r0.setId(r1)
        L_0x0062:
            lg.a$a r5 = lg.a.f27369a
            int r1 = r0.getEp()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "handleNewData----设置播放数据  ep:"
            r4.append(r6)
            r4.append(r1)
            java.lang.String r7 = r4.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "VideoFloat"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            r2.h(r0)
        L_0x0084:
            ao.e r1 = r0.toMediaSource()
            if (r1 == 0) goto L_0x0008
            com.transsion.player.orplayer.g r2 = r12.f()
            boolean r4 = r2 instanceof lo.f
            if (r4 == 0) goto L_0x0095
            r3 = r2
            lo.f r3 = (lo.f) r3
        L_0x0095:
            if (r3 == 0) goto L_0x00a6
            java.util.Map r2 = r3.a()
            if (r2 == 0) goto L_0x00a6
            java.lang.String r3 = r1.e()
            boolean r2 = r2.containsKey(r3)
            goto L_0x00a7
        L_0x00a6:
            r2 = 0
        L_0x00a7:
            lg.a$a r3 = lg.a.f27369a
            int r0 = r0.getEp()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "addDataSource----updateShortTvInfoList  ep:"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = ",inPlayerList:"
            r4.append(r0)
            r4.append(r2)
            java.lang.String r5 = r4.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "VideoFloat"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            if (r2 != 0) goto L_0x0008
            com.transsion.player.orplayer.g r0 = r12.f()
            r0.addDataSource(r1)
            goto L_0x0008
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.ShortTVFloatManager.n(px.a, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public static final Unit q(px.a aVar) {
        String str;
        Integer num;
        f59037b.o();
        Intent intent = new Intent("android.intent.action.VIEW");
        Long l11 = null;
        if (aVar != null) {
            str = aVar.r();
        } else {
            str = null;
        }
        if (aVar != null) {
            num = Integer.valueOf(aVar.c());
        } else {
            num = null;
        }
        if (aVar != null) {
            l11 = Long.valueOf(aVar.n());
        }
        intent.setData(Uri.parse("oneroom://com.community.oneroom?type=/shorts/detail&id=" + str + "&ep=" + num + "&ms=" + l11 + "&channel=video_float"));
        intent.setFlags(ASTNode.DEOP);
        Utils.a().startActivity(intent);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s(px.a aVar, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        if (shortTvInfoEpisodeList != null) {
            f59037b.n(aVar, shortTvInfoEpisodeList.getItems());
        }
        return Unit.f74408a;
    }

    private final void u(px.a aVar, Function0 function0) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ShortTVFloatManager$saveHistoryInner$1(aVar, function0, (Continuation<? super ShortTVFloatManager$saveHistoryInner$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void v(ShortTVFloatManager shortTVFloatManager, px.a aVar, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        shortTVFloatManager.u(aVar, function0);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao x() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).x1();
    }

    public final String k(String str) {
        Intrinsics.h(str, "subjectId");
        return "SHORT_TV" + str;
    }

    public void o() {
        a().clear();
    }

    public void p(px.a aVar) {
        u(aVar, new l(aVar));
    }

    public boolean r(px.a aVar) {
        Integer num;
        k kVar;
        Integer num2;
        String str;
        e eVar;
        Integer num3;
        Integer num4;
        Iterator it = a().iterator();
        int i11 = 0;
        while (true) {
            num = null;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            k kVar2 = (k) it.next();
            if (kVar2 instanceof e) {
                eVar = (e) kVar2;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                num3 = Integer.valueOf(eVar.c());
            } else {
                num3 = null;
            }
            if (aVar != null) {
                num4 = Integer.valueOf(aVar.c());
            } else {
                num4 = null;
            }
            if (Intrinsics.c(num3, num4)) {
                break;
            }
            i11++;
        }
        int size = a().size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = 0;
                kVar = null;
                break;
            }
            kVar = (k) a().get(i12);
            if (i12 > i11 && (kVar instanceof e)) {
                break;
            }
            i12++;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        int size2 = a().size();
        if (aVar != null) {
            num2 = Integer.valueOf(aVar.c());
        } else {
            num2 = null;
        }
        e eVar2 = (e) kVar;
        if (eVar2 != null) {
            num = Integer.valueOf(eVar2.c());
        }
        aVar2.c("VideoFloat", "shorttv-----playNext, size:" + size2 + ", ep:" + num2 + " nextEp:" + num, true);
        if (kVar == null) {
            return false;
        }
        int i13 = i12 + 5;
        if (a().size() > i13) {
            k kVar3 = (k) a().get(i13);
            if (kVar3 instanceof e) {
                e eVar3 = (e) kVar3;
                if (l.b(eVar3) && aVar != null) {
                    f59037b.m(aVar.r(), eVar3.c(), new k(aVar));
                }
            }
        }
        if (aVar != null) {
            e eVar4 = (e) kVar;
            aVar.z(eVar4.c());
            aVar.F(0);
            com.transsion.player.orplayer.g f11 = aVar.f();
            ShortTVItem d11 = eVar4.d();
            if (d11 == null || (str = d11.getId()) == null) {
                str = "";
            }
            f11.seekTo(str, 0);
            aVar.f().play();
        }
        return true;
    }

    public void t(px.a aVar) {
        v(this, aVar, (Function0) null, 2, (Object) null);
    }

    public void w(List list) {
        Intrinsics.h(list, "list");
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.f(aVar, "VideoFloat", "shorttv-----setPlayList:" + size, false, 4, (Object) null);
        a().clear();
        a().addAll(list);
    }
}
