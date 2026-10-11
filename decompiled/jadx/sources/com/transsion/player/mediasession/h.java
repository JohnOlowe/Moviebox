package com.transsion.player.mediasession;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.z;
import androidx.media.app.c;
import androidx.media.session.MediaButtonReceiver;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.player.R$mipmap;
import com.transsion.player.R$string;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import m.f;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f57288a = new h();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f57289b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static MediaSessionCompat f57290c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static MediaService f57291d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static MediaItem f57292e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static Integer f57293f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static Bitmap f57294g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static String f57295h = "";

    /* renamed from: i  reason: collision with root package name */
    private static final a f57296i = new a();

    /* compiled from: source */
    public static final class a extends CustomTarget {
        a() {
        }

        public void onLoadCleared(Drawable drawable) {
            i iVar = i.f57297a;
            String a11 = h.f57288a.i();
            iVar.a(a11 + " --> loadAlbum --> onLoadCleared() ---> 加载失败");
        }

        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            i iVar = i.f57297a;
            h hVar = h.f57288a;
            String a11 = hVar.i();
            iVar.a(a11 + " --> loadAlbum --> onLoadFailed() ---> 加载失败");
            h.f57294g = BitmapFactory.decodeResource(Utils.a().getResources(), R$mipmap.player_ic_notification_icon);
            hVar.o(h.f57291d, h.f57292e, h.f57293f, h.f57290c);
        }

        public void onResourceReady(Bitmap bitmap, Transition transition) {
            Intrinsics.h(bitmap, "resource");
            String b11 = h.f57295h;
            MediaItem c11 = h.f57292e;
            if (TextUtils.equals(b11, c11 != null ? c11.getCoverUrl() : null)) {
                h.f57294g = bitmap;
                h.f57288a.o(h.f57291d, h.f57292e, h.f57293f, h.f57290c);
            }
        }
    }

    private h() {
    }

    private final Bitmap h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return q(str);
    }

    /* access modifiers changed from: private */
    public final String i() {
        String simpleName = h.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final String k(String str) {
        return oo.h.c(oo.h.f62920a, str, a0.a(48.0f), true, false, 0, false, false, 120, (Object) null);
    }

    private final void m(MediaService mediaService, MediaItem mediaItem, Integer num, MediaSessionCompat mediaSessionCompat) {
        String str;
        PendingIntent pendingIntent;
        MediaSessionCompat.Token token;
        String subTitle;
        f57291d = mediaService;
        f57292e = mediaItem;
        f57293f = num;
        f57290c = mediaSessionCompat;
        n();
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        NotificationCompat.m mVar = new NotificationCompat.m(a11, "MUSIC_NOTIFICATION_ID");
        String str2 = "VideoPlayer";
        if (mediaItem == null || (str = mediaItem.getTitle()) == null) {
            str = str2;
        }
        NotificationCompat.m q11 = mVar.q(str);
        if (!(mediaItem == null || (subTitle = mediaItem.getSubTitle()) == null)) {
            str2 = subTitle;
        }
        NotificationCompat.m p11 = q11.p(str2);
        Intrinsics.g(p11, "setContentText(...)");
        Bitmap bitmap = f57294g;
        if (bitmap == null) {
            p11.A(BitmapFactory.decodeResource(Utils.a().getResources(), R$mipmap.player_ic_push_small_logo));
        } else {
            p11.A(bitmap);
        }
        p11.u(MusicNotificationBroadcastReceiver.f57281a.a());
        Object obj = null;
        if (mediaItem != null) {
            pendingIntent = mediaItem.getPendingIntent();
        } else {
            pendingIntent = null;
        }
        if (pendingIntent != null) {
            p11.o(mediaItem.getPendingIntent());
        }
        p11.O(1);
        if (num != null && num.intValue() == 3) {
            p11.b(new NotificationCompat.b.a(R$mipmap.player_pause, (CharSequence) "pause", MediaButtonReceiver.a(a11, 2)).a());
        } else {
            p11.b(new NotificationCompat.b.a(R$mipmap.player_play, (CharSequence) MediaItem.MUSIC_FLOAT_STATE_PLAY, MediaButtonReceiver.a(a11, 4)).a());
        }
        c cVar = new c();
        MediaSessionCompat mediaSessionCompat2 = f57290c;
        if (mediaSessionCompat2 != null) {
            token = mediaSessionCompat2.b();
        } else {
            token = null;
        }
        p11.L(cVar.q(token).r(0));
        p11.J(R$mipmap.player_ic_push_small_logo);
        try {
            Notification c11 = p11.c();
            Intrinsics.e(c11);
            c11.flags = 224;
            if (f57289b) {
                if (mediaService != null) {
                    try {
                        obj = mediaService.getSystemService("notification");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return;
                    }
                }
                Intrinsics.f(obj, "null cannot be cast to non-null type android.app.NotificationManager");
                ((NotificationManager) obj).notify(89757, c11);
            } else if (com.blankj.utilcode.util.c.l()) {
                if (mediaService != null) {
                    try {
                        mediaService.startForeground(89757, c11);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
                f57289b = true;
            } else {
                i.f57297a.b("Service is restricted, cannot start foreground.");
            }
        } catch (Throwable unused) {
        }
    }

    private final void n() {
        String str;
        Object obj;
        String str2;
        MediaItem mediaItem = f57292e;
        if (mediaItem != null) {
            str = mediaItem.getCoverUrl();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(f57295h, str)) {
            f57295h = str;
            if (str == null || !StringsKt.c0(str, "http", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.Companion;
                    f57294g = f57288a.h(f57295h);
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                if (Result.m4exceptionOrNullimpl(obj) != null) {
                    f57294g = BitmapFactory.decodeResource(Utils.a().getResources(), R$mipmap.player_ic_push_small_logo);
                }
                m(f57291d, f57292e, f57293f, f57290c);
                return;
            }
            f57294g = null;
            RequestBuilder requestBuilder = (RequestBuilder) ((RequestBuilder) Glide.with((Context) Utils.a()).asBitmap().centerInside()).diskCacheStrategy(DiskCacheStrategy.DATA);
            MediaItem mediaItem2 = f57292e;
            if (mediaItem2 == null || (str2 = mediaItem2.getCoverUrl()) == null) {
                str2 = "";
            }
            Intrinsics.e(requestBuilder.load(k(str2)).into(f57296i));
        }
    }

    private final Bitmap q(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int a11 = a0.a(48.0f);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i11 = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i12 = options.outWidth;
            int i13 = options.outHeight;
            if (i12 > a11 || i13 > a11) {
                if (i13 > a11 || i12 > a11) {
                    float f11 = (float) a11;
                    i11 = Math.round(RangesKt.e(((float) i13) / f11, ((float) i12) / f11));
                }
                options.inSampleSize = i11;
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeFile(str, options);
            }
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(str, options);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    public final int j() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    public final void l() {
        i iVar = i.f57297a;
        String i11 = i();
        iVar.a(i11 + " --> initNotificationChannel() --> 初始化 通知的 渠道");
        Object systemService = Utils.a().getSystemService("notification");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            NotificationChannel a11 = f.a("MUSIC_NOTIFICATION_ID", Utils.a().getString(R$string.player_notification_name), 3);
            a11.setSound((Uri) null, (AudioAttributes) null);
            a11.setDescription("playing media");
            notificationManager.createNotificationChannel(a11);
        }
        MusicNotificationBroadcastReceiver.f57281a.b();
    }

    public final void o(MediaService mediaService, MediaItem mediaItem, Integer num, MediaSessionCompat mediaSessionCompat) {
        if (mediaItem == null) {
            i iVar = i.f57297a;
            String i11 = i();
            iVar.b(i11 + " --> notifyNotification() --> mediaItem == null --> return");
            p();
            return;
        }
        m(mediaService, mediaItem, num, mediaSessionCompat);
    }

    public final void p() {
        MediaService mediaService = f57291d;
        if (mediaService != null) {
            z.a(mediaService, 1);
        }
        Object systemService = Utils.a().getSystemService("notification");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(89757);
        f57289b = false;
    }

    public final void r(boolean z10) {
        f57289b = z10;
    }
}
