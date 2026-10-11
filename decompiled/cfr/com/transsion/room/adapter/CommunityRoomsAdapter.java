/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import ak.k;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import bq.v;
import bq.w;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$drawable;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.adapter.CommunityRoomsAdapter$RecommendRoomsItemVH;
import com.transsion.room.adapter.CommunityRoomsAdapter$convert$1;
import com.transsion.room.api.RoomsViewType;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oh.h;

public final class CommunityRoomsAdapter
extends BaseQuickAdapter {
    private final int F;
    private RoomsViewType G;
    private boolean H;
    private Integer I;
    private w J;
    private boolean K;

    public CommunityRoomsAdapter() {
        RoomsViewType roomsViewType;
        int n8 = R$layout.item_recommend_rooms;
        super(n8, null, 2, null);
        this.F = n8 = a0.a(64.0f);
        this.G = roomsViewType = RoomsViewType.TYPE_ROOM_HOME;
    }

    private final int D1(Context context) {
        int n8 = h.a.e(context);
        int n9 = a.a(11.5f);
        int n10 = a.b(12);
        n9 *= 4;
        return (n8 - (n9 += (n10 *= 2))) / 5;
    }

    private final void G1(CommunityRoomsAdapter$RecommendRoomsItemVH object, boolean bl) {
        object = ((CommunityRoomsAdapter$RecommendRoomsItemVH)object).f().h;
        RoomJoinStatus roomJoinStatus = bl ? RoomJoinStatus.JOINED : RoomJoinStatus.JOIN;
        ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
    }

    private final void H1(CommunityRoomsAdapter$RecommendRoomsItemVH object, RoomItem object2, long l8) {
        long l9;
        long l10;
        long l11;
        long l12;
        Object object3 = this.G;
        Object[] objectArray = RoomsViewType.TYPE_ROOM_HOME;
        if (object3 != objectArray && (l12 = (l11 = (l10 = (object3 = ((RoomItem)object2).getNewPostCount()) != null ? (Long)object3 : l9) - (l9 = 0L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) > 0) {
            l10 = 99;
            long l13 = l8 - l10;
            long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            object2 = l14 > 0 ? "99+" : String.valueOf(l8);
            AppCompatTextView appCompatTextView = ((CommunityRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            Application application = Utils.a();
            l12 = R$string.x_new;
            int n8 = 1;
            objectArray = new Object[n8];
            objectArray[0] = object2;
            object2 = application.getString((int)l12, objectArray);
            appCompatTextView.setText((CharSequence)object2);
            object = ((CommunityRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            Object object4 = ((RoomItem)object2).getUserCount();
            if (object4 != null) {
                object2 = ((RoomItem)object2).getUserCount();
                Intrinsics.e(object2);
                long l15 = (Long)object2;
                object2 = k.d(l15);
            } else {
                object2 = "0";
            }
            object4 = ((CommunityRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            ((TextView)object4).setText((CharSequence)object2);
            object = ((CommunityRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            int n9 = R$drawable.ic_room_home_member;
            ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(n9, 0, 0, 0);
        }
    }

    protected void B1(CommunityRoomsAdapter$RecommendRoomsItemVH communityRoomsAdapter$RecommendRoomsItemVH, RoomItem object) {
        boolean bl;
        Intrinsics.h(communityRoomsAdapter$RecommendRoomsItemVH, "holder");
        Intrinsics.h(object, "item");
        Object object2 = communityRoomsAdapter$RecommendRoomsItemVH.f().b().getLayoutParams();
        Object object3 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(object2, (String)object3);
        object2 = (ViewGroup.MarginLayoutParams)object2;
        int n8 = this.H;
        if (n8 != 0) {
            n8 = -1;
        } else {
            object3 = this.I;
            Intrinsics.e(object3);
            n8 = (Integer)object3;
        }
        ((ViewGroup.MarginLayoutParams)object2).width = n8;
        object3 = communityRoomsAdapter$RecommendRoomsItemVH.f().b();
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        boolean bl2 = ((RoomItem)object).getBuiltIn();
        if (bl2) {
            object3 = o0.a(y0.b());
            bl2 = false;
            object2 = null;
            CommunityRoomsAdapter$convert$1 communityRoomsAdapter$convert$1 = new CommunityRoomsAdapter$convert$1((RoomItem)object, communityRoomsAdapter$RecommendRoomsItemVH, null);
            int n9 = 3;
            Object var9_9 = null;
            i.d((n0)object3, null, null, communityRoomsAdapter$convert$1, n9, null);
        } else {
            object2 = ((RoomItem)object).getAvatar();
            if (object2 != null) {
                object3 = f.a;
                Object object4 = this.getContext();
                object2 = ((f$a)object3).m((Context)object4).g((String)object2);
                n8 = this.F;
                object2 = ((f$b)object2).m(n8);
                n8 = this.F;
                object2 = ((f$b)object2).c(n8);
                object3 = communityRoomsAdapter$RecommendRoomsItemVH.f().c;
                object4 = "ivCover";
                Intrinsics.g(object3, (String)object4);
                ((f$b)object2).d((ImageView)object3);
            }
        }
        object2 = communityRoomsAdapter$RecommendRoomsItemVH.f().g;
        object3 = ((RoomItem)object).getName();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ((RoomItem)object).getNewPostCount();
        long l8 = object2 != null ? (Long)object2 : 0L;
        this.H1(communityRoomsAdapter$RecommendRoomsItemVH, (RoomItem)object, l8);
        object2 = ((RoomItem)object).getTags();
        if (object2 != null && !(bl2 = object2.isEmpty()) && (object2 = ((RoomItem)object).getTags()) != null && (object2 = (String)CollectionsKt.k0((List)object2)) != null) {
            object3 = communityRoomsAdapter$RecommendRoomsItemVH.f().f;
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object = ((RoomItem)object).getHasJoin()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        this.G1(communityRoomsAdapter$RecommendRoomsItemVH, bl);
    }

    protected void C1(CommunityRoomsAdapter$RecommendRoomsItemVH communityRoomsAdapter$RecommendRoomsItemVH, RoomItem roomItem, List object) {
        Intrinsics.h(communityRoomsAdapter$RecommendRoomsItemVH, "holder");
        Intrinsics.h(roomItem, "item");
        String string2 = "payloads";
        Intrinsics.h(object, string2);
        super.G(communityRoomsAdapter$RecommendRoomsItemVH, roomItem, (List)object);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = object.size() + -1;
        if ((n8 = (object = object.get(n8)) instanceof Boolean) != 0) {
            object = (Boolean)object;
            boolean bl = (Boolean)object;
            this.G1(communityRoomsAdapter$RecommendRoomsItemVH, bl);
        } else {
            n8 = object instanceof Long;
            if (n8 != 0) {
                object = (Number)object;
                long l8 = ((Number)object).longValue();
                this.H1(communityRoomsAdapter$RecommendRoomsItemVH, roomItem, l8);
            }
        }
    }

    public final void E1(Context object, View.OnClickListener onClickListener) {
        Intrinsics.h(object, "context");
        Intrinsics.h(onClickListener, "onClickListener");
        this.J = object = w.c(LayoutInflater.from((Context)object));
        Intrinsics.e(object);
        ((w)object).b().setOnClickListener(onClickListener);
        object = this.J;
        Intrinsics.e(object);
        object = ((w)object).b();
        Intrinsics.g(object, "getRoot(...)");
        this.t((View)object, -1, 0);
    }

    protected CommunityRoomsAdapter$RecommendRoomsItemVH F1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(this.getContext());
        int n9 = 0;
        Object object3 = null;
        object = v.c((LayoutInflater)object2, (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        object2 = this.I;
        if (object2 == null) {
            object2 = this.getContext();
            n8 = this.D1((Context)object2);
            this.I = object2 = Integer.valueOf(n8);
        }
        object2 = ((v)object).b().getLayoutParams();
        object3 = this.I;
        Intrinsics.e(object3);
        ((ViewGroup.LayoutParams)object2).width = n9 = ((Integer)object3).intValue();
        object2 = ((v)object).c.getLayoutParams();
        object3 = this.I;
        Intrinsics.e(object3);
        ((ViewGroup.LayoutParams)object2).height = n9 = ((Integer)object3).intValue();
        object2 = ((v)object).d.getLayoutParams();
        object3 = this.I;
        Intrinsics.e(object3);
        ((ViewGroup.LayoutParams)object2).height = n9 = ((Integer)object3).intValue();
        n8 = this.K ? 1 : 0;
        if (n8 == 0) {
            object2 = this.J;
            if (object2 != null) {
                int n10;
                object3 = ((w)object2).b().getLayoutParams();
                Integer n11 = this.I;
                Intrinsics.e(n11);
                ((ViewGroup.LayoutParams)object3).width = n10 = n11.intValue();
                object2 = ((w)object2).c.getLayoutParams();
                object3 = this.I;
                Intrinsics.e(object3);
                ((ViewGroup.LayoutParams)object2).height = n9 = ((Integer)object3).intValue();
            }
            n8 = 1;
            this.K = n8;
        }
        object2 = new CommunityRoomsAdapter$RecommendRoomsItemVH((v)object);
        return object2;
    }

    public final void I1(RoomsViewType roomsViewType) {
        Intrinsics.h((Object)roomsViewType, "type");
        this.G = roomsViewType;
    }

    public final void J1(boolean bl) {
        this.H = bl;
    }
}

