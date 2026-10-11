package com.transsnet.downloader.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.g;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.viewmodel.a0;
import cy.b;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J3\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010\u00192\b\u0010#\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b&\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/transsnet/downloader/adapter/a;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "isOutsideFiles", "<init>", "(Z)V", "holder", "item", "", "E1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;)V", "helper", "H1", "G1", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;", "it", "K1", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "I1", "bean", "J1", "F1", "", "fileLength", "videoDuration", "readDuration", "", "type", "", "M1", "(JLjava/lang/Long;Ljava/lang/Long;I)Ljava/lang/String;", "pr", "total", "L1", "(Ljava/lang/Long;Ljava/lang/Long;)I", "D1", "G", "Z", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseMultiItemQuickAdapter<HistoricalPlayRecordMultipleEntity, BaseViewHolder> implements i {
    private final boolean G;

    public a() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    private final void E1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        String str;
        b bVar = b.f72870a;
        Context context = getContext();
        BiddingNativeManager nonAdDelegate = historicalPlayRecordMultipleEntity.getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (nonAdDelegate != null) {
            str = nonAdDelegate.getSceneId();
        } else {
            str = null;
        }
        r a11 = bVar.a(context, str);
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.adRoot);
        if (nativeWrapperAdView != null) {
            BiddingNativeManager nonAdDelegate2 = historicalPlayRecordMultipleEntity.getNonAdDelegate();
            BiddingNativeManager nonAdDelegate3 = historicalPlayRecordMultipleEntity.getNonAdDelegate();
            if (nonAdDelegate3 != null) {
                biddingIntermediateMaterialBean = nonAdDelegate3.n0();
            }
            nativeWrapperAdView.bindNativeView(nonAdDelegate2, a11, biddingIntermediateMaterialBean);
        }
    }

    private final void F1(HistoricalPlayRecordBean historicalPlayRecordBean, BaseViewHolder baseViewHolder) {
        String str;
        long j11;
        Long l11;
        int i11;
        int i12;
        String str2;
        String subjectTitle;
        String title;
        long j12;
        String str3;
        Long readProcess;
        long j13;
        Long duration;
        Long duration2;
        f.b m11 = f.f61182a.m(getContext());
        AudioBean audio = historicalPlayRecordBean.getAudio();
        String str4 = "";
        if (audio == null || (str = audio.getCover()) == null) {
            str = str4;
        }
        m11.g(str).d((ImageView) baseViewHolder.getView(R$id.ivCore));
        baseViewHolder.setImageResource(R$id.ivCornerMark, R$mipmap.ic_audio_download_historical);
        AudioBean audio2 = historicalPlayRecordBean.getAudio();
        if (audio2 == null || (duration2 = audio2.getDuration()) == null) {
            j11 = 0;
        } else {
            j11 = duration2.longValue();
        }
        if (j11 > 0) {
            int i13 = R$id.tvTime;
            AudioBean audio3 = historicalPlayRecordBean.getAudio();
            if (audio3 == null || (duration = audio3.getDuration()) == null) {
                j13 = 0;
            } else {
                j13 = duration.longValue();
            }
            baseViewHolder.setText(i13, (CharSequence) TimeUtilKt.n(j13));
        }
        AudioBean audio4 = historicalPlayRecordBean.getAudio();
        Long l12 = null;
        if (audio4 != null) {
            l11 = audio4.getReadProcess();
        } else {
            l11 = null;
        }
        AudioBean audio5 = historicalPlayRecordBean.getAudio();
        if (audio5 != null) {
            l12 = audio5.getDuration();
        }
        int L1 = L1(l11, l12);
        ((ProgressBar) baseViewHolder.getView(R$id.progressBar)).setProgress(L1);
        if (L1 == 0) {
            AudioBean audio6 = historicalPlayRecordBean.getAudio();
            if (audio6 == null || (readProcess = audio6.getReadProcess()) == null) {
                j12 = 0;
            } else {
                j12 = readProcess.longValue();
            }
            if (j12 <= 0) {
                str3 = "Not open";
            } else if (historicalPlayRecordBean.getType() == 1) {
                str3 = "1% listened";
            } else {
                str3 = "1% watched";
            }
            baseViewHolder.setText(R$id.tvProgress, (CharSequence) str3);
        } else if (L1 != 100) {
            baseViewHolder.setText(R$id.tvProgress, (CharSequence) L1 + "% listened");
        } else {
            baseViewHolder.setText(R$id.tvProgress, (CharSequence) "Finished");
        }
        AudioBean audio7 = historicalPlayRecordBean.getAudio();
        if (audio7 != null) {
            i11 = audio7.getSe();
        } else {
            i11 = 0;
        }
        AudioBean audio8 = historicalPlayRecordBean.getAudio();
        if (audio8 != null) {
            i12 = audio8.getEp();
        } else {
            i12 = 0;
        }
        AudioBean audio9 = historicalPlayRecordBean.getAudio();
        if (audio9 == null || (str2 = audio9.getSubjectTitle()) == null) {
            str2 = str4;
        }
        if (TextUtils.isEmpty(str2)) {
            baseViewHolder.setGone(R$id.tvEpisode, true);
            ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(2);
            int i14 = R$id.tvTitle;
            AudioBean audio10 = historicalPlayRecordBean.getAudio();
            if (!(audio10 == null || (title = audio10.getTitle()) == null)) {
                str4 = title;
            }
            baseViewHolder.setText(i14, (CharSequence) str4);
            return;
        }
        baseViewHolder.setGone(R$id.tvEpisode, false);
        baseViewHolder.setText(R$id.tvEpisode, (CharSequence) ak.i.b(i12, i11, Integer.valueOf(SubjectType.AUDIO.getValue())));
        ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(1);
        int i15 = R$id.tvTitle;
        AudioBean audio11 = historicalPlayRecordBean.getAudio();
        if (!(audio11 == null || (subjectTitle = audio11.getSubjectTitle()) == null)) {
            str4 = subjectTitle;
        }
        baseViewHolder.setText(i15, (CharSequence) str4);
    }

    private final void G1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        HistoricalPlayRecordBean historical = historicalPlayRecordMultipleEntity.getHistorical();
        if (historical == null) {
            return;
        }
        if (historical.getType() == 1) {
            F1(historical, baseViewHolder);
        } else if (historical.getVideo() != null) {
            K1(historical, baseViewHolder);
        } else if (historical.getStreamVideo() != null) {
            I1(historical, baseViewHolder);
        } else if (historical.getUgcVideo() != null) {
            J1(historical, baseViewHolder);
        }
    }

    private final void H1(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        baseViewHolder.setText(R$id.tvHeaderTitle, (CharSequence) historicalPlayRecordMultipleEntity.getTitle());
    }

    private final void I1(HistoricalPlayRecordBean historicalPlayRecordBean, BaseViewHolder baseViewHolder) {
        String str;
        Long l11;
        Long l12;
        Integer num;
        String str2;
        int i11;
        long j11;
        Long l13;
        Long totalDuration;
        Long totalDuration2;
        int i12;
        Integer num2;
        String coverUrl;
        String str3;
        String coverUrl2;
        VideoDetailPlayBean streamVideo = historicalPlayRecordBean.getStreamVideo();
        Long l14 = null;
        if (streamVideo != null) {
            str = streamVideo.getSubjectId();
        } else {
            str = null;
        }
        String str4 = "";
        if (str == null || str.length() == 0) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.ivCore);
            a0 a0Var = a0.f72043a;
            VideoDetailPlayBean streamVideo2 = historicalPlayRecordBean.getStreamVideo();
            if (!(streamVideo2 == null || (coverUrl = streamVideo2.getCoverUrl()) == null)) {
                str4 = coverUrl;
            }
            shapeableImageView.setImageBitmap(a0Var.d(str4));
        } else {
            Context context = getContext();
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.ivCore);
            VideoDetailPlayBean streamVideo3 = historicalPlayRecordBean.getStreamVideo();
            if (!(streamVideo3 == null || (coverUrl2 = streamVideo3.getCoverUrl()) == null)) {
                str4 = coverUrl2;
            }
            VideoDetailPlayBean streamVideo4 = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo4 != null) {
                str3 = streamVideo4.getThumbnail();
            } else {
                str3 = null;
            }
            DownloadedHolderKt.a(context, imageView, str4, str3);
        }
        VideoDetailPlayBean streamVideo5 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo5 != null) {
            l11 = streamVideo5.getTotalDuration();
        } else {
            l11 = null;
        }
        VideoDetailPlayBean streamVideo6 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo6 != null) {
            l12 = Long.valueOf(streamVideo6.getProgress());
        } else {
            l12 = null;
        }
        baseViewHolder.setText(R$id.tvProgress, (CharSequence) M1(0, l11, l12, historicalPlayRecordBean.getType()));
        ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(1);
        int i13 = R$id.ivCornerMark;
        VideoDetailPlayBean streamVideo7 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo7 != null) {
            num = streamVideo7.getSubjectType();
        } else {
            num = null;
        }
        baseViewHolder.setImageResource(i13, g.a(num));
        int i14 = R$id.tvTitle;
        VideoDetailPlayBean streamVideo8 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo8 != null) {
            str2 = streamVideo8.getTitle();
        } else {
            str2 = null;
        }
        baseViewHolder.setText(i14, (CharSequence) str2);
        VideoDetailPlayBean streamVideo9 = historicalPlayRecordBean.getStreamVideo();
        int i15 = 0;
        if (streamVideo9 != null) {
            i11 = streamVideo9.getEp();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            baseViewHolder.setGone(R$id.tvEpisode, false);
            int i16 = R$id.tvEpisode;
            VideoDetailPlayBean streamVideo10 = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo10 != null) {
                i12 = streamVideo10.getEp();
            } else {
                i12 = 0;
            }
            VideoDetailPlayBean streamVideo11 = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo11 != null) {
                i15 = streamVideo11.getSe();
            }
            VideoDetailPlayBean streamVideo12 = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo12 != null) {
                num2 = streamVideo12.getSubjectType();
            } else {
                num2 = null;
            }
            baseViewHolder.setText(i16, (CharSequence) ak.i.b(i12, i15, num2));
        } else {
            baseViewHolder.setGone(R$id.tvEpisode, true);
        }
        VideoDetailPlayBean streamVideo13 = historicalPlayRecordBean.getStreamVideo();
        long j12 = 0;
        if (streamVideo13 == null || (totalDuration2 = streamVideo13.getTotalDuration()) == null) {
            j11 = 0;
        } else {
            j11 = totalDuration2.longValue();
        }
        if (j11 > 0) {
            int i17 = R$id.tvTime;
            VideoDetailPlayBean streamVideo14 = historicalPlayRecordBean.getStreamVideo();
            if (!(streamVideo14 == null || (totalDuration = streamVideo14.getTotalDuration()) == null)) {
                j12 = totalDuration.longValue();
            }
            baseViewHolder.setText(i17, (CharSequence) TimeUtilKt.n(j12));
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.progressBar);
        VideoDetailPlayBean streamVideo15 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo15 != null) {
            l13 = Long.valueOf(streamVideo15.getProgress());
        } else {
            l13 = null;
        }
        VideoDetailPlayBean streamVideo16 = historicalPlayRecordBean.getStreamVideo();
        if (streamVideo16 != null) {
            l14 = streamVideo16.getTotalDuration();
        }
        progressBar.setProgress(L1(l13, l14));
        ((ViewStub) baseViewHolder.getView(R$id.viewStub)).setVisibility(8);
    }

    private final void J1(HistoricalPlayRecordBean historicalPlayRecordBean, BaseViewHolder baseViewHolder) {
        long j11;
        UGCVideoDetailPlayBean ugcVideo = historicalPlayRecordBean.getUgcVideo();
        Intrinsics.e(ugcVideo);
        f.b m11 = f.f61182a.m(getContext());
        String coverUrl = ugcVideo.getCoverUrl();
        if (coverUrl == null) {
            coverUrl = "";
        }
        m11.g(coverUrl).d((ImageView) baseViewHolder.getView(R$id.ivCore));
        UGCVideoTypeKt.j((ImageView) baseViewHolder.getView(R$id.ivCornerMark), ugcVideo.getCateLev1Id(), ugcVideo.getCateLev2Id(), ugcVideo.getCateLev3Id(), ugcVideo.getCateLev4Id(), ugcVideo.getType());
        ((AppCompatTextView) baseViewHolder.getView(R$id.tvTitle)).setMaxLines(2);
        baseViewHolder.setText(R$id.tvTitle, (CharSequence) ugcVideo.getTitle());
        baseViewHolder.setGone(R$id.tvEpisode, true);
        Long totalDuration = ugcVideo.getTotalDuration();
        long j12 = 0;
        if (totalDuration != null) {
            j11 = totalDuration.longValue();
        } else {
            j11 = 0;
        }
        if (j11 > 0) {
            int i11 = R$id.tvTime;
            Long totalDuration2 = ugcVideo.getTotalDuration();
            if (totalDuration2 != null) {
                j12 = totalDuration2.longValue();
            }
            baseViewHolder.setText(i11, (CharSequence) TimeUtilKt.n(j12));
        }
        String M1 = M1(0, ugcVideo.getTotalDuration(), Long.valueOf(ugcVideo.getProgress()), historicalPlayRecordBean.getType());
        if (Intrinsics.c(ugcVideo.getVideoStyle(), UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue())) {
            baseViewHolder.setText(R$id.tvProgress, (CharSequence) q.e(CollectionsKt.q("special_#shorts_icon", Utils.a().getString(R$string.ugc_video_shorts), M1), getContext()));
        } else {
            baseViewHolder.setText(R$id.tvProgress, (CharSequence) M1);
        }
        ((ProgressBar) baseViewHolder.getView(R$id.progressBar)).setProgress(L1(Long.valueOf(ugcVideo.getProgress()), ugcVideo.getTotalDuration()));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:176:0x02ae, code lost:
        if (r1 != false) goto L_0x02bf;
     */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0271  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x028f  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K1(com.transsnet.downloader.bean.HistoricalPlayRecordBean r14, com.chad.library.adapter.base.viewholder.BaseViewHolder r15) {
        /*
            r13 = this;
            boolean r0 = r13.G
            r1 = 1
            if (r0 == 0) goto L_0x000a
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            r15.setGone(r0, r1)
        L_0x000a:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            r2 = 2
            r3 = 0
            java.lang.String r5 = ""
            r6 = 0
            if (r0 == 0) goto L_0x008e
            boolean r0 = r0.isInnerRes()
            if (r0 != r1) goto L_0x008e
            android.content.Context r0 = r13.getContext()
            int r7 = com.transsnet.downloader.R$id.ivCore
            android.view.View r7 = r15.getView(r7)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            com.transsion.baselib.db.download.DownloadBean r8 = r14.getVideo()
            if (r8 == 0) goto L_0x0034
            java.lang.String r8 = r8.getCover()
            if (r8 != 0) goto L_0x0035
        L_0x0034:
            r8 = r5
        L_0x0035:
            com.transsion.baselib.db.download.DownloadBean r9 = r14.getVideo()
            if (r9 == 0) goto L_0x0040
            java.lang.String r9 = r9.getThumbnail()
            goto L_0x0041
        L_0x0040:
            r9 = r6
        L_0x0041:
            com.transsnet.downloader.adapter.DownloadedHolderKt.a(r0, r7, r8, r9)
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0052
            java.lang.String r0 = r0.getPath()
            if (r0 != 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r5 = r0
        L_0x0052:
            long r8 = com.blankj.utilcode.util.n.i(r5)
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0062
            java.lang.Long r0 = r0.getDuration()
            r10 = r0
            goto L_0x0063
        L_0x0062:
            r10 = r6
        L_0x0063:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0073
            long r11 = r0.getReadProgress()
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r11 = r0
            goto L_0x0074
        L_0x0073:
            r11 = r6
        L_0x0074:
            int r12 = r14.getType()
            r7 = r13
            java.lang.String r0 = r7.M1(r8, r10, r11, r12)
            int r5 = com.transsnet.downloader.R$id.tvProgress
            r15.setText((int) r5, (java.lang.CharSequence) r0)
            int r0 = com.transsnet.downloader.R$id.tvTitle
            android.view.View r0 = r15.getView(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0.setMaxLines(r1)
            goto L_0x00ed
        L_0x008e:
            int r0 = com.transsnet.downloader.R$id.ivCore
            android.view.View r0 = r15.getView(r0)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            com.transsnet.downloader.viewmodel.a0 r7 = com.transsnet.downloader.viewmodel.a0.f72043a
            com.transsion.baselib.db.download.DownloadBean r8 = r14.getVideo()
            if (r8 == 0) goto L_0x00a4
            java.lang.String r8 = r8.getCover()
            if (r8 != 0) goto L_0x00a5
        L_0x00a4:
            r8 = r5
        L_0x00a5:
            android.graphics.Bitmap r7 = r7.d(r8)
            r0.setImageBitmap(r7)
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x00b8
            java.lang.String r0 = r0.getPath()
            if (r0 != 0) goto L_0x00b9
        L_0x00b8:
            r0 = r5
        L_0x00b9:
            long r7 = com.blankj.utilcode.util.n.i(r0)
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x00dd
            int r0 = com.transsnet.downloader.R$id.tvProgress
            com.transsion.baselib.db.download.DownloadBean r7 = r14.getVideo()
            if (r7 == 0) goto L_0x00d1
            java.lang.String r7 = r7.getPath()
            if (r7 != 0) goto L_0x00d0
            goto L_0x00d1
        L_0x00d0:
            r5 = r7
        L_0x00d1:
            long r7 = com.blankj.utilcode.util.n.i(r5)
            java.lang.String r5 = oh.b.a(r7, r1)
            r15.setText((int) r0, (java.lang.CharSequence) r5)
            goto L_0x00e2
        L_0x00dd:
            int r0 = com.transsnet.downloader.R$id.tvProgress
            r15.setText((int) r0, (java.lang.CharSequence) r5)
        L_0x00e2:
            int r0 = com.transsnet.downloader.R$id.tvTitle
            android.view.View r0 = r15.getView(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0.setMaxLines(r2)
        L_0x00ed:
            int r0 = r14.getType()
            if (r0 == r2) goto L_0x011b
            r2 = 3
            if (r0 == r2) goto L_0x0104
            r2 = 5
            if (r0 == r2) goto L_0x011b
            r2 = 6
            if (r0 == r2) goto L_0x011b
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r2 = com.transsion.baseui.R$mipmap.home_ic_audio_white
            r15.setImageResource(r0, r2)
            goto L_0x0122
        L_0x0104:
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            com.transsion.baselib.db.download.DownloadBean r2 = r14.getVideo()
            if (r2 == 0) goto L_0x0115
            boolean r2 = r2.isShotTV()
            if (r2 != r1) goto L_0x0115
            int r2 = com.transsion.baseui.R$mipmap.home_ic_short_tv_white
            goto L_0x0117
        L_0x0115:
            int r2 = com.transsion.baseui.R$mipmap.home_ic_tv_white
        L_0x0117:
            r15.setImageResource(r0, r2)
            goto L_0x0122
        L_0x011b:
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r2 = com.transsion.baseui.R$mipmap.home_ic_movie_white
            r15.setImageResource(r0, r2)
        L_0x0122:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            r2 = 0
            if (r0 == 0) goto L_0x0150
            boolean r0 = r0.isSeries()
            if (r0 != r1) goto L_0x0150
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0150
            java.lang.String r0 = r0.getSubjectName()
            if (r0 == 0) goto L_0x0150
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0150
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x014d
            java.lang.String r0 = r0.getSubjectName()
            goto L_0x01b5
        L_0x014d:
            r0 = r6
            goto L_0x01b5
        L_0x0150:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x015b
            int r0 = r0.getResolution()
            goto L_0x015c
        L_0x015b:
            r0 = r2
        L_0x015c:
            if (r0 <= 0) goto L_0x01ab
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0177
            java.lang.String r0 = r0.getSubjectName()
            if (r0 == 0) goto L_0x0177
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0172
            r0 = r1
            goto L_0x0173
        L_0x0172:
            r0 = r2
        L_0x0173:
            if (r0 != r1) goto L_0x0177
            r0 = r1
            goto L_0x0178
        L_0x0177:
            r0 = r2
        L_0x0178:
            if (r0 == 0) goto L_0x01ab
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x0189
            int r0 = r0.getResolution()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x018a
        L_0x0189:
            r0 = r6
        L_0x018a:
            com.transsion.baselib.db.download.DownloadBean r5 = r14.getVideo()
            if (r5 == 0) goto L_0x0195
            java.lang.String r5 = r5.getSubjectName()
            goto L_0x0196
        L_0x0195:
            r5 = r6
        L_0x0196:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r0)
            java.lang.String r0 = "P "
            r7.append(r0)
            r7.append(r5)
            java.lang.String r0 = r7.toString()
            goto L_0x01b5
        L_0x01ab:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x014d
            java.lang.String r0 = r0.getName()
        L_0x01b5:
            int r5 = com.transsnet.downloader.R$id.tvTitle
            r15.setText((int) r5, (java.lang.CharSequence) r0)
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x01c8
            boolean r0 = r0.isSeries()
            if (r0 != r1) goto L_0x01c8
            r0 = r1
            goto L_0x01c9
        L_0x01c8:
            r0 = r2
        L_0x01c9:
            if (r0 == 0) goto L_0x0226
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r15.setGone(r0, r2)
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x01db
            int r0 = r0.getEp()
            goto L_0x01dc
        L_0x01db:
            r0 = r2
        L_0x01dc:
            if (r0 <= 0) goto L_0x0210
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            com.transsion.baselib.db.download.DownloadBean r5 = r14.getVideo()
            if (r5 == 0) goto L_0x01eb
            int r5 = r5.getEp()
            goto L_0x01ec
        L_0x01eb:
            r5 = r2
        L_0x01ec:
            com.transsion.baselib.db.download.DownloadBean r7 = r14.getVideo()
            if (r7 == 0) goto L_0x01f7
            int r7 = r7.getSe()
            goto L_0x01f8
        L_0x01f7:
            r7 = r2
        L_0x01f8:
            com.transsion.baselib.db.download.DownloadBean r8 = r14.getVideo()
            if (r8 == 0) goto L_0x0207
            int r8 = r8.getSubjectType()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L_0x0208
        L_0x0207:
            r8 = r6
        L_0x0208:
            java.lang.String r5 = ak.i.b(r5, r7, r8)
            r15.setText((int) r0, (java.lang.CharSequence) r5)
            goto L_0x022b
        L_0x0210:
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            com.transsion.baselib.db.download.DownloadBean r5 = r14.getVideo()
            if (r5 == 0) goto L_0x021d
            int r5 = r5.getEpse()
            goto L_0x021e
        L_0x021d:
            r5 = r2
        L_0x021e:
            java.lang.String r5 = ak.i.c(r5, r1)
            r15.setText((int) r0, (java.lang.CharSequence) r5)
            goto L_0x022b
        L_0x0226:
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r15.setGone(r0, r1)
        L_0x022b:
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x023c
            java.lang.Long r0 = r0.getDuration()
            if (r0 == 0) goto L_0x023c
            long r7 = r0.longValue()
            goto L_0x023d
        L_0x023c:
            r7 = r3
        L_0x023d:
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x025a
            int r0 = com.transsnet.downloader.R$id.tvTime
            com.transsion.baselib.db.download.DownloadBean r5 = r14.getVideo()
            if (r5 == 0) goto L_0x0253
            java.lang.Long r5 = r5.getDuration()
            if (r5 == 0) goto L_0x0253
            long r3 = r5.longValue()
        L_0x0253:
            java.lang.String r3 = com.transsion.baseui.util.TimeUtilKt.n(r3)
            r15.setText((int) r0, (java.lang.CharSequence) r3)
        L_0x025a:
            int r0 = com.transsnet.downloader.R$id.progressBar
            android.view.View r0 = r15.getView(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            com.transsion.baselib.db.download.DownloadBean r3 = r14.getVideo()
            if (r3 == 0) goto L_0x0271
            long r3 = r3.getReadProgress()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L_0x0272
        L_0x0271:
            r3 = r6
        L_0x0272:
            com.transsion.baselib.db.download.DownloadBean r4 = r14.getVideo()
            if (r4 == 0) goto L_0x027c
            java.lang.Long r6 = r4.getDuration()
        L_0x027c:
            int r3 = r13.L1(r3, r6)
            r0.setProgress(r3)
            java.lang.Boolean r0 = r14.isLocalFileDelete()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r3)
            if (r0 != 0) goto L_0x02bf
            com.transsion.baselib.db.download.DownloadBean r0 = r14.getVideo()
            if (r0 == 0) goto L_0x029d
            boolean r0 = r0.isFileExist()
            if (r0 != 0) goto L_0x029d
            r0 = r1
            goto L_0x029e
        L_0x029d:
            r0 = r2
        L_0x029e:
            if (r0 == 0) goto L_0x02b1
            com.transsion.baselib.db.download.DownloadBean r14 = r14.getVideo()
            if (r14 == 0) goto L_0x02ad
            boolean r14 = r14.isCompleted()
            if (r14 != r1) goto L_0x02ad
            goto L_0x02ae
        L_0x02ad:
            r1 = r2
        L_0x02ae:
            if (r1 == 0) goto L_0x02b1
            goto L_0x02bf
        L_0x02b1:
            int r14 = com.transsnet.downloader.R$id.viewStub
            android.view.View r14 = r15.getView(r14)
            android.view.ViewStub r14 = (android.view.ViewStub) r14
            r15 = 8
            r14.setVisibility(r15)
            goto L_0x02ca
        L_0x02bf:
            int r14 = com.transsnet.downloader.R$id.viewStub
            android.view.View r14 = r15.getView(r14)
            android.view.ViewStub r14 = (android.view.ViewStub) r14
            r14.setVisibility(r2)
        L_0x02ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.a.K1(com.transsnet.downloader.bean.HistoricalPlayRecordBean, com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    private final int L1(Long l11, Long l12) {
        long j11;
        long j12;
        try {
            Result.Companion companion = Result.Companion;
            if (l11 != null) {
                j11 = l11.longValue();
            } else {
                j11 = 0;
            }
            long j13 = 1;
            if (l12 != null) {
                j12 = l12.longValue();
            } else {
                j12 = 1;
            }
            if (j12 > 0) {
                j13 = j12;
            }
            return (int) (((((float) j11) * 1.0f) / ((float) j13)) * ((float) 100));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
            return 0;
        }
    }

    private final String M1(long j11, Long l11, Long l12, int i11) {
        String str;
        long j12;
        int L1 = L1(l12, l11);
        if (L1 == 0) {
            if (l12 != null) {
                j12 = l12.longValue();
            } else {
                j12 = 0;
            }
            if (j12 <= 0) {
                str = "Not open";
            } else if (i11 == 1) {
                str = "1% listened";
            } else {
                str = "1% watched";
            }
        } else if (L1 != 100) {
            str = L1 + "% watched";
        } else {
            str = "Finished";
        }
        if (this.G) {
            if (j11 > 0) {
                return oh.b.a(j11, 1);
            }
            return "";
        } else if (j11 <= 0) {
            return str;
        } else {
            return oh.b.a(j11, 1) + " · " + str;
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(historicalPlayRecordMultipleEntity, WebConstants.FIELD_ITEM);
        if (baseViewHolder.getPosition() == getItemCount() - 1) {
            ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dk.a.b(64);
        }
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 1) {
            H1(baseViewHolder, historicalPlayRecordMultipleEntity);
        } else if (itemViewType == 2) {
            G1(baseViewHolder, historicalPlayRecordMultipleEntity);
        } else if (itemViewType == 3) {
            E1(baseViewHolder, historicalPlayRecordMultipleEntity);
        }
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10);
    }

    public a(boolean z10) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        this.G = z10;
        B1(1, R$layout.item_historical_section_header_layout);
        B1(2, R$layout.item_historical_section_body_layout);
        B1(3, R$layout.item_historical_section_ad_layout);
    }
}
