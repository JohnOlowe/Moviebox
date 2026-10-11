package com.transsion.videodetail.adapter;

import android.view.View;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.web.api.WebConstants;
import dk.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010!R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001dR\u0014\u0010-\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001d¨\u0006."}, d2 = {"Lcom/transsion/videodetail/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "subjectType", "", "isDynamicWidth", "layoutResId", "<init>", "(IZI)V", "holder", "isPlaying", "", "G1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Z)V", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/videodetail/bean/VideoDetailMediaSource;Ljava/util/List;)V", "source", "F1", "(Lcom/transsion/videodetail/bean/VideoDetailMediaSource;)V", "H1", "F", "I", "D1", "()I", "G", "Z", "E1", "()Z", "H", "Lcom/transsion/videodetail/bean/VideoDetailMediaSource;", "playingMediaSource", "isMovie", "J", "isEdu", "K", "screenWidth", "L", "dp8", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class b extends BaseQuickAdapter {
    private final int F;
    private final boolean G;
    private VideoDetailMediaSource H;
    private boolean I;
    private boolean J;
    private final int K;
    private final int L;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i11, boolean z10, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? R$layout.item_video_detail_episode : i12);
    }

    private final void G1(BaseViewHolder baseViewHolder, boolean z10) {
        int i11;
        baseViewHolder.itemView.setSelected(z10);
        View view = baseViewHolder.getView(R$id.tvName);
        int i12 = 8;
        if (!z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = baseViewHolder.getView(R$id.tvNameSelected);
        if (z10) {
            i12 = 0;
        }
        view2.setVisibility(i12);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0241  */
    /* renamed from: B1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r8, com.transsion.videodetail.bean.VideoDetailMediaSource r9) {
        /*
            r7 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            boolean r0 = r7.G
            r1 = 1
            if (r0 != 0) goto L_0x0019
            boolean r0 = r7.I
            if (r0 == 0) goto L_0x002b
            int r0 = r7.getItemCount()
            if (r0 <= r1) goto L_0x002b
        L_0x0019:
            android.view.View r0 = r8.itemView
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r2 = r7.K
            int r3 = r7.L
            int r4 = r3 * 6
            int r2 = r2 - r4
            int r2 = r2 / 6
            int r2 = r2 - r3
            r0.width = r2
        L_0x002b:
            com.transsion.videodetail.bean.VideoDetailMediaSource r0 = r7.H
            r2 = 0
            if (r0 == 0) goto L_0x004a
            int r0 = r0.getSe()
            int r3 = r9.getSe()
            if (r0 != r3) goto L_0x004a
            com.transsion.videodetail.bean.VideoDetailMediaSource r0 = r7.H
            if (r0 == 0) goto L_0x004a
            int r0 = r0.getEp()
            int r3 = r9.getEp()
            if (r0 != r3) goto L_0x004a
            r0 = r1
            goto L_0x004b
        L_0x004a:
            r0 = r2
        L_0x004b:
            r7.G1(r8, r0)
            boolean r0 = r7.J
            r3 = 0
            r4 = 20
            if (r0 == 0) goto L_0x0097
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r5 = "00"
            r0.<init>(r5)
            int r5 = r9.getEp()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r0 = r0.format(r5)
            int r5 = com.transsion.videodetail.R$id.tvName
            android.view.View r5 = r8.getView(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            int r6 = r0.length()
            if (r6 <= r4) goto L_0x0079
            android.text.TextUtils$TruncateAt r6 = android.text.TextUtils.TruncateAt.MIDDLE
            goto L_0x007a
        L_0x0079:
            r6 = r3
        L_0x007a:
            r5.setEllipsize(r6)
            r5.setText(r0)
            int r5 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r5 = r8.getView(r5)
            com.transsion.baseui.widget.GradientTextView r5 = (com.transsion.baseui.widget.GradientTextView) r5
            int r6 = r0.length()
            if (r6 <= r4) goto L_0x0090
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.MIDDLE
        L_0x0090:
            r5.setEllipsize(r3)
            r5.setText(r0)
            goto L_0x00e6
        L_0x0097:
            int r0 = com.transsion.videodetail.R$id.tvName
            android.view.View r0 = r8.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r5 = r9.getName()
            if (r5 == 0) goto L_0x00aa
            int r5 = r5.length()
            goto L_0x00ab
        L_0x00aa:
            r5 = r2
        L_0x00ab:
            if (r5 <= r4) goto L_0x00b0
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.MIDDLE
            goto L_0x00b1
        L_0x00b0:
            r5 = r3
        L_0x00b1:
            r0.setEllipsize(r5)
            java.lang.String r5 = r9.getName()
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x00bd
            goto L_0x00be
        L_0x00bd:
            r5 = r6
        L_0x00be:
            r0.setText(r5)
            int r0 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r0 = r8.getView(r0)
            com.transsion.baseui.widget.GradientTextView r0 = (com.transsion.baseui.widget.GradientTextView) r0
            java.lang.String r5 = r9.getName()
            if (r5 == 0) goto L_0x00d4
            int r5 = r5.length()
            goto L_0x00d5
        L_0x00d4:
            r5 = r2
        L_0x00d5:
            if (r5 <= r4) goto L_0x00d9
            android.text.TextUtils$TruncateAt r3 = android.text.TextUtils.TruncateAt.MIDDLE
        L_0x00d9:
            r0.setEllipsize(r3)
            java.lang.String r3 = r9.getName()
            if (r3 == 0) goto L_0x00e3
            r6 = r3
        L_0x00e3:
            r0.setText(r6)
        L_0x00e6:
            int r0 = com.transsion.videodetail.R$id.iv_download_status
            android.view.View r0 = r8.getView(r0)
            java.util.Locale r3 = java.util.Locale.getDefault()
            int r3 = android.text.TextUtils.getLayoutDirectionFromLocale(r3)
            if (r3 != 0) goto L_0x00fb
            r3 = 0
            r0.setRotationY(r3)
            goto L_0x0100
        L_0x00fb:
            r3 = 1127481344(0x43340000, float:180.0)
            r0.setRotationY(r3)
        L_0x0100:
            com.transsion.baselib.db.download.DownloadBean r3 = r9.getDownloadBean()
            if (r3 == 0) goto L_0x0108
            r3 = r1
            goto L_0x0109
        L_0x0108:
            r3 = r2
        L_0x0109:
            r4 = 8
            if (r3 == 0) goto L_0x010f
            r3 = r2
            goto L_0x0110
        L_0x010f:
            r3 = r4
        L_0x0110:
            r0.setVisibility(r3)
            com.transsion.baselib.db.download.VipInfo r0 = r9.getVipInfo()
            if (r0 == 0) goto L_0x0124
            java.lang.Integer r0 = r0.getFreeEpisodeCount()
            if (r0 == 0) goto L_0x0124
            int r0 = r0.intValue()
            goto L_0x0125
        L_0x0124:
            r0 = r2
        L_0x0125:
            int r3 = com.transsion.videodetail.R$id.ivPremium
            android.view.View r3 = r8.getView(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r3.setVisibility(r2)
            com.transsion.videodetail.bean.VideoDetailMediaSource r5 = r7.H
            if (r5 == 0) goto L_0x0140
            int r5 = r5.getEp()
            int r6 = r9.getEp()
            if (r5 != r6) goto L_0x0140
            r5 = r1
            goto L_0x0141
        L_0x0140:
            r5 = r2
        L_0x0141:
            if (r5 == 0) goto L_0x017e
            com.transsion.videodetail.bean.VideoDetailMediaSource r5 = r7.H
            if (r5 == 0) goto L_0x0153
            int r5 = r5.getSe()
            int r6 = r9.getSe()
            if (r5 != r6) goto L_0x0153
            r5 = r1
            goto L_0x0154
        L_0x0153:
            r5 = r2
        L_0x0154:
            if (r5 == 0) goto L_0x017e
            int r5 = com.transsion.baseui.R$mipmap.p_v2_permium_play
            r3.setImageResource(r5)
            com.transsion.baselib.db.download.VipInfo r5 = r9.getVipInfo()
            if (r5 == 0) goto L_0x0170
            java.lang.Integer r5 = r5.getRequireMemberType()
            if (r5 != 0) goto L_0x0168
            goto L_0x0170
        L_0x0168:
            int r5 = r5.intValue()
            if (r5 != r1) goto L_0x0170
            r5 = r1
            goto L_0x0171
        L_0x0170:
            r5 = r2
        L_0x0171:
            if (r5 == 0) goto L_0x017a
            int r5 = r9.getEp()
            if (r5 <= r0) goto L_0x017a
            r4 = r2
        L_0x017a:
            r3.setVisibility(r4)
            goto L_0x01ac
        L_0x017e:
            com.transsion.baselib.db.download.VipInfo r5 = r9.getVipInfo()
            if (r5 == 0) goto L_0x0193
            java.lang.Integer r5 = r5.getRequireMemberType()
            if (r5 != 0) goto L_0x018b
            goto L_0x0193
        L_0x018b:
            int r5 = r5.intValue()
            if (r5 != r1) goto L_0x0193
            r5 = r1
            goto L_0x0194
        L_0x0193:
            r5 = r2
        L_0x0194:
            if (r5 == 0) goto L_0x01a9
            int r5 = r9.getEp()
            if (r5 <= r0) goto L_0x01a5
            int r4 = com.transsion.baseui.R$mipmap.p_v2_premium_3
            r3.setImageResource(r4)
            r3.setVisibility(r2)
            goto L_0x01ac
        L_0x01a5:
            r3.setVisibility(r4)
            goto L_0x01ac
        L_0x01a9:
            r3.setVisibility(r4)
        L_0x01ac:
            int r3 = com.transsion.videodetail.R$id.flContainer
            android.view.View r3 = r8.getView(r3)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            com.transsion.baselib.db.download.VipInfo r4 = r9.getVipInfo()
            if (r4 == 0) goto L_0x01c8
            java.lang.Integer r4 = r4.getRequireMemberType()
            if (r4 != 0) goto L_0x01c1
            goto L_0x01c8
        L_0x01c1:
            int r4 = r4.intValue()
            if (r4 != r1) goto L_0x01c8
            goto L_0x01c9
        L_0x01c8:
            r1 = r2
        L_0x01c9:
            if (r1 == 0) goto L_0x0241
            int r1 = r9.getEp()
            java.lang.String r2 = "#FFDFB0"
            if (r1 <= r0) goto L_0x01f0
            int r0 = com.transsion.videodetail.R$drawable.selector_video_detail_episode_bg_2
            r3.setBackgroundResource(r0)
            int r0 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r0 = r8.getView(r0)
            com.transsion.baseui.widget.GradientTextView r0 = (com.transsion.baseui.widget.GradientTextView) r0
            int r1 = android.graphics.Color.parseColor(r2)
            int r4 = android.graphics.Color.parseColor(r2)
            int r5 = android.graphics.Color.parseColor(r2)
            r0.setGradientColors(r1, r4, r5)
            goto L_0x021e
        L_0x01f0:
            int r0 = com.transsion.videodetail.R$drawable.selector_video_detail_episode_bg
            r3.setBackgroundResource(r0)
            android.content.Context r0 = r3.getContext()
            int r1 = com.tn.lib.widget.R$color.brand_new_gradient_start
            int r0 = androidx.core.content.b.getColor(r0, r1)
            android.content.Context r1 = r3.getContext()
            int r4 = com.tn.lib.widget.R$color.brand_new_gradient_center
            int r1 = androidx.core.content.b.getColor(r1, r4)
            android.content.Context r4 = r3.getContext()
            int r5 = com.tn.lib.widget.R$color.brand_new_gradient_end
            int r4 = androidx.core.content.b.getColor(r4, r5)
            int r5 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r5 = r8.getView(r5)
            com.transsion.baseui.widget.GradientTextView r5 = (com.transsion.baseui.widget.GradientTextView) r5
            r5.setGradientColors(r0, r1, r4)
        L_0x021e:
            int r9 = r9.getEp()
            if (r9 != 0) goto L_0x026f
            int r9 = com.transsion.videodetail.R$drawable.selector_video_detail_episode_bg_2
            r3.setBackgroundResource(r9)
            int r9 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r8 = r8.getView(r9)
            com.transsion.baseui.widget.GradientTextView r8 = (com.transsion.baseui.widget.GradientTextView) r8
            int r9 = android.graphics.Color.parseColor(r2)
            int r0 = android.graphics.Color.parseColor(r2)
            int r1 = android.graphics.Color.parseColor(r2)
            r8.setGradientColors(r9, r0, r1)
            goto L_0x026f
        L_0x0241:
            int r9 = com.transsion.videodetail.R$drawable.selector_video_detail_episode_bg
            r3.setBackgroundResource(r9)
            android.content.Context r9 = r3.getContext()
            int r0 = com.tn.lib.widget.R$color.brand_new_gradient_start
            int r9 = androidx.core.content.b.getColor(r9, r0)
            android.content.Context r0 = r3.getContext()
            int r1 = com.tn.lib.widget.R$color.brand_new_gradient_center
            int r0 = androidx.core.content.b.getColor(r0, r1)
            android.content.Context r1 = r3.getContext()
            int r2 = com.tn.lib.widget.R$color.brand_new_gradient_end
            int r1 = androidx.core.content.b.getColor(r1, r2)
            int r2 = com.transsion.videodetail.R$id.tvNameSelected
            android.view.View r8 = r8.getView(r2)
            com.transsion.baseui.widget.GradientTextView r8 = (com.transsion.baseui.widget.GradientTextView) r8
            r8.setGradientColors(r9, r0, r1)
        L_0x026f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.adapter.b.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.videodetail.bean.VideoDetailMediaSource):void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, VideoDetailMediaSource videoDetailMediaSource, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(videoDetailMediaSource, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, videoDetailMediaSource, list);
        if (videoDetailMediaSource.getSe() == 0) {
            int ep2 = videoDetailMediaSource.getEp();
        }
        G1(baseViewHolder, Intrinsics.c(this.H, videoDetailMediaSource));
    }

    public final int D1() {
        return this.F;
    }

    public final boolean E1() {
        return this.G;
    }

    public final void F1(VideoDetailMediaSource videoDetailMediaSource) {
        this.H = videoDetailMediaSource;
        notifyDataSetChanged();
    }

    public final void H1(VideoDetailMediaSource videoDetailMediaSource) {
        int i11;
        if (!Intrinsics.c(this.H, videoDetailMediaSource) && videoDetailMediaSource != null) {
            int i12 = 0;
            int i13 = -1;
            if (this.H != null) {
                Iterator<Object> it = getData().iterator();
                i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.c((VideoDetailMediaSource) it.next(), this.H)) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            i11 = -1;
            this.H = videoDetailMediaSource;
            if (i11 >= 0) {
                notifyItemChanged(i11, videoDetailMediaSource);
            }
            Iterator<Object> it2 = getData().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (Intrinsics.c((VideoDetailMediaSource) it2.next(), videoDetailMediaSource)) {
                    i13 = i12;
                    break;
                } else {
                    i12++;
                }
            }
            if (i13 >= 0) {
                notifyItemChanged(i13, videoDetailMediaSource);
            }
        }
    }

    public b(int i11, boolean z10, int i12) {
        super(i12, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = i11;
        this.G = z10;
        boolean z11 = false;
        this.I = i11 == SubjectType.MOVIE.getValue();
        this.J = i11 == SubjectType.EDUCATION.getValue() ? true : z11;
        this.L = a.b(8);
        this.K = Math.min(y.e(), y.c());
    }
}
