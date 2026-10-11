package com.transsion.baseui.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.R$string;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0017\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%¨\u0006("}, d2 = {"Lcom/transsion/baseui/widget/BaseLoadMoreView;", "Lq6/a;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "holder", "Landroid/view/View;", "getLoadComplete", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)Landroid/view/View;", "getLoadEndView", "getLoadFailView", "getLoadingView", "Landroid/view/ViewGroup;", "parent", "getRootView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "", "position", "Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "loadMoreStatus", "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;ILcom/chad/library/adapter/base/loadmore/LoadMoreStatus;)V", "p0", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/chad/library/adapter/base/loadmore/LoadMoreStatus;", "CREATOR", "a", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class BaseLoadMoreView extends q6.a implements View.OnAttachStateChangeListener, Parcelable {
    public static final int $stable = 8;
    public static final a CREATOR = new a((DefaultConstructorMarker) null);
    private LoadMoreStatus loadMoreStatus;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public q6.a createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new BaseLoadMoreView(parcel);
        }

        /* renamed from: b */
        public q6.a[] newArray(int i11) {
            return new q6.a[i11];
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f52734a;

        static {
            int[] iArr = new int[LoadMoreStatus.values().length];
            try {
                iArr[LoadMoreStatus.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f52734a = iArr;
        }
    }

    public BaseLoadMoreView() {
        this.loadMoreStatus = LoadMoreStatus.Complete;
    }

    public void convert(BaseViewHolder baseViewHolder, int i11, LoadMoreStatus loadMoreStatus2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(loadMoreStatus2, "loadMoreStatus");
        this.loadMoreStatus = loadMoreStatus2;
        super.convert(baseViewHolder, i11, loadMoreStatus2);
        if (b.f52734a[loadMoreStatus2.ordinal()] == 1) {
            c.k(getLoadingView(baseViewHolder));
        } else {
            c.g(getLoadingView(baseViewHolder));
        }
    }

    public int describeContents() {
        return 0;
    }

    public View getLoadComplete(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        View findViewById = baseViewHolder.itemView.findViewById(R$id.tv_complete);
        Intrinsics.g(findViewById, "findViewById(...)");
        return findViewById;
    }

    public View getLoadEndView(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        View findViewById = baseViewHolder.itemView.findViewById(R$id.tv_no_more);
        Intrinsics.g(findViewById, "findViewById(...)");
        return findViewById;
    }

    public View getLoadFailView(BaseViewHolder baseViewHolder) {
        String str;
        Intrinsics.h(baseViewHolder, "holder");
        View findViewById = baseViewHolder.itemView.findViewById(R$id.tv_err);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById;
        if (m.f34545a.e()) {
            str = appCompatTextView.getContext().getString(R$string.base_load_err);
        } else {
            str = appCompatTextView.getContext().getString(com.tn.lib.widget.R$string.no_network_tips);
        }
        appCompatTextView.setText(str);
        Intrinsics.g(findViewById, "apply(...)");
        return findViewById;
    }

    public View getLoadingView(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        View findViewById = baseViewHolder.itemView.findViewById(R$id.load_view);
        Intrinsics.g(findViewById, "findViewById(...)");
        return findViewById;
    }

    public View getRootView(ViewGroup viewGroup) {
        Intrinsics.h(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.base_item_load_more, viewGroup, false);
        inflate.addOnAttachStateChangeListener(this);
        Intrinsics.e(inflate);
        return inflate;
    }

    public void onViewAttachedToWindow(View view) {
        ProgressBar progressBar;
        Intrinsics.h(view, "p0");
        if (this.loadMoreStatus == LoadMoreStatus.Loading && (progressBar = (ProgressBar) view.findViewById(R$id.load_view)) != null) {
            c.k(progressBar);
        }
    }

    public void onViewDetachedFromWindow(View view) {
        Intrinsics.h(view, "p0");
        ProgressBar progressBar = (ProgressBar) view.findViewById(R$id.load_view);
        if (progressBar != null) {
            c.g(progressBar);
        }
    }

    public void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "parcel");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public BaseLoadMoreView(Parcel parcel) {
        this();
        Intrinsics.h(parcel, "parcel");
    }
}
