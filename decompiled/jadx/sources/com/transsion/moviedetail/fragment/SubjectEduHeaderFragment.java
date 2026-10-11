package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import cn.q;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectEduInfoMoreDetailDialog;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.web.api.WebConstants;
import hj.b;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002XD¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010 R\u0018\u0010(\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0016\u0010*\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010 R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010 R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/transsion/moviedetail/fragment/SubjectEduHeaderFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/q;", "<init>", "()V", "Landroid/view/View;", "view", "", "i0", "(Landroid/view/View;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "j0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "Landroid/view/LayoutInflater;", "inflater", "e0", "(Landroid/view/LayoutInflater;)Lcn/q;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "d0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "", "b", "Ljava/lang/String;", "TAG", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "d", "ops", "e", "mSubjectId", "f", "pageName", "", "g", "I", "curSeason", "h", "moduleName", "", "i", "Z", "isInterceptDetail", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "j", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "headerExtensionFragment", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubjectEduHeaderFragment extends BaseFragment<q> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f55983a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$1(this), new SubjectEduHeaderFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final String f55984b = "SubjectEduHeaderFragment";

    /* renamed from: c  reason: collision with root package name */
    private Subject f55985c;

    /* renamed from: d  reason: collision with root package name */
    private String f55986d;

    /* renamed from: e  reason: collision with root package name */
    private String f55987e;

    /* renamed from: f  reason: collision with root package name */
    private String f55988f = "subjectdetail";

    /* renamed from: g  reason: collision with root package name */
    private int f55989g = 1;

    /* renamed from: h  reason: collision with root package name */
    private String f55990h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f55991i;

    /* renamed from: j  reason: collision with root package name */
    private HeaderExtensionFragment f55992j;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55993a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55993a = function1;
        }

        public final Function a() {
            return this.f55993a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f55993a.invoke(obj);
        }
    }

    private final MovieDetailViewModel d0() {
        return (MovieDetailViewModel) this.f55983a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit f0(SubjectEduHeaderFragment subjectEduHeaderFragment, Pair pair) {
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        String str = subjectEduHeaderFragment.f55984b;
        aVar.c(str, "get movie detail data==" + pair, true);
        if (subject != null && subjectEduHeaderFragment.f55985c == null) {
            subjectEduHeaderFragment.j0(subject);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g0(SubjectEduHeaderFragment subjectEduHeaderFragment, Integer num) {
        Intrinsics.e(num);
        subjectEduHeaderFragment.f55989g = num.intValue();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h0(SubjectEduHeaderFragment subjectEduHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectEduHeaderFragment.i0(view);
    }

    private final void i0(View view) {
        if (!this.f55991i && !c.f52699a.a(view.getId(), 1000)) {
            a.C0299a.g(lg.a.f27369a, "Open the right to view more detail", false, 2, (Object) null);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                SubjectEduInfoMoreDetailDialog subjectEduInfoMoreDetailDialog = new SubjectEduInfoMoreDetailDialog();
                subjectEduInfoMoreDetailDialog.setArguments(d.b(TuplesKt.a("data_key_resource_detectors", this.f55985c)));
                subjectEduInfoMoreDetailDialog.n0(parentFragment, R$id.fl_bottom_dialog_container);
            }
        }
    }

    private final void j0(Subject subject) {
        String str;
        FrameLayout frameLayout;
        long j11;
        q qVar;
        CustomTextViewGroup customTextViewGroup;
        q qVar2;
        CustomTextViewGroup customTextViewGroup2;
        q qVar3;
        CustomTextViewGroup customTextViewGroup3;
        q qVar4;
        CustomTextViewGroup customTextViewGroup4;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        HashMap g11;
        HashMap g12;
        Subject subject2;
        this.f55985c = subject;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f55985c) != null) {
            subject2.setOps(this.f55986d);
        }
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.n(this.f55986d);
        }
        b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            String subjectId = subject.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            g12.put("subject_id", subjectId);
        }
        b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            g11.put("has_resource", String.valueOf(subject.getHasResource()));
        }
        q qVar5 = (q) getMViewBinding();
        if (!(qVar5 == null || (appCompatTextView4 = qVar5.f50877j) == null)) {
            appCompatTextView4.setText(subject.getTitle());
        }
        String description = subject.getDescription();
        if (description == null || description.length() <= 0) {
            q qVar6 = (q) getMViewBinding();
            if (!(qVar6 == null || (appCompatTextView = qVar6.f50873f) == null)) {
                jg.c.g(appCompatTextView);
            }
        } else {
            q qVar7 = (q) getMViewBinding();
            if (!(qVar7 == null || (appCompatTextView3 = qVar7.f50873f) == null)) {
                appCompatTextView3.setText(subject.getDescription());
            }
            q qVar8 = (q) getMViewBinding();
            if (!(qVar8 == null || (appCompatTextView2 = qVar8.f50873f) == null)) {
                jg.c.k(appCompatTextView2);
            }
        }
        int a11 = g.a(subject.getSubjectType());
        q qVar9 = (q) getMViewBinding();
        if (!(qVar9 == null || (appCompatImageView = qVar9.f50870c) == null)) {
            appCompatImageView.setImageResource(a11);
        }
        String category = subject.getCategory();
        if (!(category == null || (qVar4 = (q) getMViewBinding()) == null || (customTextViewGroup4 = qVar4.f50872e) == null)) {
            customTextViewGroup4.setText(category);
        }
        String genre = subject.getGenre();
        if (!(genre == null || (qVar3 = (q) getMViewBinding()) == null || (customTextViewGroup3 = qVar3.f50875h) == null)) {
            customTextViewGroup3.setText(genre);
        }
        String a12 = defpackage.a.a(this.f55985c);
        if (!(a12 == null || (qVar2 = (q) getMViewBinding()) == null || (customTextViewGroup2 = qVar2.f50874g) == null)) {
            customTextViewGroup2.setText(a12);
        }
        Context context = getContext();
        if (context != null) {
            int i11 = R$string.movie_detail_students;
            Long viewers = subject.getViewers();
            if (viewers != null) {
                j11 = viewers.longValue();
            } else {
                j11 = 0;
            }
            String string = context.getString(i11, new Object[]{Long.valueOf(j11)});
            if (!(string == null || (qVar = (q) getMViewBinding()) == null || (customTextViewGroup = qVar.f50878k) == null)) {
                customTextViewGroup.setText(string);
            }
        }
        if (this.f55991i) {
            q qVar10 = (q) getMViewBinding();
            if (qVar10 != null && (frameLayout = qVar10.f50869b) != null) {
                jg.c.g(frameLayout);
            }
        } else if (this.f55992j == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            HeaderExtensionFragment headerExtensionFragment = new HeaderExtensionFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data_key_resource_detectors", this.f55985c);
            bundle.putString("module_name", this.f55990h);
            bundle.putInt("season", this.f55989g);
            bundle.putString("ops", this.f55986d);
            bundle.putString(WebConstants.PAGE_FROM, this.f55988f);
            headerExtensionFragment.setArguments(bundle);
            p11.s(R$id.extension_container, headerExtensionFragment);
            this.f55992j = headerExtensionFragment;
            p11.j();
        }
    }

    /* renamed from: e0 */
    public q getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q c11 = q.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        Serializable serializable;
        Subject subject;
        String str;
        boolean z10;
        String str2;
        String str3;
        int i11;
        String str4;
        View view2;
        q qVar;
        AppCompatTextView appCompatTextView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        String str5 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("data_key_resource_detectors");
        } else {
            serializable = null;
        }
        if (serializable instanceof Subject) {
            subject = (Subject) serializable;
        } else {
            subject = null;
        }
        this.f55985c = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("ops");
        } else {
            str = null;
        }
        this.f55986d = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("is_Intercept_detail");
        } else {
            z10 = false;
        }
        this.f55991i = z10;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str2 = arguments4.getString("id");
        } else {
            str2 = null;
        }
        this.f55987e = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str3 = arguments5.getString("module_name");
        } else {
            str3 = null;
        }
        this.f55990h = str3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            i11 = arguments6.getInt("season");
        } else {
            i11 = 1;
        }
        this.f55989g = i11;
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str5 = arguments7.getString("ops");
        }
        this.f55986d = str5;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (str4 = arguments8.getString(WebConstants.PAGE_FROM)) == null) {
            str4 = "subjectdetail";
        }
        this.f55988f = str4;
        Subject subject2 = this.f55985c;
        if (subject2 != null) {
            Intrinsics.e(subject2);
            j0(subject2);
        }
        if (!(!this.f55991i || (qVar = (q) getMViewBinding()) == null || (appCompatTextView = qVar.f50877j) == null)) {
            appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        MovieDetailViewModel d02 = d0();
        d02.F().j(this, new a(new p1(this)));
        d02.K().j(this, new a(new q1(this)));
        q qVar2 = (q) getMViewBinding();
        if (qVar2 != null && (view2 = qVar2.f50879l) != null) {
            view2.setOnClickListener(new r1(this));
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void lazyLoadData() {
    }
}
