/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.transsion.audio.viewmodel.HistoryListManager$a;
import com.transsion.audio.viewmodel.HistoryListManager$addToList$1;
import com.transsion.audio.viewmodel.HistoryListManager$deleteAll$1;
import com.transsion.audio.viewmodel.HistoryListManager$deleteItem$1;
import com.transsion.audio.viewmodel.HistoryListManager$getAudioList$1;
import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1;
import com.transsion.audio.viewmodel.HistoryListManager$insert$1;
import com.transsion.audio.viewmodel.a;
import com.transsion.audio.viewmodel.b;
import com.transsion.audio.viewmodel.c;
import com.transsion.audio.viewmodel.d;
import com.transsion.audio.viewmodel.e;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class HistoryListManager {
    public static final HistoryListManager$a e;
    private static final Lazy f;
    private static boolean g;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;

    static {
        Object object;
        e = object = new HistoryListManager$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        e e9 = new e();
        f = LazyKt.a((LazyThreadSafetyMode)((Object)object), e9);
    }

    public HistoryListManager() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
        object = new c();
        this.c = object = LazyKt.b((Function0)object);
        object = new d();
        this.d = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ HistoryListManager a() {
        return HistoryListManager.x();
    }

    public static /* synthetic */ cj.a b() {
        return HistoryListManager.y();
    }

    public static /* synthetic */ b0 c() {
        return HistoryListManager.l();
    }

    public static /* synthetic */ b0 d() {
        return HistoryListManager.z();
    }

    public static /* synthetic */ jj.a e() {
        return HistoryListManager.m();
    }

    public static final /* synthetic */ jj.a f(HistoryListManager historyListManager) {
        return historyListManager.q();
    }

    public static final /* synthetic */ boolean g() {
        return g;
    }

    public static final /* synthetic */ Lazy h() {
        return f;
    }

    public static final /* synthetic */ cj.a i(HistoryListManager historyListManager) {
        return historyListManager.u();
    }

    public static final /* synthetic */ void j(boolean bl) {
        g = bl;
    }

    private static final b0 l() {
        b0 b02 = new b0();
        return b02;
    }

    private static final jj.a m() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).o1();
        } else {
            object = null;
        }
        return object;
    }

    private final jj.a q() {
        return (jj.a)this.a.getValue();
    }

    public static /* synthetic */ void t(HistoryListManager historyListManager, String string2, String string3, int n8, int n9, Object object) {
        if ((n9 &= 4) != 0) {
            n8 = 10;
        }
        historyListManager.s(string2, string3, n8);
    }

    private final cj.a u() {
        return (cj.a)this.b.getValue();
    }

    private static final HistoryListManager x() {
        HistoryListManager historyListManager = new HistoryListManager();
        return historyListManager;
    }

    private static final cj.a y() {
        return (cj.a)zg.c.e.a().h(cj.a.class);
    }

    private static final b0 z() {
        b0 b02 = new b0();
        return b02;
    }

    public final void k(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        Object object = lg.a.a;
        String string2 = audioBean.getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("audio insert name ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        a$a.g((a$a)object, string2, false, 2, null);
        object = new HistoryListManager$addToList$1(audioBean, this, null);
        i.f(null, (Function2)object, 1, null);
    }

    public final void n() {
        n0 n02 = o0.a(y0.b());
        HistoryListManager$deleteAll$1 historyListManager$deleteAll$1 = new HistoryListManager$deleteAll$1(this, null);
        i.d(n02, null, null, historyListManager$deleteAll$1, 3, null);
    }

    public final void o(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioItem");
        n0 n02 = o0.a(y0.b());
        HistoryListManager$deleteItem$1 historyListManager$deleteItem$1 = new HistoryListManager$deleteItem$1(this, audioBean, null);
        i.d(n02, null, null, historyListManager$deleteItem$1, 3, null);
    }

    public final b0 p() {
        return (b0)this.c.getValue();
    }

    public final void r() {
        n0 n02 = o0.a(y0.c());
        HistoryListManager$getAudioList$1 historyListManager$getAudioList$1 = new HistoryListManager$getAudioList$1(this, null);
        i.d(n02, null, null, historyListManager$getAudioList$1, 3, null);
    }

    public final void s(String string2, String string3, int n8) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "postId");
        n0 n02 = o0.a(y0.b());
        HistoryListManager$getResourcePosition$1 historyListManager$getResourcePosition$1 = new HistoryListManager$getResourcePosition$1(this, string2, string3, n8, null);
        i.d(n02, null, null, historyListManager$getResourcePosition$1, 3, null);
    }

    public final b0 v() {
        return (b0)this.d.getValue();
    }

    public final void w(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        n0 n02 = o0.a(y0.b());
        HistoryListManager$insert$1 historyListManager$insert$1 = new HistoryListManager$insert$1(audioBean, this, null);
        i.d(n02, null, null, historyListManager$insert$1, 3, null);
    }
}

