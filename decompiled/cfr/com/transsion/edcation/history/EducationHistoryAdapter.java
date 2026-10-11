/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import ak.t;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.edcation.history.EducationHistoryAdapter$calculateProgress$1;
import com.transsion.edcation.history.a;
import com.transsion.edcation.history.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class EducationHistoryAdapter
extends BaseQuickAdapter
implements r6.i {
    private final Lazy F;

    public EducationHistoryAdapter(List object) {
        Intrinsics.h(object, "data");
        int n8 = R$layout.item_education_history;
        super(n8, (List)object);
        object = new a();
        this.F = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ void B1(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean, View view) {
        EducationHistoryAdapter.G1(educationHistoryAdapter, videoDetailPlayBean, view);
    }

    public static /* synthetic */ VideoDetailPlayDao C1() {
        return EducationHistoryAdapter.J1();
    }

    public static final /* synthetic */ VideoDetailPlayDao D1(EducationHistoryAdapter educationHistoryAdapter) {
        return educationHistoryAdapter.H1();
    }

    private final void E1(VideoDetailPlayBean videoDetailPlayBean, TextView textView) {
        n0 n02 = o0.a(y0.b());
        EducationHistoryAdapter$calculateProgress$1 educationHistoryAdapter$calculateProgress$1 = new EducationHistoryAdapter$calculateProgress$1(this, videoDetailPlayBean, textView, null);
        i.d(n02, null, null, educationHistoryAdapter$calculateProgress$1, 3, null);
    }

    private static final void G1(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean, View object) {
        object = educationHistoryAdapter.getContext();
        educationHistoryAdapter.I1(videoDetailPlayBean, (Context)object);
    }

    private final VideoDetailPlayDao H1() {
        return (VideoDetailPlayDao)this.F.getValue();
    }

    private final String I1(VideoDetailPlayBean object, Context context) {
        int n8;
        String string2;
        Object object2;
        Object object3 = t.a;
        boolean bl = ((t)object3).b();
        String string3 = "play_subject";
        String string4 = "Education History";
        String string5 = null;
        if (!bl) {
            object3 = DownloadManagerApi.j;
            object2 = ((DownloadManagerApi$a)object3).a();
            string2 = object != null ? ((VideoDetailPlayBean)object).getSubjectId() : null;
            String string6 = object != null ? ((VideoDetailPlayBean)object).getId() : null;
            int n9 = 8;
            n8 = DownloadManagerApi.x0((DownloadManagerApi)object2, string2, string6, false, false, n9, null) ? '\u0001' : '\u0000';
            if (n8 != 0 && (n8 = context instanceof FragmentActivity) != 0) {
                if (object != null && (string5 = ((VideoDetailPlayBean)object).getId()) != null) {
                    object3 = ((DownloadManagerApi$a)object3).a();
                    context = (FragmentActivity)context;
                    object = ((VideoDetailPlayBean)object).getId();
                    ((DownloadManagerApi)object3).t0((FragmentActivity)context, (String)object, string4);
                }
                return string3;
            }
        }
        object3 = TheRouter.c("/movie/detail");
        object2 = SubjectType.EDUCATION;
        n8 = ((SubjectType)((Object)object2)).getValue();
        string2 = "subject_type";
        object3 = ((Navigator)object3).F(string2, n8);
        object = object != null ? ((VideoDetailPlayBean)object).getSubjectId() : null;
        Navigator.x(((Navigator)object3).K("id", (String)object).K("module_name", string4), context, null, 2, null);
        return string3;
    }

    private static final VideoDetailPlayDao J1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    protected void F1(BaseViewHolder object, VideoDetailPlayBean videoDetailPlayBean) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(videoDetailPlayBean, "item");
        int n8 = R$id.education_history_cover;
        View view = (ShapeableImageView)((BaseViewHolder)object).getView(n8);
        Object object2 = f.a;
        Object object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = videoDetailPlayBean.getCoverUrl();
        if (object3 == null) {
            object3 = "";
        }
        ((f$b)object2).g((String)object3).d((ImageView)view);
        n8 = R$id.education_history_title;
        object2 = videoDetailPlayBean.getTitle();
        ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
        view = ((RecyclerView$b0)object).itemView;
        object2 = new b(this, videoDetailPlayBean);
        view.setOnClickListener((View.OnClickListener)object2);
        n8 = R$id.education_history_tag;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        this.E1(videoDetailPlayBean, (TextView)object);
    }
}

