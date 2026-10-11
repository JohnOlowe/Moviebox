package com.transsion.baseui.widget.magicindicator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import g00.b;
import j00.c;
import j00.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.R$layout;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ7\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\nJ/\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010(J/\u0010*\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010(J\u001f\u0010+\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010#\u001a\u00020\u0010¢\u0006\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u00102R(\u00109\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001048\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u00106R(\u0010@\u001a\u0004\u0018\u00010;2\b\u00105\u001a\u0004\u0018\u00010;8\u0006@BX\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR*\u0010L\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\u000e8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010R\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u000e8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010M\"\u0004\bS\u0010OR\"\u0010Z\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010\\\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b[\u0010K\u001a\u0004\b\\\u0010M\"\u0004\b]\u0010OR\"\u0010_\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b^\u0010K\u001a\u0004\b_\u0010M\"\u0004\b`\u0010OR\"\u0010f\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010\u001eR\"\u0010j\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bg\u0010b\u001a\u0004\bh\u0010d\"\u0004\bi\u0010\u001eR\"\u0010l\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bk\u0010K\u001a\u0004\bl\u0010M\"\u0004\bm\u0010OR\u0016\u0010o\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010KR\"\u0010q\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bp\u0010K\u001a\u0004\bq\u0010M\"\u0004\br\u0010OR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020t0s8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8\u0002X\u0004¢\u0006\u0006\n\u0004\by\u0010zR)\u0010|\u001a\u0004\u0018\u00010A2\b\u0010|\u001a\u0004\u0018\u00010A8F@FX\u000e¢\u0006\r\u001a\u0004\b}\u0010~\"\u0005\b\u0010\u0001R(\u0010\u0001\u001a\u00020\u000e2\u0007\u0010\u0001\u001a\u00020\u000e8F@FX\u000e¢\u0006\u000e\u001a\u0005\b\u0001\u0010M\"\u0005\b\u0001\u0010O¨\u0006\u0001"}, d2 = {"Lcom/transsion/baseui/widget/magicindicator/ORCommonNavigator;", "Landroid/widget/FrameLayout;", "Lh00/a;", "Lg00/b$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a", "()V", "b", "c", "notifyDataSetChanged", "", "changed", "", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "position", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "(IFI)V", "onPageSelected", "(I)V", "state", "onPageScrollStateChanged", "onAttachToMagicIndicator", "onDetachFromMagicIndicator", "index", "totalCount", "enterPercent", "leftToRight", "onEnter", "(IIFZ)V", "leavePercent", "onLeave", "onSelected", "(II)V", "onDeselected", "Lj00/d;", "getPagerTitleView", "(I)Lj00/d;", "Landroid/widget/HorizontalScrollView;", "Landroid/widget/HorizontalScrollView;", "mScrollView", "Landroid/widget/LinearLayout;", "value", "Landroid/widget/LinearLayout;", "getTitleContainer", "()Landroid/widget/LinearLayout;", "titleContainer", "mIndicatorContainer", "Lj00/c;", "d", "Lj00/c;", "getPagerIndicator", "()Lj00/c;", "pagerIndicator", "Lik/a;", "e", "Lik/a;", "mAdapter", "Lg00/b;", "f", "Lg00/b;", "mNavigatorHelper", "adjust", "g", "Z", "isAdjustMode", "()Z", "setAdjustMode", "(Z)V", "enable", "h", "isEnablePivotScroll", "setEnablePivotScroll", "i", "F", "getScrollPivotX", "()F", "setScrollPivotX", "(F)V", "scrollPivotX", "j", "isSmoothScroll", "setSmoothScroll", "k", "isFollowTouch", "setFollowTouch", "l", "I", "getRightPadding", "()I", "setRightPadding", "rightPadding", "m", "getLeftPadding", "setLeftPadding", "leftPadding", "n", "isIndicatorOnTop", "setIndicatorOnTop", "o", "mSkimOver", "p", "isReselectWhenLayout", "setReselectWhenLayout", "", "Lk00/a;", "q", "Ljava/util/List;", "mPositionDataList", "Landroid/database/DataSetObserver;", "r", "Landroid/database/DataSetObserver;", "mObserver", "adapter", "getAdapter", "()Lik/a;", "setAdapter", "(Lik/a;)V", "skimOver", "isSkimOver", "setSkimOver", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ORCommonNavigator extends FrameLayout implements h00.a, b.a {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private HorizontalScrollView f52855a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f52856b;

    /* renamed from: c  reason: collision with root package name */
    private LinearLayout f52857c;

    /* renamed from: d  reason: collision with root package name */
    private c f52858d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ik.a f52859e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b f52860f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f52861g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f52862h;

    /* renamed from: i  reason: collision with root package name */
    private float f52863i = 0.5f;

    /* renamed from: j  reason: collision with root package name */
    private boolean f52864j = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f52865k = true;

    /* renamed from: l  reason: collision with root package name */
    private int f52866l;

    /* renamed from: m  reason: collision with root package name */
    private int f52867m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f52868n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f52869o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f52870p = true;

    /* renamed from: q  reason: collision with root package name */
    private final List f52871q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private final DataSetObserver f52872r = new a(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ORCommonNavigator(Context context) {
        super(context);
        Intrinsics.e(context);
        b bVar = new b();
        this.f52860f = bVar;
        bVar.k(this);
    }

    /* access modifiers changed from: private */
    public final void a() {
        View view;
        ViewParent parent;
        removeAllViews();
        if (this.f52861g) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout, this);
        }
        View findViewById = view.findViewById(R$id.scroll_view);
        Intrinsics.f(findViewById, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        this.f52855a = (HorizontalScrollView) findViewById;
        View findViewById2 = view.findViewById(R$id.title_container);
        Intrinsics.f(findViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) findViewById2;
        this.f52856b = linearLayout;
        if (linearLayout != null) {
            linearLayout.setPadding(this.f52867m, 0, this.f52866l, 0);
        }
        View findViewById3 = view.findViewById(R$id.indicator_container);
        Intrinsics.f(findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout2 = (LinearLayout) findViewById3;
        this.f52857c = linearLayout2;
        if (!(!this.f52868n || linearLayout2 == null || (parent = linearLayout2.getParent()) == null)) {
            parent.bringChildToFront(this.f52857c);
        }
        b();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: android.widget.LinearLayout$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: android.widget.LinearLayout$LayoutParams} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: android.widget.LinearLayout$LayoutParams} */
    /* JADX WARNING: type inference failed for: r3v4, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: type inference failed for: r3v9, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r3v11 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b() {
        /*
            r8 = this;
            g00.b r0 = r8.f52860f
            int r0 = r0.g()
            r1 = 0
            r2 = r1
        L_0x0008:
            r3 = 0
            r4 = -1
            if (r2 >= r0) goto L_0x005b
            ik.a r5 = r8.f52859e
            if (r5 == 0) goto L_0x0019
            android.content.Context r6 = r8.getContext()
            j00.d r5 = r5.c(r6, r2)
            goto L_0x001a
        L_0x0019:
            r5 = r3
        L_0x001a:
            ik.a r6 = r8.f52859e
            if (r6 == 0) goto L_0x002b
            android.content.Context r3 = r8.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r7)
            android.widget.LinearLayout$LayoutParams r3 = r6.h(r3, r2)
        L_0x002b:
            boolean r6 = r5 instanceof android.view.View
            if (r6 == 0) goto L_0x0058
            android.view.View r5 = (android.view.View) r5
            if (r3 != 0) goto L_0x0051
            boolean r3 = r8.f52861g
            if (r3 == 0) goto L_0x004b
            android.widget.LinearLayout$LayoutParams r3 = new android.widget.LinearLayout$LayoutParams
            r3.<init>(r1, r4)
            ik.a r4 = r8.f52859e
            if (r4 == 0) goto L_0x0051
            android.content.Context r6 = r8.getContext()
            float r4 = r4.d(r6, r2)
            r3.weight = r4
            goto L_0x0051
        L_0x004b:
            android.widget.LinearLayout$LayoutParams r3 = new android.widget.LinearLayout$LayoutParams
            r6 = -2
            r3.<init>(r6, r4)
        L_0x0051:
            android.widget.LinearLayout r4 = r8.f52856b
            if (r4 == 0) goto L_0x0058
            r4.addView(r5, r3)
        L_0x0058:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x005b:
            ik.a r0 = r8.f52859e
            if (r0 == 0) goto L_0x007f
            if (r0 == 0) goto L_0x0069
            android.content.Context r1 = r8.getContext()
            j00.c r3 = r0.b(r1)
        L_0x0069:
            r8.f52858d = r3
            boolean r0 = r3 instanceof android.view.View
            if (r0 == 0) goto L_0x007f
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r0.<init>(r4, r4)
            android.widget.LinearLayout r1 = r8.f52857c
            if (r1 == 0) goto L_0x007f
            j00.c r2 = r8.f52858d
            android.view.View r2 = (android.view.View) r2
            r1.addView(r2, r0)
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baseui.widget.magicindicator.ORCommonNavigator.b():void");
    }

    private final void c() {
        View view;
        this.f52871q.clear();
        int g11 = this.f52860f.g();
        for (int i11 = 0; i11 < g11; i11++) {
            k00.a aVar = new k00.a();
            LinearLayout linearLayout = this.f52856b;
            if (linearLayout != null) {
                view = linearLayout.getChildAt(i11);
            } else {
                view = null;
            }
            if (view != null) {
                aVar.f78136a = view.getLeft();
                aVar.f78137b = view.getTop();
                aVar.f78138c = view.getRight();
                int bottom = view.getBottom();
                aVar.f78139d = bottom;
                if (view instanceof j00.b) {
                    j00.b bVar = (j00.b) view;
                    aVar.f78140e = bVar.getContentLeft();
                    aVar.f78141f = bVar.getContentTop();
                    aVar.f78142g = bVar.getContentRight();
                    aVar.f78143h = bVar.getContentBottom();
                } else {
                    aVar.f78140e = aVar.f78136a;
                    aVar.f78141f = aVar.f78137b;
                    aVar.f78142g = aVar.f78138c;
                    aVar.f78143h = bottom;
                }
            }
            this.f52871q.add(aVar);
        }
    }

    public final ik.a getAdapter() {
        return this.f52859e;
    }

    public final int getLeftPadding() {
        return this.f52867m;
    }

    public final c getPagerIndicator() {
        return this.f52858d;
    }

    public final d getPagerTitleView(int i11) {
        View view;
        LinearLayout linearLayout = this.f52856b;
        if (linearLayout == null) {
            return null;
        }
        if (linearLayout != null) {
            view = linearLayout.getChildAt(i11);
        } else {
            view = null;
        }
        if (view instanceof d) {
            return (d) view;
        }
        return null;
    }

    public final int getRightPadding() {
        return this.f52866l;
    }

    public final float getScrollPivotX() {
        return this.f52863i;
    }

    public final LinearLayout getTitleContainer() {
        return this.f52856b;
    }

    public final boolean isAdjustMode() {
        return this.f52861g;
    }

    public final boolean isEnablePivotScroll() {
        return this.f52862h;
    }

    public final boolean isFollowTouch() {
        return this.f52865k;
    }

    public final boolean isIndicatorOnTop() {
        return this.f52868n;
    }

    public final boolean isReselectWhenLayout() {
        return this.f52870p;
    }

    public final boolean isSkimOver() {
        return this.f52869o;
    }

    public final boolean isSmoothScroll() {
        return this.f52864j;
    }

    public void notifyDataSetChanged() {
        ik.a aVar = this.f52859e;
        if (aVar != null && aVar != null) {
            aVar.e();
        }
    }

    public void onAttachToMagicIndicator() {
        a();
    }

    public void onDeselected(int i11, int i12) {
        View view;
        LinearLayout linearLayout = this.f52856b;
        if (linearLayout != null) {
            if (linearLayout != null) {
                view = linearLayout.getChildAt(i11);
            } else {
                view = null;
            }
            if (view instanceof d) {
                ((d) view).onDeselected(i11, i12);
            }
        }
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
        View view;
        LinearLayout linearLayout = this.f52856b;
        if (linearLayout != null) {
            if (linearLayout != null) {
                view = linearLayout.getChildAt(i11);
            } else {
                view = null;
            }
            if (view instanceof d) {
                ((d) view).onEnter(i11, i12, f11, z10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i11, int i12, int i13, int i14) {
        super.onLayout(z10, i11, i12, i13, i14);
        if (this.f52859e != null) {
            c();
            c cVar = this.f52858d;
            if (!(cVar == null || cVar == null)) {
                cVar.onPositionDataProvide(this.f52871q);
            }
            if (this.f52870p && this.f52860f.f() == 0) {
                onPageSelected(this.f52860f.e());
                onPageScrolled(this.f52860f.e(), 0.0f, 0);
            }
        }
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
        View view;
        LinearLayout linearLayout = this.f52856b;
        if (linearLayout != null) {
            if (linearLayout != null) {
                view = linearLayout.getChildAt(i11);
            } else {
                view = null;
            }
            if (view instanceof d) {
                ((d) view).onLeave(i11, i12, f11, z10);
            }
        }
    }

    public void onPageScrollStateChanged(int i11) {
        if (this.f52859e != null) {
            this.f52860f.h(i11);
            c cVar = this.f52858d;
            if (cVar != null && cVar != null) {
                cVar.onPageScrollStateChanged(i11);
            }
        }
    }

    public void onPageScrolled(int i11, float f11, int i12) {
        int i13;
        int i14;
        if (this.f52859e != null) {
            this.f52860f.i(i11, f11, i12);
            c cVar = this.f52858d;
            if (cVar != null) {
                cVar.onPageScrolled(i11, f11, i12);
            }
            if (this.f52855a != null && this.f52871q.size() > 0 && i11 >= 0 && i11 < this.f52871q.size() && this.f52865k) {
                int min = (int) Math.min((double) (this.f52871q.size() - 1), (double) i11);
                k00.a aVar = (k00.a) this.f52871q.get((int) Math.min((double) (this.f52871q.size() - 1), (double) (i11 + 1)));
                float a11 = (float) ((k00.a) this.f52871q.get(min)).a();
                HorizontalScrollView horizontalScrollView = this.f52855a;
                if (horizontalScrollView != null) {
                    i13 = horizontalScrollView.getWidth();
                } else {
                    i13 = 0;
                }
                float f12 = a11 - (((float) i13) * this.f52863i);
                float a12 = (float) aVar.a();
                HorizontalScrollView horizontalScrollView2 = this.f52855a;
                if (horizontalScrollView2 != null) {
                    i14 = horizontalScrollView2.getWidth();
                } else {
                    i14 = 0;
                }
                float f13 = a12 - (((float) i14) * this.f52863i);
                HorizontalScrollView horizontalScrollView3 = this.f52855a;
                if (horizontalScrollView3 != null) {
                    horizontalScrollView3.scrollTo((int) (f12 + ((f13 - f12) * f11)), 0);
                }
            }
        }
    }

    public void onPageSelected(int i11) {
        if (this.f52859e != null) {
            this.f52860f.j(i11);
            c cVar = this.f52858d;
            if (cVar != null && cVar != null) {
                cVar.onPageSelected(i11);
            }
        }
    }

    public void onSelected(int i11, int i12) {
        View view;
        LinearLayout linearLayout = this.f52856b;
        if (linearLayout != null) {
            if (linearLayout != null) {
                view = linearLayout.getChildAt(i11);
            } else {
                view = null;
            }
            if (view instanceof d) {
                ((d) view).onSelected(i11, i12);
            }
            if (!this.f52861g && !this.f52865k && this.f52855a != null && this.f52871q.size() > 0) {
                k00.a aVar = (k00.a) this.f52871q.get((int) Math.min((double) (this.f52871q.size() - 1), (double) i11));
                if (this.f52862h) {
                    HorizontalScrollView horizontalScrollView = this.f52855a;
                    Intrinsics.e(horizontalScrollView);
                    float a11 = ((float) aVar.a()) - (((float) horizontalScrollView.getWidth()) * this.f52863i);
                    if (this.f52864j) {
                        HorizontalScrollView horizontalScrollView2 = this.f52855a;
                        if (horizontalScrollView2 != null) {
                            horizontalScrollView2.smoothScrollTo((int) a11, 0);
                            return;
                        }
                        return;
                    }
                    HorizontalScrollView horizontalScrollView3 = this.f52855a;
                    if (horizontalScrollView3 != null) {
                        horizontalScrollView3.scrollTo((int) a11, 0);
                        return;
                    }
                    return;
                }
                HorizontalScrollView horizontalScrollView4 = this.f52855a;
                Intrinsics.e(horizontalScrollView4);
                int scrollX = horizontalScrollView4.getScrollX();
                int i13 = aVar.f78136a;
                if (scrollX <= i13) {
                    HorizontalScrollView horizontalScrollView5 = this.f52855a;
                    Intrinsics.e(horizontalScrollView5);
                    int scrollX2 = horizontalScrollView5.getScrollX() + getWidth();
                    int i14 = aVar.f78138c;
                    if (scrollX2 >= i14) {
                        return;
                    }
                    if (this.f52864j) {
                        HorizontalScrollView horizontalScrollView6 = this.f52855a;
                        if (horizontalScrollView6 != null) {
                            horizontalScrollView6.smoothScrollTo(i14 - getWidth(), 0);
                            return;
                        }
                        return;
                    }
                    HorizontalScrollView horizontalScrollView7 = this.f52855a;
                    if (horizontalScrollView7 != null) {
                        horizontalScrollView7.scrollTo(i14 - getWidth(), 0);
                    }
                } else if (this.f52864j) {
                    HorizontalScrollView horizontalScrollView8 = this.f52855a;
                    if (horizontalScrollView8 != null) {
                        horizontalScrollView8.smoothScrollTo(i13, 0);
                    }
                } else {
                    HorizontalScrollView horizontalScrollView9 = this.f52855a;
                    if (horizontalScrollView9 != null) {
                        horizontalScrollView9.scrollTo(i13, 0);
                    }
                }
            }
        }
    }

    public final void setAdapter(ik.a aVar) {
        ik.a aVar2;
        ik.a aVar3 = this.f52859e;
        if (aVar3 != aVar) {
            if (!(aVar3 == null || aVar3 == null)) {
                aVar3.g(this.f52872r);
            }
            this.f52859e = aVar;
            int i11 = 0;
            if (aVar != null) {
                if (aVar != null) {
                    aVar.f(this.f52872r);
                }
                b bVar = this.f52860f;
                ik.a aVar4 = this.f52859e;
                if (aVar4 != null) {
                    i11 = aVar4.a();
                }
                bVar.m(i11);
                if (this.f52856b != null && (aVar2 = this.f52859e) != null) {
                    aVar2.e();
                    return;
                }
                return;
            }
            this.f52860f.m(0);
            a();
        }
    }

    public final void setAdjustMode(boolean z10) {
        this.f52861g = z10;
    }

    public final void setEnablePivotScroll(boolean z10) {
        this.f52862h = z10;
    }

    public final void setFollowTouch(boolean z10) {
        this.f52865k = z10;
    }

    public final void setIndicatorOnTop(boolean z10) {
        this.f52868n = z10;
    }

    public final void setLeftPadding(int i11) {
        this.f52867m = i11;
    }

    public final void setReselectWhenLayout(boolean z10) {
        this.f52870p = z10;
    }

    public final void setRightPadding(int i11) {
        this.f52866l = i11;
    }

    public final void setScrollPivotX(float f11) {
        this.f52863i = f11;
    }

    public final void setSkimOver(boolean z10) {
        this.f52869o = z10;
        this.f52860f.l(z10);
    }

    public final void setSmoothScroll(boolean z10) {
        this.f52864j = z10;
    }

    /* compiled from: source */
    public static final class a extends DataSetObserver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ORCommonNavigator f52873a;

        a(ORCommonNavigator oRCommonNavigator) {
            this.f52873a = oRCommonNavigator;
        }

        public void onChanged() {
            int i11;
            b access$getMNavigatorHelper$p = this.f52873a.f52860f;
            ik.a access$getMAdapter$p = this.f52873a.f52859e;
            if (access$getMAdapter$p != null) {
                i11 = access$getMAdapter$p.a();
            } else {
                i11 = 0;
            }
            access$getMNavigatorHelper$p.m(i11);
            this.f52873a.a();
        }

        public void onInvalidated() {
        }
    }

    public void onDetachFromMagicIndicator() {
    }
}
