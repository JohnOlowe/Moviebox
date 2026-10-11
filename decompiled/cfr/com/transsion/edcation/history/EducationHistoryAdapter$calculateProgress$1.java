/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import android.widget.TextView;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.edcation.history.EducationHistoryAdapter;
import com.transsion.edcation.history.EducationHistoryAdapter$calculateProgress$1$1;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class EducationHistoryAdapter$calculateProgress$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ VideoDetailPlayBean $item;
    final /* synthetic */ TextView $textView;
    int label;
    final /* synthetic */ EducationHistoryAdapter this$0;

    EducationHistoryAdapter$calculateProgress$1(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean, TextView textView, Continuation continuation) {
        this.this$0 = educationHistoryAdapter;
        this.$item = videoDetailPlayBean;
        this.$textView = textView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        EducationHistoryAdapter educationHistoryAdapter = this.this$0;
        VideoDetailPlayBean videoDetailPlayBean = this.$item;
        TextView textView = this.$textView;
        object = new EducationHistoryAdapter$calculateProgress$1(educationHistoryAdapter, videoDetailPlayBean, textView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryAdapter$calculateProgress$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryAdapter$calculateProgress$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            float f9;
            float f10;
            Object object2;
            int n8;
            int n9;
            Object object3;
            int n10;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            n10 = 1;
                            object3 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 2;
                            if (n9 == 0) break block4;
                            if (n9 == n10) break block5;
                            if (n9 != n8) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object = EducationHistoryAdapter.D1(this.this$0);
                object2 = this.$item.getSubjectId();
                this.label = n10;
                object = object.g((String)object2, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (Long)object;
            long l8 = 0L;
            long l9 = object != null ? object.longValue() : l8;
            object = this.$item.getSubjectDurationSeconds();
            long l10 = object != null ? object.longValue() : l8;
            long l11 = l10 == l8 ? (char)'\u0000' : (l10 < l8 ? (char)'\uffffffff' : '\u0001');
            if (l11 > 0) {
                f10 = l9 /= l10;
                n9 = 1092616192;
                f9 = 10.0f;
                f10 /= f9;
            } else {
                l11 = 0;
                f10 = 0.0f;
                object = null;
            }
            object2 = StringCompanionObject.a;
            n9 = 1120403456;
            f9 = 100.0f;
            f10 = RangesKt.h(f10, f9);
            object = Boxing.c(f10);
            object2 = new Object[n10];
            object2[0] = object;
            object = Arrays.copyOf(object2, n10);
            object = String.format("%.0f", object);
            Intrinsics.g(object, "format(...)");
            a2 a22 = y0.c();
            TextView textView = this.$textView;
            EducationHistoryAdapter educationHistoryAdapter = this.this$0;
            object2 = new EducationHistoryAdapter$calculateProgress$1$1(textView, educationHistoryAdapter, (String)object, null);
            this.label = n8;
            object = i.g(a22, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

