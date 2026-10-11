package com.transsion.player.longvideo.ui.dialog;

import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
import go.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$isUnlocked$1", f = "LongVdPlayerConfigDialog.kt", l = {195}, m = "invokeSuspend")
/* compiled from: source */
final class LongVdPlayerConfigDialog$isIntercept$isUnlocked$1 extends SuspendLambda implements Function2<n0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ a $longVdPlayerBean;
    int label;
    final /* synthetic */ LongVdPlayerConfigDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVdPlayerConfigDialog$isIntercept$isUnlocked$1(LongVdPlayerConfigDialog longVdPlayerConfigDialog, a aVar, Continuation<? super LongVdPlayerConfigDialog$isIntercept$isUnlocked$1> continuation) {
        super(2, continuation);
        this.this$0 = longVdPlayerConfigDialog;
        this.$longVdPlayerBean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVdPlayerConfigDialog$isIntercept$isUnlocked$1(this.this$0, this.$longVdPlayerBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        int i11;
        int i12;
        Subject m11;
        Object f11 = IntrinsicsKt.f();
        int i13 = this.label;
        boolean z10 = false;
        if (i13 == 0) {
            ResultKt.b(obj);
            PlaybackRecordDao u02 = this.this$0.z0();
            a aVar = this.$longVdPlayerBean;
            if (aVar == null || (m11 = aVar.m()) == null || (str = m11.getSubjectId()) == null) {
                str = "";
            }
            a aVar2 = this.$longVdPlayerBean;
            if (aVar2 != null) {
                i11 = aVar2.l();
            } else {
                i11 = 0;
            }
            a aVar3 = this.$longVdPlayerBean;
            if (aVar3 != null) {
                i12 = aVar3.e();
            } else {
                i12 = 0;
            }
            this.label = 1;
            obj = u02.a(str, i11, i12, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i13 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        PlaybackRecordTable playbackRecordTable = (PlaybackRecordTable) obj;
        if (playbackRecordTable != null && playbackRecordTable.getRewardUnlock()) {
            z10 = true;
        }
        return Boxing.a(z10);
    }

    public final Object invoke(n0 n0Var, Continuation<? super Boolean> continuation) {
        return ((LongVdPlayerConfigDialog$isIntercept$isUnlocked$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
