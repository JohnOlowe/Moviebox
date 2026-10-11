/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LongVdPlayerConfigDialog$isIntercept$isUnlocked$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $longVdPlayerBean;
    int label;
    final /* synthetic */ LongVdPlayerConfigDialog this$0;

    LongVdPlayerConfigDialog$isIntercept$isUnlocked$1(LongVdPlayerConfigDialog longVdPlayerConfigDialog, a a9, Continuation continuation) {
        this.this$0 = longVdPlayerConfigDialog;
        this.$longVdPlayerBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVdPlayerConfigDialog longVdPlayerConfigDialog = this.this$0;
        a a9 = this.$longVdPlayerBean;
        object = new LongVdPlayerConfigDialog$isIntercept$isUnlocked$1(longVdPlayerConfigDialog, a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVdPlayerConfigDialog$isIntercept$isUnlocked$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVdPlayerConfigDialog$isIntercept$isUnlocked$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 0;
        int n11 = 1;
        if (n9 != 0) {
            if (n9 != n11) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            int n12;
            int n13;
            a a9;
            ResultKt.b(object);
            object = LongVdPlayerConfigDialog.u0(this.this$0);
            Object object3 = this.$longVdPlayerBean;
            if (object3 == null || (object3 = ((a)object3).m()) == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
                object3 = "";
            }
            if ((a9 = this.$longVdPlayerBean) != null) {
                n13 = a9.l();
            } else {
                n13 = 0;
                a9 = null;
            }
            a a10 = this.$longVdPlayerBean;
            if (a10 != null) {
                n12 = a10.e();
            } else {
                n12 = 0;
                a10 = null;
            }
            this.label = n11;
            object = object.a((String)object3, n13, n12, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (PlaybackRecordTable)object;
        if (object != null && (n8 = ((PlaybackRecordTable)object).getRewardUnlock()) == n11) {
            n10 = n11;
        }
        return Boxing.a(n10 != 0);
    }
}

