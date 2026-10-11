/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.tn.lib.widget.toast.core.h;
import com.transsion.edcation.CourseManager;
import com.transsion.edcation.R$string;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import sg.a;

public final class CourseManager$subscribeCourse$1$b
extends a {
    final /* synthetic */ Subject d;
    final /* synthetic */ int e;

    CourseManager$subscribeCourse$1$b(Subject subject, int n8) {
        this.d = subject;
        this.e = n8;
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

    public void e(String object) {
        super.c(object);
        Serializable serializable = new StringBuilder();
        String string2 = "data:";
        serializable.append(string2);
        serializable.append((String)object);
        object = this.d;
        serializable = Integer.valueOf(this.e);
        ((Subject)object).setSeenStatus((Integer)serializable);
        object = CourseManager.a;
        serializable = uk.a.a(this.d);
        CourseManager.e((CourseManager)object, (CourseBean)serializable);
        int n8 = this.e;
        int n9 = 1;
        if (n8 == n9) {
            object = h.a;
            n9 = R$string.course_add_success;
            ((h)object).k(n9);
        } else {
            object = h.a;
            n9 = R$string.course_remove_success;
            ((h)object).k(n9);
        }
    }
}

