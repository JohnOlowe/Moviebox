/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.content.Context;
import com.aliyun.loader.MediaLoader;
import com.aliyun.loader.MediaLoader$OnLoadStatusListener;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.blankj.utilcode.util.Utils;
import com.transsion.player.orplayer.ORPlayerPreloadManager$a;
import com.transsion.player.orplayer.ORPlayerPreloadManager$cancelAll$1;
import com.transsion.player.orplayer.d0;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oo.e;

public final class ORPlayerPreloadManager
implements MediaLoader$OnLoadStatusListener {
    public static final ORPlayerPreloadManager$a i;
    private static final Lazy j;
    private final String a;
    private final long b;
    private long c;
    private String d;
    private final CopyOnWriteArrayList e;
    private final CopyOnWriteArrayList f;
    private final CopyOnWriteArrayList g;
    private long h;

    static {
        Object object = new ORPlayerPreloadManager$a(null);
        i = object;
        object = new d0();
        j = LazyKt.b((Function0)object);
    }

    public ORPlayerPreloadManager() {
        long l8;
        this.a = "ORPlayerPreload";
        this.b = l8 = 4000L;
        this.c = l8;
        this.d = "";
        Object object = new CopyOnWriteArrayList();
        this.e = object;
        object = new CopyOnWriteArrayList();
        this.f = object;
        object = new CopyOnWriteArrayList();
        this.g = object;
        MediaLoader.getInstance().setOnLoadStatusListener(this);
        object = ((Context)Utils.a()).getExternalCacheDir();
        object = object != null ? ((File)object).getAbsolutePath() : null;
        Object object2 = File.separator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append((String)object2);
        stringBuilder.append("video_cache");
        object = stringBuilder.toString();
        object2 = Result.Companion;
        boolean bl = true;
        stringBuilder = null;
        AliPlayerGlobalSettings.enableLocalCache(bl, 0, (String)object);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static /* synthetic */ ORPlayerPreloadManager a() {
        return ORPlayerPreloadManager.d();
    }

    public static final /* synthetic */ Lazy b() {
        return j;
    }

    private static final ORPlayerPreloadManager d() {
        ORPlayerPreloadManager oRPlayerPreloadManager = new ORPlayerPreloadManager();
        return oRPlayerPreloadManager;
    }

    private final void l(String string2) {
        long l8;
        this.h = l8 = System.currentTimeMillis();
        e e9 = oo.e.a;
        String string3 = this.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("startPreload, url = ");
        ((StringBuilder)object).append(string2);
        String string4 = ((StringBuilder)object).toString();
        oo.e.b(e9, string3, string4, false, 4, null);
        object = MediaLoader.getInstance();
        long l9 = this.c;
        ((MediaLoader)object).load(string2, l9);
    }

    public final void c() {
        e e9 = oo.e.a;
        Object object = this.a;
        oo.e.b(e9, (String)object, "cancelAll", false, 4, null);
        this.d = "";
        this.g.clear();
        this.e.clear();
        object = o0.a(y0.b());
        ORPlayerPreloadManager$cancelAll$1 oRPlayerPreloadManager$cancelAll$1 = new ORPlayerPreloadManager$cancelAll$1(null);
        kotlinx.coroutines.i.d((n0)object, null, null, oRPlayerPreloadManager$cancelAll$1, 3, null);
    }

    public final boolean e(String string2) {
        Intrinsics.h(string2, "url");
        return this.f.contains(string2);
    }

    public final boolean f(String string2) {
        boolean bl;
        Intrinsics.h(string2, "url");
        Object object = this.d;
        int n8 = object.length();
        if (n8 > 0 && (n8 = (int)(Intrinsics.c(string2, object = this.d) ? 1 : 0)) != 0 || (bl = ((CopyOnWriteArrayList)(object = this.g)).contains(string2))) {
            bl = true;
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public final void g(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        boolean bl = this.f((String)object);
        if (!bl) {
            e e9 = oo.e.a;
            String string2 = this.a;
            bl = this.e.contains(object);
            CharSequence charSequence = new StringBuilder();
            charSequence.append("pause, but not contains, PausedContains =  ");
            charSequence.append(bl);
            charSequence.append(", url = ");
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            oo.e.b(e9, string2, (String)charSequence, false, 4, null);
            return;
        }
        e e10 = oo.e.a;
        String string3 = this.a;
        object2 = new StringBuilder();
        String string4 = "pause, url = ";
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append((String)object);
        String string5 = ((StringBuilder)object2).toString();
        int n8 = 4;
        oo.e.b(e10, string3, string5, false, n8, null);
        this.e.add(object);
        object2 = this.d;
        bl = Intrinsics.c(object2, object);
        if (bl) {
            this.d = "";
            object2 = MediaLoader.getInstance();
            ((MediaLoader)object2).pause((String)object);
            object = this.g;
            boolean bl2 = object.isEmpty();
            if (!bl2) {
                object = CollectionsKt.i0(this.g);
                Intrinsics.g(object, "first(...)");
                this.d = object = (String)object;
                this.l((String)object);
                object = this.g;
                object2 = this.d;
                ((CopyOnWriteArrayList)object).remove(object2);
            }
        } else {
            object2 = this.g;
            bl = ((CopyOnWriteArrayList)object2).contains(object);
            if (bl) {
                object2 = this.g;
                ((CopyOnWriteArrayList)object2).remove(object);
            }
        }
    }

    public final void h() {
        Object object = oo.e.a;
        Object object2 = this.a;
        int n8 = this.e.size();
        int n9 = this.g.size();
        String string2 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "pauseAll, paused size = ";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(", urlsCache size = ");
        stringBuilder.append(n9);
        stringBuilder.append(", curUrl = ");
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        String string4 = stringBuilder.toString();
        int n10 = 4;
        stringBuilder = null;
        n9 = 0;
        oo.e.b((e)object, (String)object2, string4, false, n10, null);
        object = this.d;
        int n11 = object.length();
        if (n11 > 0) {
            object = MediaLoader.getInstance();
            object2 = this.d;
            ((MediaLoader)object).pause((String)object2);
            object = this.e;
            object2 = this.d;
            ((CopyOnWriteArrayList)object).add(object2);
            this.d = object = "";
        }
        if ((n11 = (int)((object = this.g).isEmpty() ? 1 : 0)) == 0) {
            object = this.e;
            object2 = this.g;
            ((CopyOnWriteArrayList)object).addAll(object2);
            object = this.g;
            ((CopyOnWriteArrayList)object).clear();
        }
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "url");
        long l8 = this.b;
        this.j(string2, l8);
    }

    public final void j(String string2, long l8) {
        boolean n8;
        Object object = "url";
        Intrinsics.h(string2, (String)object);
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            this.c = l8;
        }
        if (n8 = this.f(string2)) {
            object = oo.e.a;
            String string3 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("start preload, contains return~ url = ");
            stringBuilder.append(string2);
            String string4 = stringBuilder.toString();
            oo.e.b((e)object, string3, string4, false, 4, null);
            return;
        }
        Object object2 = this.e;
        boolean bl = ((CopyOnWriteArrayList)object2).contains(string2);
        if (bl) {
            object = oo.e.a;
            String string5 = this.a;
            object2 = new StringBuilder();
            String string6 = "start preload, pause contains resume~ url = ";
            ((StringBuilder)object2).append(string6);
            ((StringBuilder)object2).append(string2);
            String string7 = ((StringBuilder)object2).toString();
            int n9 = 4;
            oo.e.b((e)object, string5, string7, false, n9, null);
            object2 = this.d;
            int n10 = object2.length();
            if (n10 > 0) {
                object2 = this.g;
                ((CopyOnWriteArrayList)object2).add(string2);
            } else {
                this.d = string2;
                object2 = MediaLoader.getInstance();
                ((MediaLoader)object2).resume(string2);
            }
            this.e.remove(string2);
            return;
        }
        object2 = this.f;
        boolean bl2 = ((CopyOnWriteArrayList)object2).contains(string2);
        if (bl2) {
            object = oo.e.a;
            String string8 = this.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("is preloaded, return, url = ");
            ((StringBuilder)object2).append(string2);
            String string9 = ((StringBuilder)object2).toString();
            oo.e.b((e)object, string8, string9, false, 4, null);
            return;
        }
        object2 = this.d;
        int n11 = object2.length();
        if (n11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.h;
            long l11 = (l8 -= l9) - (l9 = 5000L);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 > 0) {
                object = oo.e.a;
                String string10 = this.a;
                int n12 = 4;
                String string11 = "last is more than 5 sec, preload new url";
                oo.e.i((e)object, string10, string11, false, n12, null);
                object2 = this.g;
                boolean bl3 = object2.isEmpty();
                if (!bl3) {
                    object2 = CollectionsKt.i0(this.g);
                    Intrinsics.g(object2, "first(...)");
                    this.d = object2 = (String)object2;
                    this.l((String)object2);
                    object2 = this.g;
                    String string12 = this.d;
                    ((CopyOnWriteArrayList)object2).remove(string12);
                    object2 = this.g;
                    ((CopyOnWriteArrayList)object2).add(string2);
                } else {
                    this.d = string2;
                    this.l(string2);
                }
            } else {
                object = oo.e.a;
                String string13 = this.a;
                object2 = new StringBuilder();
                String string14 = "start preload, add to cache, url = ";
                ((StringBuilder)object2).append(string14);
                ((StringBuilder)object2).append(string2);
                String string15 = ((StringBuilder)object2).toString();
                int n13 = 4;
                oo.e.b((e)object, string13, string15, false, n13, null);
                object2 = this.g;
                ((CopyOnWriteArrayList)object2).add(string2);
            }
        } else {
            this.d = string2;
            this.l(string2);
        }
    }

    public final void k() {
        Object object = oo.e.a;
        String string2 = this.a;
        int n8 = this.e.size();
        int n9 = this.g.size();
        String string3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "resumeAll, paused size = ";
        stringBuilder.append(string4);
        stringBuilder.append(n8);
        stringBuilder.append(", urlsCache size = ");
        stringBuilder.append(n9);
        stringBuilder.append(", curUrl = ");
        stringBuilder.append(string3);
        stringBuilder.append(" ");
        Object object2 = stringBuilder.toString();
        int n10 = 4;
        stringBuilder = null;
        n9 = 0;
        oo.e.b((e)object, string2, (String)object2, false, n10, null);
        object = this.d;
        int n11 = object.length();
        if (n11 > 0) {
            return;
        }
        object = this.e;
        n11 = object.isEmpty() ? 1 : 0;
        if (n11 == 0) {
            boolean bl;
            object = this.e.iterator();
            string2 = "iterator(...)";
            Intrinsics.g(object, string2);
            while (bl = object.hasNext()) {
                string2 = (String)object.next();
                object2 = this.d;
                n8 = object2.length();
                if (n8 > 0) {
                    object2 = this.g;
                    ((CopyOnWriteArrayList)object2).add(string2);
                    continue;
                }
                Intrinsics.e(string2);
                this.d = string2;
                object2 = MediaLoader.getInstance();
                ((MediaLoader)object2).resume(string2);
            }
        }
        this.e.clear();
    }

    public void onCanceled(String string2) {
    }

    public void onCompleted(String string2) {
        Object object = oo.e.a;
        String string3 = this.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("preload complete, url = ");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        int n8 = 4;
        oo.e.i((e)object, string3, (String)charSequence, false, n8, null);
        this.e.remove(string2);
        object = this.g;
        boolean bl = object.isEmpty();
        if (!bl) {
            object = CollectionsKt.i0(this.g);
            Intrinsics.g(object, "first(...)");
            this.d = object = (String)object;
            this.l((String)object);
            object = this.g;
            string3 = this.d;
            ((CopyOnWriteArrayList)object).remove(string3);
        } else {
            this.d = object = "";
        }
        if (string2 != null) {
            object = this.f;
            ((CopyOnWriteArrayList)object).add(string2);
        }
    }

    public void onError(String string2, int n8, String object) {
        Object object2 = oo.e.a;
        String string3 = this.a;
        int n9 = -300;
        String string4 = n8 == n9 ? "is preloaded code" : "errorCode";
        StringBuilder stringBuilder = new StringBuilder();
        String string5 = "preload error, ";
        stringBuilder.append(string5);
        stringBuilder.append(string4);
        stringBuilder.append(" = ");
        stringBuilder.append(n8);
        stringBuilder.append(", errorMsg= ");
        stringBuilder.append((String)object);
        stringBuilder.append(", url = ");
        stringBuilder.append(string2);
        string4 = stringBuilder.toString();
        int n10 = 4;
        stringBuilder = null;
        oo.e.b((e)object2, string3, string4, false, n10, null);
        object = this.g;
        boolean bl = object.isEmpty();
        if (!bl) {
            object = CollectionsKt.i0(this.g);
            Intrinsics.g(object, "first(...)");
            this.d = object = (String)object;
            this.l((String)object);
            object = this.g;
            object2 = this.d;
            ((CopyOnWriteArrayList)object).remove(object2);
        }
        object = this.e;
        ((CopyOnWriteArrayList)object).remove(string2);
        if (n8 == n9) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f;
            copyOnWriteArrayList.add(string2);
        }
    }
}

