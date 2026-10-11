package com.transsion.search_pugc.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rq.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fR\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/search_pugc/ad/SearchHotAdContainerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "h", "()V", "i", "", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "getHiNativeAdViews", "()Ljava/util/List;", "getNativeWrapperAdView", "()Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "destroy", "", "a", "Ljava/util/List;", "hiNativeAdViews", "b", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchHotAdContainerView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private List f61087a;

    /* renamed from: b  reason: collision with root package name */
    private NativeWrapperAdView f61088b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHotAdContainerView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void h() {
        removeAllViews();
        this.f61087a = new ArrayList();
        o c11 = o.c(LayoutInflater.from(getContext()), this, true);
        Intrinsics.g(c11, "inflate(...)");
        List list = this.f61087a;
        if (list != null) {
            NativeWrapperAdView nativeWrapperAdView = c11.f63196c;
            Intrinsics.g(nativeWrapperAdView, "nativeAdView1");
            list.add(nativeWrapperAdView);
        }
        List list2 = this.f61087a;
        if (list2 != null) {
            NativeWrapperAdView nativeWrapperAdView2 = c11.f63197d;
            Intrinsics.g(nativeWrapperAdView2, "nativeAdView2");
            list2.add(nativeWrapperAdView2);
        }
        List list3 = this.f61087a;
        if (list3 != null) {
            NativeWrapperAdView nativeWrapperAdView3 = c11.f63198e;
            Intrinsics.g(nativeWrapperAdView3, "nativeAdView3");
            list3.add(nativeWrapperAdView3);
        }
    }

    private final void i() {
        removeAllViews();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        nativeWrapperAdView.setId(View.generateViewId());
        this.f61088b = nativeWrapperAdView;
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -2);
        bVar.f9228t = 0;
        bVar.f9232v = 0;
        bVar.f9206i = 0;
        bVar.f9212l = 0;
        NativeWrapperAdView nativeWrapperAdView2 = this.f61088b;
        if (nativeWrapperAdView2 != null) {
            nativeWrapperAdView2.setLayoutParams(bVar);
        }
        addView(this.f61088b);
    }

    public final void destroy() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        removeAllViews();
        List list = this.f61087a;
        if (list != null) {
            list.clear();
        }
        this.f61088b = null;
    }

    public final List<NativeWrapperAdView> getHiNativeAdViews() {
        Collection collection = this.f61087a;
        if (collection == null || collection.isEmpty()) {
            h();
        }
        return this.f61087a;
    }

    public final NativeWrapperAdView getNativeWrapperAdView() {
        if (this.f61088b == null) {
            i();
        }
        return this.f61088b;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHotAdContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SearchHotAdContainerView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchHotAdContainerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
    }
}
