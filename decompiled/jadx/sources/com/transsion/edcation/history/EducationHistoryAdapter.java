package com.transsion.edcation.history;

import ak.t;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.edcation.R$id;
import com.transsion.edcation.R$layout;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/edcation/history/EducationHistoryAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "data", "<init>", "(Ljava/util/List;)V", "item", "Landroid/widget/TextView;", "textView", "", "E1", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Landroid/widget/TextView;)V", "videoDetailPlayBean", "Landroid/content/Context;", "context", "", "I1", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Landroid/content/Context;)Ljava/lang/String;", "holder", "F1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/baselib/db/video/VideoDetailPlayBean;)V", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "F", "Lkotlin/Lazy;", "H1", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "mVideoDetailPlayDao", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class EducationHistoryAdapter extends BaseQuickAdapter implements i {
    private final Lazy F = LazyKt.b(new a());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EducationHistoryAdapter(List<VideoDetailPlayBean> list) {
        super(R$layout.item_education_history, list);
        Intrinsics.h(list, "data");
    }

    private final void E1(VideoDetailPlayBean videoDetailPlayBean, TextView textView) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new EducationHistoryAdapter$calculateProgress$1(this, videoDetailPlayBean, textView, (Continuation<? super EducationHistoryAdapter$calculateProgress$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void G1(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean, View view) {
        educationHistoryAdapter.I1(videoDetailPlayBean, educationHistoryAdapter.getContext());
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao H1() {
        return (VideoDetailPlayDao) this.F.getValue();
    }

    private final String I1(VideoDetailPlayBean videoDetailPlayBean, Context context) {
        String str;
        String str2;
        String str3;
        if (!t.f50110a.b()) {
            DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
            DownloadManagerApi a11 = aVar.a();
            if (videoDetailPlayBean != null) {
                str2 = videoDetailPlayBean.getSubjectId();
            } else {
                str2 = null;
            }
            if (videoDetailPlayBean != null) {
                str3 = videoDetailPlayBean.getId();
            } else {
                str3 = null;
            }
            if (DownloadManagerApi.x0(a11, str2, str3, false, false, 8, (Object) null) && (context instanceof FragmentActivity)) {
                if (!(videoDetailPlayBean == null || videoDetailPlayBean.getId() == null)) {
                    aVar.a().t0((FragmentActivity) context, videoDetailPlayBean.getId(), "Education History");
                }
                return "play_subject";
            }
        }
        Navigator F2 = TheRouter.c("/movie/detail").F("subject_type", SubjectType.EDUCATION.getValue());
        if (videoDetailPlayBean != null) {
            str = videoDetailPlayBean.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(F2.K("id", str).K("module_name", "Education History"), context, (c) null, 2, (Object) null);
        return "play_subject";
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao J1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public void F(BaseViewHolder baseViewHolder, VideoDetailPlayBean videoDetailPlayBean) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(videoDetailPlayBean, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.education_history_cover);
        f.b m11 = f.f61182a.m(getContext());
        String coverUrl = videoDetailPlayBean.getCoverUrl();
        if (coverUrl == null) {
            coverUrl = "";
        }
        m11.g(coverUrl).d(shapeableImageView);
        baseViewHolder.setText(R$id.education_history_title, (CharSequence) videoDetailPlayBean.getTitle());
        baseViewHolder.itemView.setOnClickListener(new b(this, videoDetailPlayBean));
        E1(videoDetailPlayBean, (TextView) baseViewHolder.getView(R$id.education_history_tag));
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
