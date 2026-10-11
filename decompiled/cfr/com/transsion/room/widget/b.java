/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.view.View;
import com.transsion.room.widget.MyRoomsView;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ MyRoomsView a;

    public /* synthetic */ b(MyRoomsView myRoomsView) {
        this.a = myRoomsView;
    }

    public final void onClick(View view) {
        MyRoomsView.i(this.a, view);
    }
}

