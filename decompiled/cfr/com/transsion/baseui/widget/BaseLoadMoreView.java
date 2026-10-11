/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.BaseLoadMoreView$a;
import com.transsion.baseui.widget.BaseLoadMoreView$b;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import q6.a;

public class BaseLoadMoreView
extends a
implements View.OnAttachStateChangeListener,
Parcelable {
    public static final int $stable;
    public static final BaseLoadMoreView$a CREATOR;
    private LoadMoreStatus loadMoreStatus;

    static {
        BaseLoadMoreView$a baseLoadMoreView$a;
        CREATOR = baseLoadMoreView$a = new BaseLoadMoreView$a(null);
        $stable = 8;
    }

    public BaseLoadMoreView() {
        LoadMoreStatus loadMoreStatus;
        this.loadMoreStatus = loadMoreStatus = LoadMoreStatus.Complete;
    }

    public BaseLoadMoreView(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        this();
    }

    public void convert(BaseViewHolder object, int n8, LoadMoreStatus loadMoreStatus) {
        Intrinsics.h(object, "holder");
        String string2 = "loadMoreStatus";
        Intrinsics.h((Object)loadMoreStatus, string2);
        this.loadMoreStatus = loadMoreStatus;
        super.convert((BaseViewHolder)object, n8, loadMoreStatus);
        int[] nArray = BaseLoadMoreView$b.a;
        int n9 = loadMoreStatus.ordinal();
        n8 = nArray[n9];
        n9 = 1;
        if (n8 == n9) {
            object = this.getLoadingView((BaseViewHolder)object);
            c.k((View)object);
        } else {
            object = this.getLoadingView((BaseViewHolder)object);
            c.g((View)object);
        }
    }

    public int describeContents() {
        return 0;
    }

    public View getLoadComplete(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        object = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.tv_complete;
        object = ((View)object).findViewById(n8);
        Intrinsics.g(object, "findViewById(...)");
        return object;
    }

    public View getLoadEndView(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        object = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.tv_no_more;
        object = ((View)object).findViewById(n8);
        Intrinsics.g(object, "findViewById(...)");
        return object;
    }

    public View getLoadFailView(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        object = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.tv_err;
        Object object2 = object = ((View)object).findViewById(n8);
        object2 = (AppCompatTextView)object;
        Object object3 = m.a;
        boolean bl = ((m)object3).e();
        if (bl) {
            object3 = ((View)object2).getContext();
            int n9 = R$string.base_load_err;
            object3 = ((Context)object3).getString(n9);
        } else {
            object3 = ((View)object2).getContext();
            int n10 = com.tn.lib.widget.R$string.no_network_tips;
            object3 = ((Context)object3).getString(n10);
        }
        ((TextView)object2).setText((CharSequence)object3);
        Intrinsics.g(object, "apply(...)");
        return object;
    }

    public View getLoadingView(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        object = ((RecyclerView$b0)object).itemView;
        int n8 = R$id.load_view;
        object = ((View)object).findViewById(n8);
        Intrinsics.g(object, "findViewById(...)");
        return object;
    }

    public View getRootView(ViewGroup view) {
        Intrinsics.h(view, "parent");
        LayoutInflater layoutInflater = LayoutInflater.from(view.getContext());
        int n8 = R$layout.base_item_load_more;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        view.addOnAttachStateChangeListener(this);
        Intrinsics.e(view);
        return view;
    }

    public void onViewAttachedToWindow(View view) {
        int n8;
        Intrinsics.h(view, "p0");
        LoadMoreStatus loadMoreStatus = this.loadMoreStatus;
        LoadMoreStatus loadMoreStatus2 = LoadMoreStatus.Loading;
        if (loadMoreStatus == loadMoreStatus2 && (view = (ProgressBar)view.findViewById(n8 = R$id.load_view)) != null) {
            c.k(view);
        }
    }

    public void onViewDetachedFromWindow(View view) {
        String string2 = "p0";
        Intrinsics.h(view, string2);
        int n8 = R$id.load_view;
        view = (ProgressBar)view.findViewById(n8);
        if (view != null) {
            c.g(view);
        }
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "parcel");
    }
}

