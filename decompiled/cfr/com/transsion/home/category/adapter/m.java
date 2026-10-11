/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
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
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import tr.e;
import yr.b;

public final class m
extends BaseItemProvider {
    private final String e;

    public m(String string2) {
        Intrinsics.h(string2, "pageName");
        this.e = string2;
    }

    private final void z(BaseViewHolder object, int n8) {
        int n9 = R$id.iv_tag;
        Object object2 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n9);
        if (object2 != null) {
            int n10 = 1;
            float f9 = Float.MIN_VALUE;
            if (n8 != n10) {
                int n11 = 2;
                if (n8 != n11) {
                    n11 = 3;
                    if (n8 != n11) {
                        String string2;
                        n11 = R$mipmap.short_tv_ic_rank_defalut;
                        ((AppCompatImageView)object2).setImageResource(n11);
                        Locale locale = Locale.getDefault();
                        n11 = TextUtils.getLayoutDirectionFromLocale(locale);
                        if (n11 == n10) {
                            n10 = 0x43340000;
                            f9 = 180.0f;
                        } else {
                            n10 = 0;
                            f9 = 0.0f;
                            string2 = null;
                        }
                        ((View)object2).setRotationY(f9);
                        n9 = R$id.tv_rank;
                        object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n9);
                        if (object != null) {
                            b.e((View)object);
                            object2 = new StringBuilder();
                            n10 = 10;
                            f9 = 1.4E-44f;
                            if (n8 < n10) {
                                string2 = "0";
                                ((StringBuilder)object2).append(string2);
                                ((StringBuilder)object2).append(n8);
                            } else {
                                ((StringBuilder)object2).append(n8);
                            }
                            ((TextView)object).setText((CharSequence)object2);
                        }
                    } else {
                        n8 = R$mipmap.short_tv_ic_rank_03;
                        ((AppCompatImageView)object2).setImageResource(n8);
                        n8 = R$id.tv_rank;
                        object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                        if (object != null) {
                            b.b((View)object);
                        }
                    }
                } else {
                    n8 = R$mipmap.short_tv_ic_rank_02;
                    ((AppCompatImageView)object2).setImageResource(n8);
                    n8 = R$id.tv_rank;
                    object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                    if (object != null) {
                        b.b((View)object);
                    }
                }
            } else {
                n8 = R$mipmap.short_tv_ic_rank_01;
                ((AppCompatImageView)object2).setImageResource(n8);
                n8 = R$id.tv_rank;
                object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                if (object != null) {
                    b.b((View)object);
                }
            }
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.short_tv_adapter_play_list;
    }

    public void y(BaseViewHolder baseViewHolder, ShortTvCategoryItemBean shortTvCategoryItemBean) {
        m m8 = this;
        Object object = baseViewHolder;
        Object object2 = shortTvCategoryItemBean;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(shortTvCategoryItemBean, "item");
        Serializable serializable = shortTvCategoryItemBean.getSubject();
        if (serializable != null) {
            int n8;
            int n9;
            int n10;
            Object object3;
            Object object4;
            Object object5;
            int n11;
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.g();
            int n12 = 0;
            if (baseProviderMultiAdapter != null) {
                n11 = baseProviderMultiAdapter.g0(shortTvCategoryItemBean);
            } else {
                n11 = 0;
                baseProviderMultiAdapter = null;
            }
            int n13 = R$id.tv_title;
            Object object6 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13);
            if (object6 != null) {
                object5 = ((Subject)serializable).getTitle();
                ((TextView)object6).setText((CharSequence)object5);
            }
            if ((object6 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n13 = R$id.iv_cover)) != null) {
                object5 = f.a;
                object4 = ((View)object6).getContext();
                Intrinsics.g(object4, "getContext(...)");
                object5 = ((f$a)object5).m((Context)object4);
                object4 = ((Subject)serializable).getCover();
                object3 = "";
                if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = object3;
                }
                object5 = ((f$b)object5).g((String)object4);
                object4 = ((Subject)serializable).getCover();
                if (object4 != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
                    object3 = object4;
                }
                object5 = ((f$b)object5).l((String)object3);
                ((f$b)object5).d((ImageView)object6);
            }
            n13 = R$id.tv_desc;
            object6 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13);
            int n14 = 0;
            object5 = null;
            if (object6 != null) {
                object4 = shortTvCategoryItemBean.getSubject();
                if (object4 != null) {
                    object4 = ((Subject)object4).getDescription();
                } else {
                    n10 = 0;
                    object4 = null;
                }
                ((TextView)object6).setText((CharSequence)object4);
            }
            if ((object6 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13 = R$id.tv_score)) != null) {
                object4 = ((Subject)serializable).getImdbRate();
                ((TextView)object6).setText((CharSequence)object4);
            }
            n13 = R$id.ll_download;
            object6 = (ShortTvDownloadView)((BaseViewHolder)object).getViewOrNull(n13);
            n10 = 1;
            if (object6 != null) {
                object3 = m8.e;
                ((ShortTvDownloadView)object6).setPageFrom((String)object3);
                object3 = ((Subject)serializable).getSubjectType();
                Object object7 = SubjectType.SHORT_TV;
                int n15 = object7.getValue();
                if (object3 != null && (n9 = ((Integer)object3).intValue()) == n15) {
                    b.e((View)object6);
                } else {
                    object3 = tr.e.a;
                    n9 = ((e)object3).b() ? 1 : 0;
                    if (n9 != 0) {
                        b.e((View)object6);
                        ((ShortTvDownloadView)object6).setShowPlayType();
                    } else {
                        object6 = shortTvCategoryItemBean.getSubject();
                        if (object6 != null) {
                            object6 = ((Subject)object6).getHasResource();
                            object3 = Boolean.TRUE;
                            n13 = Intrinsics.c(object6, object3) ? 1 : 0;
                        } else {
                            n13 = 0;
                            object6 = null;
                        }
                        if (n13 != 0) {
                            n13 = R$id.ll_download;
                            object3 = object6 = ((BaseViewHolder)object).getViewOrNull(n13);
                            object3 = (ShortTvDownloadView)object6;
                            if (object3 != null) {
                                b.e((View)object3);
                                object6 = shortTvCategoryItemBean.getSubject();
                                if (object6 != null && (object6 = ((Subject)object6).getResourceDetector()) != null) {
                                    object2 = shortTvCategoryItemBean.getSubject();
                                    if (object2 != null) {
                                        object5 = ((Subject)object2).getSubjectId();
                                    }
                                    object7 = object5;
                                    String string2 = ((ResourceDetectors)object6).getResourceId();
                                    object2 = ((ResourceDetectors)object6).getType();
                                    if (object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
                                        n8 = n10;
                                    } else {
                                        n8 = 0;
                                        object2 = null;
                                    }
                                    Boolean bl = n8 != 0;
                                    int n16 = 24;
                                    ShortTvDownloadView.setShowType$default((ShortTvDownloadView)object3, (String)object7, string2, bl, false, 0, n16, null);
                                }
                            }
                        } else {
                            n8 = R$id.ll_download;
                            ((BaseViewHolder)object).setGone(n8, n10 != 0);
                        }
                    }
                }
            }
            if (n11 == 0) {
                n8 = R$id.divider;
                object2 = ((BaseViewHolder)object).getViewOrNull(n8);
                if (object2 != null) {
                    b.e((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                    b.e((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                    n13 = R$drawable.short_tv_bg_category_first_item;
                    ((View)object2).setBackgroundResource(n13);
                }
            } else {
                n8 = R$id.divider;
                object2 = ((BaseViewHolder)object).getViewOrNull(n8);
                if (object2 != null) {
                    b.b((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                    b.b((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                    object6 = this.k();
                    n14 = R$color.short_tv_gray_light_00;
                    n13 = androidx.core.content.b.getColor((Context)object6, n14);
                    ((View)object2).setBackgroundColor(n13);
                }
            }
            if ((object2 = this.g()) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                object2 = ((Iterable)object2).iterator();
                n13 = 0;
                object6 = null;
                while ((n14 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    object5 = object2.next();
                    n9 = n13 + 1;
                    if (n13 < 0) {
                        CollectionsKt.u();
                    }
                    object5 = (ShortTvCategoryItemBean)object5;
                    if (n13 < n11 && (object6 = ((Subject)serializable).getNonAdDelegate()) != null) {
                        ++n12;
                    }
                    n13 = n9;
                }
            }
            n11 = n11 + n10 - n12;
            m8.z((BaseViewHolder)object, n11);
            n8 = R$id.iv_playlist_page_corner;
            object = (CornerTextView)((BaseViewHolder)object).getView(n8);
            object2 = ((Subject)serializable).getCorner();
            serializable = ((Subject)serializable).getSubjectType();
            ((CornerTextView)object).setTextWithType((CharSequence)object2, (Integer)serializable);
        }
    }
}

