/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import ni.b;
import oi.a;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import okhttp3.ResponseBody;

public final class h {
    public static final h a;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    private final String b() {
        String string2 = h.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String object, String string2) {
        Throwable throwable522;
        Object object2;
        Object object3;
        Object object4;
        String string3;
        String string4;
        block26: {
            Object object5;
            block24: {
                Throwable throwable2222;
                Throwable throwable3222;
                Throwable throwable4222;
                block25: {
                    string4 = " --> url = ";
                    string3 = " --> downloadFile() --> \u7d20\u6750\u52a0\u8f7d\u5931\u8d25 --> destination = ";
                    object5 = "destination";
                    Intrinsics.h(string2, (String)object5);
                    boolean bl = TextUtils.isEmpty((CharSequence)object);
                    if (bl) {
                        return false;
                    }
                    object5 = Result.Companion;
                    object5 = new Request$Builder();
                    object4 = object == null ? "" : object;
                    object5 = ((Request$Builder)object5).url((String)object4);
                    object5 = ((Request$Builder)object5).build();
                    object4 = b.a;
                    object4 = ((b)object4).d();
                    object5 = ((OkHttpClient)object4).newCall((Request)object5);
                    object5 = FirebasePerfOkHttpClient.execute((Call)object5);
                    boolean bl2 = ((Response)object5).isSuccessful();
                    if (!bl2) {
                        a a9 = oi.a.a;
                        object4 = a;
                        object4 = super.b();
                        object5 = ((Response)object5).message();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object4);
                        stringBuilder.append(string3);
                        stringBuilder.append(string2);
                        object4 = " --> response = ";
                        stringBuilder.append((String)object4);
                        stringBuilder.append((String)object5);
                        stringBuilder.append(string4);
                        stringBuilder.append((String)object);
                        String string5 = stringBuilder.toString();
                        int n8 = 9;
                        boolean bl3 = false;
                        stringBuilder = null;
                        int n9 = 6;
                        boolean bl4 = false;
                        oi.a.g(a9, null, string5, n9, false, n8, null);
                        return false;
                    }
                    if ((object5 = ((Response)object5).body()) == null || (object5 = ((ResponseBody)object5).byteStream()) == null) break block24;
                    object4 = new BufferedInputStream((InputStream)object5);
                    object3 = new FileOutputStream(string2);
                    int n10 = 4096;
                    try {
                        int n11;
                        int n12;
                        object2 = new byte[n10];
                        while ((n12 = ((InputStream)object4).read((byte[])object2)) != (n11 = -1)) {
                            ((FileOutputStream)object3).write((byte[])object2, 0, n12);
                        }
                    }
                    catch (Throwable throwable4222) {
                        break block25;
                    }
                    object2 = Unit.a;
                    n10 = 0;
                    object2 = null;
                    CloseableKt.a((Closeable)object3, null);
                    CloseableKt.a((Closeable)object4, null);
                    CloseableKt.a((Closeable)object5, null);
                    return true;
                    {
                        catch (Throwable throwable522) {}
                    }
                }
                try {
                    throw throwable4222;
                }
                catch (Throwable throwable6) {
                    try {
                        CloseableKt.a((Closeable)object3, throwable4222);
                        throw throwable6;
                    }
                    catch (Throwable throwable3222) {}
                }
                try {
                    throw throwable3222;
                }
                catch (Throwable throwable7) {
                    try {
                        CloseableKt.a((Closeable)object4, throwable3222);
                        throw throwable7;
                    }
                    catch (Throwable throwable2222) {}
                }
                try {
                    throw throwable2222;
                }
                catch (Throwable throwable8) {
                    CloseableKt.a((Closeable)object5, throwable2222);
                    throw throwable8;
                }
                break block26;
            }
            object5 = a;
            object4 = oi.a.a;
            object5 = super.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object5);
            object5 = " --> downloadFile() --> \u7d20\u6750\u52a0\u8f7d\u5931\u8d25 --> response.body() == null || response.body?.byteStream()";
            stringBuilder.append((String)object5);
            String string6 = stringBuilder.toString();
            int n13 = 13;
            boolean bl = false;
            stringBuilder = null;
            boolean bl5 = false;
            Object var11_24 = null;
            boolean bl6 = false;
            oi.a.g((a)object4, null, string6, 0, false, n13, null);
            return false;
        }
        object4 = Result.Companion;
        Throwable throwable9 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(throwable522)));
        if (throwable9 != null) {
            object4 = oi.a.a;
            object3 = a.b();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> it = ");
            ((StringBuilder)object2).append(throwable9);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append((String)object);
            object2 = ((StringBuilder)object2).toString();
            oi.a.g((a)object4, null, (String)object2, 6, false, 9, null);
            return false;
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}

