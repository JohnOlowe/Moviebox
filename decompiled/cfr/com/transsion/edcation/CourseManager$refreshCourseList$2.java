/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation;

import com.transsion.edcation.CourseManager;
import com.transsion.edcation.CourseManager$refreshCourseList$2$onSuccess$1;
import com.transsion.edcation.bean.CourseListResp;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import sg.a;

public final class CourseManager$refreshCourseList$2
extends a {
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    CourseManager$refreshCourseList$2(String string2, String string3) {
        this.d = string2;
        this.e = string3;
    }

    public void a(String string2, String string3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("error: ");
        stringBuilder.append(string2);
        stringBuilder.append(", msg:");
        stringBuilder.append(string3);
    }

    public void e(CourseListResp object) {
        Object object2;
        super.c(object);
        List list2 = null;
        if (object != null && (object2 = ((CourseListResp)object).getItems()) != null) {
            int n8 = object2.size();
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        String string2 = "list is empty: ";
        charSequence.append(string2);
        charSequence.append(object2);
        object2 = CourseManager.a;
        charSequence = this.e;
        CourseManager$refreshCourseList$2$onSuccess$1 courseManager$refreshCourseList$2$onSuccess$1 = new CourseManager$refreshCourseList$2$onSuccess$1((CourseListResp)object, (String)charSequence, null);
        int n9 = 3;
        i.d((n0)object2, null, null, courseManager$refreshCourseList$2$onSuccess$1, n9, null);
        if (object != null && (object = ((CourseListResp)object).getItems()) != null) {
            object = (Collection)object;
            list2 = CollectionsKt.U0((Collection)object);
        }
        object = this.d;
        CourseManager.g((CourseManager)object2, list2, (String)object);
    }
}

