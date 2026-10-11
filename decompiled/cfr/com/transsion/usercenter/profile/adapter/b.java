/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.adapter;

import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsion.usercenter.profile.adapter.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends FragmentStateAdapter {
    private final String a;
    private final androidx.collection.a b;
    private final Lazy c;

    public b(String object, Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        super(fragment);
        this.a = object;
        this.b = object = new androidx.collection.a();
        object = new a();
        this.c = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IMovieDetailService g() {
        return com.transsion.usercenter.profile.adapter.b.j();
    }

    private final IMovieDetailService i() {
        return (IMovieDetailService)this.c.getValue();
    }

    private static final IMovieDetailService j() {
        Object[] objectArray = new Object[]{};
        return (IMovieDetailService)TheRouter.d(IMovieDetailService.class, objectArray);
    }

    public Fragment createFragment(int n8) {
        Object object = new Bundle();
        ((BaseBundle)object).putInt("source", n8);
        Object object2 = this.a;
        ((BaseBundle)object).putString("userId", (String)object2);
        Object object3 = this.i();
        if (object3 != null) {
            object2 = ProfileSubjectListViewModel.class;
            object = object3.e((Bundle)object, (Class)object2);
        } else {
            object = null;
        }
        Integer n9 = n8;
        object3 = this.b;
        object3.put(n9, object);
        if (object == null) {
            object = new EmptyFragment();
        }
        return object;
    }

    public int getItemCount() {
        return 2;
    }

    public final void h(int n8) {
        boolean bl;
        Object object = new Bundle();
        ((BaseBundle)object).putInt("source", n8);
        String string2 = this.a;
        ((BaseBundle)object).putString("userId", string2);
        androidx.collection.a a9 = this.b;
        Object object2 = n8;
        object2 = (Fragment)a9.get(object2);
        if (object2 != null && !(bl = ((Fragment)object2).isStateSaved())) {
            ((Fragment)object2).setArguments((Bundle)object);
            object = this.i();
            if (object != null) {
                object.c((Fragment)object2);
            }
        }
    }
}

