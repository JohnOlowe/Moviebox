package com.transsion.home.category.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv._channel.ui.widget.ShortTvDownloadView;
import com.transsion.shorttv.base.widget.CornerTextView;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.ResourceDetectors;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectType;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import tr.e;
import yr.b;

/* compiled from: source */
public final class m extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f53970e;

    public m(String str) {
        Intrinsics.h(str, "pageName");
        this.f53970e = str;
    }

    private final void z(BaseViewHolder baseViewHolder, int i11) {
        float f11;
        AppCompatImageView appCompatImageView = (AppCompatImageView) baseViewHolder.getViewOrNull(R$id.iv_tag);
        if (appCompatImageView == null) {
            return;
        }
        if (i11 == 1) {
            appCompatImageView.setImageResource(R$mipmap.short_tv_ic_rank_01);
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView != null) {
                b.b(appCompatTextView);
            }
        } else if (i11 == 2) {
            appCompatImageView.setImageResource(R$mipmap.short_tv_ic_rank_02);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView2 != null) {
                b.b(appCompatTextView2);
            }
        } else if (i11 != 3) {
            appCompatImageView.setImageResource(R$mipmap.short_tv_ic_rank_defalut);
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                f11 = 180.0f;
            } else {
                f11 = 0.0f;
            }
            appCompatImageView.setRotationY(f11);
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView3 != null) {
                b.e(appCompatTextView3);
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
            appCompatImageView.setImageResource(R$mipmap.short_tv_ic_rank_03);
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.tv_rank);
            if (appCompatTextView4 != null) {
                b.b(appCompatTextView4);
            }
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.short_tv_adapter_play_list;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, ShortTvCategoryItemBean shortTvCategoryItemBean) {
        int i11;
        List<Object> data;
        boolean z10;
        ResourceDetectors resourceDetector;
        boolean z11;
        String str;
        String str2;
        String thumbnail;
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        ShortTvCategoryItemBean shortTvCategoryItemBean2 = shortTvCategoryItemBean;
        Intrinsics.h(baseViewHolder2, "helper");
        Intrinsics.h(shortTvCategoryItemBean2, WebConstants.FIELD_ITEM);
        Subject subject = shortTvCategoryItemBean.getSubject();
        if (subject != null) {
            BaseProviderMultiAdapter g11 = g();
            int i12 = 0;
            if (g11 != null) {
                i11 = g11.g0(shortTvCategoryItemBean2);
            } else {
                i11 = 0;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_title);
            if (appCompatTextView != null) {
                appCompatTextView.setText(subject.getTitle());
            }
            ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder2.getViewOrNull(R$id.iv_cover);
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
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder2.getViewOrNull(R$id.tv_desc);
            String str4 = null;
            if (appCompatTextView2 != null) {
                Subject subject2 = shortTvCategoryItemBean.getSubject();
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
            ShortTvDownloadView shortTvDownloadView = (ShortTvDownloadView) baseViewHolder2.getViewOrNull(R$id.ll_download);
            if (shortTvDownloadView != null) {
                shortTvDownloadView.setPageFrom(this.f53970e);
                Integer subjectType = subject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    b.e(shortTvDownloadView);
                } else if (e.f77187a.b()) {
                    b.e(shortTvDownloadView);
                    shortTvDownloadView.setShowPlayType();
                } else {
                    Subject subject3 = shortTvCategoryItemBean.getSubject();
                    if (subject3 != null) {
                        z10 = Intrinsics.c(subject3.getHasResource(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        ShortTvDownloadView shortTvDownloadView2 = (ShortTvDownloadView) baseViewHolder2.getViewOrNull(R$id.ll_download);
                        if (shortTvDownloadView2 != null) {
                            b.e(shortTvDownloadView2);
                            Subject subject4 = shortTvCategoryItemBean.getSubject();
                            if (!(subject4 == null || (resourceDetector = subject4.getResourceDetector()) == null)) {
                                Subject subject5 = shortTvCategoryItemBean.getSubject();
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
                                ShortTvDownloadView.setShowType$default(shortTvDownloadView2, str5, resourceId, Boolean.valueOf(z11), false, 0, 24, (Object) null);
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
                    b.e(viewOrNull);
                }
                View viewOrNull2 = baseViewHolder2.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull2 != null) {
                    b.e(viewOrNull2);
                }
                View viewOrNull3 = baseViewHolder2.getViewOrNull(R$id.item_root);
                if (viewOrNull3 != null) {
                    viewOrNull3.setBackgroundResource(R$drawable.short_tv_bg_category_first_item);
                }
            } else {
                View viewOrNull4 = baseViewHolder2.getViewOrNull(R$id.divider);
                if (viewOrNull4 != null) {
                    b.b(viewOrNull4);
                }
                View viewOrNull5 = baseViewHolder2.getViewOrNull(R$id.bg_gradient);
                if (viewOrNull5 != null) {
                    b.b(viewOrNull5);
                }
                View viewOrNull6 = baseViewHolder2.getViewOrNull(R$id.item_root);
                if (viewOrNull6 != null) {
                    viewOrNull6.setBackgroundColor(androidx.core.content.b.getColor(k(), R$color.short_tv_gray_light_00));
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
                    ShortTvCategoryItemBean shortTvCategoryItemBean3 = (ShortTvCategoryItemBean) next;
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
