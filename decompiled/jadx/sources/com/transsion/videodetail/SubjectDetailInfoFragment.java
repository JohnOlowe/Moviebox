package com.transsion.videodetail;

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
import com.blankj.utilcode.util.i;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetail.activity.MoviePosterActivity;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ej.f;
import hj.b;
import java.util.Arrays;
import java.util.HashMap;
import jg.c;
import jx.g;
import kotlin.Deprecated;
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

@SourceDebugExtension
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001bR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lcom/transsion/videodetail/SubjectDetailInfoFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Ljx/g;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "k0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "seconds", "", "d0", "(I)Ljava/lang/String;", "subtitles", "i0", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "f0", "(Landroid/view/LayoutInflater;)Ljx/g;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "e0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "c", "Ljava/lang/String;", "ops", "d", "mSubjectId", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class SubjectDetailInfoFragment extends BaseFragment<g> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69719a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectDetailInfoFragment$special$$inlined$activityViewModels$default$1(this), new SubjectDetailInfoFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private Subject f69720b;

    /* renamed from: c  reason: collision with root package name */
    private String f69721c;

    /* renamed from: d  reason: collision with root package name */
    private String f69722d;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69723a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69723a = function1;
        }

        public final Function a() {
            return this.f69723a;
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
            this.f69723a.invoke(obj);
        }
    }

    private final String d0(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%02dh%02dm", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 3600), Integer.valueOf((i11 % 3600) / 60)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final MovieDetailViewModel e0() {
        return (MovieDetailViewModel) this.f69719a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit g0(SubjectDetailInfoFragment subjectDetailInfoFragment, Pair pair) {
        HashMap g11;
        HashMap g12;
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("videoDetail", "get movie detail data==" + pair, true);
        if (subject != null) {
            subjectDetailInfoFragment.k0(subject);
            b logViewConfig = subjectDetailInfoFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            b logViewConfig2 = subjectDetailInfoFragment.getLogViewConfig();
            if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                g12.put("subject_id", subjectId);
            }
            b logViewConfig3 = subjectDetailInfoFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h0(SubjectDetailInfoFragment subjectDetailInfoFragment, View view) {
        j jVar = new j(subjectDetailInfoFragment.f69720b);
        String name = j.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, jVar, 0);
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "movie_poster", "", subjectDetailInfoFragment.f69722d, (String) null, subjectDetailInfoFragment.f69721c, 16, (Object) null);
        subjectDetailInfoFragment.startActivity(new Intent(subjectDetailInfoFragment.requireContext(), MoviePosterActivity.class));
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
            g gVar = (g) getMViewBinding();
            if (!(gVar == null || (appCompatTextView2 = gVar.f74320n) == null)) {
                c.g(appCompatTextView2);
            }
            g gVar2 = (g) getMViewBinding();
            if (!(gVar2 == null || (appCompatImageView = gVar2.f74313g) == null)) {
                c.g(appCompatImageView);
            }
            g gVar3 = (g) getMViewBinding();
            if (gVar3 != null && (appCompatTextView = gVar3.f74319m) != null) {
                c.g(appCompatTextView);
                return;
            }
            return;
        }
        g gVar4 = (g) getMViewBinding();
        if (!(gVar4 == null || (appCompatImageView2 = gVar4.f74313g) == null)) {
            c.k(appCompatImageView2);
        }
        g gVar5 = (g) getMViewBinding();
        if (!(gVar5 == null || (appCompatTextView7 = gVar5.f74320n) == null)) {
            c.k(appCompatTextView7);
        }
        g gVar6 = (g) getMViewBinding();
        if (gVar6 != null && (appCompatTextView3 = gVar6.f74320n) != null) {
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
                g gVar7 = (g) getMViewBinding();
                if (!(gVar7 == null || (appCompatTextView6 = gVar7.f74319m) == null)) {
                    c.k(appCompatTextView6);
                }
                g gVar8 = (g) getMViewBinding();
                if (gVar8 != null && (appCompatTextView5 = gVar8.f74319m) != null) {
                    appCompatTextView5.setOnClickListener(new l0(this));
                    return;
                }
                return;
            }
            g gVar9 = (g) getMViewBinding();
            if (gVar9 != null && (appCompatTextView4 = gVar9.f74319m) != null) {
                c.g(appCompatTextView4);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(SubjectDetailInfoFragment subjectDetailInfoFragment, View view) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        g gVar = (g) subjectDetailInfoFragment.getMViewBinding();
        if (!(gVar == null || (appCompatTextView2 = gVar.f74319m) == null)) {
            c.g(appCompatTextView2);
        }
        g gVar2 = (g) subjectDetailInfoFragment.getMViewBinding();
        if (gVar2 != null && (appCompatTextView = gVar2.f74320n) != null) {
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
        this.f69720b = subject;
        String str3 = null;
        if (subject != null) {
            str = subject.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject2 = this.f69720b) != null) {
            subject2.setOps(this.f69721c);
        }
        int a11 = com.transsion.moviedetailapi.g.a(subject.getSubjectType());
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (appCompatImageView3 = gVar.f74309c) == null)) {
            appCompatImageView3.setImageResource(a11);
        }
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (appCompatTextView7 = gVar2.f74317k) == null)) {
            appCompatTextView7.setText(subject.getTitle());
        }
        Subject subject3 = this.f69720b;
        if (subject3 != null) {
            str3 = subject3.getSubtitles();
        }
        i0(str3);
        int i13 = 0;
        if (subject.isMusicType()) {
            g gVar3 = (g) getMViewBinding();
            if (!(gVar3 == null || (shapeableImageView2 = gVar3.f74310d) == null)) {
                c.g(shapeableImageView2);
            }
            g gVar4 = (g) getMViewBinding();
            if (!(gVar4 == null || (appCompatImageView2 = gVar4.f74312f) == null)) {
                c.g(appCompatImageView2);
            }
            g gVar5 = (g) getMViewBinding();
            if (!(gVar5 == null || (appCompatTextView6 = gVar5.f74318l) == null)) {
                c.g(appCompatTextView6);
            }
            g gVar6 = (g) getMViewBinding();
            if (!(gVar6 == null || (appCompatImageView = gVar6.f74313g) == null)) {
                c.g(appCompatImageView);
            }
            g gVar7 = (g) getMViewBinding();
            if (!(gVar7 == null || (appCompatTextView5 = gVar7.f74320n) == null)) {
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
            g gVar8 = (g) getMViewBinding();
            if (gVar8 != null && (appCompatTextView4 = gVar8.f74316j) != null) {
                appCompatTextView4.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        g gVar9 = (g) getMViewBinding();
        if (!(gVar9 == null || (shapeableImageView = gVar9.f74310d) == null)) {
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
        g gVar10 = (g) getMViewBinding();
        if (!(gVar10 == null || (appCompatTextView3 = gVar10.f74321o) == null)) {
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
        g gVar11 = (g) getMViewBinding();
        if (!(gVar11 == null || (appCompatTextView2 = gVar11.f74316j) == null)) {
            appCompatTextView2.setText(spannableStringBuilder3);
        }
        g gVar12 = (g) getMViewBinding();
        if (gVar12 != null && (appCompatTextView = gVar12.f74318l) != null) {
            appCompatTextView.setText(subject.getImdbRate());
        }
    }

    /* renamed from: f0 */
    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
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
        this.f69721c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("id");
        }
        this.f69722d = str2;
        e0().F().j(this, new a(new k0(this)));
    }

    public void initView(View view, Bundle bundle) {
        ShapeableImageView shapeableImageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        g gVar = (g) getMViewBinding();
        if (gVar != null && (shapeableImageView = gVar.f74310d) != null) {
            shapeableImageView.setOnClickListener(new j0(this));
        }
    }

    public void lazyLoadData() {
    }
}
