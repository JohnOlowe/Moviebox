/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import ak.t;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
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
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Locale;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class k
extends BaseItemProvider {
    private boolean e;

    private final void A(BaseViewHolder object, int n8) {
        int n9 = R$id.iv_tag;
        Object object2 = (AppCompatImageView)((BaseViewHolder)object).getViewOrNull(n9);
        if (object2 != null) {
            int n10 = this.e;
            if (n10 != 0) {
                c.k((View)object2);
                n10 = 1;
                float f9 = Float.MIN_VALUE;
                if (n8 != n10) {
                    int n11 = 2;
                    if (n8 != n11) {
                        n11 = 3;
                        if (n8 != n11) {
                            String string2;
                            n11 = R$mipmap.ic_rank_defalut;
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
                                c.k((View)object);
                                c.k((View)object);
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
                            n8 = R$mipmap.ic_rank_03;
                            ((AppCompatImageView)object2).setImageResource(n8);
                            n8 = R$id.tv_rank;
                            object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                            if (object != null) {
                                c.g((View)object);
                            }
                        }
                    } else {
                        n8 = R$mipmap.ic_rank_02;
                        ((AppCompatImageView)object2).setImageResource(n8);
                        n8 = R$id.tv_rank;
                        object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                        if (object != null) {
                            c.g((View)object);
                        }
                    }
                } else {
                    n8 = R$mipmap.ic_rank_01;
                    ((AppCompatImageView)object2).setImageResource(n8);
                    n8 = R$id.tv_rank;
                    object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8);
                    if (object != null) {
                        c.g((View)object);
                    }
                }
            } else {
                n8 = R$id.tv_rank;
                if ((object = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n8)) != null) {
                    c.g((View)object);
                }
                c.g((View)object2);
            }
        }
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.adapter_play_list;
    }

    public void y(BaseViewHolder object, Subject serializable) {
        int n8;
        int n9;
        int n10;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        int n11;
        Intrinsics.h(object, "helper");
        Intrinsics.h(serializable, "item");
        Object object7 = this.g();
        int n12 = 0;
        if (object7 != null) {
            n11 = ((BaseQuickAdapter)object7).g0(serializable);
        } else {
            n11 = 0;
            object7 = null;
        }
        int n13 = R$id.tv_title;
        View view = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13);
        if (view != null) {
            object6 = serializable.getTitle();
            ((TextView)view).setText((CharSequence)object6);
        }
        if ((view = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n13 = R$id.iv_cover)) != null) {
            object6 = f.a;
            object5 = view.getContext();
            object4 = "getContext(...)";
            Intrinsics.g(object5, (String)object4);
            object6 = ((f$a)object6).m((Context)object5);
            object5 = serializable.getCover();
            object3 = "";
            if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                object5 = object3;
            }
            object6 = ((f$b)object6).g((String)object5);
            object5 = h.a;
            object2 = view.getContext();
            Intrinsics.g(object2, (String)object4);
            n10 = ((h)object5).e((Context)object2);
            object6 = ((f$b)object6).m(n10);
            n10 = view.getHeight();
            object6 = ((f$b)object6).c(n10);
            object5 = serializable.getCover();
            if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                object3 = object5;
            }
            object6 = ((f$b)object6).l((String)object3);
            ((f$b)object6).d((ImageView)view);
        }
        if ((view = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13 = R$id.tv_desc)) != null) {
            object6 = serializable.getDescription();
            ((TextView)view).setText((CharSequence)object6);
        }
        if ((view = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n13 = R$id.tv_score)) != null) {
            object6 = serializable.getImdbRate();
            ((TextView)view).setText((CharSequence)object6);
        }
        n13 = R$id.ll_download;
        view = ((BaseViewHolder)object).getViewOrNull(n13);
        object6 = view;
        object6 = (DownloadView)view;
        n13 = 1;
        if (object6 != null) {
            object5 = serializable.getSubjectType();
            object4 = SubjectType.SHORT_TV;
            n9 = ((SubjectType)((Object)object4)).getValue();
            if (object5 != null && (n10 = ((Integer)object5).intValue()) == n9) {
                c.k((View)object6);
            } else {
                object5 = t.a;
                n10 = ((t)object5).b() ? 1 : 0;
                if (n10 != 0) {
                    c.k((View)object6);
                    ((DownloadView)object6).setShowPlayType();
                } else {
                    object5 = serializable.getHasResource();
                    n10 = Intrinsics.c(object5, object4 = Boolean.TRUE) ? 1 : 0;
                    if (n10 != 0) {
                        c.k((View)object6);
                        object5 = serializable.getResourceDetector();
                        if (object5 != null) {
                            object4 = serializable.getSubjectId();
                            object3 = ((ResourceDetectors)object5).getResourceId();
                            if ((object5 = ((ResourceDetectors)object5).getType()) != null && (n10 = ((Integer)object5).intValue()) == n13) {
                                n10 = n13;
                            } else {
                                n10 = 0;
                                object5 = null;
                            }
                            object2 = n10 != 0;
                            int n14 = 24;
                            object5 = object4;
                            object4 = object3;
                            object3 = object2;
                            object2 = null;
                            DownloadView.setShowType$default(object6, (String)object5, (String)object4, (Boolean)object3, false, 0, n14, null);
                        }
                    } else {
                        n8 = R$id.ll_download;
                        ((BaseViewHolder)object).setGone(n8, n13 != 0);
                    }
                }
            }
        }
        if (n11 == 0) {
            n8 = R$id.divider;
            object6 = ((BaseViewHolder)object).getViewOrNull(n8);
            if (object6 != null) {
                c.k((View)object6);
            }
            if ((object6 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                c.k((View)object6);
            }
            if ((object6 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                n10 = R$drawable.bg_category_first_item;
                ((View)object6).setBackgroundResource(n10);
            }
        } else {
            n8 = R$id.divider;
            object6 = ((BaseViewHolder)object).getViewOrNull(n8);
            if (object6 != null) {
                c.g((View)object6);
            }
            if ((object6 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                c.g((View)object6);
            }
            if ((object6 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                object5 = this.k();
                n9 = R$color.bg_01;
                n10 = b.getColor((Context)object5, n9);
                ((View)object6).setBackgroundColor(n10);
            }
        }
        if ((object6 = this.g()) != null && (object6 = ((BaseQuickAdapter)object6).getData()) != null) {
            object6 = ((Iterable)object6).iterator();
            n10 = 0;
            object5 = null;
            while ((n9 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
                object4 = object6.next();
                int n15 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                object4 = (Subject)object4;
                if (n10 < n11 && (object5 = ((Subject)object4).getNonAdDelegate()) != null) {
                    ++n12;
                }
                n10 = n15;
            }
        }
        n11 = n11 + n13 - n12;
        this.A((BaseViewHolder)object, n11);
        n11 = R$id.iv_playlist_page_corner;
        object = (CornerTextView)((BaseViewHolder)object).getView(n11);
        object7 = serializable.getCorner();
        serializable = serializable.getSubjectType();
        ((CornerTextView)object).setTextWithType((CharSequence)object7, (Integer)serializable);
    }

    public final void z(boolean bl) {
        this.e = bl;
    }
}

