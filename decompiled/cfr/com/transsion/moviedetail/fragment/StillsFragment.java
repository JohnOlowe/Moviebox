/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import cn.o;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.fragment.StillsFragment$a;
import com.transsion.moviedetail.fragment.n1;
import com.transsion.moviedetail.fragment.o1;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import ej.f;
import ej.f$a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class StillsFragment
extends BaseFragment {
    public static final StillsFragment$a a;

    static {
        StillsFragment$a stillsFragment$a;
        a = stillsFragment$a = new StillsFragment$a(null);
    }

    public static /* synthetic */ Unit a0(o o8, BitmapDrawable bitmapDrawable) {
        return StillsFragment.e0(o8, bitmapDrawable);
    }

    public static /* synthetic */ void b0(Cover cover, StillsFragment stillsFragment, View view) {
        StillsFragment.f0(cover, stillsFragment, view);
    }

    private final void d0(Cover cover) {
        Object object = (o)this.getMViewBinding();
        if (object != null) {
            int n8 = e.f();
            Object object2 = f.a;
            Object object3 = cover.getUrl();
            String string2 = "";
            if (object3 == null) {
                object3 = string2;
            }
            int n9 = 12;
            object2 = f$a.e((f$a)object2, (String)object3, n8, false, false, n9, null);
            object3 = cover.getThumbnail();
            Object object4 = object3 == null ? string2 : object3;
            com.transsion.base.image.blurhash.e e9 = com.transsion.base.image.blurhash.e.a;
            n1 n12 = new n1((o)object);
            int n10 = 6;
            com.transsion.base.image.blurhash.e.d(e9, (String)object4, 0, 0, n12, n10, null);
            object2 = Glide.with(this.requireContext()).load((String)object2);
            object3 = ((o)object).c;
            ((RequestBuilder)object2).into((ImageView)object3);
            object = ((o)object).c;
            object3 = this;
            object2 = new o1(cover, this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        } else {
            StillsFragment stillsFragment = this;
        }
    }

    private static final Unit e0(o o8, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "it");
        o8.b.setImageDrawable(bitmapDrawable);
        return Unit.a;
    }

    private static final void f0(Cover imageInfoArray, StillsFragment object, View view) {
        float f9;
        Object object2 = new ImageInfo();
        Object object3 = imageInfoArray.getUrl();
        ((ImageInfo)object2).bigImageUrl = object3;
        object3 = imageInfoArray.getThumbnail();
        ((ImageInfo)object2).thumbnailUrl = object3;
        object3 = imageInfoArray.getHeight();
        float f10 = 0.0f;
        if (object3 != null) {
            int n8 = (Integer)object3;
            f9 = n8;
        } else {
            boolean bl = false;
            object3 = null;
            f9 = 0.0f;
        }
        ((ImageInfo)object2).imageViewHeight = f9;
        imageInfoArray = imageInfoArray.getWidth();
        if (imageInfoArray != null) {
            int n9 = imageInfoArray.intValue();
            f10 = n9;
        }
        ((ImageInfo)object2).imageViewWidth = f10;
        imageInfoArray = new ImageInfo[]{object2};
        imageInfoArray = CollectionsKt.q(imageInfoArray);
        object2 = ImagePreviewActivity.Companion;
        object = ((Fragment)object).requireContext();
        Intrinsics.g(object, "requireContext(...)");
        ((ImagePreviewActivity$a)object2).a((Context)object, 0, (List)imageInfoArray);
    }

    public o c0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
        Object object = this.getArguments();
        if (object != null) {
            String string2 = "cover";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            object = null;
        }
        object = (Cover)object;
        if (object != null) {
            this.d0((Cover)object);
        }
    }
}

