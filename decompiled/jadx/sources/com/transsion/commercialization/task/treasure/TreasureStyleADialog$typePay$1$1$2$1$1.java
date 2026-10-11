package com.transsion.commercialization.task.treasure;

import androidx.lifecycle.v;
import com.transsion.payment.lib.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ok.c;

/* compiled from: source */
public final class TreasureStyleADialog$typePay$1$1$2$1$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TreasureStyleADialog f53118a;

    TreasureStyleADialog$typePay$1$1$2$1$1(TreasureStyleADialog treasureStyleADialog) {
        this.f53118a = treasureStyleADialog;
    }

    public void a(Integer num, String str, boolean z10, String str2) {
        c cVar = c.f62876a;
        String classTag = this.f53118a.getClassTag();
        cVar.a(classTag + " --> error(支付失败) --> Payment failed " + str + ", " + num);
    }

    public void c(int i11, String str, String str2) {
        Intrinsics.h(str, "balance");
        c cVar = c.f62876a;
        String classTag = this.f53118a.getClassTag();
        cVar.a(classTag + " --> success(支付成功) --> 1.激励任务完成 -- 2. 支付成功，请求大转盘信息");
        ok.b s02 = this.f53118a.f53113f;
        if (s02 != null) {
            s02.onSuccess();
        }
        t1 unused = k.d(v.a(this.f53118a), (CoroutineContext) null, (CoroutineStart) null, new TreasureStyleADialog$typePay$1$1$2$1$1$success$1(str2, this.f53118a, (Continuation<? super TreasureStyleADialog$typePay$1$1$2$1$1$success$1>) null), 3, (Object) null);
    }

    public void b(boolean z10) {
    }
}
