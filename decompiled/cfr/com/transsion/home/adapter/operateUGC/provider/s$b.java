/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baseui.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.q;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.s$a;
import com.transsion.home.adapter.operateUGC.provider.t;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import dk.a;
import ej.f;
import ej.f$b;
import hl.d;
import hl.d$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ov.c;

public final class s$b
extends BaseQuickAdapter {
    public static final int I = 8;
    private final OperateItem F;
    private final int G;
    private final int H;

    public s$b(int n8, OperateItem operateItem, int n9) {
        Intrinsics.h(operateItem, "operateItem");
        super(n8, null, 2, null);
        this.F = operateItem;
        this.G = n9;
        n8 = y.e();
        int n10 = a.b(68);
        this.H = n8 -= n10;
    }

    public /* synthetic */ s$b(int n8, OperateItem operateItem, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_provider_ranklist;
        }
        this(n8, operateItem, n9);
    }

    public static /* synthetic */ void B1(UGCContent uGCContent, s$b s$b, s$a s$a, int n8, View view) {
        s$b.D1(uGCContent, s$b, s$a, n8, view);
    }

    private static final void D1(UGCContent uGCContent, s$b s$b, s$a s$a, int n8, View object) {
        object = s$b.G;
        String string2 = s$b.F.getOpId();
        c.e(uGCContent, (Integer)object, string2);
        s$b.G1(s$a, n8);
    }

    private final View E1(Context object, UGCContent object2, ViewGroup view) {
        Object object3 = LayoutInflater.from((Context)object);
        int n8 = R$layout.item_ugc_music_rank;
        int n9 = 0;
        Object object4 = null;
        view = ((LayoutInflater)object3).inflate(n8, (ViewGroup)view, false);
        if ((object2 = ((UGCContent)object2).getVideo()) == null) {
            Intrinsics.e(view);
            return view;
        }
        int n10 = R$id.home_ugc_music_rank_image;
        object3 = view.findViewById(n10);
        Intrinsics.g(object3, "findViewById(...)");
        object3 = (ShapeableImageView)object3;
        Object object5 = f.a.m((Context)object);
        object4 = ((UGCVideo)object2).getCover();
        if (object4 == null || (object4 = ((Cover)object4).getUrl()) == null) {
            object4 = "";
        }
        object5 = ((f$b)object5).g((String)object4);
        n9 = this.H;
        ((f$b)object5).m(n9).d((ImageView)object3);
        n10 = R$id.home_ugc_music_rank_corner;
        object3 = (TextView)view.findViewById(n10);
        object5 = ((UGCVideo)object2).getCorner();
        ((TextView)object3).setText((CharSequence)object5);
        n10 = R$id.home_ugc_music_rank_type_icon;
        object3 = (ImageView)view.findViewById(n10);
        Intrinsics.e(object3);
        n8 = 4;
        n9 = 0;
        object4 = null;
        UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object2, null, n8, null);
        n10 = R$id.home_ugc_music_rank_time_text;
        object3 = (TextView)view.findViewById(n10);
        object5 = ((UGCVideo)object2).getDuration();
        if (object5 != null) {
            long l8 = (Long)object5;
            n8 = (int)l8;
            object4 = n8;
        }
        object5 = TimeUtilKt.a((Integer)object4);
        ((TextView)object3).setText((CharSequence)object5);
        n10 = R$id.home_ugc_music_rank_title;
        object3 = (TextView)view.findViewById(n10);
        object5 = ((UGCVideo)object2).getTitle();
        ((TextView)object3).setText((CharSequence)object5);
        n10 = ((UGCVideo)object2).isVerticalImmStyle() ? 1 : 0;
        if (n10 != 0) {
            object3 = Utils.a();
            n8 = R$string.ugc_video_shorts;
            object3 = ((Context)object3).getString(n8);
            object2 = j.c(((UGCVideo)object2).getWatchNum(), (Context)object);
            object5 = "special_#shorts_icon";
            object2 = CollectionsKt.q(object5, object3, object2);
        } else {
            object3 = j.c(((UGCVideo)object2).getWatchNum(), (Context)object);
            n8 = this.G;
            object4 = HomeTabId.UGC_Trending;
            n9 = ((HomeTabId)((Object)object4)).getValue();
            long l9 = 0L;
            if (n8 == n9) {
                if ((object2 = ((UGCVideo)object2).getPublishTime()) != null) {
                    l9 = (Long)object2;
                }
                object2 = TimeUtilKt.j(l9);
            } else {
                if ((object2 = ((UGCVideo)object2).getPublishTime()) != null) {
                    l9 = (Long)object2;
                }
                object2 = TimeUtilKt.i(l9);
            }
            object2 = CollectionsKt.q(object3, object2);
        }
        n10 = R$id.home_ugc_music_rank_subtitle;
        object3 = (TextView)view.findViewById(n10);
        object = q.e((List)object2, (Context)object);
        ((TextView)object3).setText((CharSequence)object);
        Intrinsics.e(view);
        return view;
    }

    private final void F1(s$a object, int n8) {
        UGCVideo uGCVideo;
        if ((object = (UGCContent)CollectionsKt.l0(((s$a)object).a(), n8)) != null && (uGCVideo = ((UGCContent)object).getVideo()) != null) {
            d$a d$a = d.c;
            int n9 = this.G;
            OperateItem operateItem = this.F;
            int n10 = 16;
            d$a.e(d$a, n9, n8, operateItem, uGCVideo, null, n10, null);
        }
    }

    private final void G1(s$a s$a, int n8) {
        UGCVideo uGCVideo = ((UGCContent)s$a.a().get(n8)).getVideo();
        d$a d$a = d.c;
        int n9 = this.G;
        OperateItem operateItem = this.F;
        d$a.g(d$a, n9, n8, operateItem, uGCVideo, null, 16, null);
    }

    protected void C1(BaseViewHolder object, s$a s$a) {
        boolean bl;
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(s$a, "item");
        int n9 = R$id.sub_operation_rankinglist_root;
        object = (LinearLayout)((BaseViewHolder)object).getView(n9);
        ((ViewGroup)object).removeAllViews();
        Object object2 = ((View)object).getLayoutParams();
        Intrinsics.f(object2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        object2 = (ViewGroup.MarginLayoutParams)object2;
        ((ViewGroup.MarginLayoutParams)object2).width = n8 = this.H;
        ((ViewGroup.MarginLayoutParams)object2).rightMargin = n8 = a.b(8);
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        n9 = 0;
        ((View)object).setBackground(null);
        object2 = ((Iterable)s$a.a()).iterator();
        n8 = 0;
        while (bl = object2.hasNext()) {
            Object object3 = object2.next();
            int n10 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object3 = (UGCContent)object3;
            Object object4 = this.getContext();
            object4 = this.E1((Context)object4, (UGCContent)object3, (ViewGroup)object);
            ((ViewGroup)object).addView((View)object4);
            t t8 = new t((UGCContent)object3, this, s$a, n8);
            ((View)object4).setOnClickListener(t8);
            this.F1(s$a, n8);
            n8 = n10;
        }
    }
}

