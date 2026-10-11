package com.transsion.publish.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.view.ZoomImageView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class o0 extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    private List f59308a;

    /* renamed from: b  reason: collision with root package name */
    private int f59309b;

    public o0(List list) {
        List list2;
        if (list != null) {
            list2 = CollectionsKt.U0(list);
        } else {
            list2 = null;
        }
        this.f59308a = list2;
    }

    private final View a(Context context, int i11) {
        return LayoutInflater.from(context).inflate(i11, (ViewGroup) null, false);
    }

    private final void b(ZoomImageView zoomImageView, String str) {
        Glide.with((View) zoomImageView).load(str).into((ImageView) zoomImageView);
    }

    public final void c(List list) {
        this.f59308a = list;
        this.f59309b = getCount();
        notifyDataSetChanged();
    }

    public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        Intrinsics.h(viewGroup, "container");
        Intrinsics.h(obj, "object");
        viewGroup.removeView((View) obj);
    }

    public int getCount() {
        List list = this.f59308a;
        Intrinsics.e(list);
        return list.size();
    }

    public int getItemPosition(Object obj) {
        Intrinsics.h(obj, "object");
        int i11 = this.f59309b;
        if (i11 <= 0) {
            return super.getItemPosition(obj);
        }
        this.f59309b = i11 - 1;
        return -2;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i11) {
        View view;
        View view2;
        ViewParent viewParent;
        ViewParent viewParent2;
        Intrinsics.h(viewGroup, "container");
        Context context = viewGroup.getContext();
        ViewParent viewParent3 = null;
        if (context != null) {
            view = a(context, R$layout.item_travelga_image);
        } else {
            view = null;
        }
        List list = this.f59308a;
        Intrinsics.e(list);
        String localPath = ((PhotoEntity) list.get(i11)).getLocalPath();
        if (view != null) {
            view2 = view.findViewById(R$id.src_pic);
        } else {
            view2 = null;
        }
        Intrinsics.f(view2, "null cannot be cast to non-null type com.transsion.publish.view.ZoomImageView");
        ZoomImageView zoomImageView = (ZoomImageView) view2;
        if (localPath != null) {
            b(zoomImageView, localPath);
        }
        if (view != null) {
            try {
                viewParent = view.getParent();
            } catch (Exception unused) {
            }
        } else {
            viewParent = null;
        }
        if (viewParent != null) {
            if (view != null) {
                viewParent2 = view.getParent();
            } else {
                viewParent2 = null;
            }
            if (viewParent2 instanceof ViewGroup) {
                if (view != null) {
                    viewParent3 = view.getParent();
                }
                Intrinsics.f(viewParent3, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) viewParent3).removeView(view);
            }
        }
        viewGroup.addView(view);
        return view;
    }

    public boolean isViewFromObject(View view, Object obj) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(obj, "object");
        if (view == obj) {
            return true;
        }
        return false;
    }
}
