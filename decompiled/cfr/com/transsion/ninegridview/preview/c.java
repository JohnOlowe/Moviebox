/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewFragment;
import com.transsion.ninegridview.preview.GifImagePreviewFragment$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends FragmentStateAdapter {
    private List a;
    private Boolean b;

    public c(FragmentActivity object) {
        Intrinsics.h(object, "activity");
        super((FragmentActivity)object);
        this.b = object = Boolean.FALSE;
    }

    public Fragment createFragment(int n8) {
        GifImagePreviewFragment$a gifImagePreviewFragment$a = GifImagePreviewFragment.d;
        Boolean bl = this.b;
        Object object = this.a;
        object = object != null ? (Image)object.get(n8) : null;
        return gifImagePreviewFragment$a.a(bl, (Image)object, n8);
    }

    public final void g(Boolean bl) {
        this.b = bl;
    }

    public int getItemCount() {
        int n8;
        List list2 = this.a;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            list2 = null;
        }
        return n8;
    }

    public final void h(List list2) {
        this.a = list2;
    }
}

