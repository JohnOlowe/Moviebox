/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.baselib.report.h;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import com.transsion.postdetail.viewmodel.r;
import com.transsion.postdetail.viewmodel.s;
import com.transsion.postdetail.viewmodel.t;
import com.transsion.postdetail.viewmodel.u;
import com.transsion.postdetail.viewmodel.v;
import com.transsion.postdetail.viewmodel.w;
import java.util.Queue;
import kn.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qm.e;
import wj.b;
import zg.c;

public final class x
extends t0 {
    private final String a;
    private final Lazy b;
    private final Lazy c;
    private ShortTvVideoImmersiveDataLoader d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;

    public x() {
        this.a = "ShortTvDetailViewModel";
        Object object = new r();
        this.b = object = LazyKt.b((Function0)object);
        object = LazyThreadSafetyMode.NONE;
        s s8 = new s();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), s8);
        this.c = object;
        object = new t();
        object = LazyKt.b((Function0)object);
        this.e = object;
        object = new u();
        object = LazyKt.b((Function0)object);
        this.f = object;
        object = new v();
        object = LazyKt.b((Function0)object);
        this.g = object;
        object = new w();
        object = LazyKt.b((Function0)object);
        this.h = object;
    }

    public static /* synthetic */ b0 b() {
        return x.r();
    }

    public static /* synthetic */ xo.b c() {
        return x.t();
    }

    public static /* synthetic */ b0 d() {
        return x.i();
    }

    public static /* synthetic */ b0 e() {
        return x.s();
    }

    public static /* synthetic */ a f() {
        return x.h();
    }

    public static /* synthetic */ b0 g() {
        return x.p();
    }

    private static final a h() {
        return (a)zg.c.e.a().h(a.class);
    }

    private static final b0 i() {
        b0 b02 = new b0();
        return b02;
    }

    private final b0 m() {
        return (b0)this.e.getValue();
    }

    private static final b0 p() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 r() {
        b0 b02 = new b0();
        return b02;
    }

    private static final b0 s() {
        b0 b02 = new b0();
        return b02;
    }

    private static final xo.b t() {
        return (xo.b)zg.c.e.a().h(xo.b.class);
    }

    public final b0 j() {
        return (b0)this.g.getValue();
    }

    public final void k(String object, int n8, String object2, int n9, int n10) {
        Intrinsics.h(object, "postId");
        Intrinsics.h(object2, "nextPage");
        ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
        immVideoRequestEntity.setPage((String)object2);
        immVideoRequestEntity.setPerPage(n9);
        object2 = yg.b.a.h();
        immVideoRequestEntity.setSessionId((String)object2);
        object2 = com.transsion.baselib.report.h.a.c();
        Object object3 = "";
        if (object2 == null || (object2 = ((Uri)object2).toString()) == null) {
            object2 = object3;
        }
        immVideoRequestEntity.setDeepLink((String)object2);
        immVideoRequestEntity.setUserPrefer((String)object3);
        object3 = wj.b.a.e();
        object2 = new wj.a((Queue)object3);
        immVideoRequestEntity.setLatest_events((Queue)object2);
        int n11 = object.length();
        if (n11 == 0) {
            object = "0";
        }
        immVideoRequestEntity.setPostId((String)object);
        immVideoRequestEntity.setTabId(n8);
        immVideoRequestEntity.setImmersiveRecType(n10);
        object = this.d;
        if (object != null) {
            ((ShortTvVideoImmersiveDataLoader)object).r(immVideoRequestEntity);
        }
        if ((object = this.d) != null) {
            b0 b02 = this.m();
            ((qm.b)object).f(b02);
        }
    }

    public final LiveData l() {
        return this.m();
    }

    public final ShortTVRespData n() {
        Object object = this.d;
        object = object != null ? (ShortTVRespData)((qm.b)object).a() : null;
        return object;
    }

    public final b0 o() {
        return (b0)this.h.getValue();
    }

    public final void q(Integer iterator) {
        Object object;
        int n8;
        if (iterator != null) {
            n8 = ((Number)((Object)iterator)).intValue();
            object = qm.e.a;
            iterator = ((e)object).a(n8);
        } else {
            n8 = 0;
            iterator = null;
        }
        if (iterator != null) {
            block6: {
                boolean bl;
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl = iterator.hasNext()) {
                    Object object2 = object = iterator.next();
                    object2 = (qm.b)object;
                    boolean bl2 = object2 instanceof ShortTvVideoImmersiveDataLoader;
                    if (!bl2) continue;
                    break block6;
                }
                bl = false;
                object = null;
            }
            object = (qm.b)object;
        } else {
            boolean bl = false;
            object = null;
        }
        object = (ShortTvVideoImmersiveDataLoader)object;
        if (object == null) {
            n8 = 1;
            object = new ShortTvVideoImmersiveDataLoader(null, n8, null);
        }
        this.d = object;
    }
}

