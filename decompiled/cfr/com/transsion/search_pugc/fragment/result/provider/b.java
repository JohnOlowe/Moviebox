/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class b
extends BaseItemProvider {
    private final boolean e;
    private final int f;

    public b() {
        this(false, 1, null);
    }

    public b(boolean bl) {
        int n8;
        this.e = bl;
        this.f = n8 = ResultCollectItemWrapper$Type.DATA.ordinal();
    }

    public /* synthetic */ b(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public int l() {
        return this.f;
    }

    public int m() {
        return R$layout.item_search_collection;
    }

    public void y(BaseViewHolder object, ResultCollectItemWrapper object2) {
        Object object3;
        Object object4;
        int n8;
        Object object5;
        block24: {
            Object object6;
            int n9;
            block21: {
                block23: {
                    block22: {
                        Intrinsics.h(object, "helper");
                        object5 = "item";
                        Intrinsics.h(object2, (String)object5);
                        n8 = R$id.v_corner;
                        object4 = ((ResultCollectItemWrapper)object2).a();
                        object3 = null;
                        if (object4 != null) {
                            object4 = ((UGCVideo)object4).getCorner();
                        } else {
                            n9 = 0;
                            object4 = null;
                        }
                        int n10 = 1;
                        if (object4 != null && (n9 = object4.length()) != 0) {
                            n9 = 0;
                            object4 = null;
                        } else {
                            n9 = n10;
                        }
                        ((BaseViewHolder)object).setVisible(n8, (n9 ^= n10) != 0);
                        n8 = R$id.tv_view_resource_corner;
                        object4 = ((ResultCollectItemWrapper)object2).a();
                        if (object4 != null) {
                            object4 = ((UGCVideo)object4).getCorner();
                        } else {
                            n9 = 0;
                            object4 = null;
                        }
                        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
                        n8 = R$id.tv_view_resource_tag;
                        object4 = ((ResultCollectItemWrapper)object2).a();
                        if (object4 != null && (object4 = ((UGCVideo)object4).getDuration()) != null) {
                            long l8 = (Long)object4;
                            object4 = com.transsion.search_pugc.constant.a.j(l8);
                        } else {
                            n9 = 0;
                            object4 = null;
                        }
                        ((BaseViewHolder)object).setText(n8, (CharSequence)object4);
                        object5 = ((ResultCollectItemWrapper)object2).a();
                        if (object5 != null) {
                            n9 = R$id.iv_view_resource_tag;
                            object4 = (ImageView)((BaseViewHolder)object).getView(n9);
                            int n11 = 4;
                            UGCVideoTypeKt.i((ImageView)object4, (UGCVideo)object5, null, n11, null);
                        } else {
                            n8 = R$id.iv_view_resource_tag;
                            n9 = UGCVideoTypeKt.e(null);
                            ((BaseViewHolder)object).setImageResource(n8, n9);
                        }
                        n8 = R$id.tv_title;
                        object5 = (TextView)((BaseViewHolder)object).getView(n8);
                        n9 = this.e ? 1 : 0;
                        object6 = "getContext(...)";
                        if (n9 == 0) break block21;
                        ((TextView)object5).setLines(n10);
                        object4 = ((ResultCollectItemWrapper)object2).a();
                        if (object4 == null || (object4 = ((UGCVideo)object4).getEpTitle()) == null) break block22;
                        n10 = StringsKt.q0((CharSequence)object4) ? 1 : 0;
                        if (n10 != 0) {
                            n9 = 0;
                            object4 = null;
                        }
                        if (object4 != null) break block23;
                    }
                    if ((object4 = ((ResultCollectItemWrapper)object2).a()) != null) {
                        object4 = ((UGCVideo)object4).getTitle();
                    } else {
                        n9 = 0;
                        object4 = null;
                    }
                }
                if (object4 != null) {
                    object3 = ((View)object5).getContext();
                    Intrinsics.g(object3, (String)object6);
                    Object object7 = g.h;
                    object6 = ((View)object5).getContext();
                    object7 = ((g$b)object7).a((Context)object6).e();
                    object3 = com.transsion.search_pugc.constant.a.d((String)object4, (Context)object3, (String)object7);
                }
                break block24;
            }
            n9 = 2;
            ((TextView)object5).setLines(n9);
            object4 = ((ResultCollectItemWrapper)object2).a();
            if (object4 != null && (object4 = ((UGCVideo)object4).getTitle()) != null) {
                object3 = ((View)object5).getContext();
                Intrinsics.g(object3, (String)object6);
                Object object8 = g.h;
                object6 = ((View)object5).getContext();
                object8 = ((g$b)object8).a((Context)object6).e();
                object3 = com.transsion.search_pugc.constant.a.d((String)object4, (Context)object3, (String)object8);
            }
        }
        ((TextView)object5).setText((CharSequence)object3);
        object5 = ej.f.a;
        object4 = this.k();
        object5 = ((f$a)object5).m((Context)object4);
        object4 = ((ResultCollectItemWrapper)object2).a();
        object3 = "";
        if (object4 == null || (object4 = ((UGCVideo)object4).getCover()) == null || (object4 = ((Cover)object4).getThumbnail()) == null) {
            object4 = object3;
        }
        object5 = ((f$b)object5).l((String)object4);
        if ((object2 = ((ResultCollectItemWrapper)object2).a()) != null && (object2 = ((UGCVideo)object2).getCover()) != null && (object2 = ((Cover)object2).getUrl()) != null) {
            object3 = object2;
        }
        object2 = ((f$b)object5).g((String)object3);
        n8 = R$id.iv_cover;
        object = (ImageView)((BaseViewHolder)object).getView(n8);
        ((f$b)object2).d((ImageView)object);
    }
}

