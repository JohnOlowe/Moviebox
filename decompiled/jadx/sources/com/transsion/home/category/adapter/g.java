package com.transsion.home.category.adapter;

import ak.t;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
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
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f53967e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53968f;

    public g(String str, boolean z10) {
        Intrinsics.h(str, "pageName");
        this.f53967e = str;
        this.f53968f = z10;
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.adapter_play_list_music;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, CategoryItemBean categoryItemBean) {
        int i11;
        List<Object> data;
        boolean z10;
        ResourceDetectors resourceDetector;
        String str;
        int i12;
        float f11;
        String str2;
        String thumbnail;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(categoryItemBean, WebConstants.FIELD_ITEM);
        Subject subject = categoryItemBean.getSubject();
        if (subject != null) {
            BaseProviderMultiAdapter g11 = g();
            int i13 = 0;
            if (g11 != null) {
                i11 = g11.g0(categoryItemBean);
            } else {
                i11 = 0;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_title);
            if (appCompatTextView != null) {
                appCompatTextView.setText(subject.getTitle());
            }
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getViewOrNull(R$id.iv_cover);
            if (shapeableImageView != null) {
                f.a aVar = f.f61182a;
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
            TextView textView = (TextView) baseViewHolder.getViewOrNull(R$id.tvRankNum);
            if (textView != null) {
                if (this.f53968f) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
                textView.setVisibility(i12);
                if (this.f53968f) {
                    int i14 = i11 + 1;
                    textView.setText(String.valueOf(i14));
                    if (i14 > 99) {
                        f11 = 14.0f;
                    } else if (i14 > 9) {
                        f11 = 18.0f;
                    } else {
                        f11 = 20.0f;
                    }
                    textView.setTextSize(f11);
                }
            }
            DownloadView downloadView = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
            if (downloadView != null) {
                downloadView.setPageFrom(this.f53967e);
                if (t.f50110a.b()) {
                    c.k(downloadView);
                    downloadView.setShowPlayType();
                } else {
                    Subject subject2 = categoryItemBean.getSubject();
                    if (subject2 != null) {
                        z10 = Intrinsics.c(subject2.getHasResource(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    boolean z11 = true;
                    if (z10) {
                        DownloadView downloadView2 = (DownloadView) baseViewHolder.getViewOrNull(R$id.ll_download);
                        if (downloadView2 != null) {
                            c.k(downloadView2);
                            Subject subject3 = categoryItemBean.getSubject();
                            if (!(subject3 == null || (resourceDetector = subject3.getResourceDetector()) == null)) {
                                Subject subject4 = categoryItemBean.getSubject();
                                if (subject4 != null) {
                                    str = subject4.getSubjectId();
                                } else {
                                    str = null;
                                }
                                String str4 = str;
                                String resourceId = resourceDetector.getResourceId();
                                Integer type = resourceDetector.getType();
                                if (type == null || type.intValue() != 1) {
                                    z11 = false;
                                }
                                DownloadView.setShowType$default(downloadView2, str4, resourceId, Boolean.valueOf(z11), false, 0, 24, (Object) null);
                            }
                        }
                    } else {
                        baseViewHolder.setGone(R$id.ll_download, true);
                    }
                }
            }
            if (i11 == 0) {
                View viewOrNull = baseViewHolder.getViewOrNull(R$id.divider);
                if (viewOrNull != null) {
                    c.k(viewOrNull);
                }
                View viewOrNull2 = baseViewHolder.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull2 != null) {
                    c.k(viewOrNull2);
                }
                View viewOrNull3 = baseViewHolder.getViewOrNull(R$id.item_root);
                if (viewOrNull3 != null) {
                    viewOrNull3.setBackgroundResource(R$drawable.bg_category_first_item);
                }
            } else {
                View viewOrNull4 = baseViewHolder.getViewOrNull(R$id.divider);
                if (viewOrNull4 != null) {
                    c.g(viewOrNull4);
                }
                View viewOrNull5 = baseViewHolder.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull5 != null) {
                    c.g(viewOrNull5);
                }
                View viewOrNull6 = baseViewHolder.getViewOrNull(R$id.item_root);
                if (viewOrNull6 != null) {
                    viewOrNull6.setBackgroundColor(b.getColor(k(), R$color.bg_01));
                }
            }
            BaseProviderMultiAdapter g13 = g();
            if (!(g13 == null || (data = g13.getData()) == null)) {
                for (Object next : data) {
                    int i15 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.u();
                    }
                    CategoryItemBean categoryItemBean2 = (CategoryItemBean) next;
                    if (i13 < i11) {
                        subject.getNonAdDelegate();
                    }
                    i13 = i15;
                }
            }
            ((CornerTextView) baseViewHolder.getView(R$id.iv_playlist_page_corner)).setTextWithType(subject.getCorner(), subject.getSubjectType());
        }
    }
}
