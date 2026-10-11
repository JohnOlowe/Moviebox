/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.list.CourseListAdapter$convert$2;
import com.transsion.edcation.list.a;
import com.transsion.edcation.list.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class CourseListAdapter
extends BaseQuickAdapter
implements r6.i {
    private final Lazy F;

    public CourseListAdapter() {
        this(0, 1, null);
    }

    public CourseListAdapter(int n8) {
        super(n8, null, 2, null);
        Object object = new a();
        this.F = object = LazyKt.b((Function0)object);
    }

    public /* synthetic */ CourseListAdapter(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_my_course_list;
        }
        this(n8);
    }

    public static /* synthetic */ void B1(CourseListAdapter courseListAdapter, CourseBean courseBean, View view) {
        CourseListAdapter.F1(courseListAdapter, courseBean, view);
    }

    public static /* synthetic */ VideoDetailPlayDao C1() {
        return CourseListAdapter.J1();
    }

    public static final /* synthetic */ VideoDetailPlayDao D1(CourseListAdapter courseListAdapter) {
        return courseListAdapter.G1();
    }

    private static final void F1(CourseListAdapter courseListAdapter, CourseBean courseBean, View view) {
        CourseListAdapter.I1(courseListAdapter, courseBean, null, 2, null);
    }

    private final VideoDetailPlayDao G1() {
        return (VideoDetailPlayDao)this.F.getValue();
    }

    public static /* synthetic */ void I1(CourseListAdapter courseListAdapter, CourseBean courseBean, String string2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        courseListAdapter.H1(courseBean, string2);
    }

    private static final VideoDetailPlayDao J1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    protected void E1(BaseViewHolder baseViewHolder, CourseBean courseBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(courseBean, "item");
        int n8 = R$id.item_title;
        Object object = courseBean.getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
        n8 = R$id.item_image;
        View view = (ShapeableImageView)baseViewHolder.getViewOrNull(n8);
        if (view != null) {
            object = courseBean.getCover();
            if (object == null || (object = ((Cover)object).getUrl()) == null) {
                object = "";
            }
            float f9 = 12.0f;
            yp.a.b((ImageView)view, (String)object, f9);
        }
        n8 = R$id.item_jump;
        c.j(baseViewHolder.getView(n8), true);
        view = baseViewHolder.itemView;
        object = new b(this, courseBean);
        view.setOnClickListener((View.OnClickListener)object);
        object = o0.a(y0.b());
        CourseListAdapter$convert$2 courseListAdapter$convert$2 = new CourseListAdapter$convert$2(this, courseBean, baseViewHolder, null);
        i.d((n0)object, null, null, courseListAdapter$convert$2, 3, null);
    }

    public final void H1(CourseBean object, String object2) {
        int n8;
        if (object == null) {
            return;
        }
        Navigator navigator = TheRouter.c("/movie/detail");
        Object object3 = ((CourseBean)object).getSubjectType();
        if (object3 != null) {
            n8 = (Integer)object3;
        } else {
            object3 = SubjectType.EDUCATION;
            n8 = ((SubjectType)((Object)object3)).getValue();
        }
        navigator = navigator.F("subject_type", n8);
        object = ((CourseBean)object).getSubjectId();
        object = navigator.K("id", (String)object).K("module_name", (String)object2).z("autoPlay", true);
        object2 = this.getContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }
}

