package com.transsion.member.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.member.R$styleable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b*\b\u0007\u0018\u0000 K*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u000568:\u0010\fB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0004\b\u001f\u0010 JE\u0010'\u001a\u00020\u000b26\u0010&\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u000b0!¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\rJ\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b0\u0010\u0019R\u0016\u00103\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u00102R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u00102R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00102R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=RH\u0010A\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000b\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010,\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010J\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010F¨\u0006L"}, d2 = {"Lcom/transsion/member/view/InviteUserView;", "T", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "", "dp", "c", "(F)I", "onFinishInflate", "", "isLoadingMoreState", "()Z", "", "list", "setData", "(Ljava/util/List;)V", "", "getData", "()Ljava/util/List;", "Lcom/transsion/member/view/InviteUserView$c;", "binder", "setDataViewBinder", "(Lcom/transsion/member/view/InviteUserView$c;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "type", "position", "listener", "setItemClicker", "(Lkotlin/jvm/functions/Function2;)V", "notifyItemInviteUserStateChange", "(I)V", "notifyAllItemInviteUserStateChange", "loadMoreEnable", "setLoadMoreEnable", "(Z)V", "newList", "onLoadMoreCompleted", "a", "I", "doneItemLayoutId", "activeItemLayoutId", "unActiveItemLayoutId", "d", "loadMoreItemLayoutId", "e", "spanCount", "f", "Ljava/util/List;", "g", "Lcom/transsion/member/view/InviteUserView$c;", "viewBinder", "h", "Lkotlin/jvm/functions/Function2;", "clickListener", "i", "F", "spaceH", "j", "Z", "k", "isLoadMoreLoading", "l", "needShowLoadMoreDismissAnimation", "Companion", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class InviteUserView<T> extends RecyclerView {
    public static final int $stable = 8;
    public static final b Companion = new b((DefaultConstructorMarker) null);
    public static final int TYPE_ITEM_ACTIVE = 2;
    public static final int TYPE_ITEM_DONE = 1;
    public static final int TYPE_ITEM_LOADMORE = 4;
    public static final int TYPE_ITEM_UNACTIVE = 3;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f55659a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f55660b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f55661c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f55662d;

    /* renamed from: e  reason: collision with root package name */
    private int f55663e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List f55664f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public c f55665g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Function2 f55666h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float f55667i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f55668j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f55669k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f55670l;

    /* compiled from: source */
    public static final class a extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InviteUserView f55671a;

        a(InviteUserView inviteUserView) {
            this.f55671a = inviteUserView;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i11, i12);
            if (!recyclerView.canScrollHorizontally(1) && this.f55671a.f55668j && !this.f55671a.f55669k) {
                this.f55671a.f55669k = true;
                c access$getViewBinder$p = this.f55671a.f55665g;
                if (access$getViewBinder$p != null) {
                    access$getViewBinder$p.a();
                }
                RecyclerView.b0 findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(this.f55671a.f55664f.size());
                if (findViewHolderForAdapterPosition != null && (findViewHolderForAdapterPosition instanceof e) && ((e) findViewHolderForAdapterPosition).f() == 4) {
                    View view = findViewHolderForAdapterPosition.itemView;
                    Intrinsics.g(view, "itemView");
                    jg.c.k(view);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: source */
    public interface c {
        void a();

        int b(int i11, Object obj);

        void c(e eVar, int i11, Object obj);
    }

    /* compiled from: source */
    private final class d extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        private final int f55672a;

        /* compiled from: source */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f55674a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ InviteUserView f55675b;

            a(e eVar, InviteUserView inviteUserView) {
                this.f55674a = eVar;
                this.f55675b = inviteUserView;
            }

            public void onAnimationEnd(Animator animator) {
                Intrinsics.h(animator, "animation");
                View view = this.f55674a.itemView;
                Intrinsics.g(view, "itemView");
                jg.c.h(view);
                this.f55675b.f55670l = false;
                this.f55674a.itemView.setAlpha(1.0f);
                this.f55674a.itemView.setScaleX(1.0f);
                this.f55674a.itemView.setScaleY(1.0f);
                InviteUserView inviteUserView = this.f55675b;
                int width = this.f55674a.itemView.getWidth();
                InviteUserView inviteUserView2 = this.f55675b;
                inviteUserView.smoothScrollBy(-(width + inviteUserView2.c(inviteUserView2.f55667i)), 0);
            }
        }

        public d(int i11) {
            this.f55672a = i11;
        }

        private final View h(int i11, ViewGroup viewGroup) {
            int i12;
            if (InviteUserView.this.f55668j && i11 == 4 && InviteUserView.this.f55662d == 0) {
                ProgressBar progressBar = new ProgressBar(InviteUserView.this.getContext(), (AttributeSet) null, 16842871);
                InviteUserView inviteUserView = InviteUserView.this;
                progressBar.setIndeterminate(true);
                if (Build.VERSION.SDK_INT < 29) {
                    return progressBar;
                }
                progressBar.setMinWidth(inviteUserView.c(50.0f));
                progressBar.setMinHeight(inviteUserView.c(50.0f));
                return progressBar;
            }
            LayoutInflater from = LayoutInflater.from(InviteUserView.this.getContext());
            if (i11 == 1) {
                i12 = InviteUserView.this.f55659a;
            } else if (i11 == 2) {
                i12 = InviteUserView.this.f55660b;
            } else if (i11 != 3) {
                i12 = InviteUserView.this.f55662d;
            } else {
                i12 = InviteUserView.this.f55661c;
            }
            View inflate = from.inflate(i12, viewGroup, false);
            Intrinsics.e(inflate);
            return inflate;
        }

        /* access modifiers changed from: private */
        public static final void j(InviteUserView inviteUserView, int i11, e eVar, View view) {
            Function2 access$getClickListener$p = inviteUserView.f55666h;
            if (access$getClickListener$p != null) {
                access$getClickListener$p.invoke(Integer.valueOf(i11), Integer.valueOf(eVar.f()));
            }
        }

        public int getItemCount() {
            return InviteUserView.this.f55664f.size() + (InviteUserView.this.f55668j ? 1 : 0);
        }

        public int getItemViewType(int i11) {
            if (i11 >= InviteUserView.this.f55664f.size()) {
                return 4;
            }
            c access$getViewBinder$p = InviteUserView.this.f55665g;
            if (access$getViewBinder$p != null) {
                return access$getViewBinder$p.b(i11, InviteUserView.this.f55664f.get(i11));
            }
            return 1;
        }

        /* renamed from: i */
        public void onBindViewHolder(e eVar, int i11) {
            Intrinsics.h(eVar, "holder");
            View view = eVar.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = this.f55672a;
            view.setLayoutParams(layoutParams);
            if (eVar.f() != 4) {
                c access$getViewBinder$p = InviteUserView.this.f55665g;
                if (access$getViewBinder$p != null) {
                    access$getViewBinder$p.c(eVar, i11, InviteUserView.this.f55664f.get(i11));
                }
                eVar.itemView.setOnClickListener(new f(InviteUserView.this, i11, eVar));
            } else if (InviteUserView.this.f55669k) {
                View view2 = eVar.itemView;
                Intrinsics.g(view2, "itemView");
                jg.c.k(view2);
                eVar.itemView.setAlpha(1.0f);
                eVar.itemView.setScaleX(1.0f);
                eVar.itemView.setScaleY(1.0f);
            } else {
                View view3 = eVar.itemView;
                Intrinsics.g(view3, "itemView");
                jg.c.k(view3);
                if (InviteUserView.this.f55670l) {
                    eVar.itemView.animate().scaleX(0.1f).scaleY(0.1f).alpha(0.0f).setDuration(200).setListener(new a(eVar, InviteUserView.this)).start();
                }
            }
        }

        /* renamed from: k */
        public e onCreateViewHolder(ViewGroup viewGroup, int i11) {
            Intrinsics.h(viewGroup, "parent");
            return new e(InviteUserView.this, h(i11, viewGroup), i11);
        }
    }

    /* compiled from: source */
    public final class e extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final int f55676a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InviteUserView f55677b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(InviteUserView inviteUserView, View view, int i11) {
            super(view);
            Intrinsics.h(view, "itemView");
            this.f55677b = inviteUserView;
            this.f55676a = i11;
        }

        public final int f() {
            return this.f55676a;
        }
    }

    /* compiled from: source */
    public final class f extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        private final int f55678a;

        public f(int i11) {
            this.f55678a = i11;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    i11 = adapter.getItemCount();
                } else {
                    i11 = 0;
                }
                if (childAdapterPosition == i11 - 1) {
                    rect.left = 0;
                } else {
                    rect.left = this.f55678a;
                }
            } else if (childAdapterPosition == 0) {
                rect.left = 0;
            } else {
                rect.left = this.f55678a;
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InviteUserView(Context context) {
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
        int paddingTop = i11 + getPaddingTop() + getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = paddingTop;
        setLayoutParams(layoutParams);
    }

    /* access modifiers changed from: private */
    public final int c(float f11) {
        return (int) ((f11 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* access modifiers changed from: private */
    public static final void d(InviteUserView inviteUserView) {
        inviteUserView.setLayoutManager(new LinearLayoutManager(inviteUserView.getContext(), 0, false));
        int measuredWidth = inviteUserView.getMeasuredWidth();
        int c11 = inviteUserView.c(inviteUserView.f55667i);
        int i11 = inviteUserView.f55663e;
        inviteUserView.setAdapter(new d((measuredWidth - (c11 * (i11 - 1))) / i11));
        inviteUserView.addItemDecoration(new f(inviteUserView.c(inviteUserView.f55667i)));
        inviteUserView.b();
    }

    public final List<T> getData() {
        return this.f55664f;
    }

    public final boolean isLoadingMoreState() {
        return this.f55669k;
    }

    public final void notifyAllItemInviteUserStateChange() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void notifyItemInviteUserStateChange(int i11) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i11);
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        post(new c(this));
    }

    public final void onLoadMoreCompleted(List<? extends T> list) {
        Intrinsics.h(list, "newList");
        this.f55669k = false;
        int size = this.f55664f.size();
        this.f55664f.addAll(list);
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeInserted(size, this.f55664f.size());
        }
        this.f55670l = true;
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.notifyItemChanged(this.f55664f.size() + 1);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setData(List<? extends T> list) {
        Intrinsics.h(list, "list");
        this.f55664f = CollectionsKt.U0(list);
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void setDataViewBinder(c cVar) {
        Intrinsics.h(cVar, "binder");
        this.f55665g = cVar;
    }

    public final void setItemClicker(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55666h = function2;
    }

    public final void setLoadMoreEnable(boolean z10) {
        this.f55668j = z10;
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InviteUserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InviteUserView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InviteUserView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f55663e = 5;
        this.f55664f = new ArrayList();
        this.f55667i = 8.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.InviteUserView);
        Intrinsics.g(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f55667i = obtainStyledAttributes.getFloat(R$styleable.InviteUserView_iuv_inviteViewHorizontalSpace, 8.0f);
        this.f55659a = obtainStyledAttributes.getResourceId(R$styleable.InviteUserView_iuv_doneItemLayout, 17367057);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.InviteUserView_iuv_unActiveItemLayout, 17367057);
        this.f55661c = resourceId;
        this.f55660b = obtainStyledAttributes.getResourceId(R$styleable.InviteUserView_iuv_activeItemLayout, resourceId);
        this.f55662d = obtainStyledAttributes.getResourceId(R$styleable.InviteUserView_iuv_loadMoreItemLayout, 0);
        this.f55663e = obtainStyledAttributes.getInt(R$styleable.InviteUserView_iuv_length, 5);
        this.f55668j = obtainStyledAttributes.getBoolean(R$styleable.InviteUserView_iuv_loadMoreEnable, false);
        obtainStyledAttributes.recycle();
        setWillNotDraw(false);
        addOnScrollListener(new a(this));
    }
}
