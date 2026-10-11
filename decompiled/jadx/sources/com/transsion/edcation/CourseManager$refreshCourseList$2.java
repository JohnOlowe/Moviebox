package com.transsion.edcation;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.bean.CourseListResp;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import sg.a;

/* compiled from: source */
public final class CourseManager$refreshCourseList$2 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ String f53251d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ String f53252e;

    CourseManager$refreshCourseList$2(String str, String str2) {
        this.f53251d = str;
        this.f53252e = str2;
    }

    public void a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("error: ");
        sb2.append(str);
        sb2.append(", msg:");
        sb2.append(str2);
    }

    /* renamed from: e */
    public void c(CourseListResp courseListResp) {
        Integer num;
        List<CourseBean> items;
        List<CourseBean> items2;
        super.c(courseListResp);
        List list = null;
        if (courseListResp == null || (items2 = courseListResp.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items2.size());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("list is empty: ");
        sb2.append(num);
        CourseManager courseManager = CourseManager.f53240a;
        t1 unused = k.d(courseManager, (CoroutineContext) null, (CoroutineStart) null, new CourseManager$refreshCourseList$2$onSuccess$1(courseListResp, this.f53252e, (Continuation<? super CourseManager$refreshCourseList$2$onSuccess$1>) null), 3, (Object) null);
        if (!(courseListResp == null || (items = courseListResp.getItems()) == null)) {
            list = CollectionsKt.U0(items);
        }
        courseManager.y(list, this.f53251d);
    }
}
