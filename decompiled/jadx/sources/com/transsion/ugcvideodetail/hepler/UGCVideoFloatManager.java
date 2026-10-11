package com.transsion.ugcvideodetail.hepler;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import ao.e;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.videofloat.manager.b;
import go.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;
import zg.c;

/* compiled from: source */
public final class UGCVideoFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final UGCVideoFloatManager f68425b = new UGCVideoFloatManager();

    /* renamed from: c  reason: collision with root package name */
    private static Map f68426c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f68427d = LazyKt.b(new i());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f68428e = LazyKt.b(new j());

    private UGCVideoFloatManager() {
    }

    private final MediaItem g(a aVar, UGCVideoPlayInfo uGCVideoPlayInfo) {
        String str;
        String str2;
        String str3 = null;
        if (aVar != null) {
            str = aVar.t();
        } else {
            str = null;
        }
        if (aVar != null) {
            str2 = aVar.o();
        } else {
            str2 = null;
        }
        if (aVar != null) {
            str3 = aVar.c();
        }
        return new MediaItem(str, "", str3, (Long) null, (Long) null, (String) null, h(aVar, uGCVideoPlayInfo), (Intent) null, str2, uGCVideoPlayInfo.getUgcVideoId(), (Boolean) null, (String) null, (Boolean) null, (String) null, 15544, (DefaultConstructorMarker) null);
    }

    private final PendingIntent h(a aVar, UGCVideoPlayInfo uGCVideoPlayInfo) {
        String str;
        String str2;
        String str3;
        UGCVideo u11;
        UGCVideo u12;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/ugc_video/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_resource_id");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(uGCVideoPlayInfo.getUgcVideoId());
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("ugc_video_type");
        sb2.append(UrlUtils.EQUAL_MARK);
        Intent intent = null;
        if (aVar == null || (u12 = aVar.u()) == null) {
            str = null;
        } else {
            str = u12.getCategory();
        }
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("id");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar == null || (u11 = aVar.u()) == null) {
            str2 = null;
        } else {
            str2 = u11.getUgcVideoId();
        }
        sb2.append(str2);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("ops");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str3 = aVar.q();
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append("media_notification");
        sb2.append(UrlUtils.AND_MARK);
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            Intent a12 = iPushProvider.a(a11);
            if (a12 != null) {
                a12.addFlags(603979776);
                a12.setData(Uri.parse(sb2.toString()));
                intent = a12;
            }
        }
        return PendingIntent.getActivity(Utils.a(), 0, intent, j());
    }

    private final int j() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final void k(String str, Function1 function1) {
        if (str == null || str.length() == 0) {
            function1.invoke((Object) null);
        } else {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoFloatManager$getPlayInfo$1(str, function1, (Continuation<? super UGCVideoFloatManager$getPlayInfo$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final rv.a l() {
        return (rv.a) f68428e.getValue();
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao m() {
        return (UGCVideoDetailPlayDao) f68427d.getValue();
    }

    private final void n(px.a aVar, a aVar2, UGCVideoPlayInfo uGCVideoPlayInfo) {
        LinkedHashMap linkedHashMap;
        px.a aVar3 = aVar;
        UGCVideoPlayStream uGCVideoPlayStream = (UGCVideoPlayStream) CollectionsKt.k0(uGCVideoPlayInfo.getResources());
        if (uGCVideoPlayStream != null) {
            if (uGCVideoPlayStream.getSignCookie().length() > 0) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("cookie", uGCVideoPlayStream.getSignCookie());
            } else {
                linkedHashMap = null;
            }
            a.C0299a aVar4 = lg.a.f27369a;
            String ugcVideoId = uGCVideoPlayInfo.getUgcVideoId();
            aVar4.c("VideoFloat", "stream-----getPlayInfoSuccess,开始播放, se:" + ugcVideoId, true);
            e eVar = new e(String.valueOf(uGCVideoPlayStream.getUrl().hashCode()), uGCVideoPlayStream.getUrl(), 0, i(uGCVideoPlayStream.getFormat()), g(aVar2, uGCVideoPlayInfo), 4, (DefaultConstructorMarker) null);
            eVar.q(linkedHashMap);
            UGCVideo v11 = aVar.v();
            if (v11 != null) {
                v11.setUgcVideoId(uGCVideoPlayInfo.getUgcVideoId());
            }
            aVar3.K(uGCVideoPlayStream.getIdType());
            aVar3.F(0);
            aVar.f().reset();
            aVar.f().setDataSource(eVar);
            aVar.f().prepare();
            aVar.f().play();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r(go.a aVar, px.a aVar2, go.a aVar3, UGCVideoPlayInfo uGCVideoPlayInfo) {
        if (uGCVideoPlayInfo == null) {
            a.C0299a aVar4 = lg.a.f27369a;
            int l11 = aVar.l();
            int e11 = aVar.e();
            aVar4.c("VideoFloat", "ugc-----playNext,nextSe:" + l11 + ",nextEp:" + e11 + " 下一集数据为空，无法播放", true);
            return Unit.f74408a;
        }
        f68425b.n(aVar2, aVar3, uGCVideoPlayInfo);
        return Unit.f74408a;
    }

    private final void t(px.a aVar) {
        if (aVar != null) {
            String str = aVar.r() + "+" + aVar.q() + "+" + aVar.c();
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "saveHistory--key:" + str + ", value:" + aVar.n(), false, 4, (Object) null);
            f68426c.put(str, Long.valueOf(aVar.n()));
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UGCVideoFloatManager$saveHistoryInner$2(aVar, (Continuation<? super UGCVideoFloatManager$saveHistoryInner$2>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final rv.a v() {
        return (rv.a) c.f2522e.a().h(rv.a.class);
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao w() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    public final PlayMimeType i(String str) {
        Intrinsics.h(str, "format");
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.g(upperCase, "toUpperCase(...)");
        if (Intrinsics.c(upperCase, "DASH")) {
            return PlayMimeType.DASH;
        }
        if (Intrinsics.c(upperCase, "HLS")) {
            return PlayMimeType.HLS;
        }
        return PlayMimeType.DEFAULT;
    }

    public void o() {
        a().clear();
    }

    public void p(px.a aVar) {
        UGCVideo v11;
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "openDetail--1", false, 4, (Object) null);
        t(aVar);
        if (aVar != null && (v11 = aVar.v()) != null) {
            pv.b.b(v11, (Function1) null, 1, (Object) null);
        }
    }

    public boolean q(px.a aVar) {
        String str;
        Object obj;
        Iterator it = a().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            go.a aVar2 = (go.a) it.next();
            if (aVar != null && aVar2.e() == aVar.c()) {
                break;
            }
            i11++;
        }
        Iterator it2 = a().iterator();
        while (true) {
            str = null;
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            go.a aVar3 = (go.a) obj;
            if (aVar != null && aVar3.e() == aVar.c()) {
                break;
            }
        }
        go.a aVar4 = (go.a) obj;
        int i12 = i11 + 1;
        if (i12 >= a().size()) {
            return false;
        }
        go.a aVar5 = (go.a) a().get(i12);
        lg.a.f27369a.c("VideoFloat", "ugc-----playNext, name:" + aVar5.p() + ",nextSe:" + aVar5.l() + ",nextEp:" + aVar5.e(), true);
        if (aVar == null) {
            return false;
        }
        UGCVideo v11 = aVar.v();
        if (v11 != null) {
            str = v11.getUgcVideoId();
        }
        k(str, new k(aVar5, aVar, aVar4));
        return true;
    }

    public void s(px.a aVar) {
        t(aVar);
    }

    public void u(List list) {
        Intrinsics.h(list, "list");
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.f(aVar, "VideoFloat", "stream-----setPlayList:" + size, false, 4, (Object) null);
        a().clear();
        a().addAll(list);
    }
}
