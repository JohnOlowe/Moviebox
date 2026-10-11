/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.tn.lib.widget.toast.core.h;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$string;
import com.transsion.edcation.bean.CourseBean;
import sg.a;

public final class CourseManager$subscribeCourseById$1$b
extends a {
    final /* synthetic */ int d;
    final /* synthetic */ String e;

    CourseManager$subscribeCourseById$1$b(int n8, String string2) {
        this.d = n8;
        this.e = string2;
    }

    public void a(String object, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("error: ");
        stringBuilder.append((String)object);
        stringBuilder.append(", msg:");
        stringBuilder.append(string2);
        object = h.a;
        int n8 = R$string.course_default_failed;
        ((h)object).k(n8);
    }

    public void e(String string2) {
        super.c(string2);
        Object object = new StringBuilder();
        ((StringBuilder)object).append("data:");
        Object object2 = string2;
        ((StringBuilder)object).append(string2);
        int n8 = this.d;
        if (n8 == 0) {
            CourseBean courseBean;
            object = CourseManager.a;
            String string3 = this.e;
            long l8 = 0L;
            object2 = courseBean;
            int n9 = 2042;
            courseBean = new CourseBean(string3, null, n8, null, null, null, null, null, null, l8, null, n9, null);
            CourseManager.e((CourseManager)object, courseBean);
            object = h.a;
            int n10 = R$string.course_remove_success;
            ((h)object).k(n10);
        } else {
            object = CourseManager.a;
            object2 = this.e;
            int n11 = 1;
            CourseManager.s((CourseManager)object, null, (String)object2, n11, null);
            object = h.a;
            int n12 = R$string.course_add_success;
            ((h)object).k(n12);
        }
    }
}

