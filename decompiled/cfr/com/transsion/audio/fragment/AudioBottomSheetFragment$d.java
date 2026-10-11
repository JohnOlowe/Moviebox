/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.fragment.RecentListFragment;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.audio.fragment.SubjectListFragment$a;
import kotlin.jvm.internal.Intrinsics;

public final class AudioBottomSheetFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ AudioBottomSheetFragment a;
    final /* synthetic */ String b;

    AudioBottomSheetFragment$d(AudioBottomSheetFragment audioBottomSheetFragment, String string2) {
        this.a = audioBottomSheetFragment;
        this.b = string2;
        super(audioBottomSheetFragment);
    }

    public Fragment createFragment(int n8) {
        Fragment fragment;
        int n9;
        Object object = AudioBottomSheetFragment.w0(this.a);
        if (object != null && n8 == (n9 = ((String[])object).length + -1)) {
            fragment = this.a;
            object = new RecentListFragment();
            AudioBottomSheetFragment.A0(fragment, (RecentListFragment)object);
            fragment = AudioBottomSheetFragment.u0(this.a);
            Intrinsics.e(fragment);
        } else {
            fragment = this.a;
            object = SubjectListFragment.q;
            String string2 = this.b;
            object = ((SubjectListFragment$a)object).b(string2);
            AudioBottomSheetFragment.B0(fragment, (SubjectListFragment)object);
            fragment = AudioBottomSheetFragment.v0(this.a);
            Intrinsics.e(fragment);
        }
        return fragment;
    }

    public int getItemCount() {
        int n8;
        String[] stringArray = AudioBottomSheetFragment.w0(this.a);
        if (stringArray != null) {
            n8 = stringArray.length;
        } else {
            n8 = 0;
            stringArray = null;
        }
        return n8;
    }
}

