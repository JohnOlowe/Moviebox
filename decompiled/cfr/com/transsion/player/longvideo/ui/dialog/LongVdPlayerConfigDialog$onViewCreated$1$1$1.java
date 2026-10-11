/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import androidx.fragment.app.DialogFragment;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;
import go.a;
import go.b;
import hj.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LongVdPlayerConfigDialog$onViewCreated$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ b $config;
    int label;
    final /* synthetic */ LongVdPlayerConfigDialog this$0;

    LongVdPlayerConfigDialog$onViewCreated$1$1$1(b b9, LongVdPlayerConfigDialog longVdPlayerConfigDialog, Continuation continuation) {
        this.$config = b9;
        this.this$0 = longVdPlayerConfigDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        b b9 = this.$config;
        LongVdPlayerConfigDialog longVdPlayerConfigDialog = this.this$0;
        object = new LongVdPlayerConfigDialog$onViewCreated$1$1$1(b9, longVdPlayerConfigDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVdPlayerConfigDialog$onViewCreated$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVdPlayerConfigDialog$onViewCreated$1$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            n8 = 0;
            object2 = null;
            Object object4 = new Object[]{};
            object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object4);
            if (object != null) {
                n8 = object.c() ? 1 : 0;
            }
            object = new LinkedHashMap();
            object.put("module_name", "clarity");
            object4 = this.$config.d();
            String string2 = "type";
            object.put(string2, object4);
            object4 = LongVdPlayerConfigDialog.r0(this.this$0);
            object4 = object4 != null ? ((a)object4).o() : null;
            string2 = "subject_id";
            object.put(string2, object4);
            object2 = String.valueOf(n8);
            object.put("is_member", object2);
            object2 = i.a;
            object4 = LongVdPlayerConfigDialog.t0(this.this$0);
            if (object4 == null) {
                object4 = "vip_resolution";
            }
            ((i)object2).p((String)object4, (Map)object);
            object = this.this$0;
            object2 = this.$config;
            object4 = LongVdPlayerConfigDialog.r0((LongVdPlayerConfigDialog)object);
            this.label = n9;
            object = LongVdPlayerConfigDialog.v0((LongVdPlayerConfigDialog)object, (b)object2, (a)object4, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (Boolean)object;
        boolean bl = (Boolean)object;
        if (!bl) {
            object = this.this$0;
            object3 = this.$config;
            LongVdPlayerConfigDialog.w0(object, (b)object3);
            return Unit.a;
        }
        object = LongVdPlayerConfigDialog.s0(this.this$0);
        if (object != null) {
            object3 = this.$config;
            object2 = "LongVdPlayerConfigDialogResolution";
            ((LongVodPlayerView)object).showResolutionIntercept((b)object3, (String)object2);
        }
        object = this.this$0;
        ((DialogFragment)object).dismissAllowingStateLoss();
        return Unit.a;
    }
}

