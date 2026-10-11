/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import android.content.Context;
import com.transsion.postdetail.helper.NegativeFeedbackHelper$show$1;
import com.transsion.postdetail.helper.NegativeFeedbackHelper$submitFeedback$1;
import com.transsion.postdetail.helper.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import xo.b;
import zg.c;

public final class NegativeFeedbackHelper {
    public static final NegativeFeedbackHelper a;
    private static final String b;
    private static final Lazy c;
    private static volatile String d;
    private static volatile String e;

    static {
        Object object = new NegativeFeedbackHelper();
        a = object;
        b = "NegativeFeedbackHelper";
        object = new e();
        c = LazyKt.b((Function0)object);
    }

    private NegativeFeedbackHelper() {
    }

    public static /* synthetic */ b a() {
        return NegativeFeedbackHelper.h();
    }

    public static final /* synthetic */ b b(NegativeFeedbackHelper negativeFeedbackHelper) {
        return negativeFeedbackHelper.g();
    }

    public static final /* synthetic */ String c() {
        return b;
    }

    public static final /* synthetic */ void d(NegativeFeedbackHelper negativeFeedbackHelper, String string2, String string3, String string4, String string5, n0 n02, Function0 function0) {
        negativeFeedbackHelper.l(string2, string3, string4, string5, n02, function0);
    }

    private final b g() {
        return (b)c.getValue();
    }

    private static final b h() {
        return (b)zg.c.e.a().h(b.class);
    }

    private final void l(String object, String string2, String string3, String object2, n0 n02, Function0 function0) {
        NegativeFeedbackHelper$submitFeedback$1 negativeFeedbackHelper$submitFeedback$1 = new NegativeFeedbackHelper$submitFeedback$1((String)object, string2, string3, (String)object2, function0, null);
        object = n02;
        object2 = negativeFeedbackHelper$submitFeedback$1;
        int n8 = 3;
        i.d(n02, null, null, negativeFeedbackHelper$submitFeedback$1, n8, null);
    }

    public final String e() {
        String string2 = e;
        e = null;
        return string2;
    }

    public final String f() {
        String string2 = d;
        d = null;
        return string2;
    }

    public final void i(String string2) {
        e = string2;
    }

    public final void j(String string2) {
        d = string2;
    }

    public final void k(String object, String string2, Context context, n0 object2, String string3, Function0 function0) {
        Intrinsics.h(object, "postId");
        Intrinsics.h(context, "context");
        Intrinsics.h(object2, "lifecycleScope");
        Intrinsics.h(string3, "pageName");
        n0 n02 = object2;
        NegativeFeedbackHelper$show$1 negativeFeedbackHelper$show$1 = new NegativeFeedbackHelper$show$1(context, string3, (String)object, string2, (n0)object2, function0, null);
        object = object2;
        object2 = negativeFeedbackHelper$show$1;
        i.d(n02, null, null, negativeFeedbackHelper$show$1, 3, null);
    }
}

