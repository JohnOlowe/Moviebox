package com.transsion.room.sub.adapter.likes;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.room.R$string;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f60493a;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f60494a;

        /* renamed from: b  reason: collision with root package name */
        private final Fragment f60495b;

        public a(String str, Fragment fragment) {
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            Intrinsics.h(fragment, "fragment");
            this.f60494a = str;
            this.f60495b = fragment;
        }

        public final Fragment a() {
            return this.f60495b;
        }

        public final String b() {
            return this.f60494a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f60494a, aVar.f60494a) && Intrinsics.c(this.f60495b, aVar.f60495b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f60494a.hashCode() * 31) + this.f60495b.hashCode();
        }

        public String toString() {
            String str = this.f60494a;
            Fragment fragment = this.f60495b;
            return "TabInfo(title=" + str + ", fragment=" + fragment + ")";
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.h(fragmentActivity, "activity");
        String string = fragmentActivity.getString(R$string.play_hub);
        Intrinsics.g(string, "getString(...)");
        a aVar = new a(string, new UgcLikesFragment());
        String string2 = fragmentActivity.getString(R$string.buzz_box);
        Intrinsics.g(string2, "getString(...)");
        this.f60493a = CollectionsKt.o(aVar, new a(string2, SubjectListFragment.Companion.a(g(), ProfileSubjectListViewModel.class)));
    }

    private final Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt(EventConstants.KEY_SOURCE, 1);
        return bundle;
    }

    public Fragment createFragment(int i11) {
        return ((a) this.f60493a.get(i11)).a();
    }

    public int getItemCount() {
        return this.f60493a.size();
    }

    public final String h(int i11) {
        return ((a) this.f60493a.get(i11)).b();
    }
}
