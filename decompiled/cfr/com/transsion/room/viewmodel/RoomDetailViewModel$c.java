/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.R$string;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import lg.a$a;
import sg.a;
import ty.b;
import uh.b$a;

public final class RoomDetailViewModel$c
extends a {
    final /* synthetic */ String d;
    final /* synthetic */ RoomDetailViewModel e;

    RoomDetailViewModel$c(String string2, RoomDetailViewModel roomDetailViewModel) {
        this.d = string2;
        this.e = roomDetailViewModel;
    }

    public void a(String object, String string2) {
        RoomDetailViewModel.g(this.e).q(null);
        object = uh.b.a;
        int n8 = R$string.join_room_fail;
        ((b$a)object).d(n8);
        a$a a$a = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("onFailure message..");
        ((StringBuilder)object).append(string2);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }

    public void e(RoomNet object) {
        Object object2 = uh.b.a;
        int n8 = R$string.join_room_success;
        ((b$a)object2).d(n8);
        object2 = ty.b.a.a();
        n8 = 1;
        String string2 = this.d;
        ((b)object2).f(n8, string2);
        object2 = RoomDetailViewModel.g(this.e);
        string2 = "success";
        RoomNet roomNet = new RoomNet(string2);
        ((b0)object2).q(roomNet);
        a$a a$a = lg.a.a;
        object = object != null ? ((RoomNet)object).getGroupId() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onSuccess groupId..");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }
}

