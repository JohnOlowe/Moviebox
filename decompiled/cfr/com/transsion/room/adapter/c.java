/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.room.adapter.b;
import com.transsion.room.viewmodel.RoomHotViewModel;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends FragmentStateAdapter {
    private final String a;
    private final Lazy b;

    public c(String object, Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        super(fragment);
        this.a = object;
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IMovieDetailService g() {
        return c.i();
    }

    private final IMovieDetailService h() {
        return (IMovieDetailService)this.b.getValue();
    }

    private static final IMovieDetailService i() {
        Object[] objectArray = new Object[]{};
        return (IMovieDetailService)TheRouter.d(IMovieDetailService.class, objectArray);
    }

    public Fragment createFragment(int n8) {
        Bundle bundle = new Bundle();
        Object object = n8 == 0 ? PostRankType.POST_RANK_TYPE_HOT : PostRankType.POST_RANK_TYPE_NEW;
        String string2 = this.a;
        bundle.putString("subject_id", string2);
        Object object2 = "rank_type";
        bundle.putSerializable((String)object2, (Serializable)object);
        object = this.h();
        if (object != null) {
            object2 = RoomHotViewModel.class;
            object = object.e(bundle, (Class)object2);
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            object = new EmptyFragment();
        }
        return object;
    }

    public int getItemCount() {
        return 2;
    }
}

