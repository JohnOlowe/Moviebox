package com.transsion.moviedetail.fragment;

import an.j;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import cn.t;
import com.blankj.utilcode.util.i;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.activity.MoviePosterActivity;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import hj.b;
import java.util.Arrays;
import java.util.HashMap;
import jg.c;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001bR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\f8\u0002XD¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\u0018\u0010-\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010%¨\u0006."}, d2 = {"Lcom/transsion/moviedetail/fragment/SubjectMovieHeaderBackupFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/t;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "k0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "seconds", "", "d0", "(I)Ljava/lang/String;", "subtitles", "i0", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "f0", "(Landroid/view/LayoutInflater;)Lcn/t;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "e0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "b", "Ljava/lang/String;", "TAG", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "d", "ops", "e", "mSubjectId", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubjectMovieHeaderBackupFragment extends BaseFragment<t> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f56001a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$1(this), new SubjectMovieHeaderBackupFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final String f56002b = "SubjectMovieHeaderFragment";

    /* renamed from: c  reason: collision with root package name */
    private Subject f56003c;

    /* renamed from: d  reason: collision with root package name */
    private String f56004d;

    /* renamed from: e  reason: collision with root package name */
    private String f56005e;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56006a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56006a = function1;
        }

        public final Function a() {
            return this.f56006a;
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
            this.f56006a.invoke(obj);
        }
    }

    private final String d0(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%02dh%02dm", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final MovieDetailViewModel e0() {
        return (MovieDetailViewModel) this.f56001a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit g0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, Pair pair) {
        HashMap g11;
        HashMap g12;
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        String str = subjectMovieHeaderBackupFragment.f56002b;
        aVar.c(str, "get movie detail data==" + pair, true);
        if (subject != null) {
            subjectMovieHeaderBackupFragment.k0(subject);
            b logViewConfig = subjectMovieHeaderBackupFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            b logViewConfig2 = subjectMovieHeaderBackupFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(subjectMovieHeaderBackupFragment.f56004d);
            }
            b logViewConfig3 = subjectMovieHeaderBackupFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                g12.put("subject_id", subjectId);
            }
            b logViewConfig4 = subjectMovieHeaderBackupFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, View view) {
        j jVar = new j(subjectMovieHeaderBackupFragment.f56003c);
        String name = j.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, jVar, 0);
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "movie_poster", "", subjectMovieHeaderBackupFragment.f56005e, (String) null, (String) null, 48, (Object) null);
        subjectMovieHeaderBackupFragment.startActivity(new Intent(subjectMovieHeaderBackupFragment.requireContext(), MoviePosterActivity.class));
    }

    private final void i0(String str) {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        StaticLayout staticLayout;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        AppCompatImageView appCompatImageView2;
        CharSequence v11 = e0().v(str);
        if (v11 == null || v11.length() == 0) {
            t tVar = (t) getMViewBinding();
            if (!(tVar == null || (appCompatTextView2 = tVar.f50915n) == null)) {
                c.g(appCompatTextView2);
            }
            t tVar2 = (t) getMViewBinding();
            if (!(tVar2 == null || (appCompatImageView = tVar2.f50909h) == null)) {
                c.g(appCompatImageView);
            }
            t tVar3 = (t) getMViewBinding();
            if (tVar3 != null && (appCompatTextView = tVar3.f50914m) != null) {
                c.g(appCompatTextView);
                return;
            }
            return;
        }
        t tVar4 = (t) getMViewBinding();
        if (!(tVar4 == null || (appCompatImageView2 = tVar4.f50909h) == null)) {
            c.k(appCompatImageView2);
        }
        t tVar5 = (t) getMViewBinding();
        if (!(tVar5 == null || (appCompatTextView7 = tVar5.f50915n) == null)) {
            c.k(appCompatTextView7);
        }
        t tVar6 = (t) getMViewBinding();
        if (tVar6 != null && (appCompatTextView3 = tVar6.f50915n) != null) {
            appCompatTextView3.setText(v11);
            TextPaint paint = appCompatTextView3.getPaint();
            Intrinsics.g(paint, "getPaint(...)");
            int f11 = e.f() - i.e(130.0f);
            if (Build.VERSION.SDK_INT > 23) {
                staticLayout = StaticLayout.Builder.obtain(v11, 0, v11.length(), paint, f11).build();
            } else {
                staticLayout = new StaticLayout(v11, paint, f11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            Intrinsics.e(staticLayout);
            if (staticLayout.getLineCount() > 1) {
                t tVar7 = (t) getMViewBinding();
                if (!(tVar7 == null || (appCompatTextView6 = tVar7.f50914m) == null)) {
                    c.k(appCompatTextView6);
                }
                t tVar8 = (t) getMViewBinding();
                if (tVar8 != null && (appCompatTextView5 = tVar8.f50914m) != null) {
                    appCompatTextView5.setOnClickListener(new r2(this));
                    return;
                }
                return;
            }
            t tVar9 = (t) getMViewBinding();
            if (tVar9 != null && (appCompatTextView4 = tVar9.f50914m) != null) {
                c.g(appCompatTextView4);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(SubjectMovieHeaderBackupFragment subjectMovieHeaderBackupFragment, View view) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        t tVar = (t) subjectMovieHeaderBackupFragment.getMViewBinding();
        if (!(tVar == null || (appCompatTextView2 = tVar.f50914m) == null)) {
            c.g(appCompatTextView2);
        }
        t tVar2 = (t) subjectMovieHeaderBackupFragment.getMViewBinding();
        if (tVar2 != null && (appCompatTextView = tVar2.f50915n) != null) {
            appCompatTextView.setMaxLines(5);
        }
    }

    private final void k0(Subject subject) {
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        boolean z10;
        int i11;
        boolean z11;
        boolean z12;
        ShapeableImageView shapeableImageView;
        String str2;
        String thumbnail;
        AppCompatTextView appCompatTextView4;
        int i12;
        AppCompatTextView appCompatTextView5;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView6;
        AppCompatImageView appCompatImageView2;
        ShapeableImageView shapeableImageView2;
        AppCompatTextView appCompatTextView7;
        AppCompatImageView appCompatImageView3;
        Subject subject2;
        this.f56003c = subject;
        String str3 = null;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f56003c) != null) {
            subject2.setOps(this.f56004d);
        }
        int a11 = g.a(subject.getSubjectType());
        t tVar = (t) getMViewBinding();
        if (!(tVar == null || (appCompatImageView3 = tVar.f50905d) == null)) {
            appCompatImageView3.setImageResource(a11);
        }
        t tVar2 = (t) getMViewBinding();
        if (!(tVar2 == null || (appCompatTextView7 = tVar2.f50912k) == null)) {
            appCompatTextView7.setText(subject.getTitle());
        }
        Subject subject3 = this.f56003c;
        if (subject3 != null) {
            str3 = subject3.getSubtitles();
        }
        i0(str3);
        int i13 = 0;
        if (subject.isMusicType()) {
            t tVar3 = (t) getMViewBinding();
            if (!(tVar3 == null || (shapeableImageView2 = tVar3.f50906e) == null)) {
                c.g(shapeableImageView2);
            }
            t tVar4 = (t) getMViewBinding();
            if (!(tVar4 == null || (appCompatImageView2 = tVar4.f50908g) == null)) {
                c.g(appCompatImageView2);
            }
            t tVar5 = (t) getMViewBinding();
            if (!(tVar5 == null || (appCompatTextView6 = tVar5.f50913l) == null)) {
                c.g(appCompatTextView6);
            }
            t tVar6 = (t) getMViewBinding();
            if (!(tVar6 == null || (appCompatImageView = tVar6.f50909h) == null)) {
                c.g(appCompatImageView);
            }
            t tVar7 = (t) getMViewBinding();
            if (!(tVar7 == null || (appCompatTextView5 = tVar7.f50915n) == null)) {
                c.g(appCompatTextView5);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (!TextUtils.isEmpty(subject.getCountryName())) {
                spannableStringBuilder.append(subject.getCountryName());
            } else {
                spannableStringBuilder.append(subject.getLanguage());
            }
            if (!TextUtils.isEmpty(subject.getGenre())) {
                if (spannableStringBuilder.length() > 2) {
                    spannableStringBuilder.append(" / ");
                }
                spannableStringBuilder.append(subject.getGenre());
            }
            String releaseDate = subject.getReleaseDate();
            if (releaseDate != null && releaseDate.length() > 0) {
                spannableStringBuilder.append(" / ");
                spannableStringBuilder.append(releaseDate);
            }
            String duration = subject.getDuration();
            if (duration != null) {
                if (duration.length() > 0) {
                    if (spannableStringBuilder.length() > 0) {
                        spannableStringBuilder.append(" / ");
                    }
                    spannableStringBuilder.append(duration);
                } else {
                    Integer durationSeconds = subject.getDurationSeconds();
                    if (durationSeconds != null) {
                        i12 = durationSeconds.intValue();
                    } else {
                        i12 = 0;
                    }
                    if (i12 > 0) {
                        spannableStringBuilder.append(" / ");
                        Integer durationSeconds2 = subject.getDurationSeconds();
                        if (durationSeconds2 != null) {
                            i13 = durationSeconds2.intValue();
                        }
                        spannableStringBuilder.append(d0(i13));
                    }
                }
            }
            t tVar8 = (t) getMViewBinding();
            if (tVar8 != null && (appCompatTextView4 = tVar8.f50911j) != null) {
                appCompatTextView4.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        t tVar9 = (t) getMViewBinding();
        if (!(tVar9 == null || (shapeableImageView = tVar9.f50906e) == null)) {
            f.a aVar = f.f61182a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            f.b m11 = aVar.m(requireContext);
            Cover cover = subject.getCover();
            String str4 = "";
            if (cover == null || (str2 = cover.getUrl()) == null) {
                str2 = str4;
            }
            f.b g11 = m11.g(str2);
            Cover cover2 = subject.getCover();
            if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                str4 = thumbnail;
            }
            g11.l(str4).d(shapeableImageView);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        String restrictLevel = subject.getRestrictLevel();
        if (restrictLevel != null) {
            if (restrictLevel.length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                spannableStringBuilder2.append(" / ");
                spannableStringBuilder2.append(restrictLevel);
            }
        }
        String releaseDate2 = subject.getReleaseDate();
        if (releaseDate2 != null) {
            if (releaseDate2.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                spannableStringBuilder2.append(" / ");
                spannableStringBuilder2.append(releaseDate2);
            }
        }
        String duration2 = subject.getDuration();
        if (duration2 != null) {
            if (duration2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (spannableStringBuilder2.length() > 0) {
                    i13 = 1;
                }
                if (i13 != 0) {
                    spannableStringBuilder2.append(" / ");
                }
                spannableStringBuilder2.append(duration2);
            } else {
                Integer durationSeconds3 = subject.getDurationSeconds();
                if (durationSeconds3 != null) {
                    i11 = durationSeconds3.intValue();
                } else {
                    i11 = 0;
                }
                if (i11 > 0) {
                    spannableStringBuilder2.append(" / ");
                    Integer durationSeconds4 = subject.getDurationSeconds();
                    if (durationSeconds4 != null) {
                        i13 = durationSeconds4.intValue();
                    }
                    spannableStringBuilder2.append(d0(i13));
                }
            }
        }
        t tVar10 = (t) getMViewBinding();
        if (!(tVar10 == null || (appCompatTextView3 = tVar10.f50916o) == null)) {
            appCompatTextView3.setText(spannableStringBuilder2);
        }
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        if (!TextUtils.isEmpty(subject.getCountryName())) {
            spannableStringBuilder3.append(subject.getCountryName());
        }
        if (!TextUtils.isEmpty(subject.getGenre())) {
            if (spannableStringBuilder3.length() > 2) {
                spannableStringBuilder3.append(" / ");
            }
            spannableStringBuilder3.append(subject.getGenre());
        }
        t tVar11 = (t) getMViewBinding();
        if (!(tVar11 == null || (appCompatTextView2 = tVar11.f50911j) == null)) {
            appCompatTextView2.setText(spannableStringBuilder3);
        }
        t tVar12 = (t) getMViewBinding();
        if (tVar12 != null && (appCompatTextView = tVar12.f50913l) != null) {
            appCompatTextView.setText(subject.getImdbRate());
        }
    }

    /* renamed from: f0 */
    public t getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        t c11 = t.c(layoutInflater);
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
        this.f56004d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        }
        this.f56005e = str2;
        e0().F().j(this, new a(new p2(this)));
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        t tVar = (t) getMViewBinding();
        if (tVar != null) {
            tVar.f50906e.setOnClickListener(new q2(this));
        }
    }

    public void lazyLoadData() {
    }
}
