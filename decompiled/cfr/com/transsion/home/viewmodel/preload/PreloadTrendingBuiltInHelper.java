/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel.preload;

import android.content.Context;
import android.content.res.AssetManager;
import com.blankj.utilcode.util.Utils;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper$copyVideoFiles$1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import okio.Okio;
import okio.Source;

public final class PreloadTrendingBuiltInHelper {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;

    public PreloadTrendingBuiltInHelper() {
        this.a = "main_operating.json";
        this.b = "posts.json";
        this.c = "short_tv_trending.json";
        this.d = "appTab.json";
        this.e = "short_tv_new_release.json";
        this.f = "main_trending.json";
    }

    public static final /* synthetic */ boolean a(PreloadTrendingBuiltInHelper preloadTrendingBuiltInHelper, String string2, String string3, String string4) {
        return preloadTrendingBuiltInHelper.b(string2, string3, string4);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean b(String object, String string2, String object2) {
        Throwable throwable2;
        block4: {
            block3: {
                Object object3;
                String string3 = "/";
                try {
                    int n8;
                    CharSequence charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append(string2);
                    charSequence = ((StringBuilder)charSequence).toString();
                    object3 = new File((String)charSequence);
                    boolean bl = ((File)object3).exists();
                    if (bl) break block3;
                    object3 = Utils.a();
                    object3 = ((Context)object3).getAssets();
                    object2 = ((AssetManager)object3).open((String)object2);
                    object3 = "open(...)";
                    Intrinsics.g(object2, (String)object3);
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append(string3);
                    ((StringBuilder)charSequence).append(string2);
                    object = ((StringBuilder)charSequence).toString();
                    object3 = new FileOutputStream((String)object);
                    int n9 = 8192;
                    object = new byte[n9];
                    while ((n8 = ((InputStream)object2).read((byte[])object)) > 0) {
                        ((FileOutputStream)object3).write((byte[])object, 0, n8);
                    }
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                ((FileOutputStream)object3).close();
                ((InputStream)object2).close();
            }
            return true;
        }
        throwable2.printStackTrace();
        return false;
    }

    public final void c(List list2) {
        Intrinsics.h(list2, "list");
        n0 n02 = o0.a(y0.b());
        PreloadTrendingBuiltInHelper$copyVideoFiles$1 preloadTrendingBuiltInHelper$copyVideoFiles$1 = new PreloadTrendingBuiltInHelper$copyVideoFiles$1(list2, this, null);
        i.d(n02, null, null, preloadTrendingBuiltInHelper$copyVideoFiles$1, 3, null);
    }

    public final String d(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        try {
            object = ((Context)object).getAssets();
        }
        catch (Exception exception) {
            return null;
        }
        string2 = this.d;
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }

    public final String e(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        try {
            object = ((Context)object).getAssets();
        }
        catch (Exception exception) {
            return null;
        }
        string2 = this.a;
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }

    public final String f(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        try {
            object = ((Context)object).getAssets();
        }
        catch (Exception exception) {
            return null;
        }
        string2 = this.b;
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }

    public final String g(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        try {
            object = ((Context)object).getAssets();
        }
        catch (Exception exception) {
            return null;
        }
        string2 = this.f;
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }
}

