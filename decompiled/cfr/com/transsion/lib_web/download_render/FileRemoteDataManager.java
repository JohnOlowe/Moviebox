/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.lib_web.download_render.FileRemoteDataManager$syncData$1;
import com.transsion.lib_web.download_render.data.config.ConfigData;
import com.transsion.lib_web.download_render.e;
import com.transsion.lib_web.download_render.f;
import com.transsion.lib_web.download_render.g;
import com.transsion.lib_web.download_render.timer.SyncDataTimerTask;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import nm.b;
import sm.f$a;
import zg.c;

public final class FileRemoteDataManager {
    public static final FileRemoteDataManager a;
    private static final AtomicBoolean b;
    private static final b c;
    private static final SyncDataTimerTask d;
    private static final n0 e;
    private static final Lazy f;
    private static final Lazy g;
    private static final String h;
    private static String i;

    static {
        Object object = new FileRemoteDataManager();
        a = object;
        b = object = new AtomicBoolean(false);
        c = object = new b();
        d = object = new SyncDataTimerTask();
        object = Executors.newSingleThreadExecutor();
        Intrinsics.g(object, "newSingleThreadExecutor(...)");
        e = o0.a(m1.c((ExecutorService)object));
        object = new e();
        f = LazyKt.b((Function0)object);
        object = new f();
        g = LazyKt.b((Function0)object);
        h = "requestTime";
        i = "wefeed-mobile-bff";
    }

    private FileRemoteDataManager() {
    }

    public static /* synthetic */ MMKV a() {
        return FileRemoteDataManager.j();
    }

    public static /* synthetic */ g b() {
        return FileRemoteDataManager.f();
    }

    public static final /* synthetic */ g c(FileRemoteDataManager fileRemoteDataManager) {
        return fileRemoteDataManager.g();
    }

    public static final /* synthetic */ String d() {
        return h;
    }

    public static final /* synthetic */ MMKV e(FileRemoteDataManager fileRemoteDataManager) {
        return fileRemoteDataManager.h();
    }

    private static final g f() {
        return (g)zg.c.e.a().h(g.class);
    }

    private final g g() {
        return (g)f.getValue();
    }

    private final MMKV h() {
        Object object = g.getValue();
        Intrinsics.g(object, "getValue(...)");
        return (MMKV)object;
    }

    private static final MMKV j() {
        return MMKV.I("web_file_download_with_render_request");
    }

    public final String i() {
        return i;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void k() {
        long l8;
        long l9;
        long l10;
        try {
            MMKV mMKV = this.h();
            String string2 = h;
            l10 = 0L;
            l9 = mMKV.getLong(string2, l10);
            l10 = System.currentTimeMillis() - l9;
            l9 = 3600000L;
        }
        catch (Throwable throwable) {
            return;
        }
        try {
            Object object;
            CharSequence charSequence;
            String string3;
            Object object2;
            block10: {
                block9: {
                    object2 = sm.f.c;
                    object2 = ((f$a)object2).a();
                    string3 = "dr_config";
                    charSequence = null;
                    int n8 = 2;
                    object = null;
                    object2 = sm.f.d((sm.f)object2, string3, false, n8, null);
                    if (object2 == null || (object2 = ((ConfigBean)object2).getValue()) == null) break block9;
                    boolean bl = StringsKt.q0(object2);
                    if (!bl) {
                        object = object2;
                    }
                    if (object != null) break block10;
                }
                object = "{}";
            }
            object2 = ConfigData.class;
            object2 = o.d((String)object, object2);
            object2 = (ConfigData)object2;
            l9 = ((ConfigData)object2).getRequestMinInterval();
            object2 = gm.i.a;
            string3 = "DR_Config";
            charSequence = new StringBuilder();
            String string4 = "config:";
            charSequence.append(string4);
            charSequence.append((String)object);
            string4 = ", intervalTime:";
            charSequence.append(string4);
            charSequence.append(l9);
            charSequence = charSequence.toString();
            ((gm.i)object2).a(string3, (String)charSequence);
        }
        catch (Throwable throwable) {}
        if ((l8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1)) <= 0) return;
        this.m();
    }

    public final void l(String string2) {
        Intrinsics.h(string2, "<set-?>");
        i = string2;
    }

    public final void m() {
        n0 n02 = e;
        FileRemoteDataManager$syncData$1 fileRemoteDataManager$syncData$1 = new FileRemoteDataManager$syncData$1(null);
        kotlinx.coroutines.i.d(n02, null, null, fileRemoteDataManager$syncData$1, 3, null);
    }
}

