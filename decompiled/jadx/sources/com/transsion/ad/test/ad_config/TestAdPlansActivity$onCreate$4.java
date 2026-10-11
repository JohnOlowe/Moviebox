package com.transsion.ad.test.ad_config;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.test.ad_config.TestAdPlansActivity;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4", f = "TestAdPlansActivity.kt", l = {64}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdPlansActivity$onCreate$4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TestAdPlansActivity.AdPlansAdapter $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPlansActivity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4$1", f = "TestAdPlansActivity.kt", l = {65, 66}, m = "invokeSuspend")
    /* renamed from: com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(adPlansAdapter, testAdPlansActivity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                AdPlansStorageManager adPlansStorageManager = AdPlansStorageManager.f51511a;
                this.label = 1;
                obj = AdPlansStorageManager.m(adPlansStorageManager, (String) null, this, 1, (Object) null);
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
            final TestAdPlansActivity.AdPlansAdapter adPlansAdapter = adPlansAdapter;
            final TestAdPlansActivity testAdPlansActivity = testAdPlansActivity;
            AnonymousClass1 r42 = new Function2<n0, Continuation<? super Unit>, Object>((Continuation<? super AnonymousClass1>) null) {
                int label;

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return 

                    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                    TestAdPlansActivity$onCreate$4(TestAdPlansActivity.AdPlansAdapter adPlansAdapter, TestAdPlansActivity testAdPlansActivity, Continuation<? super TestAdPlansActivity$onCreate$4> continuation) {
                        super(2, continuation);
                        this.$mAdPlanAdapter = adPlansAdapter;
                        this.this$0 = testAdPlansActivity;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new TestAdPlansActivity$onCreate$4(this.$mAdPlanAdapter, this.this$0, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object f11 = IntrinsicsKt.f();
                        int i11 = this.label;
                        if (i11 == 0) {
                            ResultKt.b(obj);
                            i0 b11 = y0.b();
                            final TestAdPlansActivity.AdPlansAdapter adPlansAdapter = this.$mAdPlanAdapter;
                            final TestAdPlansActivity testAdPlansActivity = this.this$0;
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
                        return ((TestAdPlansActivity$onCreate$4) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                    }
                }
