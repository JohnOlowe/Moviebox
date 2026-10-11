/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.list.CourseListAdapter;
import com.transsion.edcation.list.CourseListAdapter$convert$2$1;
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

final class CourseListAdapter$convert$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BaseViewHolder $holder;
    final /* synthetic */ CourseBean $item;
    int label;
    final /* synthetic */ CourseListAdapter this$0;

    CourseListAdapter$convert$2(CourseListAdapter courseListAdapter, CourseBean courseBean, BaseViewHolder baseViewHolder, Continuation continuation) {
        this.this$0 = courseListAdapter;
        this.$item = courseBean;
        this.$holder = baseViewHolder;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CourseListAdapter courseListAdapter = this.this$0;
        CourseBean courseBean = this.$item;
        BaseViewHolder baseViewHolder = this.$holder;
        object = new CourseListAdapter$convert$2(courseListAdapter, courseBean, baseViewHolder, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CourseListAdapter$convert$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CourseListAdapter$convert$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            float f9;
            float f10;
            int n8;
            Object object2;
            int n9;
            int n10;
            Object object3;
            int n11;
            a2 a22;
            block11: {
                block7: {
                    block8: {
                        block9: {
                            a22 = null;
                            n11 = 1;
                            object3 = IntrinsicsKt.f();
                            n10 = this.label;
                            n9 = 2;
                            if (n10 == 0) break block7;
                            if (n10 == n11) break block8;
                            if (n10 != n9) break block9;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block11;
                }
                ResultKt.b(object);
                object = CourseListAdapter.D1(this.this$0);
                object2 = this.$item.getSubjectId();
                if (object2 == null) {
                    object2 = "";
                }
                this.label = n11;
                if ((object = object.g((String)object2, this)) == object3) {
                    return object3;
                }
            }
            object = (Long)object;
            long l8 = object != null ? object.longValue() : 0L;
            object = this.$item.getDurationSeconds();
            if (object != null) {
                n8 = object.intValue();
            } else {
                n8 = 0;
                object = null;
                f10 = 0.0f;
            }
            if (n8 > 0) {
                f9 = l8;
                float f11 = 10.0f;
                f9 /= f11;
                f10 = n8;
                f9 /= f10;
            } else {
                n10 = 0;
                f9 = 0.0f;
                object2 = null;
            }
            object = StringCompanionObject.a;
            n8 = 1120403456;
            f10 = RangesKt.h(f9, 100.0f);
            object = Boxing.c(f10);
            object2 = new Object[n11];
            object2[0] = object;
            object = Arrays.copyOf(object2, n11);
            object = String.format("%.0f", object);
            Intrinsics.g(object, "format(...)");
            a22 = y0.c();
            object2 = this.$holder;
            CourseListAdapter courseListAdapter = this.this$0;
            CourseListAdapter$convert$2$1 courseListAdapter$convert$2$1 = new CourseListAdapter$convert$2$1((BaseViewHolder)object2, courseListAdapter, (String)object, null);
            this.label = n9;
            object = i.g(a22, courseListAdapter$convert$2$1, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

