/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.room.activity.CreateRoomActivity;

public final class CreateRoomActivity$b
implements TextWatcher {
    final /* synthetic */ CreateRoomActivity a;

    CreateRoomActivity$b(CreateRoomActivity createRoomActivity) {
        this.a = createRoomActivity;
    }

    public void afterTextChanged(Editable editable) {
        CreateRoomActivity.m0(this.a);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

