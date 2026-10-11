package com.transsion.postdetail.shorttv;

import ak.k;
import ak.t;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import bg.b;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.therouter.router.RouteItem;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ox.e;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1992a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Lazy f1993b = LazyKt.b(new b());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            return (c) c.f1993b.getValue();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final c c() {
        return new c();
    }

    public final void d(RouteItem routeItem, b bVar) {
        Object obj;
        Object obj2;
        Intrinsics.h(routeItem, "postcard");
        Intrinsics.h(bVar, "callback");
        Iterator it = l.f1671a.m().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String localClassName = ((Activity) obj).getLocalClassName();
            Intrinsics.g(localClassName, "getLocalClassName(...)");
            if (StringsKt.c0(localClassName, "MainActivity", false, 2, (Object) null)) {
                break;
            }
        }
        Activity activity = (Activity) obj;
        if (activity == null) {
            activity = l.f1671a.o();
        }
        if (Intrinsics.c(routeItem.getPath(), "/movie/detail")) {
            try {
                Bundle extras = routeItem.getExtras();
                extras.putLong("ts_enter", SystemClock.elapsedRealtime());
                int i11 = extras.getInt("subject_type", SubjectType.MOVIE.getValue());
                boolean z10 = extras.getBoolean("without_intercept", false);
                e.b.a(e.f76209a.b(), false, 1, (Object) null);
                if (!z10 && i11 == SubjectType.SHORT_TV.getValue()) {
                    if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                        Navigator.x(k.b(TheRouter.c(ls.a.f75642a.b()), routeItem.getExtras()), activity, (bg.c) null, 2, (Object) null);
                    }
                    xj.b.a(bVar);
                } else if (i11 == SubjectType.MUSIC.getValue()) {
                    try {
                        Result.Companion companion = Result.Companion;
                        routeItem.getExtras().putBoolean("is_music_liked_fragment", extras.getBoolean("is_music_liked_fragment"));
                        Result.m1constructorimpl(Unit.f74408a);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                        Navigator.x(k.b(TheRouter.c("/playvideo/music_detail"), routeItem.getExtras()), activity, (bg.c) null, 2, (Object) null);
                    }
                    xj.b.a(bVar);
                } else if (t.f50110a.b()) {
                    if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                        Navigator.x(k.b(TheRouter.c("/playvideo/detail"), routeItem.getExtras()), activity, (bg.c) null, 2, (Object) null);
                    }
                    xj.b.a(bVar);
                } else {
                    bVar.a(routeItem);
                }
            } catch (Exception unused) {
                bVar.a(routeItem);
            }
        } else if (Intrinsics.c(routeItem.getPath(), "/video/detail")) {
            try {
                Result.Companion companion3 = Result.Companion;
                if (routeItem.getExtras().getInt("subject_type", SubjectType.MOVIE.getValue()) == SubjectType.MUSIC.getValue()) {
                    if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                        Navigator.x(k.b(TheRouter.c("/playvideo/music_detail"), routeItem.getExtras()), activity, (bg.c) null, 2, (Object) null);
                    }
                    xj.b.a(bVar);
                } else {
                    bVar.a(routeItem);
                }
                obj2 = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th3));
            }
            if (Result.m4exceptionOrNullimpl(obj2) != null) {
                bVar.a(routeItem);
            }
        } else {
            bVar.a(routeItem);
        }
    }
}
