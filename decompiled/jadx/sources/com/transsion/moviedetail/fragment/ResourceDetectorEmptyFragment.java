package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import bg.c;
import cn.k;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.DrawableCenterTextView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import tp.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/transsion/moviedetail/fragment/ResourceDetectorEmptyFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/k;", "<init>", "()V", "", "v0", "receiveArguments", "", "isMonitorNetworkState", "()Z", "isAudioShowNoNetworkLayout", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lcn/k;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/moviedetailapi/bean/Subject;", "a", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "b", "Lkotlin/Lazy;", "o0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "", "c", "Ljava/lang/Integer;", "count", "d", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ResourceDetectorEmptyFragment extends PageStatusFragment<k> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f55944d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Subject f55945a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55946b = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$1(this), new ResourceDetectorEmptyFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private Integer f55947c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55948a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55948a = function1;
        }

        public final Function a() {
            return this.f55948a;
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
            this.f55948a.invoke(obj);
        }
    }

    private final MovieDetailViewModel o0() {
        return (MovieDetailViewModel) this.f55946b.getValue();
    }

    /* access modifiers changed from: private */
    public static final void q0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        List<ResourceDetectors> resourceDetectors;
        String str;
        Subject subject = resourceDetectorEmptyFragment.f55945a;
        if (subject != null && (resourceDetectors = subject.getResourceDetectors()) != null && !resourceDetectors.isEmpty()) {
            ResourceDetectors resourceDetectors2 = resourceDetectors.get(0);
            ResourceDetectorDialogFragment.a aVar = ResourceDetectorDialogFragment.f55941e;
            Subject subject2 = resourceDetectorEmptyFragment.f55945a;
            if (subject2 == null || (str = subject2.getTitle()) == null) {
                str = "";
            }
            ResourceDetectorDialogFragment a11 = aVar.a(str, resourceDetectors2);
            FragmentManager childFragmentManager = resourceDetectorEmptyFragment.getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            a11.show(childFragmentManager, "ResourceDetectorEmptyFragment --> ");
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = resourceDetectorEmptyFragment.f55945a;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), resourceDetectorEmptyFragment.requireContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void s0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        e.f63736a.e(resourceDetectorEmptyFragment, NoticePermissionFrom.DETAIL_NO_RES);
        resourceDetectorEmptyFragment.v0();
    }

    /* access modifiers changed from: private */
    public static final void t0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = resourceDetectorEmptyFragment.f55945a;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), resourceDetectorEmptyFragment.requireContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit u0(ResourceDetectorEmptyFragment resourceDetectorEmptyFragment, PostEntity postEntity) {
        int i11;
        ResourcesRequestView resourcesRequestView;
        int i12;
        if (postEntity == null || !postEntity.getSuccess()) {
            a.C0299a.g(lg.a.f27369a, "Submission fail", false, 2, (Object) null);
        } else {
            a.C0299a.g(lg.a.f27369a, "Post request succeed " + postEntity, false, 2, (Object) null);
            if (resourceDetectorEmptyFragment.f55947c == null) {
                if (postEntity == null || (i11 = postEntity.getCount()) == null) {
                    i11 = 0;
                }
                resourceDetectorEmptyFragment.f55947c = i11;
                k kVar = (k) resourceDetectorEmptyFragment.getMViewBinding();
                if (!(kVar == null || (resourcesRequestView = kVar.f50820e) == null)) {
                    Integer num = resourceDetectorEmptyFragment.f55947c;
                    if (num != null) {
                        i12 = num.intValue();
                    } else {
                        i12 = 0;
                    }
                    resourcesRequestView.setCount(i12, false);
                }
            }
        }
        return Unit.f74408a;
    }

    private final void v0() {
        String str;
        ResourcesRequestView resourcesRequestView;
        if (!m.f34545a.e()) {
            h hVar = h.f33286a;
            hVar.f(16, 0, -a0.a(20.0f));
            hVar.l(getString(R$string.base_network_fail));
        } else if (!com.transsion.baseui.util.c.f52699a.a(R$id.id_request_request, 500)) {
            MovieDetailViewModel o02 = o0();
            Subject subject = this.f55945a;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            MovieDetailViewModel.W(o02, str, false, 2, (Object) null);
            Integer num = this.f55947c;
            if (num != null) {
                Intrinsics.e(num);
                this.f55947c = Integer.valueOf(num.intValue() + 1);
                k kVar = (k) getMViewBinding();
                if (kVar != null && (resourcesRequestView = kVar.f50820e) != null) {
                    Integer num2 = this.f55947c;
                    Intrinsics.e(num2);
                    ResourcesRequestView.setCount$default(resourcesRequestView, num2.intValue(), false, 2, (Object) null);
                }
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        ResourcesRequestView resourcesRequestView;
        DrawableCenterTextView ivCenterView;
        AppCompatImageView appCompatImageView2;
        AppCompatTextView appCompatTextView;
        k kVar = (k) getMViewBinding();
        if (!(kVar == null || (appCompatTextView = kVar.f50818c) == null)) {
            appCompatTextView.setOnClickListener(new j0(this));
        }
        k kVar2 = (k) getMViewBinding();
        if (!(kVar2 == null || (appCompatImageView2 = kVar2.f50817b) == null)) {
            appCompatImageView2.setOnClickListener(new k0(this));
        }
        k kVar3 = (k) getMViewBinding();
        if (!(kVar3 == null || (resourcesRequestView = kVar3.f50820e) == null || (ivCenterView = resourcesRequestView.getIvCenterView()) == null)) {
            ivCenterView.setOnClickListener(new l0(this));
        }
        k kVar4 = (k) getMViewBinding();
        if (kVar4 != null && (appCompatImageView = kVar4.f50817b) != null) {
            appCompatImageView.setOnClickListener(new m0(this));
        }
    }

    public void initViewData() {
        String str;
        ResourcesRequestView resourcesRequestView;
        List<ResourceDetectors> resourceDetectors;
        AppCompatTextView appCompatTextView;
        Subject subject = this.f55945a;
        if (!(subject == null || (resourceDetectors = subject.getResourceDetectors()) == null || resourceDetectors.isEmpty())) {
            String string = getString(com.transsion.moviedetail.R$string.movie_detail_source, resourceDetectors.get(0).getSource());
            Intrinsics.g(string, "getString(...)");
            k kVar = (k) getMViewBinding();
            if (!(kVar == null || (appCompatTextView = kVar.f50818c) == null)) {
                appCompatTextView.setText(string);
            }
        }
        k kVar2 = (k) getMViewBinding();
        if (!(kVar2 == null || (resourcesRequestView = kVar2.f50820e) == null)) {
            String string2 = getString(com.transsion.moviedetail.R$string.movie_detail_coming_soon);
            Intrinsics.g(string2, "getString(...)");
            resourcesRequestView.set(string2);
        }
        MovieDetailViewModel o02 = o0();
        Subject subject2 = this.f55945a;
        if (subject2 != null) {
            str = subject2.getSubjectId();
        } else {
            str = null;
        }
        o02.V(str, true);
    }

    public void initViewModel() {
        o0().H().j(this, new b(new i0(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    /* renamed from: p0 */
    public k getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        k c11 = k.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void receiveArguments() {
        Object obj;
        Bundle arguments = getArguments();
        Subject subject = null;
        if (arguments != null) {
            obj = arguments.getSerializable("data_key_resource_detectors");
        } else {
            obj = null;
        }
        if (obj instanceof Subject) {
            subject = (Subject) obj;
        }
        this.f55945a = subject;
    }

    public void retryLoadData() {
    }
}
