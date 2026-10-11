/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.transsnet.downloader.adapter.DownloadedHolderKt$loadImageWithBuiltIn$1;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public abstract class DownloadedHolderKt {
    public static final void a(Context object, ImageView imageView, String string2, String object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(imageView, "imageView");
        Intrinsics.h(string2, "url");
        String string3 = "http";
        f$a f$a = null;
        int n8 = 2;
        int n9 = StringsKt.c0(string2, string3, false, n8, null);
        if (n9 == 0) {
            object2 = y0.b();
            n0 n02 = o0.a((CoroutineContext)object2);
            DownloadedHolderKt$loadImageWithBuiltIn$1 downloadedHolderKt$loadImageWithBuiltIn$1 = new DownloadedHolderKt$loadImageWithBuiltIn$1((Context)object, string2, imageView, null);
            int n10 = 3;
            i.d(n02, null, null, downloadedHolderKt$loadImageWithBuiltIn$1, n10, null);
        } else {
            float f9 = 120.0f;
            n9 = a0.a(f9);
            f$a = f.a;
            object = f$a.m((Context)object).g(string2).m(n9);
            if (object2 == null) {
                object2 = "";
            }
            object = ((f$b)object).l((String)object2);
            ((f$b)object).d(imageView);
        }
    }
}

