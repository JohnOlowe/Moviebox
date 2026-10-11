package com.transsion.postdetail.helper;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import xo.b;
import zg.c;

/* compiled from: source */
public final class NegativeFeedbackHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final NegativeFeedbackHelper f57738a = new NegativeFeedbackHelper();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final String f57739b = "NegativeFeedbackHelper";

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f57740c = LazyKt.b(new e());

    /* renamed from: d  reason: collision with root package name */
    private static volatile String f57741d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile String f57742e;

    private NegativeFeedbackHelper() {
    }

    /* access modifiers changed from: private */
    public final b g() {
        return (b) f57740c.getValue();
    }

    /* access modifiers changed from: private */
    public static final b h() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public final void l(String str, String str2, String str3, String str4, n0 n0Var, Function0 function0) {
        t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new NegativeFeedbackHelper$submitFeedback$1(str, str2, str3, str4, function0, (Continuation<? super NegativeFeedbackHelper$submitFeedback$1>) null), 3, (Object) null);
    }

    public final String e() {
        String str = f57742e;
        f57742e = null;
        return str;
    }

    public final String f() {
        String str = f57741d;
        f57741d = null;
        return str;
    }

    public final void i(String str) {
        f57742e = str;
    }

    public final void j(String str) {
        f57741d = str;
    }

    public final void k(String str, String str2, Context context, n0 n0Var, String str3, Function0 function0) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(context, "context");
        Intrinsics.h(n0Var, "lifecycleScope");
        Intrinsics.h(str3, "pageName");
        t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new NegativeFeedbackHelper$show$1(context, str3, str, str2, n0Var, function0, (Continuation<? super NegativeFeedbackHelper$show$1>) null), 3, (Object) null);
    }
}
