/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$mipmap;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$SportLiveViewHolder;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter$a;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.TeamInfo;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.Image;
import ej.f;
import ej.f$a;
import ej.f$b;
import il.b;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class SportLiveAdapter
extends BaseQuickAdapter {
    public static final SportLiveAdapter$a L;
    public static final int M = 0;
    public static final String N = "MatchNotStart";
    public static final String O = "MatchIng";
    public static final String P = "MatchEnded";
    private final OperateItem F;
    private final int G;
    private final boolean H;
    private final int I;
    private final int J;
    private final int K;

    static {
        SportLiveAdapter$a sportLiveAdapter$a;
        L = sportLiveAdapter$a = new SportLiveAdapter$a(null);
        M = 8;
    }

    public SportLiveAdapter(int n8, OperateItem operateItem, int n9, boolean bl) {
        Intrinsics.h(operateItem, "operateItem");
        int n10 = 2;
        super(n8, null, n10, null);
        this.F = operateItem;
        this.G = n9;
        this.H = bl;
        float f9 = 30.0f;
        this.K = n8 = a0.a(f9);
        if (bl) {
            n10 = 3;
        }
        n8 = y.e();
        int n11 = y.c();
        n8 = a0.b(RangesKt.i(n8, n11)) + -12;
        n11 = n10 * 8;
        f9 = (float)(n8 - n11 + -24) * 1.0f;
        float f10 = n10;
        this.I = n8 = a0.a(f9 / f10);
        this.J = n8 = (int)((double)n8 * 0.56);
    }

    public /* synthetic */ SportLiveAdapter(int n8, OperateItem operateItem, int n9, boolean bl, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 1) != 0) {
            n8 = R$layout.item_main_operation_sport_live;
        }
        this(n8, operateItem, n9, bl);
    }

    private final void G1(LiveListItem object, OperateItem object2, int n8) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "browse_sport_live_item";
        hashMap.put("event_type", string2);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", object3);
        n8 = this.G;
        object3 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, object3);
        b.a((OperateItem)object2, hashMap);
        object2 = ((LiveListItem)object).getMatchId();
        object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        string3 = "match_id";
        hashMap.put(string3, object2);
        object2 = ((LiveListItem)object).getStatus();
        if (object2 == null) {
            object2 = object3;
        }
        string3 = "match_status";
        hashMap.put(string3, object2);
        object = ((LiveListItem)object).getOps();
        if (object != null) {
            object3 = object;
        }
        hashMap.put("ops", object3);
        object = a.a;
        object2 = SubTabFragment.u;
        n8 = this.G;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((a)object).a((String)object2, hashMap);
    }

    protected void B1(SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder, LiveListItem liveListItem) {
        int n8;
        Object object;
        Object object2;
        Intrinsics.h(sportLiveAdapter$SportLiveViewHolder, "holder");
        Intrinsics.h(liveListItem, "item");
        int n9 = sportLiveAdapter$SportLiveViewHolder.getBindingAdapterPosition();
        n9 = this.getItemViewType(n9);
        this.z(sportLiveAdapter$SportLiveViewHolder, n9);
        n9 = R$id.main_op_sport_live_image;
        Object object3 = (ShapeableImageView)sportLiveAdapter$SportLiveViewHolder.getViewOrNull(n9);
        Object object4 = "";
        if (object3 != null) {
            object2 = f.a;
            object = ((View)object3).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            object2 = ((f$a)object2).m((Context)object);
            object = liveListItem.getImage();
            if (object == null || (object = ((Image)object).getUrl()) == null) {
                object = object4;
            }
            object2 = ((f$b)object2).g((String)object);
            n8 = this.I;
            object2 = ((f$b)object2).m(n8);
            n8 = this.J;
            object2 = ((f$b)object2).c(n8);
            object = liveListItem.getImage();
            if (object == null || (object = ((Image)object).getThumbnail()) == null) {
                object = object4;
            }
            object2 = ((f$b)object2).l((String)object);
            ((f$b)object2).d((ImageView)object3);
        }
        sportLiveAdapter$SportLiveViewHolder.j(liveListItem);
        object3 = f.a;
        object2 = this.getContext();
        object2 = ((f$a)object3).m((Context)object2);
        object = liveListItem.getTeam1();
        if (object == null || (object = ((TeamInfo)object).getAvatar()) == null) {
            object = object4;
        }
        object2 = ((f$b)object2).g((String)object);
        n8 = R$mipmap.ic_op_live_default;
        object2 = ((f$b)object2).i(n8);
        n8 = this.K;
        object2 = ((f$b)object2).m(n8);
        n8 = this.K;
        object2 = ((f$b)object2).c(n8);
        n8 = R$id.main_op_sport_live_team1_image;
        object = (ImageView)sportLiveAdapter$SportLiveViewHolder.getView(n8);
        ((f$b)object2).d((ImageView)object);
        object2 = this.getContext();
        object3 = ((f$a)object3).m((Context)object2);
        object2 = liveListItem.getTeam2();
        if (object2 != null && (object2 = ((TeamInfo)object2).getAvatar()) != null) {
            object4 = object2;
        }
        object3 = ((f$b)object3).g((String)object4);
        int n10 = R$mipmap.ic_op_live_default;
        object3 = ((f$b)object3).i(n10);
        n10 = this.K;
        object3 = ((f$b)object3).m(n10);
        n10 = this.K;
        object3 = ((f$b)object3).c(n10);
        n10 = R$id.main_op_sport_live_team2_image;
        object4 = (ImageView)sportLiveAdapter$SportLiveViewHolder.getView(n10);
        ((f$b)object3).d((ImageView)object4);
        n9 = R$id.main_op_sport_live_team1;
        object4 = liveListItem.getTeam1();
        object2 = null;
        if (object4 != null) {
            object4 = ((TeamInfo)object4).getName();
        } else {
            n10 = 0;
            object4 = null;
        }
        sportLiveAdapter$SportLiveViewHolder.setText(n9, (CharSequence)object4);
        n9 = R$id.main_op_sport_live_team2;
        object4 = liveListItem.getTeam2();
        if (object4 != null) {
            object2 = ((TeamInfo)object4).getName();
        }
        sportLiveAdapter$SportLiveViewHolder.setText(n9, (CharSequence)object2);
        object3 = this.F;
        int n11 = sportLiveAdapter$SportLiveViewHolder.getBindingAdapterPosition();
        this.G1(liveListItem, (OperateItem)object3, n11);
    }

    public SportLiveAdapter$SportLiveViewHolder C1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(((View)object).getContext());
        int n9 = R$layout.item_main_operation_sport_live;
        object = ((LayoutInflater)object2).inflate(n9, (ViewGroup)object, false);
        object2 = "inflate(...)";
        Intrinsics.g(object, (String)object2);
        SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder = new SportLiveAdapter$SportLiveViewHolder((View)object);
        int n10 = R$id.main_op_sport_live_image;
        object = (ShapeableImageView)sportLiveAdapter$SportLiveViewHolder.getViewOrNull(n10);
        if (object != null) {
            int n11;
            object2 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n9 = this.I;
            object = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object).height = n11 = this.J;
        }
        return sportLiveAdapter$SportLiveViewHolder;
    }

    public void D1(SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder) {
        Intrinsics.h(sportLiveAdapter$SportLiveViewHolder, "holder");
        super.B0(sportLiveAdapter$SportLiveViewHolder);
        sportLiveAdapter$SportLiveViewHolder.i();
    }

    public void E1(SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder) {
        Intrinsics.h(sportLiveAdapter$SportLiveViewHolder, "holder");
        super.onViewDetachedFromWindow(sportLiveAdapter$SportLiveViewHolder);
        sportLiveAdapter$SportLiveViewHolder.h();
    }

    public void F1(SportLiveAdapter$SportLiveViewHolder sportLiveAdapter$SportLiveViewHolder) {
        Intrinsics.h(sportLiveAdapter$SportLiveViewHolder, "holder");
        super.onViewRecycled(sportLiveAdapter$SportLiveViewHolder);
        sportLiveAdapter$SportLiveViewHolder.h();
    }
}

