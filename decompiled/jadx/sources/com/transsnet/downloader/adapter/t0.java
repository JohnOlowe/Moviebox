package com.transsnet.downloader.adapter;

import ak.i;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/transsnet/downloader/adapter/t0;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;", "it", "holder", "", "E1", "(Lcom/transsnet/downloader/bean/HistoricalPlayRecordBean;Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "D1", "C1", "", "pr", "total", "", "F1", "(Ljava/lang/Long;Ljava/lang/Long;)I", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsnet/downloader/bean/HistoricalPlayRecordMultipleEntity;)V", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class t0 extends BaseQuickAdapter {
    public t0() {
        super(R$layout.adapter_historical_play_record_layout, (List) null, 2, (DefaultConstructorMarker) null);
    }

    private final void C1(HistoricalPlayRecordBean historicalPlayRecordBean, BaseViewHolder baseViewHolder) {
        String str;
        long j11;
        Long l11;
        Long l12;
        int i11;
        int i12;
        String title;
        String subjectTitle;
        Long duration;
        Long duration2;
        f.b m11 = f.f61182a.m(getContext());
        AudioBean audio = historicalPlayRecordBean.getAudio();
        String str2 = "";
        if (audio == null || (str = audio.getCover()) == null) {
            str = str2;
        }
        m11.g(str).d((ImageView) baseViewHolder.getView(R$id.ivCore));
        baseViewHolder.setImageResource(R$id.ivCornerMark, R$mipmap.ic_audio_download_historical);
        AudioBean audio2 = historicalPlayRecordBean.getAudio();
        long j12 = 0;
        if (audio2 == null || (duration2 = audio2.getDuration()) == null) {
            j11 = 0;
        } else {
            j11 = duration2.longValue();
        }
        if (j11 > 0) {
            int i13 = R$id.tvTime;
            AudioBean audio3 = historicalPlayRecordBean.getAudio();
            if (!(audio3 == null || (duration = audio3.getDuration()) == null)) {
                j12 = duration.longValue();
            }
            baseViewHolder.setText(i13, (CharSequence) TimeUtilKt.n(j12));
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.progressBar);
        AudioBean audio4 = historicalPlayRecordBean.getAudio();
        String str3 = null;
        if (audio4 != null) {
            l11 = audio4.getReadProcess();
        } else {
            l11 = null;
        }
        AudioBean audio5 = historicalPlayRecordBean.getAudio();
        if (audio5 != null) {
            l12 = audio5.getDuration();
        } else {
            l12 = null;
        }
        progressBar.setProgress(F1(l11, l12));
        AudioBean audio6 = historicalPlayRecordBean.getAudio();
        if (audio6 != null) {
            i11 = audio6.getSe();
        } else {
            i11 = 0;
        }
        AudioBean audio7 = historicalPlayRecordBean.getAudio();
        if (audio7 != null) {
            i12 = audio7.getEp();
        } else {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            baseViewHolder.setGone(R$id.tvEpisode, true);
        } else {
            baseViewHolder.setGone(R$id.tvEpisode, false);
            baseViewHolder.setText(R$id.tvEpisode, (CharSequence) i.b(i12, i11, Integer.valueOf(SubjectType.AUDIO.getValue())));
        }
        AudioBean audio8 = historicalPlayRecordBean.getAudio();
        if (audio8 != null) {
            str3 = audio8.getSubjectTitle();
        }
        if (!TextUtils.isEmpty(str3)) {
            int i14 = R$id.tvTitle;
            AudioBean audio9 = historicalPlayRecordBean.getAudio();
            if (!(audio9 == null || (subjectTitle = audio9.getSubjectTitle()) == null)) {
                str2 = subjectTitle;
            }
            baseViewHolder.setText(i14, (CharSequence) str2);
            return;
        }
        int i15 = R$id.tvTitle;
        AudioBean audio10 = historicalPlayRecordBean.getAudio();
        if (!(audio10 == null || (title = audio10.getTitle()) == null)) {
            str2 = title;
        }
        baseViewHolder.setText(i15, (CharSequence) str2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x013a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void D1(com.transsnet.downloader.bean.HistoricalPlayRecordBean r7, com.chad.library.adapter.base.viewholder.BaseViewHolder r8) {
        /*
            r6 = this;
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = r7.getStreamVideo()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.getSubjectId()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0042
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0018
            goto L_0x0042
        L_0x0018:
            android.content.Context r0 = r6.getContext()
            int r3 = com.transsnet.downloader.R$id.ivCore
            android.view.View r3 = r8.getView(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x0032
            java.lang.String r4 = r4.getCoverUrl()
            if (r4 != 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r2 = r4
        L_0x0032:
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x003d
            java.lang.String r4 = r4.getThumbnail()
            goto L_0x003e
        L_0x003d:
            r4 = r1
        L_0x003e:
            com.transsnet.downloader.adapter.DownloadedHolderKt.a(r0, r3, r2, r4)
            goto L_0x0061
        L_0x0042:
            int r0 = com.transsnet.downloader.R$id.ivCore
            android.view.View r0 = r8.getView(r0)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            com.transsnet.downloader.viewmodel.a0 r3 = com.transsnet.downloader.viewmodel.a0.f72043a
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x005a
            java.lang.String r4 = r4.getCoverUrl()
            if (r4 != 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r2 = r4
        L_0x005a:
            android.graphics.Bitmap r2 = r3.d(r2)
            r0.setImageBitmap(r2)
        L_0x0061:
            int r0 = com.transsnet.downloader.R$id.tvTitle
            android.view.View r0 = r8.getView(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r2 = 1
            r0.setMaxLines(r2)
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = r7.getStreamVideo()
            if (r0 == 0) goto L_0x008e
            java.lang.Integer r0 = r0.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r3 = com.transsion.moviedetailapi.SubjectType.TV
            int r3 = r3.getValue()
            if (r0 != 0) goto L_0x0080
            goto L_0x008e
        L_0x0080:
            int r0 = r0.intValue()
            if (r0 != r3) goto L_0x008e
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r3 = com.transsion.baseui.R$mipmap.home_ic_tv_white
            r8.setImageResource(r0, r3)
            goto L_0x0095
        L_0x008e:
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r3 = com.transsion.baseui.R$mipmap.home_ic_movie_white
            r8.setImageResource(r0, r3)
        L_0x0095:
            int r0 = com.transsnet.downloader.R$id.tvTitle
            com.transsion.baselib.db.video.VideoDetailPlayBean r3 = r7.getStreamVideo()
            if (r3 == 0) goto L_0x00a2
            java.lang.String r3 = r3.getTitle()
            goto L_0x00a3
        L_0x00a2:
            r3 = r1
        L_0x00a3:
            r8.setText((int) r0, (java.lang.CharSequence) r3)
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = r7.getStreamVideo()
            r3 = 0
            if (r0 == 0) goto L_0x00b2
            int r0 = r0.getEp()
            goto L_0x00b3
        L_0x00b2:
            r0 = r3
        L_0x00b3:
            if (r0 <= 0) goto L_0x00e6
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r8.setGone(r0, r3)
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            com.transsion.baselib.db.video.VideoDetailPlayBean r2 = r7.getStreamVideo()
            if (r2 == 0) goto L_0x00c7
            int r2 = r2.getEp()
            goto L_0x00c8
        L_0x00c7:
            r2 = r3
        L_0x00c8:
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x00d2
            int r3 = r4.getSe()
        L_0x00d2:
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x00dd
            java.lang.Integer r4 = r4.getSubjectType()
            goto L_0x00de
        L_0x00dd:
            r4 = r1
        L_0x00de:
            java.lang.String r2 = ak.i.b(r2, r3, r4)
            r8.setText((int) r0, (java.lang.CharSequence) r2)
            goto L_0x00eb
        L_0x00e6:
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r8.setGone(r0, r2)
        L_0x00eb:
            com.transsion.baselib.db.video.VideoDetailPlayBean r0 = r7.getStreamVideo()
            r2 = 0
            if (r0 == 0) goto L_0x00fe
            java.lang.Long r0 = r0.getTotalDuration()
            if (r0 == 0) goto L_0x00fe
            long r4 = r0.longValue()
            goto L_0x00ff
        L_0x00fe:
            r4 = r2
        L_0x00ff:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x011c
            int r0 = com.transsnet.downloader.R$id.tvTime
            com.transsion.baselib.db.video.VideoDetailPlayBean r4 = r7.getStreamVideo()
            if (r4 == 0) goto L_0x0115
            java.lang.Long r4 = r4.getTotalDuration()
            if (r4 == 0) goto L_0x0115
            long r2 = r4.longValue()
        L_0x0115:
            java.lang.String r2 = com.transsion.baseui.util.TimeUtilKt.n(r2)
            r8.setText((int) r0, (java.lang.CharSequence) r2)
        L_0x011c:
            int r0 = com.transsnet.downloader.R$id.progressBar
            android.view.View r0 = r8.getView(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            com.transsion.baselib.db.video.VideoDetailPlayBean r2 = r7.getStreamVideo()
            if (r2 == 0) goto L_0x0133
            long r2 = r2.getProgress()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x0134
        L_0x0133:
            r2 = r1
        L_0x0134:
            com.transsion.baselib.db.video.VideoDetailPlayBean r7 = r7.getStreamVideo()
            if (r7 == 0) goto L_0x013e
            java.lang.Long r1 = r7.getTotalDuration()
        L_0x013e:
            int r7 = r6.F1(r2, r1)
            r0.setProgress(r7)
            int r7 = com.transsnet.downloader.R$id.viewStub
            android.view.View r7 = r8.getView(r7)
            android.view.ViewStub r7 = (android.view.ViewStub) r7
            r8 = 8
            r7.setVisibility(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.t0.D1(com.transsnet.downloader.bean.HistoricalPlayRecordBean, com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:118:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0169  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void E1(com.transsnet.downloader.bean.HistoricalPlayRecordBean r10, com.chad.library.adapter.base.viewholder.BaseViewHolder r11) {
        /*
            r9 = this;
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            java.lang.String r1 = ""
            r2 = 2
            r3 = 0
            if (r0 == 0) goto L_0x0030
            int r0 = r0.getFileType()
            if (r0 != r2) goto L_0x0030
            int r0 = com.transsnet.downloader.R$id.ivCore
            android.view.View r0 = r11.getView(r0)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            com.transsnet.downloader.viewmodel.a0 r4 = com.transsnet.downloader.viewmodel.a0.f72043a
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x0028
            java.lang.String r5 = r5.getCover()
            if (r5 != 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r1 = r5
        L_0x0028:
            android.graphics.Bitmap r1 = r4.d(r1)
            r0.setImageBitmap(r1)
            goto L_0x0059
        L_0x0030:
            android.content.Context r0 = r9.getContext()
            int r4 = com.transsnet.downloader.R$id.ivCore
            android.view.View r4 = r11.getView(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x004a
            java.lang.String r5 = r5.getCover()
            if (r5 != 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r1 = r5
        L_0x004a:
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x0055
            java.lang.String r5 = r5.getThumbnail()
            goto L_0x0056
        L_0x0055:
            r5 = r3
        L_0x0056:
            com.transsnet.downloader.adapter.DownloadedHolderKt.a(r0, r4, r1, r5)
        L_0x0059:
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L_0x0088
            boolean r0 = r0.isSeries()
            if (r0 != r1) goto L_0x0088
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0088
            java.lang.String r0 = r0.getSubjectName()
            if (r0 == 0) goto L_0x0088
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0088
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0085
            java.lang.String r0 = r0.getSubjectName()
            goto L_0x00ed
        L_0x0085:
            r0 = r3
            goto L_0x00ed
        L_0x0088:
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0093
            int r0 = r0.getResolution()
            goto L_0x0094
        L_0x0093:
            r0 = r4
        L_0x0094:
            if (r0 <= 0) goto L_0x00e3
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x00af
            java.lang.String r0 = r0.getSubjectName()
            if (r0 == 0) goto L_0x00af
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x00aa
            r0 = r1
            goto L_0x00ab
        L_0x00aa:
            r0 = r4
        L_0x00ab:
            if (r0 != r1) goto L_0x00af
            r0 = r1
            goto L_0x00b0
        L_0x00af:
            r0 = r4
        L_0x00b0:
            if (r0 == 0) goto L_0x00e3
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x00c1
            int r0 = r0.getResolution()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L_0x00c2
        L_0x00c1:
            r0 = r3
        L_0x00c2:
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x00cd
            java.lang.String r5 = r5.getSubjectName()
            goto L_0x00ce
        L_0x00cd:
            r5 = r3
        L_0x00ce:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r0)
            java.lang.String r0 = "P "
            r6.append(r0)
            r6.append(r5)
            java.lang.String r0 = r6.toString()
            goto L_0x00ed
        L_0x00e3:
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0085
            java.lang.String r0 = r0.getName()
        L_0x00ed:
            int r5 = com.transsnet.downloader.R$id.tvTitle
            r11.setText((int) r5, (java.lang.CharSequence) r0)
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0100
            boolean r0 = r0.isSeries()
            if (r0 != r1) goto L_0x0100
            r0 = r1
            goto L_0x0101
        L_0x0100:
            r0 = r4
        L_0x0101:
            if (r0 == 0) goto L_0x015e
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r11.setGone(r0, r4)
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            if (r0 == 0) goto L_0x0113
            int r0 = r0.getEp()
            goto L_0x0114
        L_0x0113:
            r0 = r4
        L_0x0114:
            if (r0 <= 0) goto L_0x0148
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x0123
            int r5 = r5.getEp()
            goto L_0x0124
        L_0x0123:
            r5 = r4
        L_0x0124:
            com.transsion.baselib.db.download.DownloadBean r6 = r10.getVideo()
            if (r6 == 0) goto L_0x012f
            int r6 = r6.getSe()
            goto L_0x0130
        L_0x012f:
            r6 = r4
        L_0x0130:
            com.transsion.baselib.db.download.DownloadBean r7 = r10.getVideo()
            if (r7 == 0) goto L_0x013f
            int r7 = r7.getType()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            goto L_0x0140
        L_0x013f:
            r7 = r3
        L_0x0140:
            java.lang.String r5 = ak.i.b(r5, r6, r7)
            r11.setText((int) r0, (java.lang.CharSequence) r5)
            goto L_0x0163
        L_0x0148:
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x0155
            int r5 = r5.getEpse()
            goto L_0x0156
        L_0x0155:
            r5 = r4
        L_0x0156:
            java.lang.String r5 = ak.i.c(r5, r1)
            r11.setText((int) r0, (java.lang.CharSequence) r5)
            goto L_0x0163
        L_0x015e:
            int r0 = com.transsnet.downloader.R$id.tvEpisode
            r11.setGone(r0, r1)
        L_0x0163:
            int r0 = r10.getType()
            if (r0 == r2) goto L_0x0196
            r2 = 3
            if (r0 == r2) goto L_0x017a
            r2 = 5
            if (r0 == r2) goto L_0x0196
            r2 = 6
            if (r0 == r2) goto L_0x0196
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r2 = com.transsion.baseui.R$mipmap.home_ic_audio_white
            r11.setImageResource(r0, r2)
            goto L_0x019d
        L_0x017a:
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            com.transsion.baselib.db.download.DownloadBean r2 = r10.getVideo()
            if (r2 == 0) goto L_0x018a
            boolean r2 = r2.isShotTV()
            if (r2 != r1) goto L_0x018a
            r2 = r1
            goto L_0x018b
        L_0x018a:
            r2 = r4
        L_0x018b:
            if (r2 == 0) goto L_0x0190
            int r2 = com.transsion.baseui.R$mipmap.home_ic_short_tv_white
            goto L_0x0192
        L_0x0190:
            int r2 = com.transsion.baseui.R$mipmap.home_ic_tv_white
        L_0x0192:
            r11.setImageResource(r0, r2)
            goto L_0x019d
        L_0x0196:
            int r0 = com.transsnet.downloader.R$id.ivCornerMark
            int r2 = com.transsion.baseui.R$mipmap.home_ic_movie_white
            r11.setImageResource(r0, r2)
        L_0x019d:
            com.transsion.baselib.db.download.DownloadBean r0 = r10.getVideo()
            r5 = 0
            if (r0 == 0) goto L_0x01b0
            java.lang.Long r0 = r0.getDuration()
            if (r0 == 0) goto L_0x01b0
            long r7 = r0.longValue()
            goto L_0x01b1
        L_0x01b0:
            r7 = r5
        L_0x01b1:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x01ce
            int r0 = com.transsnet.downloader.R$id.tvTime
            com.transsion.baselib.db.download.DownloadBean r2 = r10.getVideo()
            if (r2 == 0) goto L_0x01c7
            java.lang.Long r2 = r2.getDuration()
            if (r2 == 0) goto L_0x01c7
            long r5 = r2.longValue()
        L_0x01c7:
            java.lang.String r2 = com.transsion.baseui.util.TimeUtilKt.n(r5)
            r11.setText((int) r0, (java.lang.CharSequence) r2)
        L_0x01ce:
            int r0 = com.transsnet.downloader.R$id.progressBar
            android.view.View r0 = r11.getView(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            com.transsion.baselib.db.download.DownloadBean r2 = r10.getVideo()
            if (r2 == 0) goto L_0x01e5
            long r5 = r2.getReadProgress()
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            goto L_0x01e6
        L_0x01e5:
            r2 = r3
        L_0x01e6:
            com.transsion.baselib.db.download.DownloadBean r5 = r10.getVideo()
            if (r5 == 0) goto L_0x01f0
            java.lang.Long r3 = r5.getDuration()
        L_0x01f0:
            int r2 = r9.F1(r2, r3)
            r0.setProgress(r2)
            java.lang.Boolean r0 = r10.isLocalFileDelete()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)
            if (r0 != 0) goto L_0x0222
            com.transsion.baselib.db.download.DownloadBean r10 = r10.getVideo()
            if (r10 == 0) goto L_0x0210
            boolean r10 = r10.isFileExist()
            if (r10 != 0) goto L_0x0210
            goto L_0x0211
        L_0x0210:
            r1 = r4
        L_0x0211:
            if (r1 == 0) goto L_0x0214
            goto L_0x0222
        L_0x0214:
            int r10 = com.transsnet.downloader.R$id.viewStub
            android.view.View r10 = r11.getView(r10)
            android.view.ViewStub r10 = (android.view.ViewStub) r10
            r11 = 8
            r10.setVisibility(r11)
            goto L_0x022d
        L_0x0222:
            int r10 = com.transsnet.downloader.R$id.viewStub
            android.view.View r10 = r11.getView(r10)
            android.view.ViewStub r10 = (android.view.ViewStub) r10
            r10.setVisibility(r4)
        L_0x022d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.t0.E1(com.transsnet.downloader.bean.HistoricalPlayRecordBean, com.chad.library.adapter.base.viewholder.BaseViewHolder):void");
    }

    private final int F1(Long l11, Long l12) {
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
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(historicalPlayRecordMultipleEntity, WebConstants.FIELD_ITEM);
        HistoricalPlayRecordBean historical = historicalPlayRecordMultipleEntity.getHistorical();
        if (historical == null) {
            return;
        }
        if (historical.getType() == 1) {
            C1(historical, baseViewHolder);
        } else if (historical.getStreamVideo() != null) {
            D1(historical, baseViewHolder);
        }
    }
}
