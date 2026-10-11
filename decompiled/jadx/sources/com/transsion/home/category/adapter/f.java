package com.transsion.home.category.adapter;

import ak.t;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.CornerTextView;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import java.util.List;
import java.util.Locale;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f53966e;

    public f(String str) {
        Intrinsics.h(str, "pageName");
        this.f53966e = str;
    }

    private final void z(BaseViewHolder baseViewHolder, int i11) {
        float f11;
        AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.iv_tag);
        if (appCompatImageView == null) {
            return;
        }
        if (i11 == 1) {
            appCompatImageView.setImageResource(R$mipmap.ic_rank_01);
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView != null) {
                c.g(appCompatTextView);
            }
        } else if (i11 == 2) {
            appCompatImageView.setImageResource(R$mipmap.ic_rank_02);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView2 != null) {
                c.g(appCompatTextView2);
            }
        } else if (i11 != 3) {
            appCompatImageView.setImageResource(R$mipmap.ic_rank_defalut);
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                f11 = 180.0f;
            } else {
                f11 = 0.0f;
            }
            appCompatImageView.setRotationY(f11);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView3 != null) {
                c.k(appCompatTextView3);
                StringBuilder sb2 = new StringBuilder();
                if (i11 < 10) {
                    sb2.append("0");
                    sb2.append(i11);
                } else {
                    sb2.append(i11);
                }
                appCompatTextView3.setText(sb2);
            }
        } else {
            appCompatImageView.setImageResource(R$mipmap.ic_rank_03);
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView4 != null) {
                c.g(appCompatTextView4);
            }
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.adapter_play_list;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, CategoryItemBean categoryItemBean) {
        int i11;
        List<Object> data;
        boolean z10;
        ResourceDetectors resourceDetector;
        boolean z11;
        String str;
        String str2;
        String thumbnail;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        CategoryItemBean categoryItemBean2 = categoryItemBean;
        Intrinsics.h(baseViewHolder2, "helper");
        Intrinsics.h(categoryItemBean2, WebConstants.FIELD_ITEM);
        Subject subject = categoryItemBean.getSubject();
        if (subject != null) {
            BaseProviderMultiAdapter g11 = g();
            int i12 = 0;
            if (g11 != null) {
                i11 = g11.g0(categoryItemBean2);
            } else {
                i11 = 0;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_title);
            if (appCompatTextView != null) {
                appCompatTextView.setText(subject.getTitle());
            }
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.iv_cover);
            if (shapeableImageView != null) {
                f.a aVar = ej.f.f61182a;
                Context context = shapeableImageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover = subject.getCover();
                String str3 = "";
                if (cover == null || (str2 = cover.getUrl()) == null) {
                    str2 = str3;
                }
                f.b g12 = m11.g(str2);
                Cover cover2 = subject.getCover();
                if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                    str3 = thumbnail;
                }
                g12.l(str3).d(shapeableImageView);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_desc);
            String str4 = null;
            if (appCompatTextView2 != null) {
                Subject subject2 = categoryItemBean.getSubject();
                if (subject2 != null) {
                    str = subject2.getDescription();
                } else {
                    str = null;
                }
                appCompatTextView2.setText(str);
            }
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_score);
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(subject.getImdbRate());
            }
            DownloadView downloadView = (DownloadView) baseViewHolder2.getViewOrNull(R$id.ll_download);
            if (downloadView != null) {
                downloadView.setPageFrom(this.f53966e);
                Integer subjectType = subject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    c.k(downloadView);
                } else if (t.f50110a.b()) {
                    c.k(downloadView);
                    downloadView.setShowPlayType();
                } else {
                    Subject subject3 = categoryItemBean.getSubject();
                    if (subject3 != null) {
                        z10 = Intrinsics.c(subject3.getHasResource(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        DownloadView downloadView2 = (DownloadView) baseViewHolder2.getViewOrNull(R$id.ll_download);
                        if (downloadView2 != null) {
                            c.k(downloadView2);
                            Subject subject4 = categoryItemBean.getSubject();
                            if (!(subject4 == null || (resourceDetector = subject4.getResourceDetector()) == null)) {
                                Subject subject5 = categoryItemBean.getSubject();
                                if (subject5 != null) {
                                    str4 = subject5.getSubjectId();
                                }
                                String str5 = str4;
                                String resourceId = resourceDetector.getResourceId();
                                Integer type = resourceDetector.getType();
                                if (type != null && type.intValue() == 1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                DownloadView.setShowType$default(downloadView2, str5, resourceId, Boolean.valueOf(z11), false, 0, 24, (Object) null);
                            }
                        }
                    } else {
                        baseViewHolder2.setGone(R$id.ll_download, true);
                    }
                }
            }
            if (i11 == 0) {
                View viewOrNull = baseViewHolder2.getViewOrNull(R$id.divider);
                if (viewOrNull != null) {
                    c.k(viewOrNull);
                }
                View viewOrNull2 = baseViewHolder2.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull2 != null) {
                    c.k(viewOrNull2);
                }
                View viewOrNull3 = baseViewHolder2.getViewOrNull(R$id.item_root);
                if (viewOrNull3 != null) {
                    viewOrNull3.setBackgroundResource(R$drawable.bg_category_first_item);
                }
            } else {
                View viewOrNull4 = baseViewHolder2.getViewOrNull(R$id.divider);
                if (viewOrNull4 != null) {
                    c.g(viewOrNull4);
                }
                View viewOrNull5 = baseViewHolder2.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull5 != null) {
                    c.g(viewOrNull5);
                }
                View viewOrNull6 = baseViewHolder2.getViewOrNull(R$id.item_root);
                if (viewOrNull6 != null) {
                    viewOrNull6.setBackgroundColor(b.getColor(k(), R$color.bg_01));
                }
            }
            BaseProviderMultiAdapter g13 = g();
            if (!(g13 == null || (data = g13.getData()) == null)) {
                int i13 = 0;
                for (Object next : data) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.u();
                    }
                    CategoryItemBean categoryItemBean3 = (CategoryItemBean) next;
                    if (i13 < i11 && subject.getNonAdDelegate() != null) {
                        i12++;
                    }
                    i13 = i14;
                }
            }
            z(baseViewHolder2, (i11 + 1) - i12);
            ((CornerTextView) baseViewHolder2.getView(R$id.iv_playlist_page_corner)).setTextWithType(subject.getCorner(), subject.getSubjectType());
        }
    }
}
