package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.api.PermanentPushMessage;
import com.transsion.mpush.core.db.PushDatabase;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.mpush.core.features.PermanentPushFeature$consumeMessage$1", f = "PermanentPushFeature.kt", l = {276}, m = "invokeSuspend")
/* compiled from: source */
final class PermanentPushFeature$consumeMessage$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PermanentPushFeature$consumeMessage$1(PermanentPushFeature permanentPushFeature, String str, Continuation<? super PermanentPushFeature$consumeMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = permanentPushFeature;
        this.$id = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermanentPushFeature$consumeMessage$1(this.this$0, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Context context;
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            CopyOnWriteArrayList e11 = this.this$0.f56426f;
            String str = this.$id;
            Iterator it = e11.iterator();
            while (true) {
                context = null;
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.c(((PermanentPushMessage) obj2).getSubjectId(), str)) {
                    break;
                }
            }
            PermanentPushMessage permanentPushMessage = (PermanentPushMessage) obj2;
            if (permanentPushMessage != null) {
                this.this$0.f56426f.remove(permanentPushMessage);
                PushDatabase.b bVar = PushDatabase.f56369p;
                Context c11 = this.this$0.f56422b;
                if (c11 == null) {
                    Intrinsics.z("context");
                } else {
                    context = c11;
                }
                bVar.b(context).k0().a(permanentPushMessage);
                if (this.this$0.f56426f.size() < this.this$0.f56429i) {
                    PermanentPushFeature permanentPushFeature = this.this$0;
                    this.label = 1;
                    if (permanentPushFeature.k(this) == f11) {
                        return f11;
                    }
                } else {
                    this.this$0.o();
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PermanentPushFeature$consumeMessage$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
