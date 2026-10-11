package com.transsion.mbwidget.guide;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mbwidget.guide.AddWidgetDialog$initView$4", f = "AddWidgetDialog.kt", l = {61}, m = "invokeSuspend")
/* compiled from: source */
final class AddWidgetDialog$initView$4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AddWidgetDialog this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.mbwidget.guide.AddWidgetDialog$initView$4$1", f = "AddWidgetDialog.kt", l = {62}, m = "invokeSuspend")
    /* renamed from: com.transsion.mbwidget.guide.AddWidgetDialog$initView$4$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(addWidgetDialog, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                x0 a11 = WidgetCallbackReceiver.f55234a.a();
                final AddWidgetDialog addWidgetDialog = addWidgetDialog;
                AnonymousClass1 r12 = new Function2<Boolean, Continuation<? super Unit>, Object>((Continuation<? super AnonymousClass1>) null) {
                    /* synthetic */ boolean Z$0;
                    int label;

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 r02 = 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        AddWidgetDialog$initView$4(AddWidgetDialog addWidgetDialog, Continuation<? super AddWidgetDialog$initView$4> continuation) {
                            super(2, continuation);
                            this.this$0 = addWidgetDialog;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AddWidgetDialog$initView$4(this.this$0, continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            Object f11 = IntrinsicsKt.f();
                            int i11 = this.label;
                            if (i11 == 0) {
                                ResultKt.b(obj);
                                Lifecycle lifecycle = this.this$0.getLifecycle();
                                Intrinsics.g(lifecycle, "<get-lifecycle>(...)");
                                Lifecycle.State state = Lifecycle.State.STARTED;
                                final AddWidgetDialog addWidgetDialog = this.this$0;
                                AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
                                this.label = 1;
                                if (RepeatOnLifecycleKt.a(lifecycle, state, r32, this) == f11) {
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
                            return ((AddWidgetDialog$initView$4) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                        }
                    }
