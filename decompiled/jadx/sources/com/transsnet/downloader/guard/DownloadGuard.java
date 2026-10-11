package com.transsnet.downloader.guard;

import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.n;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import m.f;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class DownloadGuard {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadGuard f71449a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f71450b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f71451c = LazyKt.b(new a());

    /* renamed from: d  reason: collision with root package name */
    private static Map f71452d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    private static final NotificationManager f71453e;

    /* renamed from: f  reason: collision with root package name */
    private static Map f71454f = new LinkedHashMap();

    /* compiled from: source */
    public static final class a implements ServiceConnection {
        a() {
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.h(componentName, "name");
            Intrinsics.h(iBinder, NotificationCompat.CATEGORY_SERVICE);
        }

        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.h(componentName, "name");
        }
    }

    static {
        DownloadGuard downloadGuard = new DownloadGuard();
        f71449a = downloadGuard;
        Object systemService = Utils.a().getSystemService("notification");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        f71453e = notificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            notificationManager.createNotificationChannel(f.a(downloadGuard.f(), Utils.a().getString(R$string.download_notifications_name), 2));
        }
    }

    private DownloadGuard() {
    }

    /* access modifiers changed from: private */
    public static final n0 d() {
        return o0.a(y0.b());
    }

    private final n0 e() {
        return (n0) f71451c.getValue();
    }

    /* access modifiers changed from: private */
    public final int g() {
        if (Build.VERSION.SDK_INT < 31) {
            return R$layout.notification_download_complete;
        }
        return R$layout.notification_download_complete_v12;
    }

    private final String h(DownloadBean downloadBean) {
        String str;
        String str2;
        if (downloadBean.isSeries()) {
            str = downloadBean.getSubjectName();
        } else {
            str = downloadBean.getName();
        }
        if (downloadBean.getEpse() <= 0) {
            str2 = "";
        } else if (downloadBean.getEp() > 0) {
            str2 = n.b(downloadBean.getEp(), downloadBean.getSe(), downloadBean.isVideo());
        } else {
            str2 = n.c(downloadBean.getEpse(), downloadBean.isVideo());
        }
        return str + " " + str2;
    }

    private final int i() {
        if (Build.VERSION.SDK_INT < 31) {
            return R$layout.notification_downloading;
        }
        return R$layout.notification_downloading_v12;
    }

    /* access modifiers changed from: private */
    public final NotificationCompat.m j(DownloadBean downloadBean) {
        int i11;
        long j11;
        long j12;
        long j13;
        Long size;
        if (Build.VERSION.SDK_INT >= 31) {
            i11 = 67108864;
        } else {
            i11 = ASTNode.NOJIT;
        }
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        if (iPushProvider == null) {
            return null;
        }
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        DownloadGuard downloadGuard = f71449a;
        int k11 = downloadGuard.k(downloadBean);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(k11);
        a12.putExtra("notification_id", sb2.toString());
        a12.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
        a12.putExtra("msg_type", PushMsgType.DOWNLOAD_PUSH.getType());
        int k12 = downloadGuard.k(downloadBean);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(k12);
        a12.putExtra("msg_id", sb3.toString());
        a12.addFlags(603979776);
        a12.setData(Uri.parse("oneroom://com.community.oneroom?type=" + "/download/panel_activity" + UrlUtils.AND_MARK + "download_notify" + UrlUtils.EQUAL_MARK + 10 + UrlUtils.AND_MARK + OfflineConstantsKt.TRACK_KEY_PRE_DOWNLOAD_STATUS + UrlUtils.EQUAL_MARK + downloadBean.getStatus() + "&channel=download_notification"));
        PendingIntent activity = PendingIntent.getActivity(Utils.a(), 0, a12, i11);
        String h11 = h(downloadBean);
        long j14 = 0;
        if (downloadBean.getProgress() < 0) {
            j11 = 0;
        } else {
            j11 = downloadBean.getProgress();
        }
        Long size2 = downloadBean.getSize();
        if (size2 != null) {
            j12 = size2.longValue();
        } else {
            j12 = 0;
        }
        if (j12 >= 0 && (size = downloadBean.getSize()) != null) {
            j14 = size.longValue();
        }
        float progress = ((float) downloadBean.getProgress()) * 1.0f;
        Long size3 = downloadBean.getSize();
        if (size3 != null) {
            j13 = size3.longValue();
        } else {
            j13 = 1;
        }
        int i12 = (int) ((progress / ((float) j13)) * ((float) 100));
        if (i12 > 100) {
            i12 = 100;
        }
        RemoteViews remoteViews = new RemoteViews(Utils.a().getPackageName(), i());
        remoteViews.setProgressBar(R$id.progress, 100, i12, false);
        remoteViews.setTextViewText(R$id.tv_name, downloadBean.getTitleName());
        remoteViews.setTextViewText(R$id.tv_epse, downloadBean.getEpName());
        remoteViews.setTextViewText(R$id.tv_size, i.b(j11, 1) + "/" + i.b(j14, 1));
        return new NotificationCompat.m(Utils.a(), f()).J(R$drawable.push_small_logo).p(h11).o(activity).l(false).s(remoteViews).E(true).l(false).F(true).r(remoteViews);
    }

    private final int k(DownloadBean downloadBean) {
        return l(downloadBean.getUrl(), downloadBean.getResourceId());
    }

    private final int l(String str, String str2) {
        if (str2 == null) {
            str2 = str;
        }
        int abs = Math.abs(str2.hashCode());
        if (abs <= 0) {
            return Math.abs(str.hashCode());
        }
        return abs;
    }

    private final void m(DownloadBean downloadBean) {
        int k11 = k(downloadBean);
        f71452d.remove(Integer.valueOf(k11));
        f71453e.cancel(k11);
        t1 unused = k.d(e(), (CoroutineContext) null, (CoroutineStart) null, new DownloadGuard$otherStatus$1(downloadBean, (Continuation<? super DownloadGuard$otherStatus$1>) null), 3, (Object) null);
    }

    private final void n(DownloadBean downloadBean) {
        long j11;
        int k11 = k(downloadBean);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l11 = (Long) f71454f.get(Integer.valueOf(k11));
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = 0;
        }
        if (elapsedRealtime - j11 >= 2000) {
            f71454f.put(Integer.valueOf(k11), Long.valueOf(elapsedRealtime));
            t1 unused = k.d(e(), (CoroutineContext) null, (CoroutineStart) null, new DownloadGuard$progress$1(downloadBean, k11, (Continuation<? super DownloadGuard$progress$1>) null), 3, (Object) null);
        }
    }

    private final void o(int i11) {
        try {
            Intent intent = new Intent();
            intent.setClass(Utils.a(), DownloadGuardService.class);
            intent.putExtra("id", i11);
            if (Build.VERSION.SDK_INT >= 26) {
                Utils.a().bindService(intent, new a(), 1);
            } else {
                Utils.a().startService(intent);
            }
        } catch (Throwable unused) {
        }
        f71450b = true;
    }

    public final String f() {
        return "download_service";
    }

    public final void p(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        int k11 = k(downloadBean);
        boolean containsKey = f71452d.containsKey(Integer.valueOf(k11));
        f71453e.cancel(10086);
        if (containsKey) {
            int status = downloadBean.getStatus();
            if (status == 1 || status == 2) {
                n(downloadBean);
            } else {
                m(downloadBean);
            }
        } else {
            f71452d.put(Integer.valueOf(k11), "");
            o(k11);
        }
    }
}
