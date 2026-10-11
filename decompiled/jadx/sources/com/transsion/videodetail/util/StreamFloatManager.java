package com.transsion.videodetail.util;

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
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.push.api.IPushProvider;
import com.transsion.videodetail.bean.VideoDetailStream;
import com.transsion.videodetail.bean.VideoDetailStreamList;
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
public final class StreamFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final StreamFloatManager f69980b = new StreamFloatManager();

    /* renamed from: c  reason: collision with root package name */
    private static Map f69981c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f69982d = LazyKt.b(new a());

    /* renamed from: e  reason: collision with root package name */
    private static final Lazy f69983e = LazyKt.b(new b());

    private StreamFloatManager() {
    }

    private final MediaItem h(a aVar, VideoDetailStream videoDetailStream, int i11, int i12) {
        String str;
        String str2;
        a aVar2 = aVar;
        String str3 = null;
        if (aVar2 != null) {
            str = aVar.t();
        } else {
            str = null;
        }
        if (aVar2 != null) {
            str2 = aVar.o();
        } else {
            str2 = null;
        }
        if (aVar2 != null) {
            str3 = aVar.c();
        }
        return new MediaItem(str, "", str3, (Long) null, (Long) null, (String) null, i(aVar2, videoDetailStream.getId(), i11, i12), (Intent) null, str2, videoDetailStream.getId(), (Boolean) null, (String) null, (Boolean) null, (String) null, 15544, (DefaultConstructorMarker) null);
    }

    private final PendingIntent i(a aVar, String str, int i11, int i12) {
        Integer num;
        String str2;
        String str3;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/playvideo/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_resource_id");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("subject_type");
        sb2.append(UrlUtils.EQUAL_MARK);
        Intent intent = null;
        if (aVar != null) {
            num = aVar.r();
        } else {
            num = null;
        }
        sb2.append(num);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("season");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(i11);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("episode");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(i12);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("id");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str2 = aVar.o();
        } else {
            str2 = null;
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
        return PendingIntent.getActivity(Utils.a(), 0, intent, k());
    }

    private final PlayMimeType j(String str) {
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

    private final int k() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final void l(String str, int i11, int i12, Function1 function1) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new StreamFloatManager$getPlayInfo$1(str, i11, i12, function1, (Continuation<? super StreamFloatManager$getPlayInfo$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final com.transsion.videodetail.b m() {
        return (com.transsion.videodetail.b) f69983e.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao n() {
        return (VideoDetailPlayDao) f69982d.getValue();
    }

    private final void o(px.a aVar, a aVar2, int i11, int i12, VideoDetailStreamList videoDetailStreamList) {
        Object obj;
        px.a aVar3 = aVar;
        int i13 = i11;
        int i14 = i12;
        VideoDetailStream videoDetailStream = (VideoDetailStream) CollectionsKt.k0(videoDetailStreamList.getStreams());
        if (videoDetailStream != null) {
            LinkedHashMap linkedHashMap = null;
            if (Intrinsics.c(videoDetailStream.getFormat(), "DEFAULT") || (Intrinsics.c(videoDetailStream.getFormat(), "HLS") && videoDetailStreamList.getStreams().size() > 1)) {
                Iterator it = videoDetailStreamList.getStreams().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.c(((VideoDetailStream) obj).getResolutions(), aVar.o())) {
                        break;
                    }
                }
                VideoDetailStream videoDetailStream2 = (VideoDetailStream) obj;
                if (videoDetailStream2 != null) {
                    videoDetailStream = videoDetailStream2;
                }
            }
            if (videoDetailStream.getSignCookie().length() > 0) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("cookie", videoDetailStream.getSignCookie());
            }
            lg.a.f27369a.c("VideoFloat", "stream-----getPlayInfoSuccess,开始播放, se:" + i13 + ",ep:" + i14, true);
            e eVar = new e(String.valueOf(videoDetailStream.getUrl().hashCode()), videoDetailStream.getUrl(), 0, j(videoDetailStream.getFormat()), h(aVar2, videoDetailStream, i13, i14), 4, (DefaultConstructorMarker) null);
            eVar.q(linkedHashMap);
            aVar3.z(i14);
            aVar3.H(i13);
            aVar3.F(0);
            aVar.f().reset();
            aVar.f().setDataSource(eVar);
            aVar.f().prepare();
            aVar.f().play();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit s(a aVar, px.a aVar2, a aVar3, VideoDetailStreamList videoDetailStreamList) {
        if (videoDetailStreamList == null) {
            a.C0299a aVar4 = lg.a.f27369a;
            int l11 = aVar.l();
            int e11 = aVar.e();
            aVar4.c("VideoFloat", "stream-----playNext,nextSe:" + l11 + ",nextEp:" + e11 + " 下一集数据为空，无法播放", true);
            return Unit.f74408a;
        }
        f69980b.o(aVar2, aVar3, aVar.l(), aVar.e(), videoDetailStreamList);
        return Unit.f74408a;
    }

    private final void u(px.a aVar) {
        if (aVar != null) {
            String str = aVar.r() + "+" + aVar.q() + "+" + aVar.c();
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "saveHistory--key:" + str + ", value:" + aVar.n(), false, 4, (Object) null);
            f69981c.put(str, Long.valueOf(aVar.n()));
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new StreamFloatManager$saveHistoryInner$2(aVar, (Continuation<? super StreamFloatManager$saveHistoryInner$2>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.videodetail.b w() {
        return (com.transsion.videodetail.b) c.f2522e.a().h(com.transsion.videodetail.b.class);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao x() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public final Long g(String str) {
        Intrinsics.h(str, "key");
        return (Long) f69981c.remove(str);
    }

    public void p() {
        a().clear();
    }

    public void q(px.a aVar) {
        String str;
        int i11;
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "VideoFloat", "openDetail--1", false, 4, (Object) null);
        u(aVar);
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=/playvideo/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("id");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str = aVar.r();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("season");
        sb2.append(UrlUtils.EQUAL_MARK);
        int i12 = 0;
        if (aVar != null) {
            i11 = aVar.q();
        } else {
            i11 = 0;
        }
        sb2.append(i11);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("episode");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            i12 = aVar.c();
        }
        sb2.append(i12);
        sb2.append(UrlUtils.AND_MARK);
        a.C0299a.f(aVar2, "VideoFloat", "openDetail--end", false, 4, (Object) null);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(sb2.toString()));
        intent.setFlags(ASTNode.DEOP);
        Utils.a().startActivity(intent);
    }

    public boolean r(px.a aVar) {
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
        lg.a.f27369a.c("VideoFloat", "stream-----playNext, name:" + aVar5.p() + ",nextSe:" + aVar5.l() + ",nextEp:" + aVar5.e(), true);
        if (aVar == null) {
            return false;
        }
        l(aVar.r(), aVar5.l(), aVar5.e(), new c(aVar5, aVar, aVar4));
        return true;
    }

    public void t(px.a aVar) {
        u(aVar);
    }

    public void v(List list) {
        Intrinsics.h(list, "list");
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.f(aVar, "VideoFloat", "stream-----setPlayList:" + size, false, 4, (Object) null);
        a().clear();
        a().addAll(list);
    }
}
