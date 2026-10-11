/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaBrowserCompat$c;
import android.support.v4.media.MediaBrowserCompat$n;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaControllerCompat$a;
import android.support.v4.media.session.MediaControllerCompat$e;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.player.mediasession.MediaBrowserCompatHelper$a;
import com.transsion.player.mediasession.MediaBrowserCompatHelper$init$1$2$2;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.MediaService;
import com.transsion.player.mediasession.a;
import com.transsion.player.mediasession.b;
import com.transsion.player.mediasession.c;
import com.transsion.player.mediasession.d;
import com.transsion.player.mediasession.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class MediaBrowserCompatHelper {
    public static final MediaBrowserCompatHelper$a h;
    private static final Lazy i;
    private final MediaBrowserCompat$n a;
    private final MediaControllerCompat$a b;
    private final MediaBrowserCompat$c c;
    private MediaBrowserCompat d;
    private MediaControllerCompat e;
    private List f;
    private boolean g;

    static {
        Object object = new MediaBrowserCompatHelper$a(null);
        h = object;
        object = new a();
        i = LazyKt.b((Function0)object);
    }

    public MediaBrowserCompatHelper() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList = new ArrayList();
        this.b = arrayList;
        arrayList = new ArrayList(this);
        this.c = arrayList;
        this.f = arrayList = new ArrayList();
    }

    private static final Unit A(MediaControllerCompat$e mediaControllerCompat$e) {
        if (mediaControllerCompat$e != null) {
            mediaControllerCompat$e.c();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit a(MediaControllerCompat$e mediaControllerCompat$e) {
        return MediaBrowserCompatHelper.y(mediaControllerCompat$e);
    }

    public static /* synthetic */ Unit b(MediaItem mediaItem, MediaControllerCompat$e mediaControllerCompat$e) {
        return MediaBrowserCompatHelper.s(mediaItem, mediaControllerCompat$e);
    }

    public static /* synthetic */ Unit c(MediaControllerCompat$e mediaControllerCompat$e) {
        return MediaBrowserCompatHelper.A(mediaControllerCompat$e);
    }

    public static /* synthetic */ MediaBrowserCompatHelper d() {
        return MediaBrowserCompatHelper.q();
    }

    public static /* synthetic */ Unit e(MediaItem mediaItem, MediaControllerCompat$e mediaControllerCompat$e) {
        return MediaBrowserCompatHelper.u(mediaItem, mediaControllerCompat$e);
    }

    public static final /* synthetic */ MediaBrowserCompat$c f(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.c;
    }

    public static final /* synthetic */ List g(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.f;
    }

    public static final /* synthetic */ Lazy h() {
        return i;
    }

    public static final /* synthetic */ MediaBrowserCompat i(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.d;
    }

    public static final /* synthetic */ MediaControllerCompat j(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.e;
    }

    public static final /* synthetic */ MediaControllerCompat$a k(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.b;
    }

    public static final /* synthetic */ MediaBrowserCompat$n l(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
        return mediaBrowserCompatHelper.a;
    }

    public static final /* synthetic */ void m(MediaBrowserCompatHelper mediaBrowserCompatHelper, boolean bl) {
        mediaBrowserCompatHelper.g = bl;
    }

    public static final /* synthetic */ void n(MediaBrowserCompatHelper mediaBrowserCompatHelper, MediaBrowserCompat mediaBrowserCompat) {
        mediaBrowserCompatHelper.d = mediaBrowserCompat;
    }

    public static final /* synthetic */ void o(MediaBrowserCompatHelper mediaBrowserCompatHelper, MediaControllerCompat mediaControllerCompat) {
        mediaBrowserCompatHelper.e = mediaControllerCompat;
    }

    private static final MediaBrowserCompatHelper q() {
        MediaBrowserCompatHelper mediaBrowserCompatHelper = new MediaBrowserCompatHelper();
        return mediaBrowserCompatHelper;
    }

    private static final Unit s(MediaItem object, MediaControllerCompat$e mediaControllerCompat$e) {
        if (mediaControllerCompat$e != null) {
            Object object2 = new Pair("MediaItem", object);
            int n8 = 1;
            object = new Pair[n8];
            object[0] = object2;
            object = androidx.core.os.d.b(object);
            object2 = "transsion_pause";
            mediaControllerCompat$e.a((String)object2, (Bundle)object);
        }
        return Unit.a;
    }

    private static final Unit u(MediaItem object, MediaControllerCompat$e mediaControllerCompat$e) {
        if (mediaControllerCompat$e != null) {
            Object object2 = new Pair("MediaItem", object);
            int n8 = 1;
            object = new Pair[n8];
            object[0] = object2;
            object = androidx.core.os.d.b(object);
            object2 = "transsion_play";
            mediaControllerCompat$e.a((String)object2, (Bundle)object);
        }
        return Unit.a;
    }

    private final void w(Function1 function1) {
        this.p(function1);
    }

    private static final Unit y(MediaControllerCompat$e mediaControllerCompat$e) {
        if (mediaControllerCompat$e != null) {
            mediaControllerCompat$e.b();
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void p(Function1 object) {
        Throwable throwable2;
        block9: {
            boolean bl;
            Object object2;
            boolean bl2;
            Object object3;
            block7: {
                block8: {
                    try {
                        object3 = Result.Companion;
                        object3 = this.d;
                        bl2 = true;
                        object2 = null;
                        if (object3 == null || (bl = ((MediaBrowserCompat)object3).e()) != bl2) break block7;
                        if (object == null) return;
                        object3 = this.e;
                        if (object3 == null) break block8;
                        object2 = ((MediaControllerCompat)object3).b();
                    }
                    catch (Throwable throwable2) {
                        break block9;
                    }
                }
                object.invoke(object2);
                return;
            }
            bl = this.g;
            if (bl) {
                if (object == null) return;
                object3 = this.f;
                object3.add(object);
                return;
            }
            this.g = bl2;
            object3 = Utils.a();
            if (object3 != null) {
                bl2 = ThreadUtils.j();
                if (bl2) {
                    Object object4;
                    if (object != null) {
                        object4 = this.f;
                        object4.add(object);
                    }
                    Object object5 = MediaService.class;
                    object4 = new ComponentName((Context)object3, (Class<?>)object5);
                    object5 = this.c;
                    this.d = object = new MediaBrowserCompat((Context)object3, (ComponentName)object4, (MediaBrowserCompat$c)object5, null);
                    ((MediaBrowserCompat)object).a();
                    object = Unit.a;
                } else {
                    a2 a22 = y0.c();
                    n0 n02 = o0.a(a22);
                    MediaBrowserCompatHelper$init$1$2$2 mediaBrowserCompatHelper$init$1$2$2 = new MediaBrowserCompatHelper$init$1$2$2((Function1)object, this, (Application)object3, null);
                    int n8 = 3;
                    object = kotlinx.coroutines.i.d(n02, null, null, mediaBrowserCompatHelper$init$1$2$2, n8, null);
                }
                object2 = object;
            }
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
    }

    public final void r(MediaItem mediaItem) {
        d d9 = new d(mediaItem);
        this.w(d9);
    }

    public final void t(MediaItem mediaItem) {
        b b9 = new b(mediaItem);
        this.w(b9);
    }

    public final void v(String string2) {
        Intrinsics.h(string2, "mediaId");
    }

    public final void x() {
        c c9 = new c();
        this.w(c9);
    }

    public final void z() {
        e e9 = new e();
        this.w(e9);
    }
}

