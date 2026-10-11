/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.view.BLTextView;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.R$layout;
import com.transsion.room.R$string;
import com.transsion.room.adapter.YourRoomsAdapter$YourRoomsItemVH;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class YourRoomsAdapter
extends BaseQuickAdapter {
    private final int F;

    public YourRoomsAdapter() {
        int n8 = R$layout.item_your_rooms;
        super(n8, null, 2, null);
        this.F = n8 = a0.a(78.0f);
    }

    private final void E1(YourRoomsAdapter$YourRoomsItemVH object, long l8) {
        int n8 = 1;
        BLTextView bLTextView = ((YourRoomsAdapter$YourRoomsItemVH)object).f().d;
        String string2 = "tvNewCount";
        Intrinsics.g(bLTextView, string2);
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 > 0) {
            l10 = n8;
        } else {
            l10 = 0;
            string2 = null;
        }
        if (l10 != false) {
            l10 = 0;
            string2 = null;
        } else {
            l10 = 8;
        }
        bLTextView.setVisibility((int)l10);
        long l11 = 99;
        long l12 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        String string3 = l12 > 0 ? "99+" : String.valueOf(l8);
        object = ((YourRoomsAdapter$YourRoomsItemVH)object).f().d;
        Application application = Utils.a();
        l12 = R$string.x_new;
        Object[] objectArray = new Object[n8];
        objectArray[0] = string3;
        string3 = application.getString((int)l12, objectArray);
        ((TextView)object).setText(string3);
    }

    protected void B1(YourRoomsAdapter$YourRoomsItemVH yourRoomsAdapter$YourRoomsItemVH, RoomItem object) {
        Object object2;
        Intrinsics.h(yourRoomsAdapter$YourRoomsItemVH, "holder");
        Intrinsics.h(object, "item");
        Object object3 = ((RoomItem)object).getAvatar();
        if (object3 != null) {
            object2 = f.a;
            Object object4 = this.getContext();
            object3 = ((f$a)object2).m((Context)object4).g((String)object3);
            int n8 = this.F;
            object3 = ((f$b)object3).m(n8);
            n8 = this.F;
            object3 = ((f$b)object3).c(n8);
            object2 = yourRoomsAdapter$YourRoomsItemVH.f().b;
            object4 = "ivCover";
            Intrinsics.g(object2, (String)object4);
            ((f$b)object3).d((ImageView)object2);
        }
        object3 = yourRoomsAdapter$YourRoomsItemVH.f().c;
        object2 = ((RoomItem)object).getName();
        ((TextView)object3).setText((CharSequence)object2);
        object = ((RoomItem)object).getNewPostCount();
        long l8 = object != null ? (Long)object : 0L;
        this.E1(yourRoomsAdapter$YourRoomsItemVH, l8);
    }

    protected void C1(YourRoomsAdapter$YourRoomsItemVH yourRoomsAdapter$YourRoomsItemVH, RoomItem object, List list2) {
        Intrinsics.h(yourRoomsAdapter$YourRoomsItemVH, "holder");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.G(yourRoomsAdapter$YourRoomsItemVH, object, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        object = CollectionsKt.v0(list2);
        boolean bl2 = object instanceof Long;
        if (bl2) {
            object = (Number)object;
            long l8 = ((Number)object).longValue();
            this.E1(yourRoomsAdapter$YourRoomsItemVH, l8);
        }
    }

    protected YourRoomsAdapter$YourRoomsItemVH D1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = bq.a0.c(LayoutInflater.from(this.getContext()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        YourRoomsAdapter$YourRoomsItemVH yourRoomsAdapter$YourRoomsItemVH = new YourRoomsAdapter$YourRoomsItemVH((bq.a0)object);
        return yourRoomsAdapter$YourRoomsItemVH;
    }
}

