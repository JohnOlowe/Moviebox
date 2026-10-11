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
import bq.x;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.view.RoomJoinAnimationView;
import com.tn.lib.view.RoomJoinStatus;
import com.tn.lib.widget.R$drawable;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.adapter.RecommendRoomsAdapter$RecommendRoomsItemVH;
import com.transsion.room.adapter.RecommendRoomsAdapter$a;
import com.transsion.room.api.RoomsViewType;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class RecommendRoomsAdapter
extends BaseQuickAdapter {
    private final int F;
    private RoomsViewType G;
    private boolean H;

    public RecommendRoomsAdapter() {
        RoomsViewType roomsViewType;
        int n8 = R$layout.item_recommend_rooms;
        super(n8, null, 2, null);
        this.F = n8 = a0.a(30.0f);
        this.G = roomsViewType = RoomsViewType.TYPE_ROOM_HOME;
    }

    private final void E1(RecommendRoomsAdapter$RecommendRoomsItemVH object, boolean bl) {
        object = ((RecommendRoomsAdapter$RecommendRoomsItemVH)object).f().h;
        RoomJoinStatus roomJoinStatus = bl ? RoomJoinStatus.JOINED : RoomJoinStatus.JOIN;
        ((RoomJoinAnimationView)object).setStatus(roomJoinStatus);
    }

    private final void F1(RecommendRoomsAdapter$RecommendRoomsItemVH object, RoomItem object2, long l8) {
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
            AppCompatTextView appCompatTextView = ((RecommendRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            Application application = Utils.a();
            l12 = R$string.x_new;
            int n8 = 1;
            objectArray = new Object[n8];
            objectArray[0] = object2;
            object2 = application.getString((int)l12, objectArray);
            appCompatTextView.setText((CharSequence)object2);
            object = ((RecommendRoomsAdapter$RecommendRoomsItemVH)object).f().e;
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
            object4 = ((RecommendRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            ((TextView)object4).setText((CharSequence)object2);
            object = ((RecommendRoomsAdapter$RecommendRoomsItemVH)object).f().e;
            int n9 = R$drawable.ic_room_member;
            ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(n9, 0, 0, 0);
        }
    }

    protected void B1(RecommendRoomsAdapter$RecommendRoomsItemVH recommendRoomsAdapter$RecommendRoomsItemVH, RoomItem object) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(recommendRoomsAdapter$RecommendRoomsItemVH, "holder");
        Intrinsics.h(object, "item");
        Object object2 = recommendRoomsAdapter$RecommendRoomsItemVH.f().b().getLayoutParams();
        Object object3 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(object2, (String)object3);
        object2 = (ViewGroup.MarginLayoutParams)object2;
        int n8 = this.H;
        n8 = n8 != 0 ? -1 : a.b(104);
        ((ViewGroup.MarginLayoutParams)object2).width = n8;
        object3 = recommendRoomsAdapter$RecommendRoomsItemVH.f().b();
        ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        object2 = ((RoomItem)object).getAvatar();
        if (object2 != null) {
            object3 = f.a;
            Object object4 = this.getContext();
            object4 = ((f$a)object3).m((Context)object4).g((String)object2);
            int n9 = this.F;
            object4 = ((f$b)object4).m(n9);
            n9 = this.F;
            object4 = ((f$b)object4).c(n9);
            n9 = 30;
            object4 = ((f$b)object4).a(n9);
            ShapeableImageView shapeableImageView = recommendRoomsAdapter$RecommendRoomsItemVH.f().d;
            String string2 = "ivCoverBg";
            Intrinsics.g(shapeableImageView, string2);
            ((f$b)object4).d(shapeableImageView);
            object4 = this.getContext();
            object2 = ((f$a)object3).m((Context)object4).g((String)object2);
            n8 = this.F;
            object2 = ((f$b)object2).m(n8);
            n8 = this.F;
            object2 = ((f$b)object2).c(n8);
            object3 = recommendRoomsAdapter$RecommendRoomsItemVH.f().c;
            object4 = "ivCover";
            Intrinsics.g(object3, (String)object4);
            ((f$b)object2).d((ImageView)object3);
        }
        object2 = recommendRoomsAdapter$RecommendRoomsItemVH.f().g;
        object3 = ((RoomItem)object).getName();
        ((TextView)object2).setText((CharSequence)object3);
        object2 = ((RoomItem)object).getNewPostCount();
        long l8 = object2 != null ? (Long)object2 : 0L;
        this.F1(recommendRoomsAdapter$RecommendRoomsItemVH, (RoomItem)object, l8);
        object2 = ((RoomItem)object).getTags();
        if (object2 != null && !(bl2 = object2.isEmpty()) && (object2 = ((RoomItem)object).getTags()) != null && (object2 = (String)CollectionsKt.k0((List)object2)) != null) {
            object3 = recommendRoomsAdapter$RecommendRoomsItemVH.f().f;
            ((TextView)object3).setText((CharSequence)object2);
        }
        if ((object = ((RoomItem)object).getHasJoin()) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        this.E1(recommendRoomsAdapter$RecommendRoomsItemVH, bl);
    }

    protected void C1(RecommendRoomsAdapter$RecommendRoomsItemVH recommendRoomsAdapter$RecommendRoomsItemVH, RoomItem roomItem, List object) {
        Intrinsics.h(recommendRoomsAdapter$RecommendRoomsItemVH, "holder");
        Intrinsics.h(roomItem, "item");
        String string2 = "payloads";
        Intrinsics.h(object, string2);
        super.G(recommendRoomsAdapter$RecommendRoomsItemVH, roomItem, (List)object);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = object.size() + -1;
        if ((n8 = (object = object.get(n8)) instanceof Boolean) != 0) {
            object = (Boolean)object;
            boolean bl = (Boolean)object;
            this.E1(recommendRoomsAdapter$RecommendRoomsItemVH, bl);
        } else {
            n8 = object instanceof Long;
            if (n8 != 0) {
                object = (Number)object;
                long l8 = ((Number)object).longValue();
                this.F1(recommendRoomsAdapter$RecommendRoomsItemVH, roomItem, l8);
            }
        }
    }

    protected RecommendRoomsAdapter$RecommendRoomsItemVH D1(ViewGroup object, int n8) {
        Object object2;
        Intrinsics.h(object, "parent");
        Object object3 = LayoutInflater.from(this.getContext());
        int n9 = 0;
        object = x.c((LayoutInflater)object3, (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        object3 = this.G;
        int[] nArray = RecommendRoomsAdapter$a.a;
        n8 = ((Enum)object3).ordinal();
        n8 = nArray[n8];
        int n10 = 1;
        if (n8 != n10) {
            int n11 = 2;
            float f9 = 2.8E-45f;
            if (n8 != n11) {
                n11 = 3;
                f9 = 4.2E-45f;
                if (n8 != n11) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
            }
            ((x)object).g.setTextSize(12.0f);
            object3 = ((x)object).f;
            f9 = 11.0f;
            ((TextView)object3).setTextSize(f9);
            ((x)object).e.setTextSize(f9);
            object3 = ((x)object).b.getLayoutParams();
            n11 = object3 instanceof ViewGroup.MarginLayoutParams;
            if (n11 != 0) {
                object3 = (ViewGroup.MarginLayoutParams)object3;
            } else {
                n8 = 0;
                object3 = null;
            }
            if (object3 != null) {
                n11 = -1;
                f9 = 0.0f / 0.0f;
                ((ViewGroup.MarginLayoutParams)object3).width = n11;
            }
            object2 = ((x)object).b;
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
        } else {
            object3 = ((x)object).g;
            int n12 = 1095761920;
            float f10 = 13.0f;
            ((TextView)object3).setTextSize(f10);
            ((x)object).f.setTextSize(f10);
            object3 = ((x)object).e;
            ((TextView)object3).setTextSize(f10);
        }
        object3 = ((x)object).i;
        Intrinsics.g(object3, "vStroke");
        object2 = this.G;
        RoomsViewType roomsViewType = RoomsViewType.TYPE_ROOM_HOME;
        if (object2 != roomsViewType) {
            n10 = 0;
            nArray = null;
        }
        if (n10 == 0) {
            n9 = 8;
        }
        ((View)object3).setVisibility(n9);
        object3 = new RecommendRoomsAdapter$RecommendRoomsItemVH((x)object);
        return object3;
    }

    public final void G1(RoomsViewType roomsViewType) {
        Intrinsics.h((Object)roomsViewType, "type");
        this.G = roomsViewType;
    }

    public final void H1(boolean bl) {
        this.H = bl;
    }
}

