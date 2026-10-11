package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import cn.q;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Subject;
import hj.b;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\"R\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\"¨\u0006+"}, d2 = {"Lcom/transsion/moviedetail/fragment/SubjectMusicHeaderBackupFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/q;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "f0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "seconds", "", "b0", "(I)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "d0", "(Landroid/view/LayoutInflater;)Lcn/q;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "c0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "b", "Ljava/lang/String;", "TAG", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "d", "ops", "e", "mSubjectId", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubjectMusicHeaderBackupFragment extends BaseFragment<q> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56016a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$1(this), new SubjectMusicHeaderBackupFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final String f56017b = "SubjectMusicHeaderFragment";

    /* renamed from: c  reason: collision with root package name */
    private Subject f56018c;

    /* renamed from: d  reason: collision with root package name */
    private String f56019d;

    /* renamed from: e  reason: collision with root package name */
    private String f56020e;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56021a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56021a = function1;
        }

        public final Function a() {
            return this.f56021a;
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
            this.f56021a.invoke(obj);
        }
    }

    private final String b0(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%02dh%02dm", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final MovieDetailViewModel c0() {
        return (MovieDetailViewModel) this.f56016a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit e0(SubjectMusicHeaderBackupFragment subjectMusicHeaderBackupFragment, Pair pair) {
        HashMap g11;
        HashMap g12;
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        String str = subjectMusicHeaderBackupFragment.f56017b;
        aVar.c(str, "get movie detail data==" + pair, true);
        if (subject != null) {
            subjectMusicHeaderBackupFragment.f0(subject);
            b logViewConfig = subjectMusicHeaderBackupFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            b logViewConfig2 = subjectMusicHeaderBackupFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(subjectMusicHeaderBackupFragment.f56019d);
            }
            b logViewConfig3 = subjectMusicHeaderBackupFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                g12.put("subject_id", subjectId);
            }
            b logViewConfig4 = subjectMusicHeaderBackupFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    private final void f0(Subject subject) {
        String str;
        int i11;
        AppCompatTextView appCompatTextView;
        Subject subject2;
        this.f56018c = subject;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f56018c) != null) {
            subject2.setOps(this.f56019d);
        }
        q qVar = (q) getMViewBinding();
        if (!(qVar == null || (appCompatTextView = qVar.f50877j) == null)) {
            appCompatTextView.setText(subject.getTitle());
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!TextUtils.isEmpty(subject.getCountryName())) {
            spannableStringBuilder.append(subject.getCountryName());
        }
        if (!TextUtils.isEmpty(subject.getGenre())) {
            if (spannableStringBuilder.length() > 2) {
                spannableStringBuilder.append(" / ");
            }
            spannableStringBuilder.append(subject.getGenre());
        }
        if (!TextUtils.isEmpty(subject.getReleaseDate())) {
            if (spannableStringBuilder.length() > 2) {
                spannableStringBuilder.append(" / ");
            }
            spannableStringBuilder.append(subject.getReleaseDate());
        }
        String duration = subject.getDuration();
        if (duration == null) {
            return;
        }
        if (duration.length() > 0) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append(" / ");
            }
            spannableStringBuilder.append(duration);
            return;
        }
        Integer durationSeconds = subject.getDurationSeconds();
        int i12 = 0;
        if (durationSeconds != null) {
            i11 = durationSeconds.intValue();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            spannableStringBuilder.append(" / ");
            Integer durationSeconds2 = subject.getDurationSeconds();
            if (durationSeconds2 != null) {
                i12 = durationSeconds2.intValue();
            }
            spannableStringBuilder.append(b0(i12));
        }
    }

    /* renamed from: d0 */
    public q getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        q c11 = q.c(layoutInflater);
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
        this.f56019d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        }
        this.f56020e = str2;
        c0().F().j(this, new a(new x2(this)));
    }

    public void initView(View view, Bundle bundle) {
        AppCompatTextView appCompatTextView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        q qVar = (q) getMViewBinding();
        if (qVar != null && (appCompatTextView = qVar.f50873f) != null) {
            appCompatTextView.setVisibility(8);
        }
    }

    public void lazyLoadData() {
    }
}
