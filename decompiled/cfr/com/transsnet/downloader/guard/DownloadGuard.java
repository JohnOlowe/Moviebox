/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.guard;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.n;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.guard.DownloadGuard$a;
import com.transsnet.downloader.guard.DownloadGuard$otherStatus$1;
import com.transsnet.downloader.guard.DownloadGuard$progress$1;
import com.transsnet.downloader.guard.DownloadGuardService;
import com.transsnet.downloader.guard.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import m.c;
import m.f;

public final class DownloadGuard {
    public static final DownloadGuard a;
    private static boolean b;
    private static final Lazy c;
    private static Map d;
    private static final NotificationManager e;
    private static Map f;

    static {
        Object object = new DownloadGuard();
        a = object;
        Object object2 = new a();
        c = LazyKt.b((Function0)object2);
        object2 = new LinkedHashMap();
        d = object2;
        object2 = ((Context)Utils.a()).getSystemService("notification");
        Object object3 = "null cannot be cast to non-null type android.app.NotificationManager";
        Intrinsics.f(object2, (String)object3);
        e = object2 = (NotificationManager)object2;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            g0.a();
            object = ((DownloadGuard)object).f();
            object3 = Utils.a();
            n9 = R$string.download_notifications_name;
            object3 = ((Context)object3).getString(n9);
            n9 = 2;
            object = m.f.a(object, (CharSequence)object3, n9);
            m.c.a((NotificationManager)object2, (NotificationChannel)object);
        }
        object = new LinkedHashMap();
        f = object;
    }

    private DownloadGuard() {
    }

    public static /* synthetic */ n0 a() {
        return DownloadGuard.d();
    }

    public static final /* synthetic */ int b(DownloadGuard downloadGuard) {
        return downloadGuard.g();
    }

    public static final /* synthetic */ NotificationCompat$m c(DownloadGuard downloadGuard, DownloadBean downloadBean) {
        return downloadGuard.j(downloadBean);
    }

    private static final n0 d() {
        return o0.a(y0.b());
    }

    private final n0 e() {
        return (n0)c.getValue();
    }

    private final int g() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.notification_download_complete : R$layout.notification_download_complete_v12;
        return n8;
    }

    private final String h(DownloadBean object) {
        boolean bl = ((DownloadBean)object).isSeries();
        String string2 = bl ? ((DownloadBean)object).getSubjectName() : ((DownloadBean)object).getName();
        int n8 = ((DownloadBean)object).getEpse();
        if (n8 > 0) {
            n8 = ((DownloadBean)object).getEp();
            if (n8 > 0) {
                n8 = ((DownloadBean)object).getEp();
                int n9 = ((DownloadBean)object).getSe();
                boolean bl2 = ((DownloadBean)object).isVideo();
                object = n.b(n8, n9, bl2);
            } else {
                n8 = ((DownloadBean)object).getEpse();
                boolean bl3 = ((DownloadBean)object).isVideo();
                object = n.c(n8, bl3);
            }
        } else {
            object = "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        stringBuilder.append((String)object);
        return stringBuilder.toString();
    }

    private final int i() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.notification_downloading : R$layout.notification_downloading_v12;
        return n8;
    }

    private final NotificationCompat$m j(DownloadBean object) {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        Object object2 = new Object[]{};
        Object object3 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object2);
        if (object3 != null) {
            object2 = new StringBuilder("oneroom://com.community.oneroom?type=");
            ((StringBuilder)object2).append("/download/panel_activity");
            Object object4 = "&";
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append("download_notify");
            Object object5 = "=";
            ((StringBuilder)object2).append((String)object5);
            int n10 = 10;
            ((StringBuilder)object2).append(n10);
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append("download_status");
            ((StringBuilder)object2).append((String)object5);
            int n11 = ((DownloadBean)object).getStatus();
            ((StringBuilder)object2).append(n11);
            ((StringBuilder)object2).append("&channel=download_notification");
            object4 = Utils.a();
            Intrinsics.g(object4, "getApp(...)");
            object3 = object3.a((Context)object4);
            object4 = a;
            int n12 = super.k((DownloadBean)object);
            CharSequence charSequence = new StringBuilder();
            charSequence.append(n12);
            object5 = charSequence.toString();
            ((Intent)object3).putExtra("notification_id", (String)object5);
            ((Intent)object3).putExtra("msg_source", "push");
            object5 = PushMsgType.DOWNLOAD_PUSH.getType();
            charSequence = "msg_type";
            ((Intent)object3).putExtra((String)charSequence, (String)object5);
            n11 = super.k((DownloadBean)object);
            object5 = new StringBuilder();
            ((StringBuilder)object5).append(n11);
            object4 = ((StringBuilder)object5).toString();
            object5 = "msg_id";
            ((Intent)object3).putExtra((String)object5, (String)object4);
            n11 = 0x24000000;
            float f9 = 2.7755576E-17f;
            ((Intent)object3).addFlags(n11);
            object2 = Uri.parse(((StringBuilder)object2).toString());
            ((Intent)object3).setData((Uri)object2);
            object2 = Utils.a();
            PendingIntent pendingIntent = PendingIntent.getActivity((Context)object2, 0, (Intent)object3, n8);
            object3 = this.h((DownloadBean)object);
            long l8 = ((DownloadBean)object).getProgress();
            long l9 = 0L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            l8 = l10 < 0 ? l9 : ((DownloadBean)object).getProgress();
            Comparable<Long> comparable = ((DownloadBean)object).getSize();
            long l11 = comparable != null ? (Long)comparable : l9;
            long l12 = l11 == l9 ? 0 : (l11 < l9 ? -1 : 1);
            if (l12 >= 0 && (comparable = ((DownloadBean)object).getSize()) != null) {
                l9 = (Long)comparable;
            }
            boolean bl = true;
            object2 = com.blankj.utilcode.util.i.b(l8, bl ? 1 : 0);
            comparable = new Comparable<Long>((String)object2);
            ((StringBuilder)comparable).append("/");
            object2 = com.blankj.utilcode.util.i.b(l9, bl ? 1 : 0);
            ((StringBuilder)comparable).append((String)object2);
            l8 = ((DownloadBean)object).getProgress();
            float f10 = l8;
            n11 = 1065353216;
            f9 = 1.0f;
            f10 *= f9;
            object4 = ((DownloadBean)object).getSize();
            long l13 = object4 != null ? (Long)object4 : 1L;
            f9 = l13;
            f10 /= f9;
            n11 = 100;
            f9 = 1.4E-43f;
            float f11 = n11;
            l10 = (int)(f10 *= f11);
            if (l10 > n11) {
                l10 = n11;
                f10 = f9;
            }
            charSequence = ((Context)Utils.a()).getPackageName();
            int n13 = this.i();
            object5 = new RemoteViews((String)charSequence, n13);
            n10 = R$id.progress;
            ((RemoteViews)object5).setProgressBar(n10, n11, (int)l10, false);
            l10 = R$id.tv_name;
            object4 = ((DownloadBean)object).getTitleName();
            ((RemoteViews)object5).setTextViewText((int)l10, (CharSequence)object4);
            l10 = R$id.tv_epse;
            object = ((DownloadBean)object).getEpName();
            ((RemoteViews)object5).setTextViewText((int)l10, (CharSequence)object);
            int n14 = R$id.tv_size;
            object2 = ((StringBuilder)comparable).toString();
            ((RemoteViews)object5).setTextViewText(n14, (CharSequence)object2);
            object2 = Utils.a();
            object4 = this.f();
            object = new NotificationCompat$m((Context)object2, (String)object4);
            l10 = R$drawable.push_small_logo;
            return ((NotificationCompat$m)object).J((int)l10).p((CharSequence)object3).o(pendingIntent).l(false).s((RemoteViews)object5).E(bl).l(false).F(bl).r((RemoteViews)object5);
        }
        return null;
    }

    private final int k(DownloadBean object) {
        String string2 = ((DownloadBean)object).getUrl();
        object = ((DownloadBean)object).getResourceId();
        return this.l(string2, (String)object);
    }

    private final int l(String string2, String string3) {
        int n8;
        if (string3 == null) {
            string3 = string2;
        }
        if ((n8 = Math.abs(string3.hashCode())) <= 0) {
            int n9 = string2.hashCode();
            n8 = Math.abs(n9);
        }
        return n8;
    }

    private final void m(DownloadBean downloadBean) {
        int n8 = this.k(downloadBean);
        Map map2 = d;
        Object object = n8;
        map2.remove(object);
        e.cancel(n8);
        object = this.e();
        DownloadGuard$otherStatus$1 downloadGuard$otherStatus$1 = new DownloadGuard$otherStatus$1(downloadBean, null);
        i.d((n0)object, null, null, downloadGuard$otherStatus$1, 3, null);
    }

    private final void n(DownloadBean downloadBean) {
        int n8 = this.k(downloadBean);
        long l8 = SystemClock.elapsedRealtime();
        Object object = f;
        Object object2 = n8;
        long l9 = (object = (Long)object.get(object2)) != null ? (Long)object : 0L;
        long l10 = 2000L;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            return;
        }
        object = n8;
        Long l13 = l8;
        f.put(object, l13);
        object2 = this.e();
        DownloadGuard$progress$1 downloadGuard$progress$1 = new DownloadGuard$progress$1(downloadBean, n8, null);
        i.d((n0)object2, null, null, downloadGuard$progress$1, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void o(int n8) {
        int n9 = 1;
        try {
            Intent intent = new Intent();
            Object object = Utils.a();
            Class<DownloadGuardService> clazz = DownloadGuardService.class;
            intent.setClass((Context)object, clazz);
            object = "id";
            intent.putExtra((String)object, n8);
            n8 = Build.VERSION.SDK_INT;
            int n10 = 26;
            if (n8 >= n10) {
                Application application = Utils.a();
                object = new DownloadGuard$a();
                ((Context)application).bindService(intent, (ServiceConnection)object, n9);
            } else {
                Application application = Utils.a();
                ((Context)application).startService(intent);
            }
        }
        catch (Throwable throwable) {}
        b = n9;
    }

    public final String f() {
        return "download_service";
    }

    public final void p(DownloadBean object) {
        String string2 = "downloadInfo";
        Intrinsics.h(object, string2);
        int n8 = this.k((DownloadBean)object);
        Map map2 = d;
        Object object2 = n8;
        int n9 = map2.containsKey(object2);
        object2 = e;
        int n10 = 10086;
        ((NotificationManager)object2).cancel(n10);
        if (n9 != 0) {
            n8 = ((DownloadBean)object).getStatus();
            if (n8 != (n9 = 1) && n8 != (n9 = 2)) {
                this.m((DownloadBean)object);
            } else {
                this.n((DownloadBean)object);
            }
        } else {
            object = n8;
            map2 = d;
            object2 = "";
            map2.put(object, object2);
            this.o(n8);
        }
    }
}

