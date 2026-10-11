/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import lg.a$a;
import sg.a;
import ty.b;

public final class RoomDetailViewModel$d
extends a {
    final /* synthetic */ String d;
    final /* synthetic */ RoomDetailViewModel e;

    RoomDetailViewModel$d(String string2, RoomDetailViewModel roomDetailViewModel) {
        this.d = string2;
        this.e = roomDetailViewModel;
    }

    public void a(String charSequence, String string2) {
        RoomDetailViewModel.h(this.e).q(null);
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("checkOutRoom onFailure message..");
        ((StringBuilder)charSequence).append(string2);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }

    public void e(RoomNet object) {
        Object object2 = ty.b.a.a();
        String string2 = this.d;
        ((b)object2).f(0, string2);
        object2 = RoomDetailViewModel.h(this.e);
        string2 = "success";
        RoomNet roomNet = new RoomNet(string2);
        ((b0)object2).q(roomNet);
        a$a a$a = lg.a.a;
        object = object != null ? ((RoomNet)object).getGroupId() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("checkOutRoom onSuccess groupId..");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }
}

