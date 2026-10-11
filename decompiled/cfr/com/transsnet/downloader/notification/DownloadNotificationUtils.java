/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.target.Target;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.n;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import com.transsion.push.utils.t;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.guard.DownloadGuard;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.notification.DownloadNotificationUtils$a;
import com.transsnet.downloader.notification.DownloadNotificationUtils$b;
import com.transsnet.downloader.notification.DownloadNotificationUtils$createNotification$1;
import com.transsnet.downloader.notification.DownloadNotificationUtils$getLatestDownloadVideo$1;
import com.transsnet.downloader.notification.b;
import com.transsnet.downloader.notification.c;
import ej.f$a;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import rp.a;
import rp.a$a;
import sm.f;

public final class DownloadNotificationUtils {
    public static final DownloadNotificationUtils a;
    private static final Lazy b;
    private static boolean c;
    private static final Lazy d;
    private static int e;
    private static String f;

    static {
        Object object = new DownloadNotificationUtils();
        a = object;
        object = new b();
        b = LazyKt.b((Function0)object);
        c = true;
        object = new c();
        d = LazyKt.b((Function0)object);
        f = "";
    }

    private DownloadNotificationUtils() {
    }

    private final NotificationManager B() {
        return (NotificationManager)d.getValue();
    }

    private final PendingIntent C(IPushProvider object, int n8, DownloadBean object2, int n9) {
        Object object3 = Utils.a();
        Intrinsics.g(object3, "getApp(...)");
        object = object.a((Context)object3);
        ((Intent)object).putExtra("notification_id", n8);
        String string2 = "push";
        ((Intent)object).putExtra("msg_source", string2);
        object3 = PushMsgType.DOWNLOAD_PUSH.getType();
        ((Intent)object).putExtra("msg_type", (String)object3);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(n8);
        Object object4 = ((StringBuilder)object3).toString();
        ((Intent)object).putExtra("msg_id", (String)object4);
        n8 = 0x24000000;
        ((Intent)object).addFlags(n8);
        ((Intent)object).setAction("android.intent.action.VIEW");
        object4 = new StringBuilder("oneroom://com.community.oneroom?type=");
        object3 = "&channel=download_notification";
        ((StringBuilder)object4).append((String)object3);
        boolean n10 = ((DownloadBean)object2).isShotTV();
        String string3 = "videoStyle";
        String string4 = "/ugc_video/detail";
        String string5 = "ops";
        String string6 = "id";
        String string7 = "=";
        String string8 = "&";
        if (n10) {
            boolean bl = ((DownloadBean)object2).isUGCVideo();
            if (bl) {
                ((StringBuilder)object4).append(string4);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string6);
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getUgcVideoId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string3);
                ((StringBuilder)object4).append(string7);
                object3 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string6);
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getUgcVideoId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("collection_id");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getUgcVideoCollectionId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string5);
                ((StringBuilder)object4).append(string7);
                object2 = ((DownloadBean)object2).getOps();
                ((StringBuilder)object4).append((String)object2);
            } else {
                object3 = ls.a.a.b();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string6);
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getSubjectId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                object3 = "ep";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string7);
                int n11 = ((DownloadBean)object2).getEp();
                ((StringBuilder)object4).append(n11);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append(string5);
                ((StringBuilder)object4).append(string7);
                object2 = ((DownloadBean)object2).getOps();
                ((StringBuilder)object4).append((String)object2);
            }
        } else {
            boolean bl = ((DownloadBean)object2).isUGCVideo();
            if (bl) {
                boolean bl2 = ((DownloadBean)object2).getUgcVideoIsVertical();
                string2 = "resource_id";
                if (bl2) {
                    ((StringBuilder)object4).append(string4);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string6);
                    ((StringBuilder)object4).append(string7);
                    object3 = ((DownloadBean)object2).getUgcVideoId();
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string3);
                    ((StringBuilder)object4).append(string7);
                    object3 = UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue();
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string2);
                    ((StringBuilder)object4).append(string7);
                    object3 = ((DownloadBean)object2).getResourceId();
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string5);
                    ((StringBuilder)object4).append(string7);
                    object2 = ((DownloadBean)object2).getOps();
                    ((StringBuilder)object4).append((String)object2);
                } else {
                    ((StringBuilder)object4).append("/ugc_video/local_detail");
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string6);
                    ((StringBuilder)object4).append(string7);
                    object3 = ((DownloadBean)object2).getUgcVideoId();
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string2);
                    ((StringBuilder)object4).append(string7);
                    object3 = ((DownloadBean)object2).getResourceId();
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(string8);
                    ((StringBuilder)object4).append(string5);
                    ((StringBuilder)object4).append(string7);
                    object2 = ((DownloadBean)object2).getOps();
                    ((StringBuilder)object4).append((String)object2);
                }
            } else {
                ((StringBuilder)object4).append("/video/detail");
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_local_path");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getPath();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_name");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getName();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_resource_id");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getResourceId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_post_id");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getPostId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_subject_id");
                ((StringBuilder)object4).append(string7);
                object3 = ((DownloadBean)object2).getSubjectId();
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string8);
                ((StringBuilder)object4).append("extra_page_from");
                ((StringBuilder)object4).append(string7);
                ((StringBuilder)object4).append(string2);
                ((StringBuilder)object4).append(string8);
                object3 = "extra_is_series";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(string7);
                boolean bl3 = ((DownloadBean)object2).isSeries();
                ((StringBuilder)object4).append(bl3);
            }
        }
        object4 = Uri.parse(((StringBuilder)object4).toString());
        ((Intent)object).setData((Uri)object4);
        object = PendingIntent.getActivity(Utils.a(), 0, (Intent)object, n9);
        Intrinsics.g(object, "getActivity(...)");
        return object;
    }

    private final String D(int n8) {
        String string2;
        Application application = Utils.a();
        int n9 = 3;
        String string3 = "getString(...)";
        if (n8 != n9) {
            n9 = 4;
            if (n8 != n9) {
                n9 = 5;
                if (n8 != n9) {
                    n9 = 6;
                    if (n8 != n9) {
                        string2 = "";
                    } else {
                        n8 = R$string.notification_download_failed;
                        string2 = application.getString(n8);
                        Intrinsics.g(string2, string3);
                    }
                } else {
                    n8 = R$string.notification_download_success;
                    string2 = application.getString(n8);
                    Intrinsics.g(string2, string3);
                }
            } else {
                n8 = R$string.notification_download_paused;
                string2 = application.getString(n8);
                Intrinsics.g(string2, string3);
            }
        } else {
            n8 = R$string.notification_download_waiting;
            string2 = application.getString(n8);
            Intrinsics.g(string2, string3);
        }
        return string2;
    }

    private static final NotificationManager F() {
        Object object = ((Context)Utils.a()).getSystemService("notification");
        Intrinsics.f(object, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager)object;
    }

    private final void H(DownloadBean downloadBean) {
        int n8 = 1;
        long l8 = downloadBean.getLastPlayTimeStamp();
        long l9 = 0L;
        double d9 = 0.0;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        String string2 = "getString(...)";
        if (l10 == false) {
            Object object = Utils.a();
            int n9 = R$string.notification_download_complete;
            object = ((Context)object).getString(n9);
            Intrinsics.g(object, string2);
            Application application = Utils.a();
            int n10 = R$string.notification_download_watch_tip;
            String string3 = this.v(downloadBean);
            Object object2 = new Object[n8];
            object2[0] = string3;
            object2 = application.getString(n10, object2);
            Intrinsics.g(object2, string2);
            this.o(downloadBean, false, (String)object, (String)object2);
        } else {
            long l11;
            long l12;
            Object object = downloadBean.getDuration();
            if (object != null && (l10 = (l12 = (l11 = ((Number)object).longValue()) - l9) == 0L ? 0 : (l12 < 0L ? -1 : 1)) > 0) {
                l9 = downloadBean.getReadProgress();
                float f9 = l9;
                int n11 = 1065353216;
                float f10 = 1.0f;
                f9 *= f10;
                float f11 = l11;
                f9 = f9 / f11 * f10;
                d9 = f9;
                l11 = 4605380978949069210L;
                double d10 = 0.8;
                double d11 = d9 - d10;
                l10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                if (l10 < 0) {
                    object = Utils.a();
                    n11 = R$string.notification_continue_watching;
                    object = ((Context)object).getString(n11);
                    Intrinsics.g(object, string2);
                    Application application = Utils.a();
                    int n12 = R$string.notification_download_continue_tip;
                    DownloadNotificationUtils downloadNotificationUtils = a;
                    String string4 = downloadNotificationUtils.v(downloadBean);
                    Object object3 = new Object[n8];
                    object3[0] = string4;
                    object3 = application.getString(n12, object3);
                    Intrinsics.g(object3, string2);
                    downloadNotificationUtils.o(downloadBean, false, (String)object, (String)object3);
                }
            }
        }
    }

    public static /* synthetic */ g a() {
        return DownloadNotificationUtils.r();
    }

    public static /* synthetic */ NotificationManager b() {
        return DownloadNotificationUtils.F();
    }

    public static final /* synthetic */ boolean c(DownloadNotificationUtils downloadNotificationUtils) {
        return downloadNotificationUtils.m();
    }

    public static final /* synthetic */ void d(DownloadNotificationUtils downloadNotificationUtils, DownloadBean downloadBean) {
        downloadNotificationUtils.q(downloadBean);
    }

    public static final /* synthetic */ PendingIntent e(DownloadNotificationUtils downloadNotificationUtils, IPushProvider iPushProvider, int n8, DownloadBean downloadBean, int n9) {
        return downloadNotificationUtils.s(iPushProvider, n8, downloadBean, n9);
    }

    public static final /* synthetic */ PendingIntent f(DownloadNotificationUtils downloadNotificationUtils, IPushProvider iPushProvider, int n8, DownloadBean downloadBean, int n9) {
        return downloadNotificationUtils.t(iPushProvider, n8, downloadBean, n9);
    }

    public static final /* synthetic */ String g(DownloadNotificationUtils downloadNotificationUtils, DownloadBean downloadBean) {
        return downloadNotificationUtils.v(downloadBean);
    }

    public static final /* synthetic */ NotificationManager h(DownloadNotificationUtils downloadNotificationUtils) {
        return downloadNotificationUtils.B();
    }

    public static final /* synthetic */ PendingIntent i(DownloadNotificationUtils downloadNotificationUtils, IPushProvider iPushProvider, int n8, DownloadBean downloadBean, int n9) {
        return downloadNotificationUtils.C(iPushProvider, n8, downloadBean, n9);
    }

    public static final /* synthetic */ String j(DownloadNotificationUtils downloadNotificationUtils, int n8) {
        return downloadNotificationUtils.D(n8);
    }

    public static final /* synthetic */ void k(DownloadNotificationUtils downloadNotificationUtils, DownloadBean downloadBean) {
        downloadNotificationUtils.H(downloadBean);
    }

    private final void l(int n8) {
        this.B().cancel(n8);
    }

    private final boolean m() {
        MMKV mMKV = t.a.b();
        long l8 = 0L;
        long l9 = mMKV.getLong("download_play_notification_time", l8);
        boolean bl = c0.f(l9);
        int n8 = 19;
        Calendar calendar = Calendar.getInstance();
        int n9 = calendar.get(11);
        if (n8 <= n9 && n9 < (n8 = 21) && !bl) {
            bl = true;
        } else {
            bl = false;
            mMKV = null;
        }
        return bl;
    }

    private final void o(DownloadBean object, boolean bl, String string2, String string3) {
        String string4;
        Object object2;
        Object object3;
        block17: {
            object3 = Utils.a();
            object3 = Glide.with((Context)object3);
            object3 = ((RequestManager)object3).asBitmap();
            object2 = DiskCacheStrategy.DATA;
            object3 = ((BaseRequestOptions)object3).diskCacheStrategy((DiskCacheStrategy)object2);
            object3 = (RequestBuilder)object3;
            object2 = ej.f.a;
            string4 = ((DownloadBean)object).getCover();
            if (string4 != null) break block17;
            string4 = "";
        }
        int n8 = y.a();
        int n9 = 80;
        n9 = dk.a.b(n9);
        n8 -= n9;
        int n10 = 8;
        n9 = 1;
        object2 = f$a.e((f$a)object2, string4, n8, n9 != 0, false, n10, null);
        object3 = ((RequestBuilder)object3).load((String)object2);
        object2 = new DownloadNotificationUtils$a((DownloadBean)object, bl, string2, string3);
        object = ((RequestBuilder)object3).into((Target)object2);
        try {
            Intrinsics.e(object);
        }
        catch (Exception exception) {
            object3 = lg.a.a;
            n9 = 4;
            object2 = "DownloadNotificationUtils";
            string4 = "onFailure";
            n8 = 0;
            lg.a$a.f((lg.a$a)object3, (String)object2, string4, false, n9, null);
        }
    }

    static /* synthetic */ void p(DownloadNotificationUtils downloadNotificationUtils, DownloadBean downloadBean, boolean bl, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            bl = true;
        }
        if ((n9 = n8 & 4) != 0) {
            string2 = null;
        }
        if ((n8 &= 8) != 0) {
            string3 = null;
        }
        downloadNotificationUtils.o(downloadBean, bl, string2, string3);
    }

    private final void q(DownloadBean downloadBean) {
    }

    private static final g r() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final PendingIntent s(IPushProvider object, int n8, DownloadBean object2, int n9) {
        Object object3 = Utils.a();
        Intrinsics.g(object3, "getApp(...)");
        object = object.a((Context)object3);
        ((Intent)object).putExtra("notification_id", n8);
        ((Intent)object).putExtra("msg_source", "push");
        object3 = PushMsgType.DOWNLOAD_PUSH.getType();
        ((Intent)object).putExtra("msg_type", (String)object3);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(n8);
        Object object4 = ((StringBuilder)object3).toString();
        ((Intent)object).putExtra("msg_id", (String)object4);
        ((Intent)object).addFlags(0x24000000);
        ((Intent)object).setAction("android.intent.action.VIEW");
        object4 = new StringBuilder("oneroom://com.community.oneroom?type=/movie/detail");
        object3 = "&";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append("id");
        String string2 = "=";
        ((StringBuilder)object4).append(string2);
        String string3 = ((DownloadBean)object2).getSubjectId();
        ((StringBuilder)object4).append(string3);
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append("autoPlay");
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(true);
        ((StringBuilder)object4).append("&channel=download_notification");
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append("resourceId");
        ((StringBuilder)object4).append(string2);
        object2 = ((DownloadBean)object2).getResourceId();
        ((StringBuilder)object4).append((String)object2);
        object4 = Uri.parse(((StringBuilder)object4).toString());
        ((Intent)object).setData((Uri)object4);
        return PendingIntent.getActivity(Utils.a(), 0, (Intent)object, n9);
    }

    private final PendingIntent t(IPushProvider object, int n8, DownloadBean downloadBean, int n9) {
        Object object2 = Utils.a();
        Intrinsics.g(object2, "getApp(...)");
        object = object.a((Context)object2);
        ((Intent)object).putExtra("notification_id", n8);
        ((Intent)object).putExtra("msg_source", "push");
        object2 = PushMsgType.DOWNLOAD_PUSH.getType();
        ((Intent)object).putExtra("msg_type", (String)object2);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(n8);
        Object object3 = ((StringBuilder)object2).toString();
        ((Intent)object).putExtra("msg_id", (String)object3);
        ((Intent)object).addFlags(0x24000000);
        ((Intent)object).setAction("android.intent.action.VIEW");
        object3 = new StringBuilder("oneroom://com.community.oneroom?type=");
        ((StringBuilder)object3).append("/download/panel_activity");
        object2 = "&";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append("download_notify");
        String string2 = "=";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(10);
        ((StringBuilder)object3).append("&channel=download_notification");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append("download_status");
        ((StringBuilder)object3).append(string2);
        int n10 = downloadBean.getStatus();
        ((StringBuilder)object3).append(n10);
        object3 = Uri.parse(((StringBuilder)object3).toString());
        ((Intent)object).setData((Uri)object3);
        object = PendingIntent.getActivity(Utils.a(), 0, (Intent)object, n9);
        Intrinsics.g(object, "getActivity(...)");
        return object;
    }

    private final int u() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.notification_other_status : R$layout.notification_other_status_v12;
        return n8;
    }

    private final String v(DownloadBean object) {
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

    private final int w() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.notification_downloading : R$layout.notification_downloading_v12;
        return n8;
    }

    private final NotificationCompat$m y(int n8, DownloadBean object) {
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 31;
        n9 = n9 >= n10 ? 0x4000000 : 0x8000000;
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
            int n11 = 10;
            ((StringBuilder)object2).append(n11);
            String string2 = "&channel=download_notification";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append("download_status");
            ((StringBuilder)object2).append((String)object5);
            int n12 = ((DownloadBean)object).getStatus();
            ((StringBuilder)object2).append(n12);
            object4 = Utils.a();
            Intrinsics.g(object4, "getApp(...)");
            object3 = object3.a((Context)object4);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(n8);
            object4 = ((StringBuilder)object4).toString();
            ((Intent)object3).putExtra("notification_id", (String)object4);
            ((Intent)object3).putExtra("msg_source", "push");
            object4 = PushMsgType.DOWNLOAD_PUSH.getType();
            object5 = "msg_type";
            ((Intent)object3).putExtra((String)object5, (String)object4);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append(n8);
            Object object6 = ((StringBuilder)object4).toString();
            object4 = "msg_id";
            ((Intent)object3).putExtra((String)object4, (String)object6);
            n8 = 0x24000000;
            ((Intent)object3).addFlags(n8);
            object6 = Uri.parse(((StringBuilder)object2).toString());
            ((Intent)object3).setData((Uri)object6);
            object6 = PendingIntent.getActivity(Utils.a(), 0, (Intent)object3, n9);
            String string3 = this.v((DownloadBean)object);
            long l8 = ((DownloadBean)object).getProgress();
            long l9 = 0L;
            n10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            l8 = n10 < 0 ? l9 : ((DownloadBean)object).getProgress();
            object3 = ((DownloadBean)object).getSize();
            long l10 = object3 != null ? (Long)object3 : l9;
            n10 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
            if (n10 >= 0 && (object3 = ((DownloadBean)object).getSize()) != null) {
                l9 = (Long)object3;
            }
            int n13 = 1;
            object2 = oh.b.a(l8, n13);
            object3 = new StringBuilder((String)object2);
            ((StringBuilder)object3).append("/");
            object2 = oh.b.a(l9, n13);
            ((StringBuilder)object3).append((String)object2);
            l8 = ((DownloadBean)object).getProgress();
            float f9 = l8;
            n12 = 1065353216;
            float f10 = 1.0f;
            f9 *= f10;
            object4 = ((DownloadBean)object).getSize();
            long l11 = object4 != null ? (Long)object4 : 1L;
            f10 = l11;
            f9 /= f10;
            n12 = 100;
            f10 = 1.4E-43f;
            float f11 = n12;
            int n14 = (int)(f9 *= f11);
            if (n14 > n12) {
                n14 = n12;
                f9 = f10;
            }
            string2 = ((Context)Utils.a()).getPackageName();
            n13 = this.w();
            object5 = new RemoteViews(string2, n13);
            n11 = R$id.progress;
            ((RemoteViews)object5).setProgressBar(n11, n12, n14, false);
            n14 = R$id.tv_name;
            ((RemoteViews)object5).setTextViewText(n14, string3);
            n14 = R$id.tv_size;
            object3 = ((StringBuilder)object3).toString();
            ((RemoteViews)object5).setTextViewText(n14, (CharSequence)object3);
            object2 = Utils.a();
            object3 = new NotificationCompat$m((Context)object2, "download_service");
            n14 = R$drawable.push_small_logo;
            object3 = ((NotificationCompat$m)object3).J(n14);
            int n15 = ((DownloadBean)object).getStatus();
            object = this.D(n15);
            object6 = ((NotificationCompat$m)object3).q((CharSequence)object).p(string3).o((PendingIntent)object6).l(false).s((RemoteViews)object5).r((RemoteViews)object5);
            Intrinsics.g(object6, "setCustomBigContentView(...)");
            return object6;
        }
        return null;
    }

    public final int A(String string2, String string3) {
        int n8;
        String string4 = "url";
        Intrinsics.h(string2, string4);
        if (string3 == null) {
            string3 = string2;
        }
        if ((n8 = Math.abs(string3.hashCode())) <= 0) {
            int n9 = string2.hashCode();
            n8 = Math.abs(n9);
        }
        return n8;
    }

    public final void E() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            g0.a();
            Object object = Utils.a();
            n9 = R$string.download_notifications_name;
            object = ((Context)object).getString(n9);
            object = m.f.a("download_service", (CharSequence)object, 2);
            m.c.a(this.B(), (NotificationChannel)object);
            g0.a();
            object = Utils.a();
            n9 = R$string.download_success_notifications_name;
            object = ((Context)object).getString(n9);
            n9 = 4;
            String string2 = "download_service_high";
            object = m.f.a(string2, (CharSequence)object, n9);
            NotificationManager notificationManager = this.B();
            m.c.a(notificationManager, (NotificationChannel)object);
        }
    }

    public final void G() {
        boolean bl = this.m();
        if (bl) {
            this.x();
        } else {
            a$a a$a = rp.a.a;
            DownloadNotificationUtils$b downloadNotificationUtils$b = new DownloadNotificationUtils$b();
            a$a.c(downloadNotificationUtils$b);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void I(DownloadBean object) {
        int n8;
        int n9;
        int n10;
        Object object2;
        Object object3;
        Object object4;
        Object object5 = "downloadInfo";
        Intrinsics.h(object, (String)object5);
        int n11 = this.z((DownloadBean)object);
        int n12 = n11 + 1;
        int n13 = ((DownloadBean)object).getStatus();
        Object object6 = ((DownloadBean)object).getResourceId();
        if (object6 == null) {
            object6 = "";
        }
        int n14 = ((DownloadBean)object).isDownloading();
        String string2 = "\uff0c name = ";
        if (n14 == 0) {
            object4 = lg.a.a;
            object3 = ((DownloadBean)object).getTotalTitleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("updateCustomView, status = ");
            stringBuilder.append(n13);
            stringBuilder.append(string2);
            stringBuilder.append((String)object3);
            object2 = stringBuilder.toString();
            n10 = 4;
            String string3 = "download_notify";
            object3 = object4;
            lg.a$a.f((lg.a$a)object4, string3, (String)object2, false, n10, null);
            n9 = e;
            if (n9 == n13 && (n9 = (int)(Intrinsics.c(object3 = f, object6) ? 1 : 0)) != 0) {
                object3 = object4;
                lg.a$a.f((lg.a$a)object4, "download_notify", "updateCustomView, return", false, 4, null);
                return;
            }
        }
        e = n13;
        f = object6;
        int n15 = 3;
        if (n13 == n15) {
            this.l(n11);
            this.B().cancel(n12);
            return;
        }
        object6 = lg.a.a;
        object4 = ((DownloadBean)object).getTotalTitleName();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("updateCustomView--- 2, status = ");
        ((StringBuilder)object3).append(n13);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object4);
        object2 = ((StringBuilder)object3).toString();
        n10 = 4;
        String string4 = "download_notify";
        object3 = object6;
        lg.a$a.f((lg.a$a)object6, string4, (String)object2, false, n10, null);
        object4 = DownloadGuard.a;
        ((DownloadGuard)object4).p((DownloadBean)object);
        n14 = 6;
        if (n13 == n14 && ((n14 = (int)(((DownloadBean)object).isNoNetError() ? 1 : 0)) != 0 || (n14 = (int)(((m)(object4 = m.a)).e() ? 1 : 0)) == 0)) {
            Object object7 = object6;
            object6 = "download_notify";
            lg.a$a.f((lg.a$a)object7, (String)object6, "updateCustomView--- \u65e0\u7f51\u9519\u8bef\u4e0d\u51fa\u901a\u77e5", false, 4, null);
            this.l(n11);
            this.B().cancel(n12);
            return;
        }
        object4 = this.v((DownloadBean)object);
        n9 = 1;
        if (n13 != n9 && n13 != (n8 = 2)) {
            n8 = 5;
            if (n13 == n8) {
                n8 = 14;
                boolean bl = false;
                object2 = null;
                n14 = 0;
                object4 = null;
                string2 = null;
                n9 = 0;
                object3 = null;
                DownloadNotificationUtils downloadNotificationUtils = this;
                object6 = object;
                DownloadNotificationUtils.p(this, (DownloadBean)object, false, null, null, n8, null);
                return;
            }
            n8 = 7;
            if (n13 != n8 && n13 != (n8 = 57)) {
                this.l(n11);
                String string5 = ((Context)Utils.a()).getPackageName();
                int n16 = this.u();
                object5 = new RemoteViews(string5, n16);
                n8 = ((DownloadBean)object).getStatus();
                String string6 = this.D(n8);
                n16 = R$id.tv_status;
                ((RemoteViews)object5).setTextViewText(n16, string6);
                n8 = R$id.tv_name;
                ((RemoteViews)object5).setTextViewText(n8, (CharSequence)object4);
                object2 = this.y(n12, (DownloadBean)object);
                if (object2 == null) return;
                try {
                    ((NotificationCompat$m)object2).l(n9 != 0);
                    object4 = ((NotificationCompat$m)object2).s((RemoteViews)object5);
                    ((NotificationCompat$m)object4).r((RemoteViews)object5);
                    object5 = "download_notify";
                    object = ((DownloadBean)object).getTotalTitleName();
                    object4 = new StringBuilder();
                    object3 = "updateCustomView--- 3, status = ";
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append(n13);
                    ((StringBuilder)object4).append(string2);
                    ((StringBuilder)object4).append((String)object);
                    object4 = ((StringBuilder)object4).toString();
                    n9 = 4;
                    n8 = 0;
                    Object var11_16 = null;
                    string2 = null;
                    Object object8 = object6;
                    object6 = object5;
                    lg.a$a.v((lg.a$a)object8, (String)object5, (String)object4, false, n9, null);
                    object = Utils.a();
                    object = androidx.core.app.t.d((Context)object);
                    object5 = ((NotificationCompat$m)object2).c();
                    ((androidx.core.app.t)object).f(n12, (Notification)object5);
                    return;
                }
                catch (Throwable throwable) {
                    return;
                }
            }
            this.l(n11);
            object = this.B();
            ((NotificationManager)object).cancel(n12);
            return;
        }
        object = this.B();
        ((NotificationManager)object).cancel(n12);
    }

    public final void n(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        Object object = sm.f.c.a();
        Object object2 = "download_foreground_service";
        boolean bl = false;
        object = ((f)object).c((String)object2, false);
        if (object != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        }
        c = bl;
        object2 = o0.a(y0.c());
        DownloadNotificationUtils$createNotification$1 downloadNotificationUtils$createNotification$1 = new DownloadNotificationUtils$createNotification$1(downloadBean, null);
        i.d((n0)object2, null, null, downloadNotificationUtils$createNotification$1, 3, null);
    }

    public final void x() {
        n0 n02 = o0.a(y0.b());
        DownloadNotificationUtils$getLatestDownloadVideo$1 downloadNotificationUtils$getLatestDownloadVideo$1 = new DownloadNotificationUtils$getLatestDownloadVideo$1(null);
        i.d(n02, null, null, downloadNotificationUtils$getLatestDownloadVideo$1, 3, null);
    }

    public final int z(DownloadBean object) {
        Intrinsics.h(object, "downloadInfo");
        String string2 = ((DownloadBean)object).getUrl();
        object = ((DownloadBean)object).getResourceId();
        return this.A(string2, (String)object);
    }
}

