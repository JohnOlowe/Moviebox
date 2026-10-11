package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import cn.s;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.c;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectInfoMoreDetailDialog;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.web.api.WebConstants;
import hj.b;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Deprecated;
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
import kotlin.text.StringsKt;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J!\u0010#\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b#\u0010!R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00106\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010.R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/transsion/moviedetail/fragment/SubjectMovieHeaderFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/s;", "<init>", "()V", "Landroid/view/View;", "view", "", "n0", "(Landroid/view/View;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "q0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "releaseDate", "f0", "(Ljava/lang/String;)Ljava/lang/String;", "", "addStatus", "o0", "(Ljava/lang/Integer;)V", "seeStatus", "p0", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lcn/s;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "g0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "c", "Ljava/lang/String;", "ops", "d", "mSubjectId", "e", "pageName", "f", "I", "curSeason", "g", "moduleName", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "h", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "headerExtensionFragment", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class SubjectMovieHeaderFragment extends BaseFragment<s> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56007a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$1(this), new SubjectMovieHeaderFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private Subject f56008b;

    /* renamed from: c  reason: collision with root package name */
    private String f56009c;

    /* renamed from: d  reason: collision with root package name */
    private String f56010d;

    /* renamed from: e  reason: collision with root package name */
    private String f56011e = "subjectdetail";

    /* renamed from: f  reason: collision with root package name */
    private int f56012f = 1;

    /* renamed from: g  reason: collision with root package name */
    private String f56013g;

    /* renamed from: h  reason: collision with root package name */
    private HeaderExtensionFragment f56014h;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56015a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56015a = function1;
        }

        public final Function a() {
            return this.f56015a;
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
            this.f56015a.invoke(obj);
        }
    }

    private final String f0(String str) {
        if (str.length() < 4) {
            return str;
        }
        String substring = str.substring(0, 4);
        Intrinsics.g(substring, "substring(...)");
        return substring;
    }

    private final MovieDetailViewModel g0() {
        return (MovieDetailViewModel) this.f56007a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit i0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Pair pair) {
        HashMap g11;
        HashMap g12;
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("movie_detail", "get movie detail data==" + pair, true);
        if (subject != null) {
            subjectMovieHeaderFragment.q0(subject);
            b logViewConfig = subjectMovieHeaderFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            b logViewConfig2 = subjectMovieHeaderFragment.getLogViewConfig();
            if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                g12.put("subject_id", subjectId);
            }
            b logViewConfig3 = subjectMovieHeaderFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer num) {
        Intrinsics.e(num);
        subjectMovieHeaderFragment.f56012f = num.intValue();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, Integer num) {
        Intrinsics.e(num);
        subjectMovieHeaderFragment.f56012f = num.intValue();
        subjectMovieHeaderFragment.hideLoading();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMovieHeaderFragment.n0(view);
    }

    /* access modifiers changed from: private */
    public static final void m0(SubjectMovieHeaderFragment subjectMovieHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectMovieHeaderFragment.n0(view);
    }

    private final void n0(View view) {
        if (!c.f52699a.a(view.getId(), 1000)) {
            a.C0299a.g(lg.a.f27369a, "Open the right to view more detail", false, 2, (Object) null);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog = new SubjectInfoMoreDetailDialog();
                subjectInfoMoreDetailDialog.setArguments(d.b(TuplesKt.a("data_key_resource_detectors", this.f56008b), TuplesKt.a("page_name", this.f56011e)));
                subjectInfoMoreDetailDialog.n0(parentFragment, R$id.fl_bottom_dialog_container);
            }
        }
    }

    private final void q0(Subject subject) {
        String str;
        Integer num;
        AppCompatTextView appCompatTextView;
        CustomTextViewGroup customTextViewGroup;
        s sVar;
        CustomTextViewGroup customTextViewGroup2;
        s sVar2;
        CustomTextViewGroup customTextViewGroup3;
        s sVar3;
        CustomTextViewGroup customTextViewGroup4;
        s sVar4;
        CustomTextViewGroup customTextViewGroup5;
        CustomTextViewGroup customTextViewGroup6;
        s sVar5;
        CustomTextViewGroup customTextViewGroup7;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        CustomTextViewGroup customTextViewGroup8;
        String str2;
        CustomTextViewGroup customTextViewGroup9;
        CustomTextViewGroup customTextViewGroup10;
        AppCompatTextView appCompatTextView3;
        AppCompatImageView appCompatImageView2;
        Subject subject2;
        this.f56008b = subject;
        Integer num2 = null;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f56008b) != null) {
            subject2.setOps(this.f56009c);
        }
        int a11 = g.a(subject.getSubjectType());
        s sVar6 = (s) getMViewBinding();
        if (!(sVar6 == null || (appCompatImageView2 = sVar6.f50890c) == null)) {
            appCompatImageView2.setImageResource(a11);
        }
        s sVar7 = (s) getMViewBinding();
        if (!(sVar7 == null || (appCompatTextView3 = sVar7.f50894g) == null)) {
            appCompatTextView3.setText(subject.getTitle());
        }
        if (subject.isTvType()) {
            s sVar8 = (s) getMViewBinding();
            if (!(sVar8 == null || (customTextViewGroup10 = sVar8.f50899l) == null)) {
                jg.c.k(customTextViewGroup10);
            }
            Integer seNum = subject.getSeNum();
            if (seNum != null) {
                int intValue = seNum.intValue();
                Context context = getContext();
                if (context != null) {
                    str2 = context.getString(R$string.movie_detail_seasons, new Object[]{Integer.valueOf(intValue)});
                } else {
                    str2 = null;
                }
                s sVar9 = (s) getMViewBinding();
                if (!(sVar9 == null || (customTextViewGroup9 = sVar9.f50899l) == null)) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    customTextViewGroup9.setText(str2);
                }
            }
        } else {
            s sVar10 = (s) getMViewBinding();
            if (!(sVar10 == null || (customTextViewGroup8 = sVar10.f50899l) == null)) {
                jg.c.g(customTextViewGroup8);
            }
        }
        if (subject.isMusicType()) {
            s sVar11 = (s) getMViewBinding();
            if (!(sVar11 == null || (appCompatImageView = sVar11.f50891d) == null)) {
                jg.c.g(appCompatImageView);
            }
            s sVar12 = (s) getMViewBinding();
            if (!(sVar12 == null || (appCompatTextView2 = sVar12.f50898k) == null)) {
                jg.c.g(appCompatTextView2);
            }
            String countryName = subject.getCountryName();
            if (!(countryName == null || (sVar5 = (s) getMViewBinding()) == null || (customTextViewGroup7 = sVar5.f50893f) == null)) {
                customTextViewGroup7.setText(countryName);
            }
            String genre = subject.getGenre();
            if (genre != null) {
                String obj = StringsKt.n1((String) StringsKt.S0(genre, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                s sVar13 = (s) getMViewBinding();
                if (!(sVar13 == null || (customTextViewGroup6 = sVar13.f50901n) == null)) {
                    customTextViewGroup6.setText(obj);
                }
            }
            String releaseDate = subject.getReleaseDate();
            if (!(releaseDate == null || (sVar4 = (s) getMViewBinding()) == null || (customTextViewGroup5 = sVar4.f50900m) == null)) {
                customTextViewGroup5.setText(f0(releaseDate));
            }
        } else {
            String restrictLevel = subject.getRestrictLevel();
            if (!(restrictLevel == null || (sVar3 = (s) getMViewBinding()) == null || (customTextViewGroup4 = sVar3.f50896i) == null)) {
                customTextViewGroup4.setText(restrictLevel);
            }
            String releaseDate2 = subject.getReleaseDate();
            if (!(releaseDate2 == null || (sVar2 = (s) getMViewBinding()) == null || (customTextViewGroup3 = sVar2.f50900m) == null)) {
                customTextViewGroup3.setText(f0(releaseDate2));
            }
            String countryName2 = subject.getCountryName();
            if (!(countryName2 == null || (sVar = (s) getMViewBinding()) == null || (customTextViewGroup2 = sVar.f50893f) == null)) {
                customTextViewGroup2.setText(countryName2);
            }
            String genre2 = subject.getGenre();
            if (genre2 != null) {
                String obj2 = StringsKt.n1((String) StringsKt.S0(genre2, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                s sVar14 = (s) getMViewBinding();
                if (!(sVar14 == null || (customTextViewGroup = sVar14.f50901n) == null)) {
                    customTextViewGroup.setText(obj2);
                }
            }
            s sVar15 = (s) getMViewBinding();
            if (!(sVar15 == null || (appCompatTextView = sVar15.f50898k) == null)) {
                appCompatTextView.setText(subject.getImdbRate());
            }
        }
        Subject subject3 = this.f56008b;
        if (subject3 != null) {
            num = subject3.getSeenStatus();
        } else {
            num = null;
        }
        p0(num);
        Subject subject4 = this.f56008b;
        if (subject4 != null) {
            num2 = subject4.getSeenStatus();
        }
        o0(num2);
        if (this.f56014h == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            HeaderExtensionFragment headerExtensionFragment = new HeaderExtensionFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data_key_resource_detectors", this.f56008b);
            bundle.putString("module_name", this.f56013g);
            bundle.putInt("season", this.f56012f);
            bundle.putString("ops", this.f56009c);
            bundle.putString(WebConstants.PAGE_FROM, this.f56011e);
            headerExtensionFragment.setArguments(bundle);
            p11.s(R$id.extension_container, headerExtensionFragment);
            this.f56014h = headerExtensionFragment;
            p11.j();
        }
    }

    /* renamed from: h0 */
    public s getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        s c11 = s.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initData(View view, Bundle bundle) {
        String str;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str = arguments.getString("ops");
        } else {
            str = null;
        }
        this.f56009c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        }
        this.f56010d = str2;
        MovieDetailViewModel g02 = g0();
        g02.F().j(this, new a(new s2(this)));
        g02.K().j(this, new a(new t2(this)));
        g0().K().j(this, new a(new u2(this)));
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        s sVar = (s) getMViewBinding();
        if (sVar != null) {
            sVar.f50894g.setOnClickListener(new v2(this));
            sVar.f50897j.setOnClickListener(new w2(this));
        }
    }

    public void onCreate(Bundle bundle) {
        Serializable serializable;
        Subject subject;
        String str;
        int i11;
        String str2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str3 = null;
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
        this.f56008b = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("module_name");
        } else {
            str = null;
        }
        this.f56013g = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("season");
        } else {
            i11 = 1;
        }
        this.f56012f = i11;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString("ops");
        }
        this.f56009c = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str2 = arguments5.getString(WebConstants.PAGE_FROM)) == null) {
            str2 = "subjectdetail";
        }
        this.f56011e = str2;
    }

    public void lazyLoadData() {
    }

    private final void o0(Integer num) {
    }

    private final void p0(Integer num) {
    }
}
