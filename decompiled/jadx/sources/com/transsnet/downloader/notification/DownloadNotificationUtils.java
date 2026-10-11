package com.transsnet.downloader.notification;

import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.app.t;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.n;
import com.transsion.lib.push.R$dimen;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsnet.downloader.guard.DownloadGuard;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import ej.f;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class DownloadNotificationUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final DownloadNotificationUtils f2257a = new DownloadNotificationUtils();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f2258b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private static boolean f2259c = true;

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f2260d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private static int f2261e;

    /* renamed from: f  reason: collision with root package name */
    private static String f2262f = "";

    /* compiled from: source */
    public static final class a extends CustomTarget {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadBean f71508a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f71509b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f71510c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f71511d;

        a(DownloadBean downloadBean, boolean z10, String str, String str2) {
            this.f71508a = downloadBean;
            this.f71509b = z10;
            this.f71510c = str;
            this.f71511d = str2;
        }

        public void onLoadCleared(Drawable drawable) {
            a.C0299a.f(lg.a.f27369a, "download_notify", "onFailure", false, 4, (Object) null);
        }

        public void onResourceReady(Bitmap bitmap, Transition transition) {
            PendingIntent i11;
            NotificationCompat.m mVar;
            Bitmap bitmap2 = bitmap;
            Intrinsics.h(bitmap2, "resource");
            a.C0299a.f(lg.a.f27369a, "download_notify", "onSuccess", false, 4, (Object) null);
            int i12 = Build.VERSION.SDK_INT;
            int i13 = i12 >= 31 ? 67108864 : ASTNode.NOJIT;
            DownloadNotificationUtils downloadNotificationUtils = DownloadNotificationUtils.f2257a;
            int z10 = downloadNotificationUtils.z(this.f71508a);
            int i14 = z10 + 1;
            IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
            if (iPushProvider != null) {
                String g11 = downloadNotificationUtils.v(this.f71508a);
                int status = this.f71508a.getStatus();
                PendingIntent f11 = downloadNotificationUtils.t(iPushProvider, i14, this.f71508a, i13);
                if (this.f71508a.getType() == 1) {
                    i11 = downloadNotificationUtils.s(iPushProvider, i14, this.f71508a, i13);
                } else {
                    i11 = downloadNotificationUtils.C(iPushProvider, i14, this.f71508a, i13);
                }
                PendingIntent pendingIntent = i11;
                String j11 = this.f71509b ? downloadNotificationUtils.D(status) : this.f71510c;
                if (!this.f71509b) {
                    g11 = this.f71511d;
                }
                String str = g11;
                if (i12 >= 31) {
                    RemoteViews remoteViews = new RemoteViews(Utils.a().getPackageName(), R$layout.push_notification_custom_left_pic_s_small);
                    remoteViews.setTextViewText(R$id.notification_title_tv, j11);
                    remoteViews.setTextViewText(R$id.notification_content_tv, str);
                    remoteViews.setImageViewResource(R$id.iv_icon, R$mipmap.icon_play_white);
                    remoteViews.setTextViewText(R$id.tv_tips, Utils.a().getString(R$string.play));
                    remoteViews.setOnClickPendingIntent(R$id.ll_download, pendingIntent);
                    int dimension = (int) Utils.a().getResources().getDimension(R$dimen.push_notification_transition_rectangle_img_width);
                    int dimension2 = (int) Utils.a().getResources().getDimension(R$dimen.push_notification_transition_rectangle_img_height);
                    a aVar = a.f71513a;
                    Application a11 = Utils.a();
                    Intrinsics.g(a11, "getApp(...)");
                    String str2 = str;
                    Bitmap d11 = a.d(aVar, a11, bitmap, dimension, dimension2, false, 0, 32, (Object) null);
                    RemoteViews remoteViews2 = new RemoteViews(Utils.a().getPackageName(), R$layout.push_notification_custom_left_pic_s_big);
                    String str3 = j11;
                    remoteViews2.setTextViewText(R$id.notification_title_tv, str3);
                    remoteViews2.setTextViewText(R$id.notification_content_tv, str2);
                    remoteViews2.setImageViewBitmap(R$id.notification_content_image, d11);
                    remoteViews2.setImageViewResource(R$id.iv_icon, R$mipmap.icon_play_white);
                    remoteViews2.setTextViewText(R$id.tv_tips, Utils.a().getString(R$string.play));
                    remoteViews2.setOnClickPendingIntent(R$id.ll_download, pendingIntent);
                    mVar = new NotificationCompat.m(Utils.a(), "download_service").J(R$drawable.push_small_logo).q(str3).p(str2).o(f11).l(true).s(remoteViews).r(remoteViews2);
                } else {
                    String str4 = str;
                    String str5 = j11;
                    RemoteViews remoteViews3 = new RemoteViews(Utils.a().getPackageName(), R$layout.push_notification_custom_left_pic);
                    remoteViews3.setTextViewText(R$id.notification_title_tv, str5);
                    remoteViews3.setTextViewText(R$id.notification_content_tv, str4);
                    remoteViews3.setImageViewBitmap(R$id.notification_content_image, bitmap2);
                    remoteViews3.setImageViewResource(R$id.iv_icon, R$mipmap.icon_play_white);
                    remoteViews3.setTextViewText(R$id.tv_tips, Utils.a().getString(R$string.play));
                    remoteViews3.setOnClickPendingIntent(R$id.ll_download, pendingIntent);
                    remoteViews3.setLong(R$id.time, "setTime", System.currentTimeMillis());
                    mVar = new NotificationCompat.m(Utils.a(), "download_service_high").J(R$drawable.push_small_logo).o(f11).q(str5).p(str4).l(true).s(remoteViews3);
                }
                Intrinsics.e(mVar);
                downloadNotificationUtils.B().cancel(z10);
                try {
                    Result.Companion companion = Result.Companion;
                    t.d(Utils.a()).f(i14, mVar.c());
                    Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m1constructorimpl(ResultKt.a(th2));
                }
                if (!this.f71509b) {
                    com.transsion.push.utils.t.f2027a.b().putLong("download_play_notification_time", System.currentTimeMillis());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b implements rp.b {
        b() {
        }

        public void a() {
            DownloadNotificationUtils downloadNotificationUtils = DownloadNotificationUtils.f2257a;
            if (downloadNotificationUtils.m()) {
                downloadNotificationUtils.x();
            }
        }
    }

    private DownloadNotificationUtils() {
    }

    /* access modifiers changed from: private */
    public final NotificationManager B() {
        return (NotificationManager) f2260d.getValue();
    }

    /* access modifiers changed from: private */
    public final PendingIntent C(IPushProvider iPushProvider, int i11, DownloadBean downloadBean, int i12) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        a12.putExtra("notification_id", i11);
        a12.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
        a12.putExtra("msg_type", PushMsgType.DOWNLOAD_PUSH.getType());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        a12.putExtra("msg_id", sb2.toString());
        a12.addFlags(603979776);
        a12.setAction("android.intent.action.VIEW");
        StringBuilder sb3 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb3.append("&channel=download_notification");
        if (downloadBean.isShotTV()) {
            if (downloadBean.isUGCVideo()) {
                sb3.append("/ugc_video/detail");
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("id");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getUgcVideoId());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("videoStyle");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("id");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getUgcVideoId());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("collection_id");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getUgcVideoCollectionId());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("ops");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getOps());
            } else {
                sb3.append(ls.a.f75642a.b());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("id");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getSubjectId());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("ep");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getEp());
                sb3.append(UrlUtils.AND_MARK);
                sb3.append("ops");
                sb3.append(UrlUtils.EQUAL_MARK);
                sb3.append(downloadBean.getOps());
            }
        } else if (!downloadBean.isUGCVideo()) {
            sb3.append("/video/detail");
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_local_path");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getPath());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_name");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getName());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_resource_id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getResourceId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_post_id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getPostId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_subject_id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getSubjectId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_page_from");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(PushMsgSource.SOURCE_PUSH);
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("extra_is_series");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.isSeries());
        } else if (downloadBean.getUgcVideoIsVertical()) {
            sb3.append("/ugc_video/detail");
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getUgcVideoId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("videoStyle");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("resource_id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getResourceId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("ops");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getOps());
        } else {
            sb3.append("/ugc_video/local_detail");
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getUgcVideoId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("resource_id");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getResourceId());
            sb3.append(UrlUtils.AND_MARK);
            sb3.append("ops");
            sb3.append(UrlUtils.EQUAL_MARK);
            sb3.append(downloadBean.getOps());
        }
        a12.setData(Uri.parse(sb3.toString()));
        PendingIntent activity = PendingIntent.getActivity(Utils.a(), 0, a12, i12);
        Intrinsics.g(activity, "getActivity(...)");
        return activity;
    }

    /* access modifiers changed from: private */
    public final String D(int i11) {
        Application a11 = Utils.a();
        if (i11 == 3) {
            String string = a11.getString(com.transsnet.downloader.R$string.notification_download_waiting);
            Intrinsics.g(string, "getString(...)");
            return string;
        } else if (i11 == 4) {
            String string2 = a11.getString(com.transsnet.downloader.R$string.notification_download_paused);
            Intrinsics.g(string2, "getString(...)");
            return string2;
        } else if (i11 == 5) {
            String string3 = a11.getString(com.transsnet.downloader.R$string.notification_download_success);
            Intrinsics.g(string3, "getString(...)");
            return string3;
        } else if (i11 != 6) {
            return "";
        } else {
            String string4 = a11.getString(com.transsnet.downloader.R$string.notification_download_failed);
            Intrinsics.g(string4, "getString(...)");
            return string4;
        }
    }

    /* access modifiers changed from: private */
    public static final NotificationManager F() {
        Object systemService = Utils.a().getSystemService("notification");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    /* access modifiers changed from: private */
    public final void H(DownloadBean downloadBean) {
        if (downloadBean.getLastPlayTimeStamp() == 0) {
            String string = Utils.a().getString(com.transsnet.downloader.R$string.notification_download_complete);
            Intrinsics.g(string, "getString(...)");
            String string2 = Utils.a().getString(com.transsnet.downloader.R$string.notification_download_watch_tip, new Object[]{v(downloadBean)});
            Intrinsics.g(string2, "getString(...)");
            o(downloadBean, false, string, string2);
            return;
        }
        Long duration = downloadBean.getDuration();
        if (duration != null) {
            long longValue = duration.longValue();
            if (longValue > 0 && ((double) (((((float) downloadBean.getReadProgress()) * 1.0f) / ((float) longValue)) * 1.0f)) < 0.8d) {
                String string3 = Utils.a().getString(com.transsnet.downloader.R$string.notification_continue_watching);
                Intrinsics.g(string3, "getString(...)");
                Application a11 = Utils.a();
                int i11 = com.transsnet.downloader.R$string.notification_download_continue_tip;
                DownloadNotificationUtils downloadNotificationUtils = f2257a;
                String string4 = a11.getString(i11, new Object[]{downloadNotificationUtils.v(downloadBean)});
                Intrinsics.g(string4, "getString(...)");
                downloadNotificationUtils.o(downloadBean, false, string3, string4);
            }
        }
    }

    private final void l(int i11) {
        B().cancel(i11);
    }

    /* access modifiers changed from: private */
    public final boolean m() {
        boolean f11 = c0.f(com.transsion.push.utils.t.f2027a.b().getLong("download_play_notification_time", 0));
        int i11 = Calendar.getInstance().get(11);
        if (19 > i11 || i11 >= 21 || f11) {
            return false;
        }
        return true;
    }

    private final void o(DownloadBean downloadBean, boolean z10, String str, String str2) {
        try {
            RequestBuilder requestBuilder = (RequestBuilder) Glide.with((Context) Utils.a()).asBitmap().diskCacheStrategy(DiskCacheStrategy.DATA);
            f.a aVar = f.f61182a;
            String cover = downloadBean.getCover();
            if (cover == null) {
                cover = "";
            }
            Intrinsics.e(requestBuilder.load(f.a.e(aVar, cover, y.a() - dk.a.b(80), true, false, 8, (Object) null)).into(new a(downloadBean, z10, str, str2)));
        } catch (Exception unused) {
            a.C0299a.f(lg.a.f27369a, "DownloadNotificationUtils", "onFailure", false, 4, (Object) null);
        }
    }

    static /* synthetic */ void p(DownloadNotificationUtils downloadNotificationUtils, DownloadBean downloadBean, boolean z10, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        downloadNotificationUtils.o(downloadBean, z10, str, str2);
    }

    /* access modifiers changed from: private */
    public final void q(DownloadBean downloadBean) {
    }

    /* access modifiers changed from: private */
    public static final g r() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public final PendingIntent s(IPushProvider iPushProvider, int i11, DownloadBean downloadBean, int i12) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        a12.putExtra("notification_id", i11);
        a12.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
        a12.putExtra("msg_type", PushMsgType.DOWNLOAD_PUSH.getType());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        a12.putExtra("msg_id", sb2.toString());
        a12.addFlags(603979776);
        a12.setAction("android.intent.action.VIEW");
        a12.setData(Uri.parse("oneroom://com.community.oneroom?type=/movie/detail" + UrlUtils.AND_MARK + "id" + UrlUtils.EQUAL_MARK + downloadBean.getSubjectId() + UrlUtils.AND_MARK + "autoPlay" + UrlUtils.EQUAL_MARK + true + "&channel=download_notification" + UrlUtils.AND_MARK + "resourceId" + UrlUtils.EQUAL_MARK + downloadBean.getResourceId()));
        return PendingIntent.getActivity(Utils.a(), 0, a12, i12);
    }

    /* access modifiers changed from: private */
    public final PendingIntent t(IPushProvider iPushProvider, int i11, DownloadBean downloadBean, int i12) {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        a12.putExtra("notification_id", i11);
        a12.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
        a12.putExtra("msg_type", PushMsgType.DOWNLOAD_PUSH.getType());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        a12.putExtra("msg_id", sb2.toString());
        a12.addFlags(603979776);
        a12.setAction("android.intent.action.VIEW");
        a12.setData(Uri.parse("oneroom://com.community.oneroom?type=" + "/download/panel_activity" + UrlUtils.AND_MARK + "download_notify" + UrlUtils.EQUAL_MARK + 10 + "&channel=download_notification" + UrlUtils.AND_MARK + OfflineConstantsKt.TRACK_KEY_PRE_DOWNLOAD_STATUS + UrlUtils.EQUAL_MARK + downloadBean.getStatus()));
        PendingIntent activity = PendingIntent.getActivity(Utils.a(), 0, a12, i12);
        Intrinsics.g(activity, "getActivity(...)");
        return activity;
    }

    private final int u() {
        if (Build.VERSION.SDK_INT < 31) {
            return com.transsnet.downloader.R$layout.notification_other_status;
        }
        return com.transsnet.downloader.R$layout.notification_other_status_v12;
    }

    /* access modifiers changed from: private */
    public final String v(DownloadBean downloadBean) {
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

    private final int w() {
        if (Build.VERSION.SDK_INT < 31) {
            return com.transsnet.downloader.R$layout.notification_downloading;
        }
        return com.transsnet.downloader.R$layout.notification_downloading_v12;
    }

    private final NotificationCompat.m y(int i11, DownloadBean downloadBean) {
        int i12;
        long j11;
        long j12;
        long j13;
        Long size;
        if (Build.VERSION.SDK_INT >= 31) {
            i12 = 67108864;
        } else {
            i12 = ASTNode.NOJIT;
        }
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        if (iPushProvider == null) {
            return null;
        }
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        a12.putExtra("notification_id", sb2.toString());
        a12.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
        a12.putExtra("msg_type", PushMsgType.DOWNLOAD_PUSH.getType());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i11);
        a12.putExtra("msg_id", sb3.toString());
        a12.addFlags(603979776);
        a12.setData(Uri.parse("oneroom://com.community.oneroom?type=" + "/download/panel_activity" + UrlUtils.AND_MARK + "download_notify" + UrlUtils.EQUAL_MARK + 10 + "&channel=download_notification" + UrlUtils.AND_MARK + OfflineConstantsKt.TRACK_KEY_PRE_DOWNLOAD_STATUS + UrlUtils.EQUAL_MARK + downloadBean.getStatus()));
        PendingIntent activity = PendingIntent.getActivity(Utils.a(), 0, a12, i12);
        String v11 = v(downloadBean);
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
        int i13 = (int) ((progress / ((float) j13)) * ((float) 100));
        if (i13 > 100) {
            i13 = 100;
        }
        RemoteViews remoteViews = new RemoteViews(Utils.a().getPackageName(), w());
        remoteViews.setProgressBar(com.transsnet.downloader.R$id.progress, 100, i13, false);
        remoteViews.setTextViewText(com.transsnet.downloader.R$id.tv_name, v11);
        remoteViews.setTextViewText(com.transsnet.downloader.R$id.tv_size, oh.b.a(j11, 1) + "/" + oh.b.a(j14, 1));
        NotificationCompat.m r11 = new NotificationCompat.m(Utils.a(), "download_service").J(R$drawable.push_small_logo).q(D(downloadBean.getStatus())).p(v11).o(activity).l(false).s(remoteViews).r(remoteViews);
        Intrinsics.g(r11, "setCustomBigContentView(...)");
        return r11;
    }

    public final int A(String str, String str2) {
        Intrinsics.h(str, "url");
        if (str2 == null) {
            str2 = str;
        }
        int abs = Math.abs(str2.hashCode());
        if (abs <= 0) {
            return Math.abs(str.hashCode());
        }
        return abs;
    }

    public final void E() {
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            B().createNotificationChannel(m.f.a("download_service", Utils.a().getString(com.transsnet.downloader.R$string.download_notifications_name), 2));
            g0.a();
            B().createNotificationChannel(m.f.a("download_service_high", Utils.a().getString(com.transsnet.downloader.R$string.download_success_notifications_name), 4));
        }
    }

    public final void G() {
        if (m()) {
            x();
        } else {
            rp.a.f63083a.c(new b());
        }
    }

    public final void I(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        int z10 = z(downloadBean);
        int i11 = z10 + 1;
        int status = downloadBean.getStatus();
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        if (!downloadBean.isDownloading()) {
            a.C0299a aVar = lg.a.f27369a;
            String totalTitleName = downloadBean.getTotalTitleName();
            a.C0299a.f(aVar, "download_notify", "updateCustomView, status = " + status + "， name = " + totalTitleName, false, 4, (Object) null);
            if (f2261e == status && Intrinsics.c(f2262f, resourceId)) {
                a.C0299a.f(aVar, "download_notify", "updateCustomView, return", false, 4, (Object) null);
                return;
            }
        }
        f2261e = status;
        f2262f = resourceId;
        if (status == 3) {
            l(z10);
            B().cancel(i11);
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String totalTitleName2 = downloadBean.getTotalTitleName();
        a.C0299a.f(aVar2, "download_notify", "updateCustomView--- 2, status = " + status + "， name = " + totalTitleName2, false, 4, (Object) null);
        DownloadGuard.f71449a.p(downloadBean);
        if (status != 6 || (!downloadBean.isNoNetError() && m.f34545a.e())) {
            String v11 = v(downloadBean);
            if (status == 1 || status == 2) {
                B().cancel(i11);
            } else if (status == 5) {
                p(this, downloadBean, false, (String) null, (String) null, 14, (Object) null);
            } else if (status == 7 || status == 57) {
                l(z10);
                B().cancel(i11);
            } else {
                l(z10);
                RemoteViews remoteViews = new RemoteViews(Utils.a().getPackageName(), u());
                remoteViews.setTextViewText(com.transsnet.downloader.R$id.tv_status, D(downloadBean.getStatus()));
                remoteViews.setTextViewText(com.transsnet.downloader.R$id.tv_name, v11);
                NotificationCompat.m y10 = y(i11, downloadBean);
                if (y10 != null) {
                    try {
                        y10.l(true);
                        y10.s(remoteViews).r(remoteViews);
                        String totalTitleName3 = downloadBean.getTotalTitleName();
                        a.C0299a.v(aVar2, "download_notify", "updateCustomView--- 3, status = " + status + "， name = " + totalTitleName3, false, 4, (Object) null);
                        t.d(Utils.a()).f(i11, y10.c());
                    } catch (Throwable unused) {
                    }
                }
            }
        } else {
            a.C0299a.f(aVar2, "download_notify", "updateCustomView--- 无网错误不出通知", false, 4, (Object) null);
            l(z10);
            B().cancel(i11);
        }
    }

    public final void n(DownloadBean downloadBean) {
        String value;
        Boolean m12;
        Intrinsics.h(downloadBean, "downloadInfo");
        boolean z10 = false;
        ConfigBean c11 = sm.f.f2508c.a().c("download_foreground_service", false);
        if (!(c11 == null || (value = c11.getValue()) == null || (m12 = StringsKt.m1(value)) == null)) {
            z10 = m12.booleanValue();
        }
        f2259c = z10;
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadNotificationUtils$createNotification$1(downloadBean, (Continuation<? super DownloadNotificationUtils$createNotification$1>) null), 3, (Object) null);
    }

    public final void x() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadNotificationUtils$getLatestDownloadVideo$1((Continuation<? super DownloadNotificationUtils$getLatestDownloadVideo$1>) null), 3, (Object) null);
    }

    public final int z(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "downloadInfo");
        return A(downloadBean.getUrl(), downloadBean.getResourceId());
    }
}
