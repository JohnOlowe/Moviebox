package com.transsion.usercenter.laboratory;

import com.transsion.ad.db.mcc.LocalMcc;
import java.util.List;
import ki.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.laboratory.LabCountryDialog$handleMcc$1", f = "LabCountryDialog.kt", l = {73}, m = "invokeSuspend")
/* compiled from: source */
final class LabCountryDialog$handleMcc$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $text;
    Object L$0;
    int label;
    final /* synthetic */ LabCountryDialog this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.usercenter.laboratory.LabCountryDialog$handleMcc$1$1", f = "LabCountryDialog.kt", l = {74}, m = "invokeSuspend")
    /* renamed from: com.transsion.usercenter.laboratory.LabCountryDialog$handleMcc$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(labCountryDialog, str2, objectRef2, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            T t11;
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                a t02 = labCountryDialog.v0();
                String str = str2;
                this.label = 1;
                obj = t02.b(str, this);
                if (obj == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) obj;
            Ref.ObjectRef<LocalMcc> objectRef = objectRef2;
            if (list != null) {
                t11 = (LocalMcc) CollectionsKt.k0(list);
            } else {
                t11 = null;
            }
            objectRef.element = t11;
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LabCountryDialog$handleMcc$1(LabCountryDialog labCountryDialog, String str, Continuation<? super LabCountryDialog$handleMcc$1> continuation) {
        super(2, continuation);
        this.this$0 = labCountryDialog;
        this.$text = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LabCountryDialog$handleMcc$1(this.this$0, this.$text, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            i0 b11 = y0.b();
            final LabCountryDialog labCountryDialog = this.this$0;
            final String str2 = this.$text;
            AnonymousClass1 r32 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.L$0 = objectRef2;
            this.label = 1;
            if (i.g(b11, r32, this) == f11) {
                return f11;
            }
            objectRef = objectRef2;
        } else if (i11 == 1) {
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LabCountryDialog labCountryDialog2 = this.this$0;
        String str3 = this.$text;
        LocalMcc localMcc = (LocalMcc) objectRef.element;
        if (localMcc == null || (str = localMcc.getMcc()) == null) {
            str = "";
        }
        labCountryDialog2.D0(str3, str);
        this.this$0.dismiss();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LabCountryDialog$handleMcc$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
