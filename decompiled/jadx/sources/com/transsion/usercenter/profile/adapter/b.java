package com.transsion.usercenter.profile.adapter;

import android.os.Bundle;
import androidx.collection.a;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final String f69221a;

    /* renamed from: b  reason: collision with root package name */
    private final a f69222b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69223c = LazyKt.b(new a());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(String str, Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f69221a = str;
    }

    private final IMovieDetailService i() {
        return (IMovieDetailService) this.f69223c.getValue();
    }

    /* access modifiers changed from: private */
    public static final IMovieDetailService j() {
        return (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
    }

    public Fragment createFragment(int i11) {
        Fragment fragment;
        Bundle bundle = new Bundle();
        bundle.putInt(EventConstants.KEY_SOURCE, i11);
        bundle.putString("userId", this.f69221a);
        IMovieDetailService i12 = i();
        if (i12 != null) {
            fragment = i12.e(bundle, ProfileSubjectListViewModel.class);
        } else {
            fragment = null;
        }
        this.f69222b.put(Integer.valueOf(i11), fragment);
        if (fragment == null) {
            return new EmptyFragment();
        }
        return fragment;
    }

    public int getItemCount() {
        return 2;
    }

    public final void h(int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt(EventConstants.KEY_SOURCE, i11);
        bundle.putString("userId", this.f69221a);
        Fragment fragment = (Fragment) this.f69222b.get(Integer.valueOf(i11));
        if (fragment != null && !fragment.isStateSaved()) {
            fragment.setArguments(bundle);
            IMovieDetailService i12 = i();
            if (i12 != null) {
                i12.c(fragment);
            }
        }
    }
}
