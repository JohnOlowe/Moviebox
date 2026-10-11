/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import ak.t;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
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
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class g
extends BaseItemProvider {
    private final String e;
    private final boolean f;

    public g(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        this.e = string2;
        this.f = bl;
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.adapter_play_list_music;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void y(BaseViewHolder object, CategoryItemBean object2) {
        block33: {
            int n8;
            int n9;
            Object object3;
            int n10;
            int n11;
            int n12;
            Serializable serializable;
            block34: {
                block36: {
                    float f9;
                    Object object4;
                    Object object5;
                    Object object6;
                    block35: {
                        Intrinsics.h(object, "helper");
                        Intrinsics.h(object2, "item");
                        serializable = ((CategoryItemBean)object2).getSubject();
                        if (serializable == null) break block33;
                        BaseProviderMultiAdapter baseProviderMultiAdapter = this.g();
                        n12 = 0;
                        if (baseProviderMultiAdapter != null) {
                            n11 = baseProviderMultiAdapter.g0(object2);
                        } else {
                            n11 = 0;
                            baseProviderMultiAdapter = null;
                        }
                        n10 = R$id.tv_title;
                        object3 = (AppCompatTextView)((BaseViewHolder)object).getViewOrNull(n10);
                        if (object3 != null) {
                            object6 = ((Subject)serializable).getTitle();
                            ((TextView)object3).setText((CharSequence)object6);
                        }
                        if ((object3 = (ShapeableImageView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.iv_cover)) != null) {
                            object6 = ej.f.a;
                            object5 = ((View)object3).getContext();
                            Intrinsics.g(object5, "getContext(...)");
                            object6 = ((f$a)object6).m((Context)object5);
                            object5 = ((Subject)serializable).getCover();
                            object4 = "";
                            if (object5 == null || (object5 = ((Cover)object5).getUrl()) == null) {
                                object5 = object4;
                            }
                            object6 = ((f$b)object6).g((String)object5);
                            object5 = ((Subject)serializable).getCover();
                            if (object5 != null && (object5 = ((Cover)object5).getThumbnail()) != null) {
                                object4 = object5;
                            }
                            object6 = ((f$b)object6).l((String)object4);
                            ((f$b)object6).d((ImageView)object3);
                        }
                        if ((object3 = (TextView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.tvRankNum)) != null) {
                            n9 = this.f;
                            if (n9 != 0) {
                                n9 = 0;
                                object6 = null;
                                f9 = 0.0f;
                            } else {
                                n9 = 8;
                                f9 = 1.1E-44f;
                            }
                            ((View)object3).setVisibility(n9);
                            n9 = this.f ? 1 : 0;
                            if (n9 != 0) {
                                n9 = n11 + 1;
                                object5 = String.valueOf(n9);
                                ((TextView)object3).setText((CharSequence)object5);
                                int n13 = 99;
                                if (n9 > n13) {
                                    n9 = 1096810496;
                                    f9 = 14.0f;
                                } else {
                                    n13 = 9;
                                    if (n9 > n13) {
                                        n9 = 1099956224;
                                        f9 = 18.0f;
                                    } else {
                                        n9 = 1101004800;
                                        f9 = 20.0f;
                                    }
                                }
                                ((TextView)object3).setTextSize(f9);
                            }
                        }
                        if ((object3 = (DownloadView)((BaseViewHolder)object).getViewOrNull(n10 = R$id.ll_download)) == null) break block34;
                        object6 = this.e;
                        ((DownloadView)object3).setPageFrom((String)object6);
                        object6 = t.a;
                        n9 = ((t)object6).b() ? 1 : 0;
                        if (n9 == 0) break block35;
                        c.k((View)object3);
                        ((DownloadView)object3).setShowPlayType();
                        break block34;
                    }
                    object3 = ((CategoryItemBean)object2).getSubject();
                    if (object3 != null) {
                        object3 = ((Subject)object3).getHasResource();
                        object6 = Boolean.TRUE;
                        n10 = Intrinsics.c(object3, object6) ? 1 : 0;
                    } else {
                        n10 = 0;
                        object3 = null;
                    }
                    n9 = 1;
                    f9 = Float.MIN_VALUE;
                    if (n10 == 0) break block36;
                    n10 = R$id.ll_download;
                    object5 = object3 = ((BaseViewHolder)object).getViewOrNull(n10);
                    object5 = (DownloadView)object3;
                    if (object5 != null) {
                        c.k((View)object5);
                        object3 = ((CategoryItemBean)object2).getSubject();
                        if (object3 != null && (object3 = ((Subject)object3).getResourceDetector()) != null) {
                            if ((object2 = ((CategoryItemBean)object2).getSubject()) != null) {
                                object2 = ((Subject)object2).getSubjectId();
                            } else {
                                n8 = 0;
                                object2 = null;
                            }
                            object4 = object2;
                            String string2 = ((ResourceDetectors)object3).getResourceId();
                            object2 = ((ResourceDetectors)object3).getType();
                            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n9) {
                                n9 = 0;
                                object6 = null;
                                f9 = 0.0f;
                            }
                            Boolean bl = n9 != 0;
                            int n14 = 24;
                            DownloadView.setShowType$default((DownloadView)object5, (String)object4, string2, bl, false, 0, n14, null);
                        }
                    }
                    break block34;
                }
                n8 = R$id.ll_download;
                ((BaseViewHolder)object).setGone(n8, n9 != 0);
            }
            if (n11 == 0) {
                n8 = R$id.divider;
                object2 = ((BaseViewHolder)object).getViewOrNull(n8);
                if (object2 != null) {
                    c.k((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                    c.k((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                    n10 = R$drawable.bg_category_first_item;
                    ((View)object2).setBackgroundResource(n10);
                }
            } else {
                n8 = R$id.divider;
                object2 = ((BaseViewHolder)object).getViewOrNull(n8);
                if (object2 != null) {
                    c.g((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.bg_gradient)) != null) {
                    c.g((View)object2);
                }
                if ((object2 = ((BaseViewHolder)object).getViewOrNull(n8 = R$id.item_root)) != null) {
                    object3 = this.k();
                    n9 = R$color.bg_01;
                    n10 = b.getColor((Context)object3, n9);
                    ((View)object2).setBackgroundColor(n10);
                }
            }
            if ((object2 = this.g()) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                object2 = ((Iterable)object2).iterator();
                while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    object3 = object2.next();
                    n9 = n12 + 1;
                    if (n12 < 0) {
                        CollectionsKt.u();
                    }
                    object3 = (CategoryItemBean)object3;
                    if (n12 < n11) {
                        ((Subject)serializable).getNonAdDelegate();
                    }
                    n12 = n9;
                }
            }
            n8 = R$id.iv_playlist_page_corner;
            object = (CornerTextView)((BaseViewHolder)object).getView(n8);
            object2 = ((Subject)serializable).getCorner();
            serializable = ((Subject)serializable).getSubjectType();
            ((CornerTextView)object).setTextWithType((CharSequence)object2, (Integer)serializable);
        }
    }
}

