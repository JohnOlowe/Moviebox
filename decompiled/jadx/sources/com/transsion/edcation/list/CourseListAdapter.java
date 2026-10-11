package com.transsion.edcation.list;

import android.app.Application;
import android.view.View;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.web.api.WebConstants;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.f;
import r6.h;
import r6.i;
import yp.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/edcation/list/CourseListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/edcation/bean/CourseBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "layoutResId", "<init>", "(I)V", "holder", "item", "", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/edcation/bean/CourseBean;)V", "", "playModule", "H1", "(Lcom/transsion/edcation/bean/CourseBean;Ljava/lang/String;)V", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "F", "Lkotlin/Lazy;", "G1", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "mVideoDetailPlayDao", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CourseListAdapter extends BaseQuickAdapter implements i {
    private final Lazy F;

    public CourseListAdapter() {
        this(0, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void F1(CourseListAdapter courseListAdapter, CourseBean courseBean, View view) {
        I1(courseListAdapter, courseBean, (String) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao G1() {
        return (VideoDetailPlayDao) this.F.getValue();
    }

    public static /* synthetic */ void I1(CourseListAdapter courseListAdapter, CourseBean courseBean, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        courseListAdapter.H1(courseBean, str);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao J1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public void F(BaseViewHolder baseViewHolder, CourseBean courseBean) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(courseBean, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.item_title, (CharSequence) courseBean.getTitle());
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.item_image);
        if (shapeableImageView != null) {
            Cover cover = courseBean.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            a.b(shapeableImageView, str, 12.0f);
        }
        c.j(baseViewHolder.getView(R$id.item_jump), true);
        baseViewHolder.itemView.setOnClickListener(new b(this, courseBean));
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new CourseListAdapter$convert$2(this, courseBean, baseViewHolder, (Continuation<? super CourseListAdapter$convert$2>) null), 3, (Object) null);
    }

    public final void H1(CourseBean courseBean, String str) {
        int i11;
        if (courseBean != null) {
            Navigator c11 = TheRouter.c("/movie/detail");
            Integer subjectType = courseBean.getSubjectType();
            if (subjectType != null) {
                i11 = subjectType.intValue();
            } else {
                i11 = SubjectType.EDUCATION.getValue();
            }
            Navigator.x(c11.F("subject_type", i11).K("id", courseBean.getSubjectId()).K("module_name", str).z("autoPlay", true), getContext(), (bg.c) null, 2, (Object) null);
        }
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CourseListAdapter(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? R$layout.item_my_course_list : i11);
    }

    public CourseListAdapter(int i11) {
        super(i11, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = LazyKt.b(new a());
    }
}
