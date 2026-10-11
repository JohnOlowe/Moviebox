package com.transsion.ad.test.ad_config;

import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import mi.l;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2", f = "TestAdPsOfferActivity.kt", l = {46}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdPsOfferActivity$onCreate$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TestAdPsOfferActivity.a $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2$1", f = "TestAdPsOfferActivity.kt", l = {49, 50}, m = "invokeSuspend")
    /* renamed from: com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(testAdPsOfferActivity, aVar, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                l A0 = MbAdDatabase.f51428p.b(testAdPsOfferActivity).A0();
                this.label = 1;
                obj = A0.a(this);
                if (obj == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else if (i11 == 2) {
                ResultKt.b(obj);
                return Unit.f74408a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            final List list = (List) obj;
            a2 c11 = y0.c();
            final TestAdPsOfferActivity.a aVar = aVar;
            final TestAdPsOfferActivity testAdPsOfferActivity = testAdPsOfferActivity;
            AnonymousClass1 r32 = new Function2<n0, Continuation<? super Unit>, Object>((Continuation<? super AnonymousClass1>) null) {
                int label;

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return 

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    TestAdPsOfferActivity$onCreate$2(TestAdPsOfferActivity testAdPsOfferActivity, TestAdPsOfferActivity.a aVar, Continuation<? super TestAdPsOfferActivity$onCreate$2> continuation) {
                        super(2, continuation);
                        this.this$0 = testAdPsOfferActivity;
                        this.$mAdPlanAdapter = aVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new TestAdPsOfferActivity$onCreate$2(this.this$0, this.$mAdPlanAdapter, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object f11 = IntrinsicsKt.f();
                        int i11 = this.label;
                        if (i11 == 0) {
                            ResultKt.b(obj);
                            i0 b11 = y0.b();
                            final TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
                            final TestAdPsOfferActivity.a aVar = this.$mAdPlanAdapter;
                            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
                            this.label = 1;
                            if (i.g(b11, r12, this) == f11) {
                                return f11;
                            }
                        } else if (i11 == 1) {
                            ResultKt.b(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.f74408a;
                    }

                    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
                        return ((TestAdPsOfferActivity$onCreate$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                    }
                }
