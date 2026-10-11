package com.transsion.edcation.history;

import android.widget.TextView;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.R$string;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.edcation.history.EducationHistoryAdapter$calculateProgress$1", f = "EducationHistoryAdapter.kt", l = {54, 64}, m = "invokeSuspend")
/* compiled from: source */
final class EducationHistoryAdapter$calculateProgress$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ VideoDetailPlayBean $item;
    final /* synthetic */ TextView $textView;
    int label;
    final /* synthetic */ EducationHistoryAdapter this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.edcation.history.EducationHistoryAdapter$calculateProgress$1$1", f = "EducationHistoryAdapter.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.edcation.history.EducationHistoryAdapter$calculateProgress$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(textView, educationHistoryAdapter, format, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                textView.setText(educationHistoryAdapter.getContext().getString(R$string.course_learn_progress, new Object[]{format}));
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EducationHistoryAdapter$calculateProgress$1(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean, TextView textView, Continuation<? super EducationHistoryAdapter$calculateProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = educationHistoryAdapter;
        this.$item = videoDetailPlayBean;
        this.$textView = textView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EducationHistoryAdapter$calculateProgress$1(this.this$0, this.$item, this.$textView, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        long j12;
        float f11;
        Object f12 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            VideoDetailPlayDao D1 = this.this$0.H1();
            String subjectId = this.$item.getSubjectId();
            this.label = 1;
            obj = D1.g(subjectId, this);
            if (obj == f12) {
                return f12;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l11 = (Long) obj;
        if (l11 != null) {
            j11 = l11.longValue();
        } else {
            j11 = 0;
        }
        Long subjectDurationSeconds = this.$item.getSubjectDurationSeconds();
        if (subjectDurationSeconds != null) {
            j12 = subjectDurationSeconds.longValue();
        } else {
            j12 = 0;
        }
        if (j12 > 0) {
            f11 = ((float) (j11 / j12)) / 10.0f;
        } else {
            f11 = 0.0f;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        final String format = String.format("%.0f", Arrays.copyOf(new Object[]{Boxing.c(RangesKt.h(f11, 100.0f))}, 1));
        Intrinsics.g(format, "format(...)");
        a2 c11 = y0.c();
        final TextView textView = this.$textView;
        final EducationHistoryAdapter educationHistoryAdapter = this.this$0;
        AnonymousClass1 r22 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
        this.label = 2;
        if (i.g(c11, r22, this) == f12) {
            return f12;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((EducationHistoryAdapter$calculateProgress$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
