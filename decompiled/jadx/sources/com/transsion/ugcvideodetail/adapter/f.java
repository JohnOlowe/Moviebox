package com.transsion.ugcvideodetail.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import dk.a;
import ej.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/transsion/ugcvideodetail/adapter/f;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "<init>", "()V", "", "seconds", "", "C1", "(J)Ljava/lang/String;", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f extends BaseQuickAdapter implements i {
    public f() {
        super(R$layout.item_ugc_detail_for_you_list, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final String C1(long j11) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j11);
        long j12 = (long) 60;
        long minutes = timeUnit.toMinutes(j11) % j12;
        long j13 = j11 % j12;
        if (hours > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String format = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(j13)}, 3));
            Intrinsics.g(format, "format(...)");
            return format;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.f74635a;
        String format2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(j13)}, 2));
        Intrinsics.g(format2, "format(...)");
        return format2;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, UGCVideo uGCVideo) {
        String str;
        long j11;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        f.b c11 = ej.f.f61182a.m(getContext()).m(a.b(120)).c(a.b(68));
        Cover cover = uGCVideo.getCover();
        String str2 = "";
        if (cover == null || (str = cover.getUrl()) == null) {
            str = str2;
        }
        f.b g11 = c11.g(str);
        Cover cover2 = uGCVideo.getCover();
        if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
            str2 = thumbnail;
        }
        g11.l(str2).d((ImageView) baseViewHolder.getView(R$id.ivVideoCover));
        Long duration = uGCVideo.getDuration();
        long j12 = 0;
        if (duration != null) {
            j11 = duration.longValue();
        } else {
            j11 = 0;
        }
        if (j11 > 0) {
            baseViewHolder.setVisible(R$id.vDurationBg, true);
            baseViewHolder.setText(R$id.tvVideoDuration, (CharSequence) C1(j11));
            UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.ivTypeIcon), uGCVideo, (Integer) null, 4, (Object) null);
        } else {
            baseViewHolder.setVisible(R$id.vDurationBg, false);
        }
        baseViewHolder.setText(R$id.tvVideoTitle, (CharSequence) uGCVideo.getTitle());
        baseViewHolder.setText(R$id.tvVideoViews, (CharSequence) j.c(uGCVideo.getWatchNum(), getContext()));
        TextView textView = (TextView) baseViewHolder.getView(R$id.tvVideoTime);
        Long publishTime = uGCVideo.getPublishTime();
        if (publishTime != null) {
            j12 = publishTime.longValue();
        }
        textView.setText(TimeUtilKt.i(j12));
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
