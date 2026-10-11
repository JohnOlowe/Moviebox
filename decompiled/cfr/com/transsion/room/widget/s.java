/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.widget;

import android.view.View;
import com.transsion.room.widget.SubjectDetailRoomsView;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ SubjectDetailRoomsView a;

    public /* synthetic */ s(SubjectDetailRoomsView subjectDetailRoomsView) {
        this.a = subjectDetailRoomsView;
    }

    public final void onClick(View view) {
        SubjectDetailRoomsView.D(this.a, view);
    }
}

