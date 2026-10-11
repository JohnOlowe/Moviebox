package com.transsion.usercenter.laboratory;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.strategy.NationalInformationManager;
import fw.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.laboratory.MccActivity$loadData$1", f = "MccActivity.kt", l = {114, 129}, m = "invokeSuspend")
/* compiled from: source */
final class MccActivity$loadData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MccActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MccActivity$loadData$1(MccActivity mccActivity, Continuation<? super MccActivity$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = mccActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MccActivity$loadData$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        RecyclerView recyclerView;
        RecyclerView.m layoutManager;
        String string;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            NationalInformationManager nationalInformationManager = NationalInformationManager.f51582a;
            this.label = 1;
            obj = nationalInformationManager.c(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            h V = this.this$0.f68945b;
            if (!(V == null || (recyclerView = V.f73297f) == null || (layoutManager = recyclerView.getLayoutManager()) == null)) {
                layoutManager.scrollToPosition(this.this$0.f68946c);
            }
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        MMKV c11 = a.f21717a.c();
        String str = "";
        if (!(c11 == null || (string = c11.getString("sp_code", str)) == null)) {
            str = string;
        }
        this.this$0.i0((LocalMcc) null);
        MccActivity mccActivity = this.this$0;
        int i12 = 0;
        for (Object next : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            LocalMcc localMcc = (LocalMcc) next;
            if (TextUtils.equals(localMcc.getMcc(), str)) {
                arrayList.add(new g1(true, localMcc));
                mccActivity.i0(localMcc);
                mccActivity.f68946c = i12;
            } else {
                Boxing.a(arrayList.add(new g1(false, localMcc)));
            }
            i12 = i13;
        }
        f1 X2 = this.this$0.f68944a;
        if (X2 != null) {
            X2.n1(arrayList);
        }
        this.label = 2;
        if (u0.a(2000, this) == f11) {
            return f11;
        }
        h V2 = this.this$0.f68945b;
        layoutManager.scrollToPosition(this.this$0.f68946c);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MccActivity$loadData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
