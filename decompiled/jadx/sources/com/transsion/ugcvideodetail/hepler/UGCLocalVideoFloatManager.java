package com.transsion.ugcvideodetail.hepler;

import ak.k;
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
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.push.api.IPushProvider;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.p;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;
import px.a;

/* compiled from: source */
public final class UGCLocalVideoFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final UGCLocalVideoFloatManager f68422b = new UGCLocalVideoFloatManager();

    /* renamed from: c  reason: collision with root package name */
    private static Map f68423c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f68424d = LazyKt.b(new c());

    private UGCLocalVideoFloatManager() {
    }

    private final MediaItem d(DownloadBean downloadBean) {
        String ugcVideoName = downloadBean.getUgcVideoName();
        if (ugcVideoName == null) {
            ugcVideoName = downloadBean.getTitleName();
        }
        String str = ugcVideoName;
        String subjectId = downloadBean.getSubjectId();
        if (subjectId == null) {
            subjectId = "";
        }
        String str2 = subjectId;
        String cover = downloadBean.getCover();
        String ugcVideoId = downloadBean.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = downloadBean.getResourceId();
        }
        return new MediaItem(str, "", cover, (Long) null, (Long) null, (String) null, e(downloadBean), (Intent) null, str2, ugcVideoId, (Boolean) null, (String) null, (Boolean) null, (String) null, 15544, (DefaultConstructorMarker) null);
    }

    private final PendingIntent e(DownloadBean downloadBean) {
        Intent intent;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            intent = iPushProvider.a(a11);
            if (intent != null) {
                intent.addFlags(603979776);
                intent.setData(Uri.parse("oneroom://com.community.oneroom?type=" + "/ugc_video/local_detail" + UrlUtils.AND_MARK + "id" + UrlUtils.EQUAL_MARK + downloadBean.getUgcVideoId() + UrlUtils.AND_MARK + "resource_id" + UrlUtils.EQUAL_MARK + downloadBean.getResourceId() + UrlUtils.AND_MARK + "ugcCategory" + UrlUtils.EQUAL_MARK + downloadBean.getUgcVideoType() + UrlUtils.AND_MARK + "ops" + UrlUtils.EQUAL_MARK + downloadBean.getOps() + UrlUtils.AND_MARK + "extra_page_from" + UrlUtils.EQUAL_MARK + "media_notification"));
                return PendingIntent.getActivity(Utils.a(), 0, intent, f());
            }
        }
        intent = null;
        return PendingIntent.getActivity(Utils.a(), 0, intent, f());
    }

    private final int f() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao g() {
        return (UGCVideoDetailPlayDao) f68424d.getValue();
    }

    private final void k(a aVar, DownloadBean downloadBean) {
        String h11;
        String path;
        if (!downloadBean.isCompleted() || (path = downloadBean.getPath()) == null || path.length() == 0) {
            h11 = p.f71502a.a(Utils.a()).h(downloadBean);
        } else {
            h11 = downloadBean.getPath();
            Intrinsics.e(h11);
        }
        String str = h11;
        a.C0299a aVar2 = lg.a.f27369a;
        aVar2.c("VideoFloat", "local-----playNextWithLocalData, 开始播放, url:" + str, true);
        String path2 = downloadBean.getPath();
        if (path2 == null) {
            path2 = str;
        }
        e eVar = new e(String.valueOf(path2.hashCode()), str, 0, PlayMimeType.DEFAULT, d(downloadBean), 4, (DefaultConstructorMarker) null);
        aVar.y(downloadBean);
        aVar.z(downloadBean.getEp());
        aVar.H(downloadBean.getSe());
        aVar.G(downloadBean.getResourceId());
        aVar.F(0);
        aVar.f().reset();
        aVar.f().setDataSource(eVar);
        aVar.f().prepare();
        aVar.f().play();
    }

    private final void m(px.a aVar) {
        if (aVar != null) {
            String str = aVar.r() + "+" + aVar.q() + "+" + aVar.c();
            a.C0299a.f(lg.a.f27369a, "VideoFloat", "saveHistory--key:" + str + ", value:" + aVar.n(), false, 4, (Object) null);
            f68423c.put(str, Long.valueOf(aVar.n()));
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UGCLocalVideoFloatManager$saveHistoryInner$2(aVar, (Continuation<? super UGCLocalVideoFloatManager$saveHistoryInner$2>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao o() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    public void h() {
        a().clear();
    }

    public void i(px.a aVar) {
        DownloadBean b11;
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "openDetail--1", false, 4, (Object) null);
        m(aVar);
        if (aVar != null && (b11 = aVar.b()) != null) {
            k.p(TheRouter.c("/ugc_video/local_detail").K("id", b11.getUgcVideoId()).K("resource_id", b11.getResourceId()).K("ugcCategory", b11.getUgcVideoType()).K("ops", b11.getOps()));
        }
    }

    public boolean j(px.a aVar) {
        DownloadBean b11;
        List<DownloadBean> seriesList;
        int i11;
        String path;
        String str;
        if (aVar == null || (b11 = aVar.b()) == null || (seriesList = b11.getSeriesList()) == null || seriesList.isEmpty()) {
            return false;
        }
        DownloadBean b12 = aVar.b();
        Iterator<DownloadBean> it = seriesList.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            DownloadBean next = it.next();
            String ugcVideoId = next.getUgcVideoId();
            String str2 = null;
            if (b12 != null) {
                str = b12.getUgcVideoId();
            } else {
                str = null;
            }
            if (Intrinsics.c(ugcVideoId, str)) {
                break;
            }
            String resourceId = next.getResourceId();
            if (b12 != null) {
                str2 = b12.getResourceId();
            }
            if (Intrinsics.c(resourceId, str2)) {
                break;
            }
            i12++;
        }
        if (i12 < 0 || (i11 = i12 + 1) >= seriesList.size()) {
            lg.a.f27369a.c("VideoFloat", "local-----playNext, 没有下一集", true);
            return false;
        }
        DownloadBean downloadBean = seriesList.get(i11);
        if (!downloadBean.isCompleted() || !((path = downloadBean.getPath()) == null || path.length() == 0)) {
            lg.a.f27369a.c("VideoFloat", "local-----playNext, name:" + downloadBean.getUgcVideoName() + ",nextEp:" + downloadBean.getEp(), true);
            k(aVar, downloadBean);
            return true;
        }
        lg.a.f27369a.c("VideoFloat", "local-----playNext, 下一集文件不存在，无法播放", true);
        return false;
    }

    public void l(px.a aVar) {
        m(aVar);
    }

    public void n(List list) {
        Intrinsics.h(list, "list");
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        a.C0299a.f(aVar, "VideoFloat", "stream-----setPlayList:" + size, false, 4, (Object) null);
        a().clear();
        a().addAll(list);
    }
}
