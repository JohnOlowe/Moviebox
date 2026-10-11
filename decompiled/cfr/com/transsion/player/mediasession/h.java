/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat$b;
import androidx.core.app.NotificationCompat$b$a;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.NotificationCompat$p;
import androidx.core.app.z;
import androidx.media.session.MediaButtonReceiver;
import androidx.media3.common.util.f0;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.target.Target;
import com.transsion.player.R$mipmap;
import com.transsion.player.R$string;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.MediaService;
import com.transsion.player.mediasession.MusicNotificationBroadcastReceiver;
import com.transsion.player.mediasession.g;
import com.transsion.player.mediasession.h$a;
import com.transsion.player.mediasession.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import m.c;
import m.f;

public final class h {
    public static final h a;
    private static boolean b;
    private static MediaSessionCompat c;
    private static MediaService d;
    private static MediaItem e;
    private static Integer f;
    private static Bitmap g;
    private static String h;
    private static final h$a i;

    static {
        Object object = new h();
        a = object;
        h = "";
        i = object = new h$a();
    }

    private h() {
    }

    public static final /* synthetic */ String a(h h9) {
        return h9.i();
    }

    public static final /* synthetic */ String b() {
        return h;
    }

    public static final /* synthetic */ MediaItem c() {
        return e;
    }

    public static final /* synthetic */ MediaSessionCompat d() {
        return c;
    }

    public static final /* synthetic */ Integer e() {
        return f;
    }

    public static final /* synthetic */ MediaService f() {
        return d;
    }

    public static final /* synthetic */ void g(Bitmap bitmap2) {
        g = bitmap2;
    }

