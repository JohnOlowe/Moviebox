/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.a;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$registerCourse$1;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider$updateCurrentCourse$2;
import com.transsion.home.adapter.suboperate.provider.d0;
import com.transsion.home.adapter.suboperate.provider.e0;
import com.transsion.home.adapter.suboperate.provider.f0;
import com.transsion.home.adapter.suboperate.provider.g0;
import com.transsion.home.adapter.suboperate.provider.h0;
import com.transsion.home.adapter.suboperate.provider.i0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import ej.f$a;
import ej.f$b;
import java.util.Arrays;
import java.util.HashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import rl.h;

public final class SubMyCourseProvider
extends BaseItemProvider
implements f {
    private final int e;
    private t1 f;
    private BaseViewHolder g;
    private CourseBean h;
    private final Lazy i;

    public SubMyCourseProvider(int n8) {
        this.e = n8;
        Object object = new e0();
        this.i = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void A(BaseViewHolder baseViewHolder, View view, float f9) {
        SubMyCourseProvider.V(baseViewHolder, view, f9);
    }

    public static /* synthetic */ void B(SubMyCourseProvider subMyCourseProvider, BaseViewHolder baseViewHolder, OperateItem operateItem, View view) {
        SubMyCourseProvider.M(subMyCourseProvider, baseViewHolder, operateItem, view);
    }

    public static /* synthetic */ void C(SubMyCourseProvider subMyCourseProvider, OperateItem operateItem, View view) {
        SubMyCourseProvider.N(subMyCourseProvider, operateItem, view);
    }

    public static /* synthetic */ void D(SubMyCourseProvider subMyCourseProvider) {
        SubMyCourseProvider.Q(subMyCourseProvider);
    }

    public static final /* synthetic */ CourseBean E(SubMyCourseProvider subMyCourseProvider) {
        return subMyCourseProvider.h;
    }

    public static final /* synthetic */ BaseViewHolder F(SubMyCourseProvider subMyCourseProvider) {
        return subMyCourseProvider.g;
    }

    public static final /* synthetic */ VideoDetailPlayDao G(SubMyCourseProvider subMyCourseProvider) {
        return subMyCourseProvider.O();
    }

    public static final /* synthetic */ void H(SubMyCourseProvider subMyCourseProvider, CourseBean courseBean) {
        subMyCourseProvider.h = courseBean;
    }

    public static final /* synthetic */ void I(SubMyCourseProvider subMyCourseProvider, BaseViewHolder baseViewHolder, float f9) {
        subMyCourseProvider.U(baseViewHolder, f9);
    }

    public static final /* synthetic */ void J(SubMyCourseProvider subMyCourseProvider) {
        subMyCourseProvider.W();
    }

    private static final void L(BaseViewHolder object, View object2) {
        object2 = TheRouter.c("/edu/courseList");
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void M(SubMyCourseProvider subMyCourseProvider, BaseViewHolder object, OperateItem operateItem, View object2) {
        object2 = TheRouter.c("/home/filter");
        int n8 = subMyCourseProvider.e;
        object2 = ((Navigator)object2).F("tabId", n8);
        object = ((RecyclerView$b0)object).itemView.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
        subMyCourseProvider.T("click_my_course_explore", operateItem);
    }

    private static final void N(SubMyCourseProvider subMyCourseProvider, OperateItem operateItem, View view) {
        SubMyCourseProvider subMyCourseProvider2 = subMyCourseProvider;
        Object object = subMyCourseProvider.h;
        Object object2 = null;
        if ((object = object != null ? ((CourseBean)object).getSubjectId() : null) != null) {
            Object object3 = subMyCourseProvider2.h;
            Object object4 = object3 != null ? (object3 = ((CourseBean)object3).getSubjectId()) : null;
            object3 = subMyCourseProvider2.h;
            if (object3 != null) {
                object2 = ((CourseBean)object3).getSubjectType();
            }
            int n8 = -1 >>> 5;
            long l8 = 0L;
            long l9 = 0L;
            int n9 = -4;
            object3 = object;
            object = new Subject((String)object4, (Integer)object2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, l8, null, null, l9, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, n9, n8, null);
            object2 = "operation_course";
            rl.h.f((Subject)object, (String)object2);
        }
        object2 = operateItem;
        subMyCourseProvider2.T("click_my_course_learn", operateItem);
    }

    private final VideoDetailPlayDao O() {
        return (VideoDetailPlayDao)this.i.getValue();
    }

    private static final VideoDetailPlayDao P() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    private static final void Q(SubMyCourseProvider subMyCourseProvider) {
        subMyCourseProvider.W();
    }

    private final void R() {
        t1 t12;
        n0 n02 = o0.a(y0.b());
        SubMyCourseProvider$registerCourse$1 subMyCourseProvider$registerCourse$1 = new SubMyCourseProvider$registerCourse$1(this, null);
        this.f = t12 = kotlinx.coroutines.i.d(n02, null, null, subMyCourseProvider$registerCourse$1, 3, null);
    }

    private final void S(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "browse_my_course");
        object = String.valueOf(((OperateItem)object).getTitle());
        hashMap.put("title", object);
        object = String.valueOf(this.e);
        hashMap.put("tabId", object);
        object = com.transsion.baselib.helper.a.a;
        Object object2 = SubTabFragment.u;
        int n8 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((a)object).a((String)object2, hashMap);
    }

    private final void T(String object, OperateItem object2) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string2 = "event_type";
        hashMap.put(string2, object);
        object = String.valueOf(((OperateItem)object2).getTitle());
        hashMap.put("title", object);
        int n8 = this.e;
        object = String.valueOf(n8);
        object2 = "tabId";
        hashMap.put(object2, object);
        object = this.h;
        if (object == null || (object = ((CourseBean)object).getSubjectId()) == null) {
            object = "";
        }
        hashMap.put("subjectId", object);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    private final void U(BaseViewHolder baseViewHolder, float f9) {
        Object object = StringCompanionObject.a;
        object = Float.valueOf(f9);
        int n8 = 1;
        Object[] objectArray = new Object[n8];
        objectArray[0] = object;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%.0f", (Object[])object);
        Intrinsics.g(object, "format(...)");
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("%");
        object = ((StringBuilder)object2).toString();
        if (baseViewHolder != null && (object2 = (TextView)baseViewHolder.getView(n8 = R$id.sub_operation_course_item_percent_text)) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
        if (baseViewHolder != null) {
            int n9 = R$id.sub_operation_course_item_percent_bg;
            object = baseViewHolder.getView(n9);
        } else {
            boolean bl = false;
            object = null;
        }
        if (object != null) {
            object2 = new i0(baseViewHolder, (View)object, f9);
            ((View)object).post((Runnable)object2);
        }
    }

    private static final void V(BaseViewHolder object, View object2, float f9) {
        int n8;
        int n9 = R$id.sub_operation_course_item_percent_view;
        object = ((BaseViewHolder)object).getView(n9);
        float f10 = (float)((View)object2).getWidth() * f9;
        f9 = 100;
        ((View)object).getLayoutParams().width = n8 = (int)(f10 / f9);
        object2 = ((View)object).getLayoutParams();
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
    }

    private final void W() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.h;
        if (object2 == null) {
            int n10;
            object2 = this.g;
            if (object2 != null && (object2 = ((BaseViewHolder)object2).getView(n10 = R$id.sub_operation_course_start_liner)) != null) {
                c.k((View)object2);
            }
            if ((object2 = this.g) != null && (object2 = ((BaseViewHolder)object2).getView(n10 = R$id.sub_operation_course_item_liner)) != null) {
                c.h((View)object2);
            }
            return;
        }
        object2 = this.g;
        if (object2 != null && (object2 = ((BaseViewHolder)object2).getView(n9 = R$id.sub_operation_course_start_liner)) != null) {
            c.h((View)object2);
        }
        if ((object2 = this.g) != null && (object2 = ((BaseViewHolder)object2).getView(n9 = R$id.sub_operation_course_item_liner)) != null) {
            c.k((View)object2);
        }
        object2 = this.g;
        Object object3 = "";
        if (object2 != null && (object2 = (ImageView)((BaseViewHolder)object2).getView(n8 = R$id.sub_operation_course_item_image)) != null) {
            Object object4 = ej.f.a;
            Object object5 = ((View)object2).getContext();
            object = "getContext(...)";
            Intrinsics.g(object5, (String)object);
            object4 = ((f$a)object4).m((Context)object5);
            object5 = this.h;
            if (object5 == null || (object5 = ((CourseBean)object5).getCover()) == null || (object5 = ((Cover)object5).getUrl()) == null) {
                object5 = object3;
            }
            object4 = ((f$b)object4).g((String)object5);
            object5 = this.h;
            if (object5 == null || (object5 = ((CourseBean)object5).getCover()) == null || (object5 = ((Cover)object5).getThumbnail()) == null) {
                object5 = object3;
            }
            object4 = ((f$b)object4).l((String)object5);
            int n11 = ((View)object2).getWidth();
            object4 = ((f$b)object4).m(n11);
            ((f$b)object4).d((ImageView)object2);
        }
        if ((object2 = this.h) != null && (object2 = ((CourseBean)object2).getTitle()) != null) {
            object3 = object2;
        }
        if ((object2 = this.g) != null && (object2 = (TextView)((BaseViewHolder)object2).getView(n8 = R$id.sub_operation_course_item_title_text)) != null) {
            ((TextView)object2).setText((CharSequence)object3);
        }
        object3 = o0.a(y0.b());
        object = new SubMyCourseProvider$updateCurrentCourse$2(this, null);
        kotlinx.coroutines.i.d((n0)object3, null, null, (Function2)object, 3, null);
    }

    public static /* synthetic */ void y(BaseViewHolder baseViewHolder, View view) {
        SubMyCourseProvider.L(baseViewHolder, view);
    }

    public static /* synthetic */ VideoDetailPlayDao z() {
        return SubMyCourseProvider.P();
    }

    public void K(BaseViewHolder object, OperateItem operateItem) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.sub_operation_course_title;
        Object object2 = ((BaseViewHolder)object).getView(n8);
        View.OnClickListener onClickListener = new f0((BaseViewHolder)object);
        ((View)object2).setOnClickListener(onClickListener);
        n8 = R$id.sub_operation_course_explore;
        object2 = ((BaseViewHolder)object).getView(n8);
        onClickListener = new g0(this, (BaseViewHolder)object, operateItem);
        ((View)object2).setOnClickListener(onClickListener);
        n8 = R$id.sub_operation_course_learn;
        object = ((BaseViewHolder)object).getView(n8);
        object2 = new h0(this, operateItem);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.S(operateItem);
    }

    public int l() {
        return PostItemType.MY_COURSE.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_my_course;
    }

    public /* synthetic */ void onCreate(u u8) {
        androidx.lifecycle.e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        androidx.lifecycle.e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        androidx.lifecycle.e.c(this, u8);
    }

    public void onResume(u object) {
        Intrinsics.h(object, "owner");
        androidx.lifecycle.e.d(this, (u)object);
        Object object2 = Looper.getMainLooper();
        object = new Handler((Looper)object2);
        object2 = new d0(this);
        ((Handler)object).postDelayed((Runnable)object2, 1000L);
    }

    public /* synthetic */ void onStart(u u8) {
        androidx.lifecycle.e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        androidx.lifecycle.e.f(this, u8);
    }

    public void t(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.t((BaseViewHolder)object);
        this.g = object;
        object = this.f;
        if (object == null) {
            this.R();
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        baseViewHolder = null;
        this.g = null;
        t1 t12 = this.f;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.f = null;
    }
}

