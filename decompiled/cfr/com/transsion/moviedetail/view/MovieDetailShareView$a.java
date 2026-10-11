/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.moviedetail.view.MovieDetailShareView;
import com.transsion.moviedetail.view.s;
import com.transsion.moviedetail.view.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class MovieDetailShareView$a
implements f {
    private long a;
    final /* synthetic */ MovieDetailShareView b;

    MovieDetailShareView$a(MovieDetailShareView movieDetailShareView) {
        this.b = movieDetailShareView;
    }

    public static /* synthetic */ void a(Function0 function0) {
        MovieDetailShareView$a.d(function0);
    }

    public static /* synthetic */ void b(Function0 function0) {
        MovieDetailShareView$a.c(function0);
    }

    private static final void c(Function0 function0) {
        function0.invoke();
    }

    private static final void d(Function0 function0) {
        function0.invoke();
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public void onPause(u object) {
        Intrinsics.h(object, "owner");
        e.c(this, (u)object);
        object = this.b;
        long l8 = MovieDetailShareView.access$getShowTime$p((MovieDetailShareView)object);
        long l9 = SystemClock.elapsedRealtime();
        long l10 = this.a;
        MovieDetailShareView.access$setShowTime$p((MovieDetailShareView)object, l8 += (l9 -= l10));
        object = this.b;
        Function0 function0 = MovieDetailShareView.access$getShowWhatAppIconRunnable$p((MovieDetailShareView)object);
        s s8 = new s(function0);
        ((View)object).removeCallbacks(s8);
    }

    public void onResume(u object) {
        long l8;
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        e.d(this, (u)object);
        this.a = l8 = SystemClock.elapsedRealtime();
        l8 = MovieDetailShareView.access$getShowTime$p(this.b);
        object = this.b;
        long l9 = MovieDetailShareView.access$getMAX_SHOW_TIME$p((MovieDetailShareView)object);
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 < 0) {
            object = this.b;
            object2 = MovieDetailShareView.access$getShowWhatAppIconRunnable$p((MovieDetailShareView)object);
            t t8 = new t((Function0)object2);
            l9 = MovieDetailShareView.access$getMAX_SHOW_TIME$p(this.b);
            object2 = this.b;
            long l11 = MovieDetailShareView.access$getShowTime$p((MovieDetailShareView)object2);
            ((View)object).postDelayed(t8, l9 -= l11);
        }
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        e.f(this, u8);
    }
}

