package com.transsion.audio.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class SubjectListViewModel extends t0 {

    /* renamed from: c  reason: collision with root package name */
    public static final a f52272c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f52273a = LazyKt.b(new f());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52274b = LazyKt.b(new g());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final b0 e() {
        return new b0();
    }

    public static /* synthetic */ void h(SubjectListViewModel subjectListViewModel, boolean z10, String str, String str2, int i11, int i12, int i13, int i14, int i15, Object obj) {
        String str3;
        int i16;
        int i17;
        int i18;
        int i19;
        if ((i15 & 4) != 0) {
            str3 = "1";
        } else {
            str3 = str2;
        }
        if ((i15 & 8) != 0) {
            i16 = 8;
        } else {
            i16 = i11;
        }
        if ((i15 & 16) != 0) {
            i17 = 1;
        } else {
            i17 = i12;
        }
        if ((i15 & 32) != 0) {
            i18 = 8;
        } else {
            i18 = i13;
        }
        if ((i15 & 64) != 0) {
            i19 = 0;
        } else {
            i19 = i14;
        }
        subjectListViewModel.g(z10, str, str3, i16, i17, i18, i19);
    }

    /* access modifiers changed from: private */
    public final qy.a i() {
        return (qy.a) this.f52273a.getValue();
    }

    /* access modifiers changed from: private */
    public static final qy.a j() {
        return (qy.a) c.f2522e.a().h(qy.a.class);
    }

    public final b0 f() {
        return (b0) this.f52274b.getValue();
    }

    public final void g(boolean z10, String str, String str2, int i11, int i12, int i13, int i14) {
        Intrinsics.h(str2, "nextPage");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SubjectListViewModel$getDownloadList$1(this, str, str2, i11, i12, i13, i14, z10, (Continuation<? super SubjectListViewModel$getDownloadList$1>) null), 3, (Object) null);
    }
}
