package com.transsion.player.mediasession;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class MediaBrowserCompatHelper {

    /* renamed from: h  reason: collision with root package name */
    public static final a f57270h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f57271i = LazyKt.b(new a());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final MediaBrowserCompat.n f57272a = new d();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final MediaControllerCompat.a f57273b = new c();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final MediaBrowserCompat.c f57274c = new b(this);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public MediaBrowserCompat f57275d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public MediaControllerCompat f57276e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List f57277f = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f57278g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MediaBrowserCompatHelper a() {
            return (MediaBrowserCompatHelper) MediaBrowserCompatHelper.f57271i.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends MediaBrowserCompat.c {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MediaBrowserCompatHelper f57279c;

        b(MediaBrowserCompatHelper mediaBrowserCompatHelper) {
            this.f57279c = mediaBrowserCompatHelper;
        }

        public void a() {
            MediaControllerCompat.e eVar;
            String c11;
            super.a();
            try {
                MediaBrowserCompat i11 = this.f57279c.f57275d;
                if (!(i11 == null || (c11 = i11.c()) == null)) {
                    MediaBrowserCompatHelper mediaBrowserCompatHelper = this.f57279c;
                    MediaBrowserCompat i12 = mediaBrowserCompatHelper.f57275d;
                    if (i12 != null) {
                        i12.g(c11);
                    }
                    MediaBrowserCompat i13 = mediaBrowserCompatHelper.f57275d;
                    if (i13 != null) {
                        i13.f(c11, mediaBrowserCompatHelper.f57272a);
                    }
                }
                MediaBrowserCompatHelper mediaBrowserCompatHelper2 = this.f57279c;
                Application a11 = Utils.a();
                MediaBrowserCompat i14 = this.f57279c.f57275d;
                Intrinsics.e(i14);
                mediaBrowserCompatHelper2.f57276e = new MediaControllerCompat((Context) a11, i14.d());
                MediaControllerCompat j11 = this.f57279c.f57276e;
                if (j11 != null) {
                    j11.c(this.f57279c.f57273b);
                }
                MediaBrowserCompatHelper mediaBrowserCompatHelper3 = this.f57279c;
                for (Function1 function1 : this.f57279c.f57277f) {
                    MediaControllerCompat j12 = mediaBrowserCompatHelper3.f57276e;
                    if (j12 != null) {
                        eVar = j12.b();
                    } else {
                        eVar = null;
                    }
                    function1.invoke(eVar);
                }
                this.f57279c.f57277f.clear();
            } catch (Exception e11) {
                e11.printStackTrace();
                i iVar = i.f57297a;
                String stackTraceString = Log.getStackTraceString(e11);
                iVar.a("mediaSource --> connectionCallback --> e = " + stackTraceString);
            } catch (Throwable th2) {
                this.f57279c.f57278g = false;
                throw th2;
            }
            this.f57279c.f57278g = false;
        }

        public void b() {
            super.b();
            this.f57279c.f57278g = false;
        }

        public void c() {
            super.c();
        }
    }

    /* compiled from: source */
    public static final class c extends MediaControllerCompat.a {
        c() {
        }

        public void d(MediaMetadataCompat mediaMetadataCompat) {
            Intrinsics.h(mediaMetadataCompat, TtmlNode.TAG_METADATA);
            super.d(mediaMetadataCompat);
        }

        public void e(PlaybackStateCompat playbackStateCompat) {
            super.e(playbackStateCompat);
        }
    }

    /* compiled from: source */
    public static final class d extends MediaBrowserCompat.n {
        d() {
        }

        public void a(String str, List list) {
            Intrinsics.h(str, "parentId");
            Intrinsics.h(list, "children");
            super.a(str, list);
            i iVar = i.f57297a;
            iVar.a("mediaSource --> subscriptionCallback --> onChildrenLoaded() --> parentId = " + str + " -- children = " + list);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A(MediaControllerCompat.e eVar) {
        if (eVar != null) {
            eVar.c();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final MediaBrowserCompatHelper q() {
        return new MediaBrowserCompatHelper();
    }

    /* access modifiers changed from: private */
    public static final Unit s(MediaItem mediaItem, MediaControllerCompat.e eVar) {
        if (eVar != null) {
            eVar.a("transsion_pause", androidx.core.os.d.b(new Pair("MediaItem", mediaItem)));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit u(MediaItem mediaItem, MediaControllerCompat.e eVar) {
        if (eVar != null) {
            eVar.a("transsion_play", androidx.core.os.d.b(new Pair("MediaItem", mediaItem)));
        }
        return Unit.f74408a;
    }

    private final void w(Function1 function1) {
        p(function1);
    }

    /* access modifiers changed from: private */
    public static final Unit y(MediaControllerCompat.e eVar) {
        if (eVar != null) {
            eVar.b();
        }
        return Unit.f74408a;
    }

    public final void p(Function1 function1) {
        Object d11;
        try {
            Result.Companion companion = Result.Companion;
            MediaBrowserCompat mediaBrowserCompat = this.f57275d;
            Object obj = null;
            if (mediaBrowserCompat == null || !mediaBrowserCompat.e()) {
                if (!this.f57278g) {
                    this.f57278g = true;
                    Application a11 = Utils.a();
                    if (a11 != null) {
                        if (ThreadUtils.j()) {
                            if (function1 != null) {
                                this.f57277f.add(function1);
                            }
                            MediaBrowserCompat mediaBrowserCompat2 = new MediaBrowserCompat(a11, new ComponentName(a11, MediaService.class), this.f57274c, (Bundle) null);
                            this.f57275d = mediaBrowserCompat2;
                            mediaBrowserCompat2.a();
                            d11 = Unit.f74408a;
                        } else {
                            d11 = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MediaBrowserCompatHelper$init$1$2$2(function1, this, a11, (Continuation<? super MediaBrowserCompatHelper$init$1$2$2>) null), 3, (Object) null);
                        }
                        obj = d11;
                    }
                    Result.m1constructorimpl(obj);
                } else if (function1 != null) {
                    this.f57277f.add(function1);
                }
            } else if (function1 != null) {
                MediaControllerCompat mediaControllerCompat = this.f57276e;
                if (mediaControllerCompat != null) {
                    obj = mediaControllerCompat.b();
                }
                function1.invoke(obj);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void r(MediaItem mediaItem) {
        w(new d(mediaItem));
    }

    public final void t(MediaItem mediaItem) {
        w(new b(mediaItem));
    }

    public final void v(String str) {
        Intrinsics.h(str, "mediaId");
    }

    public final void x() {
        w(new c());
    }

    public final void z() {
        w(new e());
    }
}
