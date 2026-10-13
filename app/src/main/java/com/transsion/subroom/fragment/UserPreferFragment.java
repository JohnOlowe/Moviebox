package com.transsion.subroom.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.b;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import au.d;
import bu.c;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.mb.config.download.UserPreferOption;
import com.transsion.startup.StartupManager;
import com.transsion.subroom.R$drawable;
import com.transsion.subroom.R$id;
import com.transsion.subroom.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002XD¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R3\u00102\u001a\u001f\u0012\u0013\u0012\u00110,¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0006\u0012\u0004\u0018\u00010\b0+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010>R\u0018\u0010K\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010B¨\u0006L"}, d2 = {"Lcom/transsion/subroom/fragment/UserPreferFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lau/d;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "f0", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "view", "e0", "(Landroid/view/View;)V", "i0", "Landroid/view/LayoutInflater;", "inflater", "d0", "(Landroid/view/LayoutInflater;)Lau/d;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "v", "onClick", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "Ljava/lang/String;", "TAG", "Lcom/transsion/subroom/adapter/a;", "b", "Lcom/transsion/subroom/adapter/a;", "mAdapter", "", "Lcom/transsion/mb/config/download/UserPreferOption;", "c", "Ljava/util/List;", "mCheckedList", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "removeFragment", "d", "Lkotlin/jvm/functions/Function1;", "mCallback", "e", "Landroid/view/ViewGroup;", "parentView", "f", "Landroid/view/View;", "rootView", "g", "Z", "viewCreated", "Landroid/widget/TextView;", "h", "Landroid/widget/TextView;", "tvSkip", "Landroid/widget/ProgressBar;", "i", "Landroid/widget/ProgressBar;", "pbSkip", "Landroidx/recyclerview/widget/RecyclerView;", "j", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "k", "tvSubmit", "l", "loadView", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class UserPreferFragment extends BaseFragment<d> implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private final String a = "UserPrefer-tag";

    /* renamed from: b  reason: collision with root package name */
    private com.transsion.subroom.adapter.a b;

    /* renamed from: c  reason: collision with root package name */
    private List c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private Function1 d = new bu.a();

    /* renamed from: e  reason: collision with root package name */
    private ViewGroup e;

    /* renamed from: f  reason: collision with root package name */
    private View f;

    /* renamed from: g  reason: collision with root package name */
    private boolean g;

    /* renamed from: h  reason: collision with root package name */
    private TextView h;

    /* renamed from: i  reason: collision with root package name */
    private ProgressBar i;

    /* renamed from: j  reason: collision with root package name */
    private RecyclerView j;

    /* renamed from: k  reason: collision with root package name */
    private TextView k;

    /* renamed from: l  reason: collision with root package name */
    private ProgressBar l;

    /* compiled from: source */
    public static final class a extends androidx.recyclerview.widget.DiffUtil$e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(Object o1, Object o2) { return areContentsTheSame((UserPreferOption) o1, (UserPreferOption) o2); }
        public boolean areContentsTheSame(UserPreferOption userPreferOption, UserPreferOption userPreferOption2) {
            Intrinsics.h(userPreferOption, "oldItem");
            Intrinsics.h(userPreferOption2, "newItem");
            return Intrinsics.c(userPreferOption.getId(), userPreferOption2.getId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(Object o1, Object o2) { return areItemsTheSame((UserPreferOption) o1, (UserPreferOption) o2); }
        public boolean areItemsTheSame(UserPreferOption userPreferOption, UserPreferOption userPreferOption2) {
            Intrinsics.h(userPreferOption, "oldItem");
            Intrinsics.h(userPreferOption2, "newItem");
            return Intrinsics.c(userPreferOption.getId(), userPreferOption2.getId());
        }
    }

    private final void f0(ViewGroup viewGroup) {
        TextView textView;
        ProgressBar progressBar;
        RecyclerView recyclerView;
        TextView textView2;
        ProgressBar progressBar2 = null;
        if (viewGroup != null) {
            textView = (TextView) viewGroup.findViewById(R$id.tv_skip);
        } else {
            textView = null;
        }
        this.h = textView;
        if (viewGroup != null) {
            progressBar = (ProgressBar) viewGroup.findViewById(R$id.pb_skip);
        } else {
            progressBar = null;
        }
        this.i = progressBar;
        if (viewGroup != null) {
            recyclerView = (RecyclerView) viewGroup.findViewById(R$id.recycler_view);
        } else {
            recyclerView = null;
        }
        this.j = recyclerView;
        if (viewGroup != null) {
            textView2 = (TextView) viewGroup.findViewById(R$id.tv_submit);
        } else {
            textView2 = null;
        }
        this.k = textView2;
        if (viewGroup != null) {
            progressBar2 = (ProgressBar) viewGroup.findViewById(R$id.load_view);
        }
        this.l = progressBar2;
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        TextView textView5 = this.k;
        if (textView5 != null) {
            textView5.setSelected(true);
        }
        com.transsion.subroom.adapter.a aVar = new com.transsion.subroom.adapter.a(new ArrayList());
        aVar.w1(new c(this));
        aVar.R0(new a());
        this.b = aVar;
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView2.getContext());
            flexboxLayoutManager.c0(0);
            flexboxLayoutManager.d0(1);
            flexboxLayoutManager.e0(0);
            recyclerView2.setLayoutManager(flexboxLayoutManager);
            com.google.android.flexbox.d dVar = new com.google.android.flexbox.d(recyclerView2.getContext());
            dVar.l(3);
            dVar.i(androidx.core.content.b.getDrawable(Utils.a(), R$drawable.space_user_perfer_decoration));
            recyclerView2.addItemDecoration(dVar);
            recyclerView2.setAdapter(this.b);
        }
        e0(viewGroup);
    }

    /* access modifiers changed from: private */
    public static final void g0(UserPreferFragment userPreferFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.mb.config.download.UserPreferOption");
        UserPreferOption userPreferOption = (UserPreferOption) item;
        boolean isSelected = view.isSelected();
        if (isSelected) {
            userPreferFragment.c.remove(userPreferOption);
            view.setSelected(!isSelected);
        } else if (userPreferFragment.c.size() >= 5) {
            uh.b.a.d(R$string.choose_up_to_5);
        } else {
            userPreferFragment.c.add(userPreferOption);
            view.setSelected(!isSelected);
        }
        TextView textView = userPreferFragment.k;
        if (textView != null) {
            textView.setSelected(userPreferFragment.c.isEmpty());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit h0(boolean z10) {
        return Unit.a;
    }

    private final void i0() {
        TextView textView = this.k;
        if (textView != null) {
            textView.setClickable(false);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setText("");
        }
        ProgressBar progressBar = this.l;
        if (progressBar != null) {
            jg.c.k(progressBar);
        }
        ArrayList arrayList = new ArrayList();
        for (Object item : this.c) {
            UserPreferOption id2 = (UserPreferOption) item;
            String id3 = id2.getId();
            if (id3 != null) {
                arrayList.add(id3);
            }
        }
        StartupManager.g.a().p0(arrayList, new bu.b(this));
        this.d.invoke(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static final Unit j0(UserPreferFragment userPreferFragment, boolean z10) {
        lg.a.a aVar = lg.a.a;
        String str = userPreferFragment.a;
        lg.a.a.f(aVar, str, "submit success result = " + z10, false, 4, (Object) null);
        return Unit.a;
    }

    /* renamed from: d0 */
    public d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        au.d c11 = au.d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.e = (ViewGroup) view;
        if (this.f != null) {
            lg.a.a.f(lg.a.a, "userPrefer", "userprefer, xml inflate before viewCreated", false, 4, (Object) null);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            f0(this.e);
            return;
        }
        this.g = true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("UserPrefer", false, 2, (DefaultConstructorMarker) null);
    }

    public void onClick(View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i11 = R$id.tv_skip;
        if (num != null && num.intValue() == i11) {
            this.d.invoke(Boolean.TRUE);
            ProgressBar progressBar = this.i;
            if (progressBar != null) {
                jg.c.k(progressBar);
            }
            TextView textView = this.h;
            if (textView != null) {
                jg.c.h(textView);
                return;
            }
            return;
        }
        int i12 = R$id.tv_submit;
        if (num == null || num.intValue() != i12) {
            return;
        }
        if (this.c.isEmpty()) {
            uh.b.a.d(R$string.choose_at_least_one);
        } else if (!m.a.e()) {
            uh.b.a.d(com.tn.lib.widget.R$string.no_network_toast);
        } else {
            i0();
        }
    }

    public void lazyLoadData() {
    }

    private final void e0(View view) {
    }
}
