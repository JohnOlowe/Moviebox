package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: source */
public final class SubjectSingleImgItemProvider extends b {

    /* renamed from: e  reason: collision with root package name */
    private final boolean f53830e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53831f;

    /* renamed from: g  reason: collision with root package name */
    private final double f53832g;

    /* renamed from: h  reason: collision with root package name */
    private BaseViewHolder f53833h;

    public SubjectSingleImgItemProvider(boolean z10) {
        this.f53830e = z10;
        int min = Math.min(y.e(), y.c());
        this.f53831f = min;
        this.f53832g = ((double) min) * 0.5d;
    }

    /* access modifiers changed from: private */
    public static final Unit F(Subject subject, boolean z10, boolean z11, long j11) {
        subject.setLoadCoverSuccess(z10);
        subject.setCoverCache(z11);
        subject.setLoadCoverDuration(j11);
        return Unit.f74408a;
    }

    private final String G(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60), Integer.valueOf(i11 % 60)}, 3));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0111, code lost:
        if (r0.intValue() != r2) goto L_0x013a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01ef  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0245  */
    /* renamed from: E */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r14, com.transsion.home.bean.OperateItem r15) {
        /*
            r13 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r15, r0)
            com.transsion.moviedetailapi.bean.Subject r15 = r15.getFeedsSubject()
            if (r15 == 0) goto L_0x024f
            java.lang.String r0 = r15.getSubjectId()
            if (r0 == 0) goto L_0x024f
            int r0 = r0.length()
            if (r0 != 0) goto L_0x001e
            goto L_0x024f
        L_0x001e:
            boolean r0 = r13.f53830e
            if (r0 == 0) goto L_0x0047
            int r0 = com.transsion.home.R$id.cl_cover
            android.view.View r0 = r14.getViewOrNull(r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            if (r0 == 0) goto L_0x0047
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r2 = 122(0x7a, float:1.71E-43)
            int r2 = dk.a.b(r2)
            r1.height = r2
            double r2 = r13.f53832g
            int r2 = (int) r2
            r3 = 36
            int r3 = dk.a.b(r3)
            int r2 = r2 - r3
            r1.width = r2
            r0.setLayoutParams(r1)
        L_0x0047:
            int r0 = com.transsion.home.R$id.iv_cover
            android.view.View r0 = r14.getViewOrNull(r0)
            com.google.android.material.imageview.ShapeableImageView r0 = (com.google.android.material.imageview.ShapeableImageView) r0
            r1 = 0
            if (r0 == 0) goto L_0x00b9
            boolean r2 = r15.getBuiltIn()
            if (r2 == 0) goto L_0x006d
            kotlinx.coroutines.a2 r2 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r3 = kotlinx.coroutines.o0.a(r2)
            com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider$convert$2$1 r6 = new com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider$convert$2$1
            r6.<init>(r15, r0, r1)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            goto L_0x00b9
        L_0x006d:
            ej.f$a r2 = ej.f.f61182a
            android.content.Context r3 = r0.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            ej.f$b r2 = r2.m(r3)
            com.transsion.moviedetailapi.bean.Cover r3 = r15.getCover()
            java.lang.String r4 = ""
            if (r3 == 0) goto L_0x008a
            java.lang.String r3 = r3.getUrl()
            if (r3 != 0) goto L_0x008b
        L_0x008a:
            r3 = r4
        L_0x008b:
            ej.f$b r2 = r2.g(r3)
            com.transsion.moviedetailapi.bean.Cover r3 = r15.getCover()
            if (r3 == 0) goto L_0x009d
            java.lang.String r3 = r3.getThumbnail()
            if (r3 != 0) goto L_0x009c
            goto L_0x009d
        L_0x009c:
            r4 = r3
        L_0x009d:
            ej.f$b r2 = r2.l(r4)
            int r3 = com.tn.lib.widget.R$color.skeleton
            ej.f$b r2 = r2.i(r3)
            int r3 = r13.f53831f
            ej.f$b r2 = r2.m(r3)
            com.transsion.home.adapter.trending.provider.n0 r3 = new com.transsion.home.adapter.trending.provider.n0
            r3.<init>(r15)
            ej.f$b r2 = r2.b(r3)
            r2.d(r0)
        L_0x00b9:
            int r0 = com.transsion.home.R$id.ic_player
            android.view.View r0 = r14.getViewOrNull(r0)
            androidx.appcompat.widget.AppCompatImageView r0 = (androidx.appcompat.widget.AppCompatImageView) r0
            if (r0 == 0) goto L_0x00d0
            com.transsion.moviedetailapi.bean.Trailer r2 = r15.getTrailer()
            if (r2 != 0) goto L_0x00cd
            jg.c.g(r0)
            goto L_0x00d0
        L_0x00cd:
            jg.c.k(r0)
        L_0x00d0:
            int r0 = com.transsion.home.R$id.tv_subject
            java.lang.String r2 = r15.getTitle()
            r14.setText((int) r0, (java.lang.CharSequence) r2)
            java.lang.Integer r0 = r15.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r2 = com.transsion.moviedetailapi.SubjectType.MUSIC
            int r2 = r2.getValue()
            r3 = 0
            if (r0 != 0) goto L_0x00e7
            goto L_0x00ed
        L_0x00e7:
            int r0 = r0.intValue()
            if (r0 == r2) goto L_0x0113
        L_0x00ed:
            java.lang.Integer r0 = r15.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r2 = com.transsion.moviedetailapi.SubjectType.AUDIO
            int r2 = r2.getValue()
            if (r0 != 0) goto L_0x00fa
            goto L_0x0100
        L_0x00fa:
            int r0 = r0.intValue()
            if (r0 == r2) goto L_0x0113
        L_0x0100:
            java.lang.Integer r0 = r15.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r2 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r2 = r2.getValue()
            if (r0 != 0) goto L_0x010d
            goto L_0x013a
        L_0x010d:
            int r0 = r0.intValue()
            if (r0 != r2) goto L_0x013a
        L_0x0113:
            int r0 = com.transsion.home.R$id.tv_score
            android.view.View r0 = r14.getView(r0)
            jg.c.h(r0)
            int r0 = com.transsion.home.R$id.tv_duration
            android.view.View r0 = r14.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            jg.c.k(r0)
            java.lang.Integer r2 = r15.getDurationSeconds()
            if (r2 == 0) goto L_0x0132
            int r2 = r2.intValue()
            goto L_0x0133
        L_0x0132:
            r2 = r3
        L_0x0133:
            java.lang.String r2 = r13.G(r2)
            r0.setText(r2)
        L_0x013a:
            int r0 = com.transsion.home.R$id.tv_tips
            android.view.View r0 = r14.getView(r0)
            com.tn.lib.view.CornerTextView r0 = (com.tn.lib.view.CornerTextView) r0
            java.lang.String r2 = r15.getCorner()
            java.lang.Integer r4 = r15.getSubjectType()
            r0.setTextWithType(r2, r4)
            java.lang.String r0 = r15.getReleaseDate()
            java.lang.String r2 = "yyyy-MM-dd"
            java.util.Date r0 = com.blankj.utilcode.util.c0.l(r0, r2)
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r2.setTime(r0)
            int r0 = com.transsion.home.R$id.tv_subject_year
            android.view.View r0 = r14.getViewOrNull(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r4 = 1
            if (r0 == 0) goto L_0x01e3
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            r5.<init>()
            int r2 = r2.get(r4)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r5.append(r2)
            java.lang.String r2 = r15.getCountryName()
            java.lang.String r6 = " • "
            if (r2 == 0) goto L_0x0193
            int r2 = r2.length()
            if (r2 != 0) goto L_0x0188
            goto L_0x0193
        L_0x0188:
            android.text.SpannableStringBuilder r2 = r5.append(r6)
            java.lang.String r7 = r15.getCountryName()
            r2.append(r7)
        L_0x0193:
            java.lang.String r2 = r15.getGenre()
            if (r2 == 0) goto L_0x01ba
            int r2 = r2.length()
            if (r2 != 0) goto L_0x01a0
            goto L_0x01ba
        L_0x01a0:
            android.text.SpannableStringBuilder r2 = r5.append(r6)
            java.lang.String r6 = r15.getGenre()
            if (r6 == 0) goto L_0x01b6
            r10 = 4
            r11 = 0
            java.lang.String r7 = "，"
            java.lang.String r8 = " • "
            r9 = 0
            java.lang.String r6 = kotlin.text.StringsKt.Q(r6, r7, r8, r9, r10, r11)
            goto L_0x01b7
        L_0x01b6:
            r6 = r1
        L_0x01b7:
            r2.append(r6)
        L_0x01ba:
            java.lang.String r2 = r5.toString()
            r0.setText(r2)
            java.lang.Integer r2 = r15.getSubjectType()
            int r2 = com.transsion.moviedetailapi.g.a(r2)
            android.content.Context r5 = r0.getContext()
            android.graphics.drawable.Drawable r2 = androidx.core.content.b.getDrawable(r5, r2)
            if (r2 == 0) goto L_0x01e0
            android.content.Context r5 = r0.getContext()
            int r6 = com.tn.lib.widget.R$color.gray_40
            int r5 = androidx.core.content.b.getColor(r5, r6)
            r2.setTint(r5)
        L_0x01e0:
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds((android.graphics.drawable.Drawable) r2, (android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r1, (android.graphics.drawable.Drawable) r1)
        L_0x01e3:
            java.lang.Boolean r0 = r15.getHasResource()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0245
            int r0 = com.transsion.home.R$id.ll_download
            android.view.View r0 = r14.getViewOrNull(r0)
            r5 = r0
            com.transsnet.downloader.widget.DownloadView r5 = (com.transsnet.downloader.widget.DownloadView) r5
            if (r5 == 0) goto L_0x024a
            jg.c.k(r5)
            ak.t r0 = ak.t.f50110a
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x021c
            java.lang.Integer r0 = r15.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r1 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r1 = r1.getValue()
            if (r0 != 0) goto L_0x0212
            goto L_0x0218
        L_0x0212:
            int r0 = r0.intValue()
            if (r0 == r1) goto L_0x021c
        L_0x0218:
            r5.setShowPlayType()
            goto L_0x024a
        L_0x021c:
            com.transsion.moviedetailapi.bean.ResourceDetectors r0 = r15.getResourceDetector()
            if (r0 == 0) goto L_0x024a
            java.lang.String r6 = r15.getSubjectId()
            java.lang.String r7 = r0.getResourceId()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto L_0x0231
            goto L_0x0238
        L_0x0231:
            int r0 = r0.intValue()
            if (r0 != r4) goto L_0x0238
            r3 = r4
        L_0x0238:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            r11 = 24
            r12 = 0
            r9 = 0
            r10 = 0
            com.transsnet.downloader.widget.DownloadView.setShowType$default(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x024a
        L_0x0245:
            int r0 = com.transsion.home.R$id.ll_download
            r14.setGone(r0, r4)
        L_0x024a:
            r13.f53833h = r14
            r13.A(r14, r15)
        L_0x024f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.adapter.trending.provider.SubjectSingleImgItemProvider.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.home.bean.OperateItem):void");
    }

    public final View H() {
        BaseViewHolder baseViewHolder = this.f53833h;
        if (baseViewHolder != null) {
            return (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
        }
        return null;
    }

    public int l() {
        return PostItemType.SINGLE_SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject_single_img;
    }
}
