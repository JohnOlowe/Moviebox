/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

final class SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1
implements c {
    final /* synthetic */ SubFeedsEducationProvider$MyViewHolder a;

    SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1(SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder) {
        this.a = subFeedsEducationProvider$MyViewHolder;
    }

    public final Object a(CourseBean object, Continuation object2) {
        boolean bl;
        Object object3 = SubFeedsEducationProvider$MyViewHolder.f(this.a);
        if (object3 != null && (object3 = ((OperateItem)object3).getFeedsSubject()) != null) {
            object3 = ((Subject)object3).getSubjectId();
        } else {
            bl = false;
            object3 = null;
        }
        Object object4 = ((CourseBean)object).getSubjectId();
        bl = Intrinsics.c(object3, object4);
        if (bl) {
            object3 = SubFeedsEducationProvider$MyViewHolder.f(this.a);
            if (object3 != null && (object3 = ((OperateItem)object3).getFeedsSubject()) != null) {
                int n8 = ((CourseBean)object).getSeenStatus();
                object = Boxing.d(n8);
                ((Subject)object3).setSeenStatus((Integer)object);
            }
            object = y0.c();
            object4 = this.a;
            object3 = new SubFeedsEducationProvider$MyViewHolder$registerCourse$1$1$1((SubFeedsEducationProvider$MyViewHolder)object4, null);
            if ((object = i.g((CoroutineContext)object, (Function2)object3, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
                return object;
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

