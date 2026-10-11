package com.transsion.room.fragment;

import android.view.View;
import com.tn.lib.view.CheckInAnimationView;

/* compiled from: source */
public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomDetailFragment f60422a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CheckInAnimationView f60423b;

    public /* synthetic */ m(RoomDetailFragment roomDetailFragment, CheckInAnimationView checkInAnimationView) {
        this.f60422a = roomDetailFragment;
        this.f60423b = checkInAnimationView;
    }

    public final void onClick(View view) {
        RoomDetailFragment.J0(this.f60422a, this.f60423b, view);
    }
}
