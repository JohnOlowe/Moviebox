package com.transsion.room.adapter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.room.viewmodel.RoomHotViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final String f60237a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60238b = LazyKt.b(new b());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(String str, Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f60237a = str;
    }

    private final IMovieDetailService h() {
        return (IMovieDetailService) this.f60238b.getValue();
    }

    /* access modifiers changed from: private */
    public static final IMovieDetailService i() {
        return (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
    }

    public Fragment createFragment(int i11) {
        PostRankType postRankType;
        Fragment fragment;
        Bundle bundle = new Bundle();
        if (i11 == 0) {
            postRankType = PostRankType.POST_RANK_TYPE_HOT;
        } else {
            postRankType = PostRankType.POST_RANK_TYPE_NEW;
        }
        bundle.putString("subject_id", this.f60237a);
        bundle.putSerializable("rank_type", postRankType);
        IMovieDetailService h11 = h();
        if (h11 != null) {
            fragment = h11.e(bundle, RoomHotViewModel.class);
        } else {
            fragment = null;
        }
        if (fragment == null) {
            return new EmptyFragment();
        }
        return fragment;
    }

    public int getItemCount() {
        return 2;
    }
}
