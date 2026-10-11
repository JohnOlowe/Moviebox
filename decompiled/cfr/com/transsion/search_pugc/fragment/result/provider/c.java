/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$plurals;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.k$b;
import com.transsion.baseui.util.q;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseItemProvider
implements t {
    private final /* synthetic */ t e;

    public c(t t8) {
        Intrinsics.h(t8, "reportable");
        this.e = t8;
    }

    public void A(BaseViewHolder baseViewHolder, SearchResultItem searchResultItem) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchResultItem, "item");
        String string2 = searchResultItem.getTopicType();
        String string3 = "UGC_COLLECTION";
        boolean bl = Intrinsics.c(string2, string3);
        if (bl) {
            this.y(baseViewHolder, searchResultItem);
        } else {
            this.z(baseViewHolder, searchResultItem);
        }
    }

    public void a(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.a(uGCVideo, n8);
    }

    public void c(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.c(uGCVideo, n8);
    }

    public void d(SearchResultItem searchResultItem, int n8) {
        Intrinsics.h(searchResultItem, "item");
        this.e.d(searchResultItem, n8);
    }

    public void e(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.e(uGCVideo, n8);
    }

    public int l() {
        return SearchType.UGC_VIDEO.ordinal();
    }

    public int m() {
        return R$layout.provider_result_common;
    }

    public final void y(BaseViewHolder object, SearchResultItem object2) {
        int n8 = 1;
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object2 = ((SearchResultItem)object2).getCollection();
        if (object2 == null) {
            return;
        }
        object3 = ((UGCCollection)object2).getVideos();
        if (object3 != null && (object3 = (UGCVideo)CollectionsKt.k0((List)object3)) != null) {
            int n9;
            Object[] objectArray;
            Object object4;
            Object object5;
            Object object6 = ((UGCVideo)object3).getCategory();
            String string2 = UGCVideoType.EDUCATION.getValue();
            int n10 = Intrinsics.c(object6, string2);
            string2 = ((UGCVideo)object3).getCategory();
            Object[] objectArray2 = UGCVideoType.SHORT_TV.getValue();
            int n11 = Intrinsics.c(string2, objectArray2);
            objectArray2 = f.a;
            Object object7 = this.k();
            objectArray2 = objectArray2.m((Context)object7);
            object7 = ((UGCVideo)object3).getCover();
            Object object8 = "";
            if (object7 == null || (object7 = ((Cover)object7).getUrl()) == null) {
                object7 = object8;
            }
            objectArray2 = objectArray2.g((String)object7);
            object7 = ((UGCVideo)object3).getCover();
            if (object7 != null && (object7 = ((Cover)object7).getThumbnail()) != null) {
                object8 = object7;
            }
            objectArray2 = objectArray2.l((String)object8);
            int n12 = R$id.iv_cover;
            object7 = (ImageView)((BaseViewHolder)object).getView(n12);
            objectArray2.d((ImageView)object7);
            int n13 = R$id.tv_title;
            object7 = ((UGCCollection)object2).getTitle();
            object8 = null;
            if (object7 != null) {
                object5 = this.k();
                object4 = g.h;
                objectArray = this.k();
                object4 = ((g$b)object4).a((Context)objectArray).e();
                object7 = com.transsion.search_pugc.constant.a.d((String)object7, (Context)object5, (String)object4);
            } else {
                n12 = 0;
                object7 = null;
            }
            ((BaseViewHolder)object).setText(n13, (CharSequence)object7);
            objectArray2 = ((UGCCollection)object2).getVideoNum();
            if (objectArray2 != null) {
                n13 = objectArray2.intValue();
                n12 = R$id.tv_view_resource_tag;
                object5 = this.k().getResources();
                n11 = n11 != 0 ? R$plurals.episodes_count_text : R$plurals.videos_count_text;
                object4 = n13;
                objectArray = new Object[n8];
                objectArray[0] = object4;
                string2 = ((Resources)object5).getQuantityString(n11, n13, objectArray);
                ((BaseViewHolder)object).setText(n12, string2);
            }
            n11 = 4;
            if (n10 != 0) {
                n10 = R$id.iv_view_resource_tag;
                ((BaseViewHolder)object).setGone(n10, false);
            } else {
                n10 = R$id.iv_view_resource_tag;
                object6 = (ImageView)((BaseViewHolder)object).getView(n10);
                UGCVideoTypeKt.i((ImageView)object6, (UGCVideo)object3, null, n11, null);
            }
            n10 = R$id.v_corner;
            ((BaseViewHolder)object).setVisible(n10, false);
            object6 = new SpannableStringBuilder();
            object2 = ((UGCCollection)object2).getWatchNum();
            if (object2 != null) {
                object2 = com.transsion.search_pugc.constant.a.l((String)object2);
            } else {
                n9 = 0;
                object2 = null;
            }
            objectArray2 = this.k();
            n12 = R$string.views;
            objectArray2 = objectArray2.getString(n12);
            object7 = new StringBuilder();
            ((StringBuilder)object7).append((String)object2);
            ((StringBuilder)object7).append(" ");
            ((StringBuilder)object7).append((String)objectArray2);
            object2 = ((StringBuilder)object7).toString();
            ((SpannableStringBuilder)object6).append((CharSequence)object2);
            object6 = this.k();
            n13 = UGCVideoTypeKt.g(((UGCVideo)object3).getCategory());
            object6 = ((Context)object6).getString(n13);
            Intrinsics.g(object6, "getString(...)");
            objectArray2 = R$color.white_80;
            object2 = new k$b((String)object6, (Integer)objectArray2);
            objectArray2 = ((UGCVideo)object3).getWatchNum();
            object7 = this.k();
            objectArray2 = j.c((String)objectArray2, (Context)object7);
            n12 = R$color.white_60;
            object7 = n12;
            object6 = new k$b((String)objectArray2, (Integer)object7);
            n13 = 2;
            objectArray2 = new k$b[n13];
            objectArray2[0] = object2;
            objectArray2[n8] = object6;
            object2 = CollectionsKt.q(objectArray2);
            n8 = R$id.tv_info;
            object6 = this.k();
            object2 = q.g((List)object2, (Context)object6, false, n11, null);
            ((BaseViewHolder)object).setText(n8, (CharSequence)object2);
            n9 = R$id.ivInfoIcon;
            object = (ImageView)((BaseViewHolder)object).getView(n9);
            UGCVideoTypeKt.i((ImageView)object, (UGCVideo)object3, null, n11, null);
        }
    }

    public final void z(BaseViewHolder baseViewHolder, SearchResultItem object) {
        int n8;
        Object object2;
        int n9 = 1;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n10 = R$id.ivInfoIcon;
        Object object3 = (AppCompatImageView)baseViewHolder.getView(n10);
        Object object4 = object.getVideo();
        int n11 = 4;
        if (object4 != null) {
            jg.c.k((View)object3);
            UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object4, null, n11, null);
        } else {
            jg.c.g((View)object3);
        }
        object3 = f.a;
        object4 = this.k();
        object3 = ((f$a)object3).m((Context)object4);
        object4 = object.getVideo();
        Object object5 = "";
        if (object4 == null || (object4 = ((UGCVideo)object4).getCover()) == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = object5;
        }
        object3 = ((f$b)object3).g((String)object4);
        object4 = object.getVideo();
        if (object4 != null && (object4 = ((UGCVideo)object4).getCover()) != null && (object4 = ((Cover)object4).getThumbnail()) != null) {
            object5 = object4;
        }
        object3 = ((f$b)object3).l((String)object5);
        int n12 = R$id.iv_cover;
        object4 = (ImageView)baseViewHolder.getView(n12);
        ((f$b)object3).d((ImageView)object4);
        n10 = R$id.tv_title;
        object4 = object.getVideo();
        if (object4 != null && (object4 = ((UGCVideo)object4).getTitle()) != null) {
            object5 = this.k();
            object2 = g.h;
            Context context = this.k();
            object2 = ((g$b)object2).a(context).e();
            object4 = com.transsion.search_pugc.constant.a.d((String)object4, (Context)object5, (String)object2);
        } else {
            n12 = 0;
            object4 = null;
        }
        baseViewHolder.setText(n10, (CharSequence)object4);
        n10 = R$id.tv_view_resource_tag;
        object4 = object.getVideo();
        if (object4 != null && (object4 = ((UGCVideo)object4).getDuration()) != null) {
            long l8 = (Long)object4;
            object4 = com.transsion.search_pugc.constant.a.j(l8);
        } else {
            n12 = 0;
            object4 = null;
        }
        baseViewHolder.setText(n10, (CharSequence)object4);
        n10 = R$id.iv_view_resource_tag;
        object3 = (AppCompatImageView)baseViewHolder.getView(n10);
        object4 = object.getVideo();
        if (object4 != null) {
            n12 = ((UGCVideo)object4).isVerticalImmStyle() ? 1 : 0;
        } else {
            n12 = 0;
            object4 = null;
        }
        if (n12 != 0) {
            n12 = 0;
            object4 = null;
        } else {
            n12 = 8;
        }
        ((View)object3).setVisibility(n12);
        n12 = R$drawable.ic_tag_ugc_shorts_search;
        ((AppCompatImageView)object3).setImageResource(n12);
        n10 = R$id.v_corner;
        object4 = object.getVideo();
        if (object4 != null) {
            object4 = ((UGCVideo)object4).getCorner();
        } else {
            n12 = 0;
            object4 = null;
        }
        if (object4 != null && (n12 = object4.length()) != 0) {
            n12 = 0;
            object4 = null;
        } else {
            n12 = n9;
        }
        baseViewHolder.setVisible(n10, (n12 ^= n9) != 0);
        n10 = R$id.tv_view_resource_corner;
        object4 = object.getVideo();
        if (object4 != null) {
            object4 = ((UGCVideo)object4).getCorner();
        } else {
            n12 = 0;
            object4 = null;
        }
        baseViewHolder.setText(n10, (CharSequence)object4);
        object3 = new SpannableStringBuilder();
        object4 = object.getVideo();
        if (object4 != null && (object4 = ((UGCVideo)object4).getWatchNum()) != null) {
            object4 = com.transsion.search_pugc.constant.a.l((String)object4);
        } else {
            n12 = 0;
            object4 = null;
        }
        object5 = this.k();
        int n13 = R$string.views;
        object5 = ((Context)object5).getString(n13);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object4);
        ((StringBuilder)object2).append(" ");
        ((StringBuilder)object2).append((String)object5);
        object4 = ((StringBuilder)object2).toString();
        ((SpannableStringBuilder)object3).append((CharSequence)object4);
        object4 = this.k();
        object5 = object.getVideo();
        if (object5 != null) {
            object5 = ((UGCVideo)object5).getCategory();
        } else {
            n8 = 0;
            object5 = null;
        }
        n8 = UGCVideoTypeKt.g((String)object5);
        object4 = ((Context)object4).getString(n8);
        Intrinsics.g(object4, "getString(...)");
        n8 = R$color.white_80;
        object5 = n8;
        object3 = new k$b((String)object4, (Integer)object5);
        object = object.getVideo();
        object = object != null ? object.getWatchNum() : null;
        object5 = this.k();
        object = j.c((String)object, (Context)object5);
        object5 = R$color.white_60;
        object4 = new k$b((String)object, (Integer)object5);
        object = new k$b[2];
        object[0] = object3;
        object[n9] = object4;
        object = CollectionsKt.q(object);
        n9 = R$id.tv_info;
        object3 = this.k();
        object = q.g((List)object, (Context)object3, false, n11, null);
        baseViewHolder.setText(n9, (CharSequence)object);
    }
}

