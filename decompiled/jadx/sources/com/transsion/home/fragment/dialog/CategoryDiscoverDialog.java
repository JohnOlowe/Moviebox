package com.transsion.home.fragment.dialog;

import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.R$style;
import com.transsion.home.bean.HomeTabItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u00049:*;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00062\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001d¢\u0006\u0004\b \u0010!J2\u0010'\u001a\u00020\u00062#\u0010&\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00060\"¢\u0006\u0004\b'\u0010(R\"\u00100\u001a\u00020)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R5\u00103\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u001e048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/transsion/home/fragment/dialog/CategoryDiscoverDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/view/View;", "view", "", "t0", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onResume", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Lcom/transsion/home/bean/HomeTabItem;", "tabs", "s0", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "categoryName", "callback", "q0", "(Lkotlin/jvm/functions/Function1;)V", "", "c", "I", "getCurrentTabIndex", "()I", "r0", "(I)V", "currentTabIndex", "d", "Lkotlin/jvm/functions/Function1;", "mCallback", "", "e", "Ljava/util/List;", "tabList", "f", "b", "a", "CategorySelectEvent", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CategoryDiscoverDialog extends BaseDialog {

    /* renamed from: f  reason: collision with root package name */
    public static final b f54003f = new b((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f54004g = 8;

    /* renamed from: c  reason: collision with root package name */
    private int f54005c;

    /* renamed from: d  reason: collision with root package name */
    private Function1 f54006d;

    /* renamed from: e  reason: collision with root package name */
    private List f54007e = new ArrayList();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/transsion/home/fragment/dialog/CategoryDiscoverDialog$CategorySelectEvent;", "Landroid/os/Parcelable;", "categoryName", "", "<init>", "(Ljava/lang/String;)V", "getCategoryName", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class CategorySelectEvent implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<CategorySelectEvent> CREATOR = new a();
        private final String categoryName;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final CategorySelectEvent createFromParcel(Parcel parcel) {
                Intrinsics.h(parcel, "parcel");
                return new CategorySelectEvent(parcel.readString());
            }

            /* renamed from: b */
            public final CategorySelectEvent[] newArray(int i11) {
                return new CategorySelectEvent[i11];
            }
        }

        public CategorySelectEvent(String str) {
            Intrinsics.h(str, "categoryName");
            this.categoryName = str;
        }

        public static /* synthetic */ CategorySelectEvent copy$default(CategorySelectEvent categorySelectEvent, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = categorySelectEvent.categoryName;
            }
            return categorySelectEvent.copy(str);
        }

        public final String component1() {
            return this.categoryName;
        }

        public final CategorySelectEvent copy(String str) {
            Intrinsics.h(str, "categoryName");
            return new CategorySelectEvent(str);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof CategorySelectEvent) && Intrinsics.c(this.categoryName, ((CategorySelectEvent) obj).categoryName)) {
                return true;
            }
            return false;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public int hashCode() {
            return this.categoryName.hashCode();
        }

        public String toString() {
            String str = this.categoryName;
            return "CategorySelectEvent(categoryName=" + str + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.categoryName);
        }
    }

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/transsion/home/fragment/dialog/CategoryDiscoverDialog$a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/HomeTabItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "data", "", "currentTabIndex", "<init>", "(Ljava/util/List;I)V", "holder", "item", "", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/HomeTabItem;)V", "F", "I", "G", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class a extends BaseQuickAdapter {
        private static final C0680a G = new C0680a((DefaultConstructorMarker) null);
        public static final int H = 8;
        @Deprecated
        public static final float I = 22.0f;
        @Deprecated
        public static final float J = 120.0f;
        private final int F;

        /* renamed from: com.transsion.home.fragment.dialog.CategoryDiscoverDialog$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        private static final class C0680a {
            public /* synthetic */ C0680a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0680a() {
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(List<HomeTabItem> list, int i11) {
            super(R$layout.item_category_discover_layout, list);
            Intrinsics.h(list, "data");
            this.F = i11;
        }

        /* access modifiers changed from: private */
        public static final Unit D1(AppCompatImageView appCompatImageView, String str, View view, boolean z10, boolean z11, long j11) {
            if (!Intrinsics.c(appCompatImageView.getTag(), str)) {
                return Unit.f74408a;
            }
            if (!z10) {
                appCompatImageView.setVisibility(8);
                view.setVisibility(0);
            }
            return Unit.f74408a;
        }

        /* JADX WARNING: type inference failed for: r6v3, types: [android.view.ViewGroup$LayoutParams] */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* renamed from: C1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r10, com.transsion.home.bean.HomeTabItem r11) {
            /*
                r9 = this;
                java.lang.String r0 = "holder"
                kotlin.jvm.internal.Intrinsics.h(r10, r0)
                java.lang.String r0 = "item"
                kotlin.jvm.internal.Intrinsics.h(r11, r0)
                int r0 = com.transsion.home.R$id.tvCategoryName
                java.lang.String r1 = r11.getName()
                r10.setText((int) r0, (java.lang.CharSequence) r1)
                int r0 = com.transsion.home.R$id.tvCategoryName
                android.view.View r0 = r10.getView(r0)
                int r1 = com.transsion.home.R$id.ivCategoryNameImage
                android.view.View r1 = r10.getView(r1)
                androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
                r2 = 0
                r0.setVisibility(r2)
                r3 = 8
                r1.setVisibility(r3)
                r4 = 0
                r1.setImageDrawable(r4)
                com.transsion.home.bean.NameImage r5 = r11.getNameImage()
                if (r5 == 0) goto L_0x0039
                java.lang.String r5 = r5.getUrl()
                goto L_0x003a
            L_0x0039:
                r5 = r4
            L_0x003a:
                if (r5 == 0) goto L_0x00b9
                boolean r6 = kotlin.text.StringsKt.q0(r5)
                if (r6 == 0) goto L_0x0044
                goto L_0x00b9
            L_0x0044:
                android.view.View r10 = r10.itemView
                android.content.Context r10 = r10.getContext()
                r6 = 1123024896(0x42f00000, float:120.0)
                int r6 = com.blankj.utilcode.util.a0.a(r6)
                r7 = 1102053376(0x41b00000, float:22.0)
                int r7 = com.blankj.utilcode.util.a0.a(r7)
                com.transsion.home.bean.NameImage r11 = r11.getNameImage()
                if (r11 == 0) goto L_0x0070
                java.lang.Integer r11 = r11.getWidth()
                if (r11 == 0) goto L_0x0070
                int r11 = r11.intValue()
                float r11 = (float) r11
                int r11 = com.blankj.utilcode.util.a0.a(r11)
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
                goto L_0x0071
            L_0x0070:
                r11 = r4
            L_0x0071:
                if (r11 == 0) goto L_0x007c
                int r11 = r11.intValue()
                int r11 = kotlin.ranges.RangesKt.i(r11, r6)
                goto L_0x007d
            L_0x007c:
                r11 = -2
            L_0x007d:
                android.view.ViewGroup$LayoutParams r6 = r1.getLayoutParams()
                boolean r8 = r6 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
                if (r8 == 0) goto L_0x0088
                r4 = r6
                androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            L_0x0088:
                if (r4 == 0) goto L_0x0091
                r4.width = r11
                r4.height = r7
                r1.setLayoutParams(r4)
            L_0x0091:
                r1.setTag(r5)
                r1.setVisibility(r2)
                r0.setVisibility(r3)
                ej.f$a r11 = ej.f.f61182a
                kotlin.jvm.internal.Intrinsics.e(r10)
                ej.f$b r10 = r11.m(r10)
                ej.f$b r10 = r10.g(r5)
                int r11 = com.tn.lib.widget.R$color.transparent
                ej.f$b r10 = r10.i(r11)
                com.transsion.home.fragment.dialog.c r11 = new com.transsion.home.fragment.dialog.c
                r11.<init>(r1, r5, r0)
                ej.f$b r10 = r10.b(r11)
                r10.d(r1)
            L_0x00b9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.dialog.CategoryDiscoverDialog.a.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.home.bean.HomeTabItem):void");
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CategoryDiscoverDialog a() {
            return new CategoryDiscoverDialog();
        }

        private b() {
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f54008a;

        /* renamed from: b  reason: collision with root package name */
        private final int f54009b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f54010c;

        public c(int i11, int i12, boolean z10) {
            this.f54008a = i11;
            this.f54009b = i12;
            this.f54010c = z10;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i11 = this.f54008a;
            int i12 = childAdapterPosition % i11;
            if (this.f54010c) {
                int i13 = this.f54009b;
                rect.left = i13 - ((i12 * i13) / i11);
                rect.right = ((i12 + 1) * i13) / i11;
                if (childAdapterPosition < i11) {
                    rect.top = i13;
                }
                rect.bottom = i13;
                return;
            }
            int i14 = this.f54009b;
            rect.left = (i12 * i14) / i11;
            rect.right = i14 - (((i12 + 1) * i14) / i11);
            if (childAdapterPosition >= i11) {
                rect.top = i14;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(CategoryDiscoverDialog categoryDiscoverDialog, View view) {
        categoryDiscoverDialog.dismissAllowingStateLoss();
    }

    private final void t0(View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rvCategories);
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
        a aVar = new a(this.f54007e, this.f54005c);
        aVar.w1(new b(this));
        recyclerView.setAdapter(aVar);
        recyclerView.addItemDecoration(new c(2, a0.a(12.0f), true));
    }

    /* access modifiers changed from: private */
    public static final void u0(CategoryDiscoverDialog categoryDiscoverDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        HomeTabItem homeTabItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        categoryDiscoverDialog.dismissAllowingStateLoss();
        Function1 function1 = categoryDiscoverDialog.f54006d;
        if (function1 != null) {
            Object l02 = CollectionsKt.l0(baseQuickAdapter.getData(), i11);
            if (l02 instanceof HomeTabItem) {
                homeTabItem = (HomeTabItem) l02;
            } else {
                homeTabItem = null;
            }
            function1.invoke(homeTabItem);
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null && bundle.getBoolean("category_discover", false)) {
            dismissAllowingStateLoss();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.FullScreenDialogFromBottom);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        return layoutInflater.inflate(R$layout.dialog_category_discover_layout, viewGroup, false);
    }

    public void onResume() {
        super.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("category_discover", true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
        view.findViewById(R$id.btnClose).setOnClickListener(new a(this));
        t0(view);
    }

    public final void q0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f54006d = function1;
    }

    public final void r0(int i11) {
        this.f54005c = i11;
    }

    public final void s0(List list) {
        if (list != null) {
            this.f54007e.addAll(CollectionsKt.f0(list));
        }
    }
}
