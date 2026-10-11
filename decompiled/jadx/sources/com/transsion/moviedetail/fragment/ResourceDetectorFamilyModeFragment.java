package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import bg.c;
import cn.l;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/transsion/moviedetail/fragment/ResourceDetectorFamilyModeFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/l;", "<init>", "()V", "", "receiveArguments", "", "isMonitorNetworkState", "()Z", "isAudioShowNoNetworkLayout", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lcn/l;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsion/moviedetailapi/bean/Subject;", "a", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "b", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ResourceDetectorFamilyModeFragment extends PageStatusFragment<l> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f55949b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Subject f55950a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(ResourceDetectorFamilyModeFragment resourceDetectorFamilyModeFragment, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = resourceDetectorFamilyModeFragment.f55950a;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), resourceDetectorFamilyModeFragment.requireContext(), (c) null, 2, (Object) null);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        l lVar = (l) getMViewBinding();
        if (lVar != null && (appCompatImageView = lVar.f50822b) != null) {
            appCompatImageView.setOnClickListener(new n0(this));
        }
    }

    public void initViewData() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ResourceDetectors resourceDetectors;
        AppCompatTextView appCompatTextView3;
        a.C0299a.f(lg.a.f27369a, "movie_detail", "ResourceDetectorFamilyModeFragment-----initViewData", false, 4, (Object) null);
        Subject subject = this.f55950a;
        if (subject != null) {
            List<ResourceDetectors> resourceDetectors2 = subject.getResourceDetectors();
            if (resourceDetectors2 == null || (resourceDetectors = (ResourceDetectors) CollectionsKt.k0(resourceDetectors2)) == null) {
                l lVar = (l) getMViewBinding();
                if (!(lVar == null || (appCompatTextView2 = lVar.f50824d) == null)) {
                    jg.c.g(appCompatTextView2);
                }
                l lVar2 = (l) getMViewBinding();
                if (lVar2 != null && (appCompatTextView = lVar2.f50823c) != null) {
                    jg.c.g(appCompatTextView);
                    return;
                }
                return;
            }
            l lVar3 = (l) getMViewBinding();
            if (lVar3 != null && (appCompatTextView3 = lVar3.f50824d) != null) {
                appCompatTextView3.setText(resourceDetectors.getUploadBy());
            }
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    /* renamed from: k0 */
    public l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l c11 = l.c(layoutInflater);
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
        this.f55950a = subject;
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
