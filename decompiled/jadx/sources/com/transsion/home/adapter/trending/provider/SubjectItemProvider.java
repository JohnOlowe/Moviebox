package com.transsion.home.adapter.trending.provider;

import ak.t;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsion.moviedetailapi.g;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import java.util.Calendar;
import java.util.Date;
import jg.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SubjectItemProvider extends b {

    /* renamed from: e  reason: collision with root package name */
    private final boolean f53824e;

    /* renamed from: f  reason: collision with root package name */
    private final int f53825f = Math.min(y.e(), y.c());

    /* renamed from: g  reason: collision with root package name */
    private final int f53826g;

    /* renamed from: h  reason: collision with root package name */
    private BaseViewHolder f53827h;

    public SubjectItemProvider(boolean z10) {
        float f11;
        this.f53824e = z10;
        if (z10) {
            f11 = 146.40001f;
        } else {
            f11 = 122.0f;
        }
        this.f53826g = a0.a(f11);
    }

    /* access modifiers changed from: private */
    public static final Unit F(Subject subject, boolean z10, boolean z11, long j11) {
        subject.setLoadCoverSuccess(z10);
        subject.setCoverCache(z11);
        subject.setLoadCoverDuration(j11);
        return Unit.f74408a;
    }

    /* renamed from: E */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String subjectId;
        String str;
        T t11;
        String str2;
        String str3;
        Cover cover;
        Cover cover2;
        String str4;
        T t12;
        Cover cover3;
        Cover cover4;
        String str5;
        String str6;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Subject feedsSubject = operateItem.getFeedsSubject();
        if (feedsSubject != null && (subjectId = feedsSubject.getSubjectId()) != null && subjectId.length() != 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) baseViewHolder.getViewOrNull(R$id.cl_cover);
            if (constraintLayout != null) {
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                int i11 = this.f53826g;
                layoutParams.height = i11;
                layoutParams.width = (i11 / 4) * 3;
                constraintLayout.setLayoutParams(layoutParams);
            }
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
            String str7 = "";
            if (shapeableImageView != null) {
                if (feedsSubject.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new SubjectItemProvider$convert$2$1(feedsSubject, shapeableImageView, (Continuation<? super SubjectItemProvider$convert$2$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = shapeableImageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Cover cover5 = feedsSubject.getCover();
                    if (cover5 == null || (str5 = cover5.getUrl()) == null) {
                        str5 = str7;
                    }
                    f.b i12 = m11.g(str5).m(this.f53825f).i(R$color.skeleton);
                    Cover cover6 = feedsSubject.getCover();
                    if (cover6 == null || (str6 = cover6.getThumbnail()) == null) {
                        str6 = str7;
                    }
                    i12.l(str6).b(new m0(feedsSubject)).d(shapeableImageView);
                }
            }
            ShapeableImageView shapeableImageView2 = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_stills);
            if (shapeableImageView2 != null) {
                ViewGroup.LayoutParams layoutParams2 = shapeableImageView2.getLayoutParams();
                layoutParams2.height = this.f53826g;
                shapeableImageView2.setLayoutParams(layoutParams2);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Trailer trailer = feedsSubject.getTrailer();
                if (trailer == null || (cover4 = trailer.getCover()) == null) {
                    t11 = null;
                } else {
                    t11 = cover4.getUrl();
                }
                objectRef.element = t11;
                CharSequence charSequence = (CharSequence) t11;
                if (charSequence == null || charSequence.length() == 0) {
                    Cover stills = feedsSubject.getStills();
                    if (stills != null) {
                        str4 = stills.getUrl();
                    } else {
                        str4 = null;
                    }
                    if (str4 == null || str4.length() == 0 ? (cover3 = feedsSubject.getCover()) == null : (cover3 = feedsSubject.getStills()) == null) {
                        t12 = null;
                    } else {
                        t12 = cover3.getUrl();
                    }
                    objectRef.element = t12;
                }
                Trailer trailer2 = feedsSubject.getTrailer();
                if (trailer2 == null || (cover2 = trailer2.getCover()) == null) {
                    str2 = null;
                } else {
                    str2 = cover2.getThumbnail();
                }
                if (str2 == null || str2.length() == 0) {
                    Cover stills2 = feedsSubject.getStills();
                    if (stills2 != null) {
                        str3 = stills2.getThumbnail();
                    } else {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0 ? (cover = feedsSubject.getCover()) == null : (cover = feedsSubject.getStills()) == null) {
                        str2 = null;
                    } else {
                        str2 = cover.getThumbnail();
                    }
                }
                if (feedsSubject.getBuiltIn()) {
                    t1 unused2 = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new SubjectItemProvider$convert$3$1(objectRef, shapeableImageView2, (Continuation<? super SubjectItemProvider$convert$3$1>) null), 3, (Object) null);
                } else {
                    f.a aVar2 = f.f61182a;
                    Context context2 = shapeableImageView2.getContext();
                    Intrinsics.g(context2, "getContext(...)");
                    f.b m12 = aVar2.m(context2);
                    String str8 = (String) objectRef.element;
                    if (str8 == null) {
                        str8 = str7;
                    }
                    f.b i13 = m12.g(str8).i(R$color.skeleton);
                    if (str2 != null) {
                        str7 = str2;
                    }
                    i13.l(str7).d(shapeableImageView2);
                }
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.ic_player);
            if (appCompatImageView != null) {
                if (feedsSubject.getTrailer() == null) {
                    c.g(appCompatImageView);
                } else {
                    c.k(appCompatImageView);
                }
            }
            baseViewHolder.setText(R$id.tv_subject, (CharSequence) feedsSubject.getTitle());
            Date l11 = c0.l(feedsSubject.getReleaseDate(), "yyyy-MM-dd");
            Calendar instance = Calendar.getInstance();
            instance.setTime(l11);
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_subject_year);
            boolean z10 = true;
            if (appCompatTextView != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(String.valueOf(instance.get(1)));
                String countryName = feedsSubject.getCountryName();
                if (!(countryName == null || countryName.length() == 0)) {
                    spannableStringBuilder.append(" • ").append(feedsSubject.getCountryName());
                }
                String genre = feedsSubject.getGenre();
                if (!(genre == null || genre.length() == 0)) {
                    SpannableStringBuilder append = spannableStringBuilder.append(" • ");
                    String genre2 = feedsSubject.getGenre();
                    if (genre2 != null) {
                        str = StringsKt.Q(genre2, "，", " • ", false, 4, (Object) null);
                    } else {
                        str = null;
                    }
                    append.append(str);
                }
                appCompatTextView.setText(spannableStringBuilder.toString());
                Drawable drawable = b.getDrawable(appCompatTextView.getContext(), g.a(feedsSubject.getSubjectType()));
                if (drawable != null) {
                    drawable.setTint(b.getColor(appCompatTextView.getContext(), R$color.gray_40));
                }
                appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            baseViewHolder.setText(com.transsion.baseui.R$id.tv_subject, (CharSequence) feedsSubject.getTitle());
            if (Intrinsics.c(feedsSubject.getHasResource(), Boolean.TRUE)) {
                DownloadView downloadView = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
                if (downloadView != null) {
                    c.k(downloadView);
                    if (t.f50110a.b()) {
                        Integer subjectType = feedsSubject.getSubjectType();
                        int value = SubjectType.SHORT_TV.getValue();
                        if (subjectType == null || subjectType.intValue() != value) {
                            downloadView.setShowPlayType();
                        }
                    }
                    ResourceDetectors resourceDetector = feedsSubject.getResourceDetector();
                    if (resourceDetector != null) {
                        String subjectId2 = feedsSubject.getSubjectId();
                        String resourceId = resourceDetector.getResourceId();
                        Integer type = resourceDetector.getType();
                        if (type == null || type.intValue() != 1) {
                            z10 = false;
                        }
                        DownloadView.setShowType$default(downloadView, subjectId2, resourceId, Boolean.valueOf(z10), false, 0, 24, (Object) null);
                    }
                }
            } else {
                baseViewHolder.setGone(R$id.ll_download, true);
            }
            this.f53827h = baseViewHolder;
            A(baseViewHolder, feedsSubject);
        }
    }

    public final View G() {
        BaseViewHolder baseViewHolder = this.f53827h;
        if (baseViewHolder != null) {
            return (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
        }
        return null;
    }

    public int l() {
        return PostItemType.SUBJECT.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_subject;
    }
}
