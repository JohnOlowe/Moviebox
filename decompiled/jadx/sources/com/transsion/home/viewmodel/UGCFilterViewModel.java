package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ol.c;

/* compiled from: source */
public final class UGCFilterViewModel extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f54934f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f54935g = 8;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f54936b = LazyKt.b(new z());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f54937c = LazyKt.b(new a0());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54938d = LazyKt.b(new b0());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final c f54939e = ((c) zg.c.f2522e.a().h(c.class));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCFilterViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 g() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 p() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 q() {
        return new b0();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsion.home.bean.ugc.UGCFilterItem} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.home.bean.ugc.UGCFilterItem h(java.lang.String r5) {
        /*
            r4 = this;
            androidx.lifecycle.b0 r0 = r4.k()
            java.lang.Object r0 = r0.f()
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            r1 = 0
            if (r0 == 0) goto L_0x001a
            java.lang.Object r0 = r0.getData()
            com.transsion.home.bean.ugc.UGCFilterResponse r0 = (com.transsion.home.bean.ugc.UGCFilterResponse) r0
            if (r0 == 0) goto L_0x001a
            java.util.List r0 = r0.getItems()
            goto L_0x001b
        L_0x001a:
            r0 = r1
        L_0x001b:
            if (r0 == 0) goto L_0x003d
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0023:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x003b
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.home.bean.ugc.UGCFilterItem r3 = (com.transsion.home.bean.ugc.UGCFilterItem) r3
            java.lang.String r3 = r3.getCategoryId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r5)
            if (r3 == 0) goto L_0x0023
            r1 = r2
        L_0x003b:
            com.transsion.home.bean.ugc.UGCFilterItem r1 = (com.transsion.home.bean.ugc.UGCFilterItem) r1
        L_0x003d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.UGCFilterViewModel.h(java.lang.String):com.transsion.home.bean.ugc.UGCFilterItem");
    }

    public final void i(String str) {
        Intrinsics.h(str, "category");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UGCFilterViewModel$getFilterItems$1(str, this, (Continuation<? super UGCFilterViewModel$getFilterItems$1>) null), 2, (Object) null);
    }

    public final LiveData j() {
        return k();
    }

    public final b0 k() {
        return (b0) this.f54936b.getValue();
    }

    public final b0 l() {
        return (b0) this.f54938d.getValue();
    }

    public final void m(String str, int i11, int i12, String str2, Integer num, Integer num2, Integer num3, String str3, boolean z10) {
        String str4;
        String str5 = str;
        Intrinsics.h(str5, "category");
        if (str.length() == 0) {
            str4 = "Education";
        } else {
            str4 = str5;
        }
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UGCFilterViewModel$getUGCContentList$1(str4, i11, str2, num, num2, num3, z10, this, i12, str3, (Continuation<? super UGCFilterViewModel$getUGCContentList$1>) null), 2, (Object) null);
    }

    public final LiveData n() {
        return o();
    }

    public final b0 o() {
        return (b0) this.f54937c.getValue();
    }
}
