/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import com.tn.lib.widget.toast.core.h;
import com.transsion.room.R$string;
import com.transsion.room.activity.CreateRoomActivity;

public final class CreateRoomActivity$c
implements TextWatcher {
    final /* synthetic */ CreateRoomActivity a;

    CreateRoomActivity$c(CreateRoomActivity createRoomActivity) {
        this.a = createRoomActivity;
    }

    public void afterTextChanged(Editable object) {
        Object object2;
        int n8;
        int n9;
        if (object != null) {
            n9 = object.length();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n9 = ((Integer)object).intValue()) >= (n8 = CreateRoomActivity.n0((CreateRoomActivity)(object2 = this.a)))) {
            object = h.a;
            object2 = this.a;
            int n10 = R$string.str_community_desc_limit;
            object2 = ((Context)object2).getString(n10);
            ((h)object).l((CharSequence)object2);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