    private final Bitmap h(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return null;
        }
        return this.q(string2);
    }

    private final String i() {
        String string2 = h.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final String k(String string2) {
        int n8 = a0.a(48.0f);
        return oo.h.c(oo.h.a, string2, n8, true, false, 0, false, false, 120, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void m(MediaService object, MediaItem object2, Integer object3, MediaSessionCompat object4) {
        boolean bl;
        int n8;
        int n9;
        Object object5;
        d = object;
        e = object2;
        f = object3;
        c = object4;
        this.n();
        object4 = Utils.a();
        Intrinsics.g(object4, "getApp(...)");
        Object object6 = new NotificationCompat$m((Context)object4, "MUSIC_NOTIFICATION_ID");
        Object object7 = "VideoPlayer";
        if (object2 == null || (object5 = ((MediaItem)object2).getTitle()) == null) {
            object5 = object7;
        }
        object6 = ((NotificationCompat$m)object6).q((CharSequence)object5);
        if (object2 != null && (object5 = ((MediaItem)object2).getSubTitle()) != null) {
            object7 = object5;
        }
        object6 = ((NotificationCompat$m)object6).p((CharSequence)object7);
        Intrinsics.g(object6, "setContentText(...)");
        object7 = g;
        if (object7 == null) {
            object7 = ((Context)Utils.a()).getResources();
            n9 = R$mipmap.player_ic_push_small_logo;
            object7 = BitmapFactory.decodeResource((Resources)object7, n9);
            ((NotificationCompat$m)object6).A((Bitmap)object7);
        } else {
            ((NotificationCompat$m)object6).A((Bitmap)object7);
        }
        object7 = MusicNotificationBroadcastReceiver.a.a();
        ((NotificationCompat$m)object6).u((PendingIntent)object7);
        object7 = null;
        if (object2 != null) {
            object5 = ((MediaItem)object2).getPendingIntent();
        } else {
            n9 = 0;
            object5 = null;
        }
        if (object5 != null) {
            object2 = ((MediaItem)object2).getPendingIntent();
            ((NotificationCompat$m)object6).o((PendingIntent)object2);
        }
        int n10 = 1;
        ((NotificationCompat$m)object6).O(n10);
        if (object3 != null && (n8 = ((Integer)object3).intValue()) == (n9 = 3)) {
            n9 = R$mipmap.player_pause;
            long l8 = 2;
            object4 = MediaButtonReceiver.a((Context)object4, l8);
            String string2 = "pause";
            object3 = new NotificationCompat$b$a(n9, (CharSequence)string2, (PendingIntent)object4);
            object3 = ((NotificationCompat$b$a)object3).a();
            ((NotificationCompat$m)object6).b((NotificationCompat$b)object3);
        } else {
            n9 = R$mipmap.player_play;
            long l9 = 4;
            object4 = MediaButtonReceiver.a((Context)object4, l9);
            String string3 = "play";
            object3 = new NotificationCompat$b$a(n9, (CharSequence)string3, (PendingIntent)object4);
            object3 = ((NotificationCompat$b$a)object3).a();
            ((NotificationCompat$m)object6).b((NotificationCompat$b)object3);
        }
        object3 = new androidx.media.app.c();
        object4 = c;
        if (object4 != null) {
            object4 = ((MediaSessionCompat)object4).b();
        } else {
            bl = false;
            object4 = null;
        }
        object3 = ((androidx.media.app.c)object3).q((MediaSessionCompat$Token)object4);
        bl = false;
        object4 = new int[]{0};
        object3 = ((androidx.media.app.c)object3).r((int[])object4);
        ((NotificationCompat$m)object6).L((NotificationCompat$p)object3);
        n8 = R$mipmap.player_ic_push_small_logo;
        ((NotificationCompat$m)object6).J(n8);
        try {
            object3 = ((NotificationCompat$m)object6).c();
        }
        catch (Throwable throwable) {
            return;
        }
        Intrinsics.e(object3);
        ((Notification)object3).flags = 224;
        bl = b;
        object6 = "null cannot be cast to non-null type android.app.NotificationManager";
        object5 = "notification";
        int n11 = 89757;
        if (bl) {
            Throwable throwable2;
            block23: {
                if (object != null) {
                    try {
                        object7 = ((Context)object).getSystemService((String)object5);
                    }
                    catch (Throwable throwable2) {
                        break block23;
                    }
                }
                Intrinsics.f(object7, (String)object6);
                object7 = (NotificationManager)object7;
                ((NotificationManager)object7).notify(n11, (Notification)object3);
                return;
            }
            throwable2.printStackTrace();
            return;
        }
        bl = com.blankj.utilcode.util.c.l();
        if (!bl) {
            object = com.transsion.player.mediasession.i.a;
            object2 = "Service is restricted, cannot start foreground.";
            ((i)object).b((String)object2);
            return;
        }
        if (object != null) {
            try {
                ((Service)object).startForeground(n11, (Notification)object3);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                try {
                    object = ((Context)object).getSystemService((String)object5);
                    Intrinsics.f(object, (String)object6);
                    object = (NotificationManager)object;
                    ((NotificationManager)object).notify(n11, (Notification)object3);
                }
                catch (Throwable throwable3) {
                    throwable3.printStackTrace();
                }
            }
        }
        b = n10;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void n() {
        boolean bl;
        Object object = e;
        int n8 = 0;
        Object object2 = null;
        if (object != null) {
            object = ((MediaItem)object).getCoverUrl();
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        if (bl2) {
            return;
        }
        Object object3 = h;
        bl2 = TextUtils.equals((CharSequence)object3, (CharSequence)object);
        if (bl2) {
            return;
        }
        h = object;
        if (object != null) {
            object3 = null;
            String string2 = "http";
            int n9 = 2;
            bl = StringsKt.c0((CharSequence)object, string2, false, n9, null);
            if (bl == (bl2 = true)) {
                g = null;
                object = (RequestBuilder)Glide.with(Utils.a()).asBitmap().centerInside();
                object2 = DiskCacheStrategy.DATA;
                object = (RequestBuilder)((BaseRequestOptions)object).diskCacheStrategy((DiskCacheStrategy)object2);
                object2 = e;
                if (object2 == null || (object2 = ((MediaItem)object2).getCoverUrl()) == null) {
                    object2 = "";
                }
                object2 = this.k((String)object2);
                object = ((RequestBuilder)object).load((String)object2);
                object2 = i;
                object = ((RequestBuilder)object).into((Target)object2);
                Intrinsics.e(object);
                return;
            }
        }
        object = Result.Companion;
        object = a;
        object2 = h;
        object = super.h((String)object2);
        g = object;
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object = ((Context)Utils.a()).getResources();
            n8 = R$mipmap.player_ic_push_small_logo;
            g = object = BitmapFactory.decodeResource((Resources)object, n8);
        }
        object = d;
        object2 = e;
        object3 = f;
        MediaSessionCompat mediaSessionCompat = c;
        this.m((MediaService)object, (MediaItem)object2, (Integer)object3, mediaSessionCompat);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Bitmap q(String string2) {
        Throwable throwable2;
        block6: {
            int n8;
            BitmapFactory.Options options;
            block5: {
                int n9;
                int n10;
                float f9;
                int n11 = TextUtils.isEmpty(string2);
                if (n11 != 0) {
                    return null;
                }
                float f10 = 48.0f;
                n11 = a0.a(f10);
                try {
                    options = new BitmapFactory.Options();
                    n8 = 1;
                    f9 = Float.MIN_VALUE;
                    options.inJustDecodeBounds = n8;
                    BitmapFactory.decodeFile(string2, options);
                    n10 = options.outWidth;
                    n9 = options.outHeight;
                    if (n10 <= n11 && n9 <= n11) {
                        options.inJustDecodeBounds = false;
                        return BitmapFactory.decodeFile(string2, options);
                    }
                    if (n9 <= n11 && n10 <= n11) break block5;
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                f9 = n9;
                f10 = n11;
                f9 /= f10;
                float f11 = (float)n10 / f10;
                f10 = RangesKt.e(f9, f11);
                n8 = Math.round(f10);
            }
            options.inSampleSize = n8;
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeFile(string2, options);
        }
        throwable2.printStackTrace();
        return null;
    }

    public final int j() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    public final void l() {
        Object object = com.transsion.player.mediasession.i.a;
        Object object2 = this.i();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object2);
        charSequence.append(" --> initNotificationChannel() --> \u521d\u59cb\u5316 \u901a\u77e5\u7684 \u6e20\u9053");
        object2 = charSequence.toString();
        ((i)object).a((String)object2);
        object = ((Context)Utils.a()).getSystemService("notification");
        object2 = "null cannot be cast to non-null type android.app.NotificationManager";
        Intrinsics.f(object, (String)object2);
        object = (NotificationManager)object;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            g0.a();
            object2 = Utils.a();
            n9 = R$string.player_notification_name;
            object2 = ((Context)object2).getString(n9);
            String string2 = "MUSIC_NOTIFICATION_ID";
            object2 = m.f.a(string2, (CharSequence)object2, 3);
            n9 = 0;
            com.transsion.player.mediasession.g.a((NotificationChannel)object2, null, null);
            charSequence = "playing media";
            f0.a((NotificationChannel)object2, (String)charSequence);
            m.c.a((NotificationManager)object, (NotificationChannel)object2);
        }
        MusicNotificationBroadcastReceiver.a.b();
    }

    public final void o(MediaService object, MediaItem object2, Integer comparable, MediaSessionCompat mediaSessionCompat) {
        if (object2 == null) {
            object = com.transsion.player.mediasession.i.a;
            object2 = this.i();
            comparable = new Comparable<Integer>();
            ((StringBuilder)comparable).append((String)object2);
            ((StringBuilder)comparable).append(" --> notifyNotification() --> mediaItem == null --> return");
            object2 = ((StringBuilder)comparable).toString();
            ((i)object).b((String)object2);
            this.p();
            return;
        }
        this.m((MediaService)object, (MediaItem)object2, (Integer)comparable, mediaSessionCompat);
    }

    public final void p() {
        Object object = d;
        if (object != null) {
            int n8 = 1;
            z.a((Service)object, n8);
        }
        object = ((Context)Utils.a()).getSystemService("notification");
        Intrinsics.f(object, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager)object).cancel(89757);
        b = false;
    }

    public final void r(boolean bl) {
        b = bl;
    }
}

