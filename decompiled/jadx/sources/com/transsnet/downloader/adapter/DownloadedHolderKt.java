package com.transsnet.downloader.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import ej.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public abstract class DownloadedHolderKt {
    public static final void a(Context context, ImageView imageView, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(imageView, "imageView");
        Intrinsics.h(str, "url");
        if (!StringsKt.c0(str, "http", false, 2, (Object) null)) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadedHolderKt$loadImageWithBuiltIn$1(context, str, imageView, (Continuation<? super DownloadedHolderKt$loadImageWithBuiltIn$1>) null), 3, (Object) null);
            return;
        }
        f.b m11 = f.f61182a.m(context).g(str).m(a0.a(120.0f));
        if (str2 == null) {
            str2 = "";
        }
        m11.l(str2).d(imageView);
    }
}
