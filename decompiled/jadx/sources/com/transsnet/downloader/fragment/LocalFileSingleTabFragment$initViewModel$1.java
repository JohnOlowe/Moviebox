package com.transsnet.downloader.fragment;

import com.transsnet.downloader.adapter.a;
import com.transsnet.downloader.viewmodel.a0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1", f = "LocalFileSingleTabFragment.kt", l = {95}, m = "invokeSuspend")
/* compiled from: source */
final class LocalFileSingleTabFragment$initViewModel$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LocalFileSingleTabFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalFileSingleTabFragment$initViewModel$1(LocalFileSingleTabFragment localFileSingleTabFragment, Continuation<? super LocalFileSingleTabFragment$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = localFileSingleTabFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalFileSingleTabFragment$initViewModel$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            y0 P = this.this$0.G0().P();
            final LocalFileSingleTabFragment localFileSingleTabFragment = this.this$0;
            AnonymousClass1 r12 = new c() {

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1$1$1", f = "LocalFileSingleTabFragment.kt", l = {}, m = "invokeSuspend")
                /* renamed from: com.transsnet.downloader.fragment.LocalFileSingleTabFragment$initViewModel$1$1$1  reason: invalid class name */
                /* compiled from: source */
                static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    int label;

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(i11, localFileSingleTabFragment, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.f();
                        if (this.label == 0) {
                            ResultKt.b(obj);
                            int i11 = i11;
                            if (i11 >= 0) {
                                a F0 = localFileSingleTabFragment.F0();
                                if (F0 != null) {
                                    F0.notifyItemChanged(i11);
                                }
                                a0 a0Var = a0.f72043a;
                                int i12 = i11;
                                a0Var.t("刷新UI index = " + i12);
                            } else {
                                a0 a0Var2 = a0.f72043a;
                                a0Var2.t(" 异常  index = " + i11);
                            }
                            return Unit.f74408a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                    }
                }

                public final Object a(final int i11, Continuation continuation) {
                    a2 c11 = kotlinx.coroutines.y0.c();
                    final LocalFileSingleTabFragment localFileSingleTabFragment = localFileSingleTabFragment;
                    Object g11 = i.g(c11, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), continuation);
                    if (g11 == IntrinsicsKt.f()) {
                        return g11;
                    }
                    return Unit.f74408a;
                }

                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return a(((Number) obj).intValue(), continuation);
                }
            };
            this.label = 1;
            if (P.a(r12, this) == f11) {
                return f11;
            }
        } else if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalFileSingleTabFragment$initViewModel$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
