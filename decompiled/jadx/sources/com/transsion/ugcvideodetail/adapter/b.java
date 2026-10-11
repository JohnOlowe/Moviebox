package com.transsion.ugcvideodetail.adapter;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.widget.c;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r6.g;
import r6.h;
import r6.i;
import r6.k;
import r6.l;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0011\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/transsion/ugcvideodetail/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "Lr6/l;", "", "isDialog", "<init>", "(Z)V", "holder", "item", "isPlaying", "", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;Z)V", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCImmVideo;Ljava/util/List;)V", "", "videoId", "previousVideoId", "E1", "(Ljava/lang/String;Ljava/lang/String;)V", "F", "Z", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class b extends BaseQuickAdapter implements i, l {
    private final boolean F;

    /* compiled from: source */
    public static final class a extends CustomTarget {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f68131a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f68132b;

        a(TextView textView, String str) {
            this.f68131a = textView;
            this.f68132b = str;
        }

        /* renamed from: a */
        public void onResourceReady(Drawable drawable, Transition transition) {
            Intrinsics.h(drawable, "resource");
            int b11 = dk.a.b(12);
            drawable.setBounds(0, 0, b11, b11);
            c cVar = new c(drawable, this.f68131a, 0, dk.a.b(4));
            String str = this.f68132b;
            SpannableString spannableString = new SpannableString("​" + str);
            spannableString.setSpan(cVar, 0, 1, 17);
            this.f68131a.setText(spannableString);
        }

        public void onLoadCleared(Drawable drawable) {
            if (drawable != null && (drawable instanceof Animatable)) {
                Animatable animatable = (Animatable) drawable;
                if (animatable.isRunning()) {
                    animatable.stop();
                }
            }
        }
    }

    public b() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == null) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void D1(com.chad.library.adapter.base.viewholder.BaseViewHolder r3, com.transsion.ugcvideodetail.api.bean.UGCImmVideo r4, boolean r5) {
        /*
            r2 = this;
            com.transsion.ugcvideodetail.api.bean.UGCVideo r4 = r4.getUgcVideo()
            if (r4 != 0) goto L_0x0007
            return
        L_0x0007:
            java.lang.String r0 = r4.videoEpTitle()
            if (r0 == 0) goto L_0x0017
            boolean r1 = kotlin.text.StringsKt.q0(r0)
            if (r1 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            if (r0 != 0) goto L_0x001b
        L_0x0017:
            java.lang.String r0 = r4.videoTitle()
        L_0x001b:
            if (r5 == 0) goto L_0x005a
            int r4 = com.transsion.ugcvideodetail.R$id.tvTitle
            android.view.View r4 = r3.getView(r4)
            jg.c.g(r4)
            int r4 = com.transsion.ugcvideodetail.R$id.tvTitleGradient
            android.view.View r4 = r3.getView(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            jg.c.k(r4)
            boolean r5 = r2.F
            if (r5 == 0) goto L_0x0039
            r4.setText(r0)
            goto L_0x0071
        L_0x0039:
            android.view.View r3 = r3.itemView
            android.content.Context r3 = r3.getContext()
            com.bumptech.glide.RequestManager r3 = com.bumptech.glide.Glide.with((android.content.Context) r3)
            int r5 = com.transsion.baseui.R$mipmap.base_ic_brand_color_playing
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            com.bumptech.glide.RequestBuilder r3 = r3.load((java.lang.Integer) r5)
            com.transsion.ugcvideodetail.adapter.b$a r5 = new com.transsion.ugcvideodetail.adapter.b$a
            r5.<init>(r4, r0)
            com.bumptech.glide.request.target.Target r3 = r3.into(r5)
            kotlin.jvm.internal.Intrinsics.e(r3)
            goto L_0x0071
        L_0x005a:
            int r4 = com.transsion.ugcvideodetail.R$id.tvTitle
            android.view.View r4 = r3.getView(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            jg.c.k(r4)
            r4.setText(r0)
            int r4 = com.transsion.ugcvideodetail.R$id.tvTitleGradient
            android.view.View r3 = r3.getView(r4)
            jg.c.g(r3)
        L_0x0071:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.adapter.b.D1(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.ugcvideodetail.api.bean.UGCImmVideo, boolean):void");
    }

    public static /* synthetic */ void F1(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        bVar.E1(str, str2);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo) {
        String str;
        long j11;
        String videoUGCWatchNum;
        FirstFrame firstImage;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCImmVideo, WebConstants.FIELD_ITEM);
        UGCVideo ugcVideo = uGCImmVideo.getUgcVideo();
        if (ugcVideo != null) {
            f.b m11 = f.f61182a.m(getContext());
            UGCVideoPlayInfo playInfo = uGCImmVideo.getPlayInfo();
            String str2 = "";
            if (playInfo == null || (firstImage = playInfo.getFirstImage()) == null || (str = firstImage.getUrl()) == null) {
                Cover cover = ugcVideo.getCover();
                if (cover != null) {
                    str = cover.getUrl();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = str2;
                }
            }
            f.b i11 = m11.g(str).m(dk.a.b(120)).c(dk.a.b(68)).i(R$color.gray_dark_30);
            String videoThumbnail = ugcVideo.videoThumbnail();
            if (videoThumbnail != null) {
                str2 = videoThumbnail;
            }
            i11.l(str2).d((ImageView) baseViewHolder.getView(R$id.ivCover));
            String videoCorner = ugcVideo.videoCorner();
            if (videoCorner == null || videoCorner.length() == 0) {
                baseViewHolder.setVisible(R$id.tvTag, false);
            } else {
                baseViewHolder.setVisible(R$id.tvTag, true);
                baseViewHolder.setText(R$id.tvTag, (CharSequence) ugcVideo.videoCorner());
            }
            Long videoDuration = ugcVideo.videoDuration();
            if (videoDuration != null) {
                j11 = videoDuration.longValue();
            } else {
                j11 = 0;
            }
            if (j11 > 0) {
                TextView textView = (TextView) baseViewHolder.getView(R$id.tvDuration);
                jg.c.k(textView);
                textView.setText(TimeUtilKt.q(j11));
                UGCVideoTypeKt.i((ImageView) baseViewHolder.getView(R$id.ivTypeIcon), ugcVideo, (Integer) null, 4, (Object) null);
            } else {
                baseViewHolder.setVisible(R$id.tvDuration, false);
            }
            if (!(!this.F || (videoUGCWatchNum = ugcVideo.videoUGCWatchNum()) == null || videoUGCWatchNum.length() == 0)) {
                baseViewHolder.setText(R$id.tvVideoViews, (CharSequence) j.c(ugcVideo.videoUGCWatchNum(), getContext()));
            }
            D1(baseViewHolder, uGCImmVideo, ugcVideo.isVideoPlaying());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCImmVideo, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, uGCImmVideo, list);
        if (!list.isEmpty()) {
            Object v02 = CollectionsKt.v0(list);
            if (v02 instanceof Boolean) {
                D1(baseViewHolder, uGCImmVideo, ((Boolean) v02).booleanValue());
            }
        }
    }

    public final void E1(String str, String str2) {
        String str3;
        String str4;
        if (str != null && str.length() != 0) {
            int i11 = -1;
            Integer num = null;
            int i12 = 0;
            if (str2 == null || str2.length() == 0 || Intrinsics.c(str2, str)) {
                int i13 = 0;
                for (Object next : getData()) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.u();
                    }
                    UGCImmVideo uGCImmVideo = (UGCImmVideo) next;
                    UGCVideo ugcVideo = uGCImmVideo.getUgcVideo();
                    if (ugcVideo != null && ugcVideo.isVideoPlaying()) {
                        UGCVideo ugcVideo2 = uGCImmVideo.getUgcVideo();
                        if (ugcVideo2 != null) {
                            ugcVideo2.setVideoIsPlaying(false);
                        }
                        notifyItemChanged(i13, Boolean.FALSE);
                    }
                    i13 = i14;
                }
            } else {
                Iterator<Object> it = getData().iterator();
                int i15 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i15 = -1;
                        break;
                    }
                    UGCVideo ugcVideo3 = ((UGCImmVideo) it.next()).getUgcVideo();
                    if (ugcVideo3 != null) {
                        str4 = ugcVideo3.videoUGCId();
                    } else {
                        str4 = null;
                    }
                    if (Intrinsics.c(str4, str2)) {
                        break;
                    }
                    i15++;
                }
                Integer valueOf = Integer.valueOf(i15);
                if (valueOf.intValue() < 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    int intValue = valueOf.intValue();
                    UGCVideo ugcVideo4 = ((UGCImmVideo) getData().get(intValue)).getUgcVideo();
                    if (ugcVideo4 != null) {
                        ugcVideo4.setVideoIsPlaying(false);
                    }
                    notifyItemChanged(intValue, Boolean.FALSE);
                }
            }
            Iterator<Object> it2 = getData().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                UGCVideo ugcVideo5 = ((UGCImmVideo) it2.next()).getUgcVideo();
                if (ugcVideo5 != null) {
                    str3 = ugcVideo5.videoUGCId();
                } else {
                    str3 = null;
                }
                if (Intrinsics.c(str3, str)) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
            Integer valueOf2 = Integer.valueOf(i11);
            if (valueOf2.intValue() >= 0) {
                num = valueOf2;
            }
            if (num != null) {
                int intValue2 = num.intValue();
                UGCVideo ugcVideo6 = ((UGCImmVideo) getData().get(intValue2)).getUgcVideo();
                if (ugcVideo6 != null) {
                    ugcVideo6.setVideoIsPlaying(true);
                }
                notifyItemChanged(intValue2, Boolean.TRUE);
            }
        }
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    public /* bridge */ /* synthetic */ g f(BaseQuickAdapter baseQuickAdapter) {
        return k.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(boolean r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0005
            int r0 = com.transsion.ugcvideodetail.R$layout.item_ugc_video_detail_play_list_dialog_item
            goto L_0x0007
        L_0x0005:
            int r0 = com.transsion.ugcvideodetail.R$layout.item_ugc_video_detail_play_list
        L_0x0007:
            r1 = 2
            r2 = 0
            r3.<init>(r0, r2, r1, r2)
            r3.F = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.adapter.b.<init>(boolean):void");
    }
}
