/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.util.Log;
import androidx.lifecycle.u0;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import sg.a;

public final class LocalVideoDetailViewModel$fetchMovieData$1
extends a {
    final /* synthetic */ LocalVideoDetailViewModel d;

    LocalVideoDetailViewModel$fetchMovieData$1(LocalVideoDetailViewModel localVideoDetailViewModel) {
        this.d = localVideoDetailViewModel;
    }

    public void a(String string2, String string3) {
        this.d.g().n(null);
        string2 = LocalVideoDetailViewModel.c(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("message:");
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        Log.e(string2, string3);
    }

    public void e(Subject subject) {
        n0 n02 = u0.a(this.d);
        LocalVideoDetailViewModel localVideoDetailViewModel = this.d;
        LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1 localVideoDetailViewModel$fetchMovieData$1$onSuccess$1 = new LocalVideoDetailViewModel$fetchMovieData$1$onSuccess$1(localVideoDetailViewModel, subject, null);
        i.d(n02, null, null, localVideoDetailViewModel$fetchMovieData$1$onSuccess$1, 3, null);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
    }
}

