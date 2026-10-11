/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.room.fragment.RoomFilterListFragment;
import com.transsion.room.fragment.RoomFilterListFragment$a;
import com.transsion.room.fragment.RoomListMainFragment;
import com.transsion.room.fragment.RoomMyListFragment;
import com.transsion.room.fragment.RoomMyListFragment$a;

public final class RoomListMainFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ RoomListMainFragment a;

    RoomListMainFragment$d(RoomListMainFragment roomListMainFragment) {
        this.a = roomListMainFragment;
        super(roomListMainFragment);
    }

    public Fragment createFragment(int n8) {
        Object object;
        if (n8 == 0) {
            object = RoomMyListFragment.o;
            RoomListMainFragment roomListMainFragment = this.a;
            boolean bl = RoomListMainFragment.c0(roomListMainFragment);
            object = ((RoomMyListFragment$a)object).a(bl, null);
        } else {
            object = RoomFilterListFragment.f;
            RoomListMainFragment roomListMainFragment = this.a;
            boolean bl = RoomListMainFragment.c0(roomListMainFragment);
            object = ((RoomFilterListFragment$a)object).a(bl);
        }
        return object;
    }

    public int getItemCount() {
        return RoomListMainFragment.b0(this.a).length;
    }
}

