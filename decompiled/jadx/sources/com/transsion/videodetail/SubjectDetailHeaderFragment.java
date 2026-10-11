package com.transsion.videodetail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.dialog.SubjectInfoMoreDetailDialog;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.web.api.WebConstants;
import ej.f;
import hj.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import jg.c;
import jx.h;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J!\u0010(\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b(\u0010&R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010@\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u00108R\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010J\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/transsion/videodetail/SubjectDetailHeaderFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Ljx/h;", "<init>", "()V", "Landroid/view/View;", "view", "", "s0", "(Landroid/view/View;)V", "p0", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonsList", "k0", "(Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "v0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "releaseDate", "g0", "(Ljava/lang/String;)Ljava/lang/String;", "", "addStatus", "t0", "(Ljava/lang/Integer;)V", "seeStatus", "u0", "Landroid/view/LayoutInflater;", "inflater", "j0", "(Landroid/view/LayoutInflater;)Ljx/h;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "a", "Lkotlin/Lazy;", "h0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "Lcom/transsion/videodetail/VideoDetailViewModel;", "b", "i0", "()Lcom/transsion/videodetail/VideoDetailViewModel;", "videoDetailViewModel", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "d", "Ljava/lang/String;", "ops", "e", "mSubjectId", "f", "pageName", "g", "I", "curSeason", "h", "moduleName", "", "i", "Z", "isInterceptDetail", "j", "isOutSideVideo", "k", "hasResource", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "l", "Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "headerExtensionFragment", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubjectDetailHeaderFragment extends BaseFragment<h> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69706a = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$1(this), new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69707b = FragmentViewModelLazyKt.a(this, Reflection.b(VideoDetailViewModel.class), new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$3(this), new SubjectDetailHeaderFragment$special$$inlined$activityViewModels$default$4(this));

    /* renamed from: c  reason: collision with root package name */
    private Subject f69708c;

    /* renamed from: d  reason: collision with root package name */
    private String f69709d;

    /* renamed from: e  reason: collision with root package name */
    private String f69710e;

    /* renamed from: f  reason: collision with root package name */
    private String f69711f = "stream_detail";

    /* renamed from: g  reason: collision with root package name */
    private int f69712g = 1;

    /* renamed from: h  reason: collision with root package name */
    private String f69713h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f69714i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f69715j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f69716k;

    /* renamed from: l  reason: collision with root package name */
    private HeaderExtensionFragment f69717l;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69718a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69718a = function1;
        }

        public final Function a() {
            return this.f69718a;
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
            this.f69718a.invoke(obj);
        }
    }

    private final String g0(String str) {
        if (str.length() < 4) {
            return str;
        }
        String substring = str.substring(0, 4);
        Intrinsics.g(substring, "substring(...)");
        return substring;
    }

    private final MovieDetailViewModel h0() {
        return (MovieDetailViewModel) this.f69706a.getValue();
    }

    private final VideoDetailViewModel i0() {
        return (VideoDetailViewModel) this.f69707b.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k0(com.transsion.moviedetailapi.bean.ResourcesSeasonList r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0010
            java.util.List r0 = r5.getSeasons()
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != r1) goto L_0x0010
            return
        L_0x0010:
            if (r5 == 0) goto L_0x005a
            java.util.List r5 = r5.getSeasons()
            if (r5 == 0) goto L_0x005a
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0054
            java.lang.Object r0 = r5.next()
            boolean r1 = r5.hasNext()
            if (r1 != 0) goto L_0x002f
            goto L_0x004b
        L_0x002f:
            r1 = r0
            com.transsion.moviedetailapi.bean.ResourcesSeason r1 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r1
            int r1 = r1.getSe()
        L_0x0036:
            java.lang.Object r2 = r5.next()
            r3 = r2
            com.transsion.moviedetailapi.bean.ResourcesSeason r3 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r3
            int r3 = r3.getSe()
            if (r1 <= r3) goto L_0x0045
            r0 = r2
            r1 = r3
        L_0x0045:
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L_0x0036
        L_0x004b:
            com.transsion.moviedetailapi.bean.ResourcesSeason r0 = (com.transsion.moviedetailapi.bean.ResourcesSeason) r0
            if (r0 == 0) goto L_0x005a
            int r5 = r0.getSe()
            goto L_0x005c
        L_0x0054:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L_0x005a:
            int r5 = r4.f69712g
        L_0x005c:
            int r0 = r4.f69712g
            if (r0 >= r5) goto L_0x0062
            r4.f69712g = r5
        L_0x0062:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.SubjectDetailHeaderFragment.k0(com.transsion.moviedetailapi.bean.ResourcesSeasonList):void");
    }

    /* access modifiers changed from: private */
    public static final Unit l0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Pair pair) {
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("videoDetail", "get movie detail data==" + pair, true);
        if (subject != null) {
            subjectDetailHeaderFragment.v0(subject);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer num) {
        Intrinsics.e(num);
        subjectDetailHeaderFragment.f69712g = num.intValue();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ResourcesSeasonList resourcesSeasonList) {
        subjectDetailHeaderFragment.k0(resourcesSeasonList);
        subjectDetailHeaderFragment.hideLoading();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit o0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, Integer num) {
        Intrinsics.e(num);
        subjectDetailHeaderFragment.f69712g = num.intValue();
        return Unit.f74408a;
    }

    private final void p0() {
        ShapeableImageView shapeableImageView;
        String str;
        Cover cover;
        String thumbnail;
        Cover cover2;
        FrameLayout frameLayout;
        Subject subject;
        if (!this.f69716k || ((subject = this.f69708c) != null && subject.isFamilyModeIntercept())) {
            h hVar = (h) getMViewBinding();
            if (!(hVar == null || (frameLayout = hVar.f74323b) == null)) {
                c.g(frameLayout);
            }
            h hVar2 = (h) getMViewBinding();
            if (hVar2 != null && (shapeableImageView = hVar2.f74325d) != null) {
                f.a aVar = f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                f.b m11 = aVar.m(requireContext);
                Subject subject2 = this.f69708c;
                String str2 = "";
                if (subject2 == null || (cover2 = subject2.getCover()) == null || (str = cover2.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                Subject subject3 = this.f69708c;
                if (!(subject3 == null || (cover = subject3.getCover()) == null || (thumbnail = cover.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                g11.l(str2).d(shapeableImageView);
                shapeableImageView.setOnClickListener(new i0(this, shapeableImageView));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, ShapeableImageView shapeableImageView, View view) {
        Cover cover;
        float f11;
        Subject subject = subjectDetailHeaderFragment.f69708c;
        if (subject != null && (cover = subject.getCover()) != null) {
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "movie_poster", "preview", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.bigImageUrl = cover.getUrl();
            imageInfo.thumbnailUrl = cover.getThumbnail();
            Integer height = cover.getHeight();
            float f12 = 0.0f;
            if (height != null) {
                f11 = (float) height.intValue();
            } else {
                f11 = 0.0f;
            }
            imageInfo.imageViewHeight = f11;
            Integer width = cover.getWidth();
            if (width != null) {
                f12 = (float) width.intValue();
            }
            imageInfo.imageViewWidth = f12;
            List q11 = CollectionsKt.q(imageInfo);
            ImagePreviewActivity.a aVar = ImagePreviewActivity.Companion;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.a(context, 0, q11);
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(SubjectDetailHeaderFragment subjectDetailHeaderFragment, View view) {
        Intrinsics.e(view);
        subjectDetailHeaderFragment.s0(view);
    }

    private final void s0(View view) {
        if (!this.f69714i && !com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
            a.C0299a.g(lg.a.f27369a, "Open the right to view more detail", false, 2, (Object) null);
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null) {
                SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog = new SubjectInfoMoreDetailDialog();
                subjectInfoMoreDetailDialog.setArguments(d.b(TuplesKt.a("data_key_resource_detectors", this.f69708c)));
                subjectInfoMoreDetailDialog.n0(parentFragment, R$id.fl_bottom_dialog_container);
            }
        }
    }

    private final void v0(Subject subject) {
        String str;
        Integer num;
        FrameLayout frameLayout;
        AppCompatTextView appCompatTextView;
        CustomTextViewGroup customTextViewGroup;
        h hVar;
        CustomTextViewGroup customTextViewGroup2;
        h hVar2;
        CustomTextViewGroup customTextViewGroup3;
        h hVar3;
        CustomTextViewGroup customTextViewGroup4;
        h hVar4;
        CustomTextViewGroup customTextViewGroup5;
        CustomTextViewGroup customTextViewGroup6;
        h hVar5;
        CustomTextViewGroup customTextViewGroup7;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        CustomTextViewGroup customTextViewGroup8;
        String str2;
        AppCompatTextView appCompatTextView3;
        CustomTextViewGroup customTextViewGroup9;
        String str3;
        View view;
        AppCompatTextView appCompatTextView4;
        CustomTextViewGroup customTextViewGroup10;
        Subject subject2;
        View view2;
        AppCompatTextView appCompatTextView5;
        CustomTextViewGroup customTextViewGroup11;
        CustomTextViewGroup customTextViewGroup12;
        h hVar6;
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView6;
        AppCompatImageView appCompatImageView2;
        Subject subject3;
        HashMap g11;
        HashMap g12;
        this.f69708c = subject;
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        b logViewConfig2 = getLogViewConfig();
        String str4 = "";
        if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
            String subjectId = subject.getSubjectId();
            if (subjectId == null) {
                subjectId = str4;
            }
            g12.put("subject_id", subjectId);
        }
        b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
            g11.put("has_resource", String.valueOf(subject.getHasResource()));
        }
        Subject subject4 = this.f69708c;
        Integer num2 = null;
        if (subject4 != null) {
            str = subject4.getOps();
        } else {
            str = null;
        }
        if ((str == null || str.length() == 0) && (subject3 = this.f69708c) != null) {
            subject3.setOps(this.f69709d);
        }
        int a11 = g.a(subject.getSubjectType());
        h hVar7 = (h) getMViewBinding();
        if (!(hVar7 == null || (appCompatImageView2 = hVar7.f74324c) == null)) {
            appCompatImageView2.setImageResource(a11);
        }
        h hVar8 = (h) getMViewBinding();
        if (!(hVar8 == null || (appCompatTextView6 = hVar8.f74331j) == null)) {
            appCompatTextView6.setText(subject.getTitle());
        }
        if (!(!this.f69715j || (hVar6 = (h) getMViewBinding()) == null || (linearLayout = hVar6.f74328g) == null)) {
            c.g(linearLayout);
        }
        if (subject.isTvType()) {
            Integer seNum = subject.getSeNum();
            if (seNum != null) {
                int intValue = seNum.intValue();
                if (intValue <= 0) {
                    h hVar9 = (h) getMViewBinding();
                    if (!(hVar9 == null || (customTextViewGroup12 = hVar9.f74334m) == null)) {
                        customTextViewGroup12.setText(str4);
                    }
                } else {
                    if (!this.f69716k || ((subject2 = this.f69708c) != null && subject2.isFamilyModeIntercept())) {
                        h hVar10 = (h) getMViewBinding();
                        if (!(hVar10 == null || (customTextViewGroup10 = hVar10.f74334m) == null)) {
                            c.g(customTextViewGroup10);
                        }
                        h hVar11 = (h) getMViewBinding();
                        if (!(hVar11 == null || (appCompatTextView4 = hVar11.f74335n) == null)) {
                            c.k(appCompatTextView4);
                        }
                        h hVar12 = (h) getMViewBinding();
                        if (!(hVar12 == null || (view = hVar12.f74339r) == null)) {
                            c.k(view);
                        }
                    } else {
                        h hVar13 = (h) getMViewBinding();
                        if (!(hVar13 == null || (customTextViewGroup11 = hVar13.f74334m) == null)) {
                            c.k(customTextViewGroup11);
                        }
                        h hVar14 = (h) getMViewBinding();
                        if (!(hVar14 == null || (appCompatTextView5 = hVar14.f74335n) == null)) {
                            c.g(appCompatTextView5);
                        }
                        h hVar15 = (h) getMViewBinding();
                        if (!(hVar15 == null || (view2 = hVar15.f74339r) == null)) {
                            c.g(view2);
                        }
                    }
                    Context context = getContext();
                    if (context != null) {
                        str2 = context.getString(R$string.movie_detail_seasons, new Object[]{Integer.valueOf(intValue)});
                    } else {
                        str2 = null;
                    }
                    h hVar16 = (h) getMViewBinding();
                    if (!(hVar16 == null || (customTextViewGroup9 = hVar16.f74334m) == null)) {
                        if (str2 == null) {
                            str3 = str4;
                        } else {
                            str3 = str2;
                        }
                        customTextViewGroup9.setText(str3);
                    }
                    h hVar17 = (h) getMViewBinding();
                    if (!(hVar17 == null || (appCompatTextView3 = hVar17.f74335n) == null)) {
                        if (str2 != null) {
                            str4 = str2;
                        }
                        appCompatTextView3.setText(str4);
                    }
                }
            }
        } else {
            h hVar18 = (h) getMViewBinding();
            if (!(hVar18 == null || (customTextViewGroup8 = hVar18.f74334m) == null)) {
                c.g(customTextViewGroup8);
            }
        }
        if (subject.isMusicType()) {
            h hVar19 = (h) getMViewBinding();
            if (!(hVar19 == null || (appCompatImageView = hVar19.f74327f) == null)) {
                c.g(appCompatImageView);
            }
            h hVar20 = (h) getMViewBinding();
            if (!(hVar20 == null || (appCompatTextView2 = hVar20.f74333l) == null)) {
                c.g(appCompatTextView2);
            }
            String countryName = subject.getCountryName();
            if (!(countryName == null || (hVar5 = (h) getMViewBinding()) == null || (customTextViewGroup7 = hVar5.f74329h) == null)) {
                customTextViewGroup7.setText(countryName);
            }
            String genre = subject.getGenre();
            if (genre != null) {
                String obj = StringsKt.n1((String) StringsKt.S0(genre, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                h hVar21 = (h) getMViewBinding();
                if (!(hVar21 == null || (customTextViewGroup6 = hVar21.f74337p) == null)) {
                    customTextViewGroup6.setText(obj);
                }
            }
            String releaseDate = subject.getReleaseDate();
            if (!(releaseDate == null || (hVar4 = (h) getMViewBinding()) == null || (customTextViewGroup5 = hVar4.f74336o) == null)) {
                customTextViewGroup5.setText(g0(releaseDate));
            }
        } else {
            String restrictLevel = subject.getRestrictLevel();
            if (!(restrictLevel == null || (hVar3 = (h) getMViewBinding()) == null || (customTextViewGroup4 = hVar3.f74332k) == null)) {
                customTextViewGroup4.setText(restrictLevel);
            }
            String releaseDate2 = subject.getReleaseDate();
            if (!(releaseDate2 == null || (hVar2 = (h) getMViewBinding()) == null || (customTextViewGroup3 = hVar2.f74336o) == null)) {
                customTextViewGroup3.setText(g0(releaseDate2));
            }
            String countryName2 = subject.getCountryName();
            if (!(countryName2 == null || (hVar = (h) getMViewBinding()) == null || (customTextViewGroup2 = hVar.f74329h) == null)) {
                customTextViewGroup2.setText(countryName2);
            }
            String genre2 = subject.getGenre();
            if (genre2 != null) {
                String obj2 = StringsKt.n1((String) StringsKt.S0(genre2, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                h hVar22 = (h) getMViewBinding();
                if (!(hVar22 == null || (customTextViewGroup = hVar22.f74337p) == null)) {
                    customTextViewGroup.setText(obj2);
                }
            }
            h hVar23 = (h) getMViewBinding();
            if (!(hVar23 == null || (appCompatTextView = hVar23.f74333l) == null)) {
                appCompatTextView.setText(subject.getImdbRate());
            }
        }
        Subject subject5 = this.f69708c;
        if (subject5 != null) {
            num = subject5.getSeenStatus();
        } else {
            num = null;
        }
        u0(num);
        Subject subject6 = this.f69708c;
        if (subject6 != null) {
            num2 = subject6.getSeenStatus();
        }
        t0(num2);
        if (this.f69714i) {
            h hVar24 = (h) getMViewBinding();
            if (hVar24 != null && (frameLayout = hVar24.f74323b) != null) {
                c.g(frameLayout);
            }
        } else if (this.f69717l == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            HeaderExtensionFragment headerExtensionFragment = new HeaderExtensionFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data_key_resource_detectors", this.f69708c);
            bundle.putString("module_name", this.f69713h);
            bundle.putInt("season", this.f69712g);
            bundle.putString("ops", this.f69709d);
            bundle.putString(WebConstants.PAGE_FROM, this.f69711f);
            headerExtensionFragment.setArguments(bundle);
            p11.s(R$id.extension_container, headerExtensionFragment);
            this.f69717l = headerExtensionFragment;
            p11.j();
        }
    }

    public void initData(View view, Bundle bundle) {
        Serializable serializable;
        Subject subject;
        String str;
        int i11;
        String str2;
        String str3;
        boolean z10;
        boolean z11;
        AppCompatImageView appCompatImageView;
        ShapeableImageView shapeableImageView;
        Subject subject2;
        h hVar;
        AppCompatTextView appCompatTextView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        String str4 = null;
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
        this.f69708c = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("module_name");
        } else {
            str = null;
        }
        this.f69713h = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("season");
        } else {
            i11 = 1;
        }
        this.f69712g = i11;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str2 = arguments4.getString("ops");
        } else {
            str2 = null;
        }
        this.f69709d = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str3 = arguments5.getString(WebConstants.PAGE_FROM)) == null) {
            str3 = "stream_detail";
        }
        this.f69711f = str3;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str4 = arguments6.getString("id");
        }
        this.f69710e = str4;
        Bundle arguments7 = getArguments();
        boolean z12 = false;
        if (arguments7 != null) {
            z10 = arguments7.getBoolean("is_Intercept_detail");
        } else {
            z10 = false;
        }
        this.f69714i = z10;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            z11 = arguments8.getBoolean("isOutsideVideo");
        } else {
            z11 = false;
        }
        this.f69715j = z11;
        Subject subject3 = this.f69708c;
        if (subject3 != null) {
            z12 = Intrinsics.c(subject3.getHasResource(), Boolean.TRUE);
        }
        this.f69716k = z12;
        Subject subject4 = this.f69708c;
        if (subject4 != null) {
            Intrinsics.e(subject4);
            v0(subject4);
        }
        if (!(!this.f69714i || (hVar = (h) getMViewBinding()) == null || (appCompatTextView = hVar.f74330i) == null)) {
            c.g(appCompatTextView);
        }
        if (!this.f69716k || ((subject2 = this.f69708c) != null && subject2.isFamilyModeIntercept())) {
            h hVar2 = (h) getMViewBinding();
            if (!(hVar2 == null || (shapeableImageView = hVar2.f74325d) == null)) {
                c.k(shapeableImageView);
            }
            h hVar3 = (h) getMViewBinding();
            if (!(hVar3 == null || (appCompatImageView = hVar3.f74326e) == null)) {
                c.k(appCompatImageView);
            }
        }
        MovieDetailViewModel h02 = h0();
        h02.F().j(this, new a(new d0(this)));
        h02.K().j(this, new a(new e0(this)));
        i0().z().j(this, new a(new f0(this)));
        h0().K().j(this, new a(new g0(this)));
        p0();
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        h hVar = (h) getMViewBinding();
        if (hVar != null) {
            hVar.f74338q.setOnClickListener(new h0(this));
        }
    }

    /* renamed from: j0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void lazyLoadData() {
    }

    private final void t0(Integer num) {
    }

    private final void u0(Integer num) {
    }
}
