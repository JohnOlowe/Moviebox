package com.transsion.ninegridview.preview;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    private List f56603a;

    /* renamed from: b  reason: collision with root package name */
    private Boolean f56604b = Boolean.FALSE;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        Intrinsics.h(fragmentActivity, "activity");
    }

    public Fragment createFragment(int i11) {
        Image image;
        GifImagePreviewFragment.a aVar = GifImagePreviewFragment.f56589d;
        Boolean bool = this.f56604b;
        List list = this.f56603a;
        if (list != null) {
            image = (Image) list.get(i11);
        } else {
            image = null;
        }
        return aVar.a(bool, image, i11);
    }

    public final void g(Boolean bool) {
        this.f56604b = bool;
    }

    public int getItemCount() {
        List list = this.f56603a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void h(List list) {
        this.f56603a = list;
    }
}
