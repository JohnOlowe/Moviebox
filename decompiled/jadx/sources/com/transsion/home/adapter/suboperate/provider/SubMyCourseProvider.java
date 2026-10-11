package com.transsion.home.adapter.suboperate.provider;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.a;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import rl.h;

/* compiled from: source */
public final class SubMyCourseProvider extends BaseItemProvider implements f {

    /* renamed from: e  reason: collision with root package name */
    private final int f53658e;

    /* renamed from: f  reason: collision with root package name */
    private t1 f53659f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public BaseViewHolder f53660g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public CourseBean f53661h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f53662i = LazyKt.b(new e0());

    public SubMyCourseProvider(int i11) {
        this.f53658e = i11;
    }

    /* access modifiers changed from: private */
    public static final void L(BaseViewHolder baseViewHolder, View view) {
        Navigator.x(TheRouter.c("/edu/courseList"), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void M(SubMyCourseProvider subMyCourseProvider, BaseViewHolder baseViewHolder, OperateItem operateItem, View view) {
        Navigator.x(TheRouter.c("/home/filter").F("tabId", subMyCourseProvider.f53658e), baseViewHolder.itemView.getContext(), (c) null, 2, (Object) null);
        subMyCourseProvider.T("click_my_course_explore", operateItem);
    }

    /* access modifiers changed from: private */
    public static final void N(SubMyCourseProvider subMyCourseProvider, OperateItem operateItem, View view) {
        String str;
        String str2;
        SubMyCourseProvider subMyCourseProvider2 = subMyCourseProvider;
        CourseBean courseBean = subMyCourseProvider2.f53661h;
        Integer num = null;
        if (courseBean != null) {
            str = courseBean.getSubjectId();
        } else {
            str = null;
        }
        if (str != null) {
            CourseBean courseBean2 = subMyCourseProvider2.f53661h;
            if (courseBean2 != null) {
                str2 = courseBean2.getSubjectId();
            } else {
                str2 = null;
            }
            CourseBean courseBean3 = subMyCourseProvider2.f53661h;
            if (courseBean3 != null) {
                num = courseBean3.getSubjectType();
            }
            h.f(new Subject(str2, num, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -4, 134217727, (DefaultConstructorMarker) null), "operation_course");
        }
        subMyCourseProvider2.T("click_my_course_learn", operateItem);
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao O() {
        return (VideoDetailPlayDao) this.f53662i.getValue();
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao P() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public static final void Q(SubMyCourseProvider subMyCourseProvider) {
        subMyCourseProvider.W();
    }

    private final void R() {
        this.f53659f = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubMyCourseProvider$registerCourse$1(this, (Continuation<? super SubMyCourseProvider$registerCourse$1>) null), 3, (Object) null);
    }

    private final void S(OperateItem operateItem) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", "browse_my_course");
        hashMap.put(CampaignEx.JSON_KEY_TITLE, String.valueOf(operateItem.getTitle()));
        hashMap.put("tabId", String.valueOf(this.f53658e));
        a.f52514a.a(SubTabFragment.f54435u.a(this.f53658e), hashMap);
    }

    private final void T(String str, OperateItem operateItem) {
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", str);
        hashMap.put(CampaignEx.JSON_KEY_TITLE, String.valueOf(operateItem.getTitle()));
        hashMap.put("tabId", String.valueOf(this.f53658e));
        CourseBean courseBean = this.f53661h;
        if (courseBean == null || (str2 = courseBean.getSubjectId()) == null) {
            str2 = "";
        }
        hashMap.put("subjectId", str2);
        a.f52514a.f(SubTabFragment.f54435u.a(this.f53658e), hashMap);
    }

    /* access modifiers changed from: private */
    public final void U(BaseViewHolder baseViewHolder, float f11) {
        View view;
        TextView textView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
        Intrinsics.g(format, "format(...)");
        String str = format + "%";
        if (!(baseViewHolder == null || (textView = (TextView) baseViewHolder.getView(R$id.sub_operation_course_item_percent_text)) == null)) {
            textView.setText(str);
        }
        if (baseViewHolder != null) {
            view = baseViewHolder.getView(R$id.sub_operation_course_item_percent_bg);
        } else {
            view = null;
        }
        if (view != null) {
            view.post(new i0(baseViewHolder, view, f11));
        }
    }

    /* access modifiers changed from: private */
    public static final void V(BaseViewHolder baseViewHolder, View view, float f11) {
        View view2 = baseViewHolder.getView(R$id.sub_operation_course_item_percent_view);
        view2.getLayoutParams().width = (int) ((((float) view.getWidth()) * f11) / ((float) 100));
        view2.setLayoutParams(view2.getLayoutParams());
    }

    /* access modifiers changed from: private */
    public final void W() {
        TextView textView;
        String title;
        ImageView imageView;
        String str;
        String str2;
        Cover cover;
        Cover cover2;
        View view;
        View view2;
        View view3;
        View view4;
        if (this.f53661h == null) {
            BaseViewHolder baseViewHolder = this.f53660g;
            if (!(baseViewHolder == null || (view4 = baseViewHolder.getView(R$id.sub_operation_course_start_liner)) == null)) {
                jg.c.k(view4);
            }
            BaseViewHolder baseViewHolder2 = this.f53660g;
            if (baseViewHolder2 != null && (view3 = baseViewHolder2.getView(R$id.sub_operation_course_item_liner)) != null) {
                jg.c.h(view3);
                return;
            }
            return;
        }
        BaseViewHolder baseViewHolder3 = this.f53660g;
        if (!(baseViewHolder3 == null || (view2 = baseViewHolder3.getView(R$id.sub_operation_course_start_liner)) == null)) {
            jg.c.h(view2);
        }
        BaseViewHolder baseViewHolder4 = this.f53660g;
        if (!(baseViewHolder4 == null || (view = baseViewHolder4.getView(R$id.sub_operation_course_item_liner)) == null)) {
            jg.c.k(view);
        }
        BaseViewHolder baseViewHolder5 = this.f53660g;
        String str3 = "";
        if (!(baseViewHolder5 == null || (imageView = (ImageView) baseViewHolder5.getView(R$id.sub_operation_course_item_image)) == null)) {
            f.a aVar = ej.f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            CourseBean courseBean = this.f53661h;
            if (courseBean == null || (cover2 = courseBean.getCover()) == null || (str = cover2.getUrl()) == null) {
                str = str3;
            }
            f.b g11 = m11.g(str);
            CourseBean courseBean2 = this.f53661h;
            if (courseBean2 == null || (cover = courseBean2.getCover()) == null || (str2 = cover.getThumbnail()) == null) {
                str2 = str3;
            }
            g11.l(str2).m(imageView.getWidth()).d(imageView);
        }
        CourseBean courseBean3 = this.f53661h;
        if (!(courseBean3 == null || (title = courseBean3.getTitle()) == null)) {
            str3 = title;
        }
        BaseViewHolder baseViewHolder6 = this.f53660g;
        if (!(baseViewHolder6 == null || (textView = (TextView) baseViewHolder6.getView(R$id.sub_operation_course_item_title_text)) == null)) {
            textView.setText(str3);
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubMyCourseProvider$updateCurrentCourse$2(this, (Continuation<? super SubMyCourseProvider$updateCurrentCourse$2>) null), 3, (Object) null);
    }

    /* renamed from: K */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        baseViewHolder.getView(R$id.sub_operation_course_title).setOnClickListener(new f0(baseViewHolder));
        baseViewHolder.getView(R$id.sub_operation_course_explore).setOnClickListener(new g0(this, baseViewHolder, operateItem));
        baseViewHolder.getView(R$id.sub_operation_course_learn).setOnClickListener(new h0(this, operateItem));
        S(operateItem);
    }

    public int l() {
        return PostItemType.MY_COURSE.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_my_course;
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public /* synthetic */ void onPause(u uVar) {
        e.c(this, uVar);
    }

    public void onResume(u uVar) {
        Intrinsics.h(uVar, "owner");
        e.d(this, uVar);
        new Handler(Looper.getMainLooper()).postDelayed(new d0(this), 1000);
    }

    public /* synthetic */ void onStart(u uVar) {
        e.e(this, uVar);
    }

    public /* synthetic */ void onStop(u uVar) {
        e.f(this, uVar);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.f53660g = baseViewHolder;
        if (this.f53659f == null) {
            R();
        }
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.f53660g = null;
        t1 t1Var = this.f53659f;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f53659f = null;
    }
}
