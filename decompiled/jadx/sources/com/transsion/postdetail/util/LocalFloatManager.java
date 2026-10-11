package com.transsion.postdetail.util;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.push.api.IPushProvider;
import com.transsion.videofloat.manager.b;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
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
public final class LocalFloatManager extends b {

    /* renamed from: b  reason: collision with root package name */
    public static final LocalFloatManager f59030b = new LocalFloatManager();

    private LocalFloatManager() {
    }

    private final DownloadBean c(a aVar) {
        Object obj;
        String p11;
        String str;
        Iterator it = a().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String resourceId = ((DownloadBean) obj).getResourceId();
            if (aVar != null) {
                str = aVar.p();
            } else {
                str = null;
            }
            if (Intrinsics.c(resourceId, str)) {
                break;
            }
        }
        DownloadBean downloadBean = (DownloadBean) obj;
        if (downloadBean != null) {
            return downloadBean;
        }
        if (aVar == null || (p11 = aVar.p()) == null) {
            return null;
        }
        return DownloadEsHelper.f2194m.a().q(p11);
    }

    private final StringBuilder d(DownloadBean downloadBean) {
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/video/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_resource_id");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(downloadBean.getResourceId());
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_local_path");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(downloadBean.getPath());
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_url");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(downloadBean.getUrl());
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("channel=video_float&");
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append("media_notification");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_completed");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(downloadBean.isCompleted());
        Intrinsics.g(sb2, "append(...)");
        return sb2;
    }

    private final MediaItem e(DownloadBean downloadBean) {
        String titleName = downloadBean.getTitleName();
        String subjectId = downloadBean.getSubjectId();
        return new MediaItem(titleName, "", downloadBean.getCover(), (Long) null, (Long) null, (String) null, f(downloadBean), (Intent) null, subjectId, downloadBean.getResourceId(), Boolean.FALSE, (String) null, (Boolean) null, (String) null, 14520, (DefaultConstructorMarker) null);
    }

    private final PendingIntent f(DownloadBean downloadBean) {
        Intent intent;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        StringBuilder d11 = d(downloadBean);
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            intent = iPushProvider.a(a11);
            if (intent != null) {
                intent.addFlags(603979776);
                intent.setData(Uri.parse(d11.toString()));
                return PendingIntent.getActivity(Utils.a(), 0, intent, g());
            }
        }
        intent = null;
        return PendingIntent.getActivity(Utils.a(), 0, intent, g());
    }

    private final int g() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    /* access modifiers changed from: private */
    public static final Unit k(a aVar) {
        LocalFloatManager localFloatManager = f59030b;
        DownloadBean c11 = localFloatManager.c(aVar);
        if (c11 != null) {
            localFloatManager.i();
            StringBuilder d11 = localFloatManager.d(c11);
            a.C0299a aVar2 = lg.a.f27369a;
            String simpleName = localFloatManager.getClass().getSimpleName();
            aVar2.i("VideoFloat", simpleName + " open page deeplink:" + d11, true);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(d11.toString()));
            intent.setFlags(ASTNode.DEOP);
            Utils.a().startActivity(intent);
        } else {
            a.C0299a aVar3 = lg.a.f27369a;
            String simpleName2 = localFloatManager.getClass().getSimpleName();
            a.C0299a.l(aVar3, "video_float", simpleName2 + " getCurPlayingBean null", false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void n(px.a aVar, Function0 function0) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalFloatManager$saveHistoryInner$1(aVar, function0, (Continuation<? super LocalFloatManager$saveHistoryInner$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void o(LocalFloatManager localFloatManager, px.a aVar, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        localFloatManager.n(aVar, function0);
    }

    public final String h(String str) {
        Intrinsics.h(str, "tag");
        return "LOCAL" + str;
    }

    public void i() {
        a().clear();
    }

    public void j(px.a aVar) {
        a.C0299a aVar2 = lg.a.f27369a;
        String simpleName = LocalFloatManager.class.getSimpleName();
        aVar2.c("VideoFloat", simpleName + " --- openDetail", true);
        n(aVar, new a(aVar));
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean l(px.a r15) {
        /*
            r14 = this;
            java.util.List r0 = r14.a()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L_0x000a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0026
            java.lang.Object r3 = r0.next()
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            if (r15 == 0) goto L_0x0023
            int r3 = r3.getEp()
            int r4 = r15.c()
            if (r3 != r4) goto L_0x0023
            goto L_0x0027
        L_0x0023:
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0026:
            r2 = -1
        L_0x0027:
            java.util.List r0 = r14.a()
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r3 = r1
        L_0x0032:
            r4 = 0
            if (r3 >= r0) goto L_0x0056
            java.util.List r5 = r14.a()
            java.lang.Object r5 = r5.get(r3)
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            if (r3 <= r2) goto L_0x0053
            boolean r6 = r5.getCanPlay()
            if (r6 == 0) goto L_0x0053
            boolean r6 = r5.isCompleted()
            if (r6 == 0) goto L_0x0057
            boolean r6 = r5.isFileExist()
            if (r6 != 0) goto L_0x0057
        L_0x0053:
            int r3 = r3 + 1
            goto L_0x0032
        L_0x0056:
            r5 = r4
        L_0x0057:
            if (r5 != 0) goto L_0x005a
            return r1
        L_0x005a:
            boolean r0 = r5.isCompleted()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x006c
            java.lang.String r0 = r5.getPath()
            if (r0 != 0) goto L_0x006a
            r8 = r1
            goto L_0x007b
        L_0x006a:
            r8 = r0
            goto L_0x007b
        L_0x006c:
            com.transsnet.downloader.manager.p$a r0 = com.transsnet.downloader.manager.p.f71502a
            android.app.Application r2 = com.blankj.utilcode.util.Utils.a()
            com.transsnet.downloader.manager.g r0 = r0.a(r2)
            java.lang.String r0 = r0.h(r5)
            goto L_0x006a
        L_0x007b:
            lg.a$a r0 = lg.a.f27369a
            if (r15 == 0) goto L_0x0087
            int r2 = r15.c()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
        L_0x0087:
            int r2 = r5.getEp()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r6 = "local----playNext , ep:"
            r3.append(r6)
            r3.append(r4)
            java.lang.String r4 = ", nextEp:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "VideoFloat"
            r4 = 1
            r0.c(r3, r2, r4)
            ao.e r0 = new ao.e
            java.lang.String r2 = r5.getPath()
            if (r2 != 0) goto L_0x00b3
            goto L_0x00b4
        L_0x00b3:
            r1 = r2
        L_0x00b4:
            int r1 = r1.hashCode()
            java.lang.String r7 = java.lang.String.valueOf(r1)
            com.transsion.player.enum.PlayMimeType r10 = com.transsion.player.p008enum.PlayMimeType.DEFAULT
            com.transsion.player.mediasession.MediaItem r11 = r14.e(r5)
            r12 = 4
            r13 = 0
            r9 = 0
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            if (r15 == 0) goto L_0x010f
            int r1 = r5.getEp()
            r15.z(r1)
            int r1 = r5.getSe()
            r15.H(r1)
            java.lang.String r1 = r5.getResourceId()
            r15.G(r1)
            r1 = 0
            r15.F(r1)
            com.transsion.player.orplayer.g r1 = r15.f()
            r1.clearScreen()
            com.transsion.player.orplayer.g r1 = r15.f()
            r1.stop()
            com.transsion.player.orplayer.g r1 = r15.f()
            r1.reset()
            com.transsion.player.orplayer.g r1 = r15.f()
            r1.setDataSource(r0)
            com.transsion.player.orplayer.g r0 = r15.f()
            r0.prepare()
            com.transsion.player.orplayer.g r15 = r15.f()
            r15.play()
        L_0x010f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.LocalFloatManager.l(px.a):boolean");
    }

    public void m(px.a aVar) {
        o(this, aVar, (Function0) null, 2, (Object) null);
    }

    public void p(List list) {
        Intrinsics.h(list, "list");
        a().clear();
        a().addAll(list);
    }
}
