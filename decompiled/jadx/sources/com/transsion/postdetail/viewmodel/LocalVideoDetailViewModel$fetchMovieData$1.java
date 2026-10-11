package com.transsion.postdetail.viewmodel;

import android.util.Log;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.bean.Subject;
import io.reactivex.rxjava3.disposables.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import sg.a;

/* compiled from: source */
public final class LocalVideoDetailViewModel$fetchMovieData$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ LocalVideoDetailViewModel f59094d;

    LocalVideoDetailViewModel$fetchMovieData$1(LocalVideoDetailViewModel localVideoDetailViewModel) {
        this.f59094d = localVideoDetailViewModel;
    }

    public void a(String str, String str2) {
        this.f59094d.g().n((Object) null);
        String c11 = this.f59094d.f59088a;
        Log.e(c11, "message:" + str2);
    }

    /* renamed from: e */
    public void c(Subject subject) {
        t1 unused = k.d(u0.a(this.f59094d), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1(this.f59094d, subject, (Continuation<? super LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1>) null), 3, (Object) null);
    }

    public void onSubscribe(c cVar) {
        Intrinsics.h(cVar, "d");
        super.onSubscribe(cVar);
    }
}
