package com.transsion.member.history;

import com.transsion.member.bean.PointsHistoryData;
import com.transsion.member.bean.PointsHistoryItem;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lz.h;
import sg.d;
import vm.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.history.PointsHistoryViewModel$fetchHistory$1", f = "PointsHistoryViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class PointsHistoryViewModel$fetchHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $page;
    int label;
    final /* synthetic */ PointsHistoryViewModel this$0;

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final a f55490a = new a();

        a() {
        }

        /* renamed from: a */
        public final m apply(Throwable th2) {
            Intrinsics.h(th2, "it");
            return j.l(th2);
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PointsHistoryViewModel f55491d;

        b(PointsHistoryViewModel pointsHistoryViewModel) {
            this.f55491d = pointsHistoryViewModel;
        }

        public void a(String str, String str2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("error: ");
            sb2.append(str);
            sb2.append(", msg:");
            sb2.append(str2);
            this.f55491d.e().q((Object) null);
        }

        /* renamed from: e */
        public void c(PointsHistoryData pointsHistoryData) {
            Boolean bool;
            List<PointsHistoryItem> list;
            super.c(pointsHistoryData);
            if (pointsHistoryData == null || (list = pointsHistoryData.getList()) == null) {
                bool = null;
            } else {
                bool = Boolean.valueOf(list.isEmpty());
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("list is empty: ");
            sb2.append(bool);
            this.f55491d.e().q(pointsHistoryData);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PointsHistoryViewModel$fetchHistory$1(PointsHistoryViewModel pointsHistoryViewModel, String str, Continuation<? super PointsHistoryViewModel$fetchHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = pointsHistoryViewModel;
        this.$page = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PointsHistoryViewModel$fetchHistory$1(this.this$0, this.$page, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0729a.h(this.this$0.f(), this.$page, 0, (String) null, 6, (Object) null).v(qz.a.c()).x(a.f55490a).f(d.f27513a.c()).subscribe(new b(this.this$0));
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PointsHistoryViewModel$fetchHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
