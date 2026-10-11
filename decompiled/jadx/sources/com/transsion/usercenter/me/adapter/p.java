package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.moviedetailapi.g;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsnet.downloader.adapter.DownloadedHolderKt;
import com.transsnet.downloader.viewmodel.a0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/transsion/usercenter/me/adapter/p;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "it", "holder", "", "B1", "(Lcom/transsion/baselib/db/video/VideoDetailPlayBean;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;", "C1", "(Lcom/transsion/baselib/db/video/UGCVideoDetailPlayBean;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "", "pr", "total", "", "D1", "(Ljava/lang/Long;Ljava/lang/Long;)I", "item", "F", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class p extends BaseQuickAdapter {
    public p() {
        super(R$layout.adapter_mine_historical_record_layout, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void B1(VideoDetailPlayBean videoDetailPlayBean, BaseViewHolder baseViewHolder) {
        String str = "";
        if (videoDetailPlayBean.getSubjectId().length() == 0) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivCore);
            a0 a0Var = a0.f72043a;
            String coverUrl = videoDetailPlayBean.getCoverUrl();
            if (coverUrl != null) {
                str = coverUrl;
            }
            shapeableImageView.setImageBitmap(a0Var.d(str));
        } else {
            Context context = getContext();
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.ivCore);
            String coverUrl2 = videoDetailPlayBean.getCoverUrl();
            if (coverUrl2 != null) {
                str = coverUrl2;
            }
            DownloadedHolderKt.a(context, imageView, str, videoDetailPlayBean.getThumbnail());
        }
        ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(1);
        baseViewHolder.setImageResource(R$id.ivCornerMark, g.a(videoDetailPlayBean.getSubjectType()));
        baseViewHolder.setText(R$id.tvTitle, (CharSequence) videoDetailPlayBean.getTitle());
        ((ProgressBar) baseViewHolder.getView(R$id.progressBar)).setProgress(D1(Long.valueOf(videoDetailPlayBean.getProgress()), videoDetailPlayBean.getTotalDuration()));
        ((ViewStub) baseViewHolder.getView(R$id.viewStub)).setVisibility(8);
    }

    private final void C1(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, BaseViewHolder baseViewHolder) {
        Context context = getContext();
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.ivCore);
        String coverUrl = uGCVideoDetailPlayBean.getCoverUrl();
        if (coverUrl == null) {
            coverUrl = "";
        }
        DownloadedHolderKt.a(context, imageView, coverUrl, uGCVideoDetailPlayBean.getThumbnail());
        ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(1);
        UGCVideoTypeKt.j((ImageView) baseViewHolder.getView(R$id.ivCornerMark), uGCVideoDetailPlayBean.getCateLev1Id(), uGCVideoDetailPlayBean.getCateLev2Id(), uGCVideoDetailPlayBean.getCateLev3Id(), uGCVideoDetailPlayBean.getCateLev4Id(), uGCVideoDetailPlayBean.getType());
        baseViewHolder.setText(R$id.tvTitle, (CharSequence) uGCVideoDetailPlayBean.getTitle());
        ((ProgressBar) baseViewHolder.getView(R$id.progressBar)).setProgress(D1(Long.valueOf(uGCVideoDetailPlayBean.getProgress()), uGCVideoDetailPlayBean.getTotalDuration()));
        ((ViewStub) baseViewHolder.getView(R$id.viewStub)).setVisibility(8);
    }

    private final int D1(Long l11, Long l12) {
        try {
            Result.Companion companion = Result.Companion;
            if (l11 != null && l12 != null) {
                return (int) ((l11.longValue() * ((long) 100)) / l12.longValue());
            }
            Result.m1constructorimpl(Unit.f74408a);
            return 0;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public void F(BaseViewHolder baseViewHolder, Object obj) {
        Intrinsics.h(baseViewHolder, "holder");
        if (obj instanceof VideoDetailPlayBean) {
            B1((VideoDetailPlayBean) obj, baseViewHolder);
        } else if (obj instanceof UGCVideoDetailPlayBean) {
            C1((UGCVideoDetailPlayBean) obj, baseViewHolder);
        }
    }
}
