package com.transsion.member.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.member.R$styleable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u0000 =2\u00020\u0001:\u0005!\u000b(&\u000fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015JE\u0010\u001c\u001a\u00020\n26\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\fR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-RH\u00101\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010\"R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010\"R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010\"R\u0016\u0010:\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00109¨\u0006>"}, d2 = {"Lcom/transsion/member/view/CheckInView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "", "dp", "c", "(F)I", "onFinishInflate", "Lcom/transsion/member/view/CheckInView$d;", "binder", "setDataViewBinder", "(Lcom/transsion/member/view/CheckInView$d;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "position", "type", "listener", "setItemClicker", "(Lkotlin/jvm/functions/Function2;)V", "notifyItemCheckInStateChange", "(I)V", "notifyAllChange", "a", "I", "unActiveItemLayoutId", "doneItemLayoutId", "activeItemLayoutId", "d", "unActiveEndLayoutId", "e", "doneEndLayoutId", "f", "activeEndLayoutId", "g", "Lcom/transsion/member/view/CheckInView$d;", "viewBinder", "h", "Lkotlin/jvm/functions/Function2;", "clickListener", "i", "maxLength", "j", "spanCount", "k", "endSpanCount", "l", "F", "spaceV", "m", "spaceH", "Companion", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CheckInView extends RecyclerView {
    public static final int $stable = 8;
    public static final c Companion = new c((DefaultConstructorMarker) null);
    public static final int TYPE_END_ACTIVE = 5;
    public static final int TYPE_END_DONE = 4;
    public static final int TYPE_END_UNACTIVE = 6;
    public static final int TYPE_ITEM_ACTIVE = 2;
    public static final int TYPE_ITEM_DONE = 1;
    public static final int TYPE_ITEM_UNACTIVE = 3;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f55635a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f55636b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f55637c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f55638d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f55639e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f55640f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public d f55641g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Function2 f55642h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f55643i;

    /* renamed from: j  reason: collision with root package name */
    private int f55644j;

    /* renamed from: k  reason: collision with root package name */
    private int f55645k;

    /* renamed from: l  reason: collision with root package name */
    private float f55646l;

    /* renamed from: m  reason: collision with root package name */
    private float f55647m;

    /* compiled from: source */
    private final class a extends RecyclerView.Adapter {
        public a() {
        }

        /* access modifiers changed from: private */
        public static final void i(CheckInView checkInView, int i11, b bVar, View view) {
            Function2 access$getClickListener$p = checkInView.f55642h;
            if (access$getClickListener$p != null) {
                access$getClickListener$p.invoke(Integer.valueOf(i11), Integer.valueOf(bVar.f()));
            }
        }

        public int getItemCount() {
            return CheckInView.this.f55643i;
        }

        public int getItemViewType(int i11) {
            d access$getViewBinder$p = CheckInView.this.f55641g;
            if (access$getViewBinder$p != null) {
                return access$getViewBinder$p.b(i11);
            }
            return 3;
        }

        /* renamed from: h */
        public void onBindViewHolder(b bVar, int i11) {
            Intrinsics.h(bVar, "holder");
            d access$getViewBinder$p = CheckInView.this.f55641g;
            if (access$getViewBinder$p != null) {
                access$getViewBinder$p.a(bVar, i11);
            }
            bVar.itemView.setOnClickListener(new b(CheckInView.this, i11, bVar));
        }

        /* renamed from: j */
        public b onCreateViewHolder(ViewGroup viewGroup, int i11) {
            int i12;
            Intrinsics.h(viewGroup, "parent");
            CheckInView checkInView = CheckInView.this;
            LayoutInflater from = LayoutInflater.from(checkInView.getContext());
            switch (i11) {
                case 1:
                    i12 = CheckInView.this.f55636b;
                    break;
                case 2:
                    i12 = CheckInView.this.f55637c;
                    break;
                case 3:
                    i12 = CheckInView.this.f55635a;
                    break;
                case 4:
                    i12 = CheckInView.this.f55639e;
                    break;
                case 5:
                    i12 = CheckInView.this.f55640f;
                    break;
                case 6:
                    i12 = CheckInView.this.f55638d;
                    break;
                default:
                    i12 = CheckInView.this.f55635a;
                    break;
            }
            View inflate = from.inflate(i12, viewGroup, false);
            Intrinsics.g(inflate, "inflate(...)");
            return new b(checkInView, inflate, i11);
        }
    }

    /* compiled from: source */
    public final class b extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final int f55649a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CheckInView f55650b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(CheckInView checkInView, View view, int i11) {
            super(view);
            Intrinsics.h(view, "itemView");
            this.f55650b = checkInView;
            this.f55649a = i11;
        }

        public final int f() {
            return this.f55649a;
        }
    }

    /* compiled from: source */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* compiled from: source */
    public interface d {
        void a(b bVar, int i11);

        int b(int i11);
    }

    /* compiled from: source */
    public final class e extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f55651a;

        /* renamed from: b  reason: collision with root package name */
        private final int f55652b;

        /* renamed from: c  reason: collision with root package name */
        private final int f55653c;

        public e(int i11, int i12, int i13) {
            this.f55651a = i11;
            this.f55652b = i12;
            this.f55653c = i13;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i11 = this.f55651a;
            int i12 = childAdapterPosition % i11;
            int i13 = this.f55652b;
            rect.left = (i12 * i13) / i11;
            rect.right = i13 - (((i12 + 1) * i13) / i11);
            if (childAdapterPosition >= i11) {
                rect.top = this.f55653c;
            }
        }
    }

    /* compiled from: source */
    public static final class f extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ CheckInView f55655e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f55656f;

        f(CheckInView checkInView, GridLayoutManager gridLayoutManager) {
            this.f55655e = checkInView;
            this.f55656f = gridLayoutManager;
        }

        public int f(int i11) {
            int i12;
            RecyclerView.m layoutManager = this.f55655e.getLayoutManager();
            if (layoutManager != null) {
                i12 = layoutManager.getItemCount();
            } else {
                i12 = this.f55656f.U();
            }
            if (i11 == i12 - 1) {
                return 2;
            }
            return 1;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void b() {
        View childAt;
        RecyclerView.m layoutManager = getLayoutManager();
        int i11 = 0;
        if (!(layoutManager == null || (childAt = layoutManager.getChildAt(0)) == null)) {
            i11 = childAt.getMeasuredHeight();
        }
        int paddingTop = (i11 * ((this.f55643i / this.f55644j) + 1)) + getPaddingTop() + getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = paddingTop;
        setLayoutParams(layoutParams);
    }

    private final int c(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: private */
    public static final void d(CheckInView checkInView) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(checkInView.getContext(), checkInView.f55644j);
        gridLayoutManager.d0(new f(checkInView, gridLayoutManager));
        checkInView.setLayoutManager(gridLayoutManager);
        checkInView.setAdapter(new a());
        checkInView.addItemDecoration(new e(checkInView.f55644j, checkInView.c(8.0f), checkInView.c(12.0f)));
        checkInView.b();
    }

    public final void notifyAllChange() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void notifyItemCheckInStateChange(int i11) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i11);
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        post(new a(this));
    }

    public final void setDataViewBinder(d dVar) {
        Intrinsics.h(dVar, "binder");
        this.f55641g = dVar;
    }

    public final void setItemClicker(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55642h = function2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CheckInView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f55644j = 4;
        this.f55645k = 2;
        this.f55646l = 12.0f;
        this.f55647m = 8.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CheckInView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f55643i = obtainStyledAttributes.getInt(R$styleable.CheckInView_civ_length, 7);
        this.f55644j = obtainStyledAttributes.getInt(R$styleable.CheckInView_civ_spanCount, 4);
        this.f55645k = obtainStyledAttributes.getInt(R$styleable.CheckInView_civ_endSpanCount, 2);
        this.f55646l = obtainStyledAttributes.getFloat(R$styleable.CheckInView_civ_verticalSpace, 12.0f);
        this.f55647m = obtainStyledAttributes.getFloat(R$styleable.CheckInView_civ_horizontalSpace, 8.0f);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_unActiveItemLayout, 17367057);
        this.f55635a = resourceId;
        this.f55636b = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_doneItemLayout, resourceId);
        this.f55637c = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_activeItemLayout, this.f55635a);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_unActiveEndLayout, 17367057);
        this.f55638d = resourceId2;
        this.f55639e = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_doneEndLayout, resourceId2);
        this.f55640f = obtainStyledAttributes.getResourceId(R$styleable.CheckInView_civ_activeEndLayout, this.f55638d);
        obtainStyledAttributes.recycle();
        setWillNotDraw(false);
    }
}
