/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.likes;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetail.fragment.SubjectListFragment$a;
import com.transsion.room.R$string;
import com.transsion.room.sub.adapter.likes.b$a;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends FragmentStateAdapter {
    private final List a;

    public b(FragmentActivity object) {
        Intrinsics.h(object, "activity");
        super((FragmentActivity)object);
        int n8 = R$string.play_hub;
        Object object2 = object.getString(n8);
        Object object3 = "getString(...)";
        Intrinsics.g(object2, (String)object3);
        Object object4 = new UgcLikesFragment();
        b$a b$a = new b$a((String)object2, (Fragment)object4);
        int n9 = R$string.buzz_box;
        object = object.getString(n9);
        Intrinsics.g(object, (String)object3);
        object3 = SubjectListFragment.Companion;
        object4 = this.g();
        object3 = ((SubjectListFragment$a)object3).a((Bundle)object4, ProfileSubjectListViewModel.class);
        object2 = new b$a((String)object, (Fragment)object3);
        object = new b$a[]{b$a, object2};
        this.a = object = CollectionsKt.o(object);
    }

    private final Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt("source", 1);
        return bundle;
    }

    public Fragment createFragment(int n8) {
        return ((b$a)this.a.get(n8)).a();
    }

    public int getItemCount() {
        return this.a.size();
    }

    public final String h(int n8) {
        return ((b$a)this.a.get(n8)).b();
    }
}

