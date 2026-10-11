/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.room.viewmodel.d;
import lg.a$a;
import sg.a;

public final class d$d
extends a {
    final /* synthetic */ d d;

    d$d(d d9) {
        this.d = d9;
    }

    public void a(String charSequence, String string2) {
        com.transsion.room.viewmodel.d.d(this.d).q(null);
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("onFailure message..");
        ((StringBuilder)charSequence).append(string2);
        String string3 = ((StringBuilder)charSequence).toString();
        a$a.f(a$a, "RoomModel", string3, false, 4, null);
    }

    public void e(RoomNet object) {
        Object object2 = com.transsion.room.viewmodel.d.d(this.d);
        String string2 = "update";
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

