/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.bean.CourseBody;
import com.transsion.edcation.bean.InterestBody;
import com.transsion.edcation.c;
import io.reactivex.rxjava3.core.j;
import kotlin.coroutines.Continuation;
import vg.a;

public abstract class c$a {
    public static /* synthetic */ j a(c object, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.b(string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInterestList");
        throw object;
    }

    public static /* synthetic */ j b(c object, String string2, String string3, int n8, int n9, Object object2) {
        if (object2 == null) {
            int n10 = n9 & 1;
            if (n10 != 0) {
                string2 = a.a.a();
            }
            if ((n9 &= 4) != 0) {
                n8 = 20;
            }
            return object.a(string2, string3, n8);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyCourse");
        throw object;
    }

    public static /* synthetic */ Object c(c object, String string2, InterestBody interestBody, Continuation continuation, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.d(string2, interestBody, continuation);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postInterest");
        throw object;
    }

    public static /* synthetic */ j d(c object, String string2, CourseBody courseBody, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                string2 = a.a.a();
            }
            return object.c(string2, courseBody);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCourse");
        throw object;
    }
}

