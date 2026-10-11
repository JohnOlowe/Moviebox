package com.transsion.postdetail.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.baselib.report.h;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.preload.ShortTvVideoImmersiveDataLoader;
import java.util.Iterator;
import java.util.List;
import kn.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.e;
import xo.b;
import zg.c;

/* compiled from: source */
public final class x extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f59160a = "ShortTvDetailViewModel";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59161b = LazyKt.b(new r());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f59162c = LazyKt.a(LazyThreadSafetyMode.NONE, new s());

    /* renamed from: d  reason: collision with root package name */
    private ShortTvVideoImmersiveDataLoader f59163d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f59164e = LazyKt.b(new t());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f59165f = LazyKt.b(new u());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f59166g = LazyKt.b(new v());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f59167h = LazyKt.b(new w());

    /* access modifiers changed from: private */
    public static final a h() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public static final b0 i() {
        return new b0();
    }

    private final b0 m() {
        return (b0) this.f59164e.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 p() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 r() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 s() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b t() {
        return (b) c.f2522e.a().h(b.class);
    }

    public final b0 j() {
        return (b0) this.f59166g.getValue();
    }

    public final void k(String str, int i11, String str2, int i12, int i13) {
        String str3;
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "nextPage");
        ImmVideoRequestEntity immVideoRequestEntity = new ImmVideoRequestEntity();
        immVideoRequestEntity.setPage(str2);
        immVideoRequestEntity.setPerPage(i12);
        immVideoRequestEntity.setSessionId(yg.b.f27678a.h());
        Uri c11 = h.f52571a.c();
        if (c11 == null || (str3 = c11.toString()) == null) {
            str3 = "";
        }
        immVideoRequestEntity.setDeepLink(str3);
        immVideoRequestEntity.setUserPrefer("");
        immVideoRequestEntity.setLatest_events(new wj.a(wj.b.f64003a.e()));
        if (str.length() == 0) {
            str = "0";
        }
        immVideoRequestEntity.setPostId(str);
        immVideoRequestEntity.setTabId(i11);
        immVideoRequestEntity.setImmersiveRecType(i13);
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader = this.f59163d;
        if (shortTvVideoImmersiveDataLoader != null) {
            shortTvVideoImmersiveDataLoader.r(immVideoRequestEntity);
        }
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader2 = this.f59163d;
        if (shortTvVideoImmersiveDataLoader2 != null) {
            shortTvVideoImmersiveDataLoader2.f(m());
        }
    }

    public final LiveData l() {
        return m();
    }

    public final ShortTVRespData n() {
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader = this.f59163d;
        if (shortTvVideoImmersiveDataLoader != null) {
            return (ShortTVRespData) shortTvVideoImmersiveDataLoader.a();
        }
        return null;
    }

    public final b0 o() {
        return (b0) this.f59167h.getValue();
    }

    public final void q(Integer num) {
        List list;
        qm.b bVar;
        Object obj;
        if (num != null) {
            list = e.f62997a.a(num.intValue());
        } else {
            list = null;
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((qm.b) obj) instanceof ShortTvVideoImmersiveDataLoader) {
                    break;
                }
            }
            bVar = (qm.b) obj;
        } else {
            bVar = null;
        }
        ShortTvVideoImmersiveDataLoader shortTvVideoImmersiveDataLoader = (ShortTvVideoImmersiveDataLoader) bVar;
        if (shortTvVideoImmersiveDataLoader == null) {
            shortTvVideoImmersiveDataLoader = new ShortTvVideoImmersiveDataLoader((ImmVideoRequestEntity) null, 1, (DefaultConstructorMarker) null);
        }
        this.f59163d = shortTvVideoImmersiveDataLoader;
    }
}
