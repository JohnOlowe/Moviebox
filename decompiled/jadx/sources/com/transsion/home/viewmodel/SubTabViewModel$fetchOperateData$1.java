package com.transsion.home.viewmodel;

import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.SubOperateData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1", f = "SubTabViewModel.kt", l = {72}, m = "invokeSuspend")
/* compiled from: source */
final class SubTabViewModel$fetchOperateData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $grade;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Ref.ObjectRef<SubOperateData> $operateData;
    final /* synthetic */ int $tabId;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1$1", f = "SubTabViewModel.kt", l = {76}, m = "invokeSuspend")
    /* renamed from: com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 r02 = new AnonymousClass1(objectRef, subTabViewModel, i13, z10, str, continuation);
            r02.L$0 = obj;
            return r02;
        }

        public final Object invokeSuspend(T t11) {
            Ref.ObjectRef<SubOperateData> objectRef;
            List<OperateItem> items;
            List I0;
            T f11 = IntrinsicsKt.f();
            int i11 = this.label;
            List list = null;
            if (i11 == 0) {
                ResultKt.b(t11);
                r0 b11 = k.b((n0) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new SubTabViewModel$fetchOperateData$1$1$operationTask$1(subTabViewModel, i13, str, (Continuation<? super SubTabViewModel$fetchOperateData$1$1$operationTask$1>) null), 3, (Object) null);
                Ref.ObjectRef<SubOperateData> objectRef2 = objectRef;
                this.L$0 = objectRef2;
                this.label = 1;
                t11 = b11.i(this);
                if (t11 == f11) {
                    return f11;
                }
                objectRef = objectRef2;
            } else if (i11 == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.b(t11);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef.element = t11;
            T t12 = objectRef.element;
            SubOperateData subOperateData = (SubOperateData) t12;
            if (subOperateData != null) {
                SubOperateData subOperateData2 = (SubOperateData) t12;
                if (!(subOperateData2 == null || (items = subOperateData2.getItems()) == null || (I0 = CollectionsKt.I0(items, new SubTabViewModel$fetchOperateData$1$1$invokeSuspend$$inlined$sortedBy$1())) == null)) {
                    list = CollectionsKt.U0(I0);
                }
                subOperateData.setItems(list);
            }
            subTabViewModel.u((SubOperateData) objectRef.element);
            subTabViewModel.v(i13, (SubOperateData) objectRef.element);
            if (z10) {
                subTabViewModel.q().n(objectRef.element);
                subTabViewModel.f54909f = 1;
            } else {
                subTabViewModel.p().n(objectRef.element);
            }
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubTabViewModel$fetchOperateData$1(boolean z10, SubTabViewModel subTabViewModel, Ref.ObjectRef<SubOperateData> objectRef, int i11, String str, Continuation<? super SubTabViewModel$fetchOperateData$1> continuation) {
        super(2, continuation);
        this.$isRefresh = z10;
        this.this$0 = subTabViewModel;
        this.$operateData = objectRef;
        this.$tabId = i11;
        this.$grade = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubTabViewModel$fetchOperateData$1(this.$isRefresh, this.this$0, this.$operateData, this.$tabId, this.$grade, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        List<OperateItem> items;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            final Ref.ObjectRef<SubOperateData> objectRef = this.$operateData;
            final SubTabViewModel subTabViewModel = this.this$0;
            final int i13 = this.$tabId;
            final boolean z10 = this.$isRefresh;
            final String str = this.$grade;
            AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (l2.c(r32, this) == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                a.C0299a aVar = a.f27369a;
                String message = e11.getMessage();
                aVar.i("SubTabFragment", "exceptionHandler " + message, true);
                if (this.$isRefresh) {
                    this.this$0.q().n((Object) null);
                } else {
                    SubOperateData subOperateData = (SubOperateData) this.$operateData.element;
                    if (subOperateData == null || (items = subOperateData.getItems()) == null) {
                        i11 = 0;
                    } else {
                        i11 = items.size();
                    }
                    if (i11 > 0) {
                        this.this$0.p().n(this.$operateData.element);
                    } else {
                        this.this$0.p().n((Object) null);
                    }
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubTabViewModel$fetchOperateData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
