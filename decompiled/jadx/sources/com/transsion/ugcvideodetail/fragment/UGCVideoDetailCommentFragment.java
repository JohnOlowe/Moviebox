package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.web.api.WebConstants;
import java.io.Serializable;
import java.util.HashMap;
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
import qv.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\r¨\u00069"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailCommentFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/d;", "<init>", "()V", "", "m0", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lqv/d;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isShowPageStateLayoutTitle", "()Z", "receiveArguments", "initViewData", "initViewModel", "initListener", "retryLoadData", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "hidden", "onHiddenChanged", "(Z)V", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "n0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "mViewModel", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDetailParams;", "b", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDetailParams;", "videoParams", "c", "Ljava/lang/String;", "pageName", "d", "pageFrom", "e", "fromOptId", "Landroidx/fragment/app/Fragment;", "f", "Landroidx/fragment/app/Fragment;", "commentFragment", "", "g", "J", "pageLoadStartTime", "o0", "ugcVideoId", "h", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDetailCommentFragment extends PageStatusFragment<d> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f68267h = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68268a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: b  reason: collision with root package name */
    private UGCVideoDetailParams f68269b;

    /* renamed from: c  reason: collision with root package name */
    private String f68270c;

    /* renamed from: d  reason: collision with root package name */
    private String f68271d;

    /* renamed from: e  reason: collision with root package name */
    private String f68272e;

    /* renamed from: f  reason: collision with root package name */
    private Fragment f68273f;

    /* renamed from: g  reason: collision with root package name */
    private long f68274g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDetailCommentFragment a() {
            return new UGCVideoDetailCommentFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68275a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68275a = function1;
        }

        public final Function a() {
            return this.f68275a;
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
            this.f68275a.invoke(obj);
        }
    }

    private final void m0() {
        HashMap g11;
        if (this.f68274g > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f68274g;
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
        }
    }

    private final UGCVideoDetailViewModel n0() {
        return (UGCVideoDetailViewModel) this.f68268a.getValue();
    }

    private final String o0() {
        UGCVideoDetailParams uGCVideoDetailParams = this.f68269b;
        if (uGCVideoDetailParams != null) {
            return uGCVideoDetailParams.getUgcVideoId();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void q0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, View view) {
        ep.a aVar;
        Fragment fragment = uGCVideoDetailCommentFragment.f68273f;
        if (fragment instanceof ep.a) {
            aVar = (ep.a) fragment;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.s(view);
            aVar.q();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, Long l11) {
        ep.a aVar;
        Fragment fragment = uGCVideoDetailCommentFragment.f68273f;
        if (fragment instanceof ep.a) {
            aVar = (ep.a) fragment;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            Intrinsics.e(l11);
            aVar.updateCommentCount(l11.longValue());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, boolean z10) {
        if (z10) {
            uGCVideoDetailCommentFragment.m0();
            hj.b logViewConfig = uGCVideoDetailCommentFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
        }
        return Unit.f74408a;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        Fragment fragment;
        ep.a aVar;
        hj.b logViewConfig;
        HashMap g11;
        hj.b logViewConfig2;
        HashMap g12;
        HashMap g13;
        hj.b logViewConfig3;
        HashMap g14;
        HashMap g15;
        HashMap g16;
        String subjectId;
        HashMap g17;
        String str;
        HashMap g18;
        HashMap g19;
        String str2;
        HashMap g20;
        AppCompatTextView appCompatTextView;
        long j11;
        String str3;
        String str4;
        String str5;
        String str6;
        String o02 = o0();
        if (o02 == null) {
            o02 = (String) n0().D().f();
        }
        String str7 = o02;
        Fragment parentFragment = getParentFragment();
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment2 = null;
        if (parentFragment instanceof UGCVideoDetailBaseFragment) {
            uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
        } else {
            uGCVideoDetailBaseFragment = null;
        }
        IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
        if (iPostDetailApi != null) {
            String value = CommentTopicType.UGC_VIDEO.getValue();
            Long l11 = (Long) n0().A().f();
            if (l11 != null) {
                j11 = l11.longValue();
            } else {
                j11 = 0;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.C0();
            } else {
                str3 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str4 = uGCVideoDetailBaseFragment.A0();
            } else {
                str4 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str5 = uGCVideoDetailBaseFragment.z0();
            } else {
                str5 = null;
            }
            String str8 = this.f68270c;
            UGCVideoDetailParams uGCVideoDetailParams = this.f68269b;
            if (uGCVideoDetailParams != null) {
                str6 = uGCVideoDetailParams.getCollectionId();
            } else {
                str6 = null;
            }
            fragment = iPostDetailApi.f(str7, value, j11, true, true, "", (String) null, str3, str4, str5, str7, str8, str6);
        } else {
            fragment = null;
        }
        this.f68273f = fragment;
        if (fragment != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            p11.s(R$id.fl_comment_container, fragment);
            p11.i();
        }
        d dVar = (d) getMViewBinding();
        if (!(dVar == null || (appCompatTextView = dVar.f76797c) == null)) {
            appCompatTextView.setOnClickListener(new k0(this));
        }
        n0().A().j(getViewLifecycleOwner(), new b(new l0(this)));
        Fragment fragment2 = this.f68273f;
        if (fragment2 instanceof ep.a) {
            aVar = (ep.a) fragment2;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.f(new m0(this));
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g20 = logViewConfig4.g()) == null)) {
            String str9 = (String) g20.put("page_tab_name", "comments");
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (!(logViewConfig5 == null || (g19 = logViewConfig5.g()) == null)) {
            UGCVideoDetailParams uGCVideoDetailParams2 = this.f68269b;
            if (uGCVideoDetailParams2 != null) {
                str2 = uGCVideoDetailParams2.getOps();
            } else {
                str2 = null;
            }
            String str10 = (String) g19.put("ops", str2);
        }
        hj.b logViewConfig6 = getLogViewConfig();
        String str11 = "";
        if (!(logViewConfig6 == null || (g18 = logViewConfig6.g()) == null)) {
            String o03 = o0();
            if (o03 == null) {
                o03 = str11;
            }
            String str12 = (String) g18.put("content_id", o03);
        }
        hj.b logViewConfig7 = getLogViewConfig();
        if (!(logViewConfig7 == null || (g17 = logViewConfig7.g()) == null)) {
            UGCVideoDetailParams uGCVideoDetailParams3 = this.f68269b;
            if (uGCVideoDetailParams3 == null || (str = uGCVideoDetailParams3.getCollectionId()) == null) {
                str = str11;
            }
            String str13 = (String) g17.put("belong_to_collection_id", str);
        }
        hj.b logViewConfig8 = getLogViewConfig();
        if (!(logViewConfig8 == null || (g16 = logViewConfig8.g()) == null)) {
            UGCVideoDetailParams uGCVideoDetailParams4 = this.f68269b;
            if (!(uGCVideoDetailParams4 == null || (subjectId = uGCVideoDetailParams4.getSubjectId()) == null)) {
                str11 = subjectId;
            }
            String str14 = (String) g16.put("refer_subject_id", str11);
        }
        hj.b logViewConfig9 = getLogViewConfig();
        if (!(logViewConfig9 == null || (g15 = logViewConfig9.g()) == null)) {
            String str15 = (String) g15.put("content_type", "ugc_video");
        }
        String str16 = this.f68272e;
        if (!(str16 == null || (logViewConfig3 = getLogViewConfig()) == null || (g14 = logViewConfig3.g()) == null)) {
            String str17 = (String) g14.put("from_opt_id", str16);
        }
        if (uGCVideoDetailBaseFragment != null) {
            uGCVideoDetailBaseFragment2 = uGCVideoDetailBaseFragment;
        }
        if (uGCVideoDetailBaseFragment2 != null) {
            hj.b logViewConfig10 = getLogViewConfig();
            if (!(logViewConfig10 == null || (g13 = logViewConfig10.g()) == null)) {
                String str18 = (String) g13.put("track_id", uGCVideoDetailBaseFragment2.C0());
            }
            String A0 = uGCVideoDetailBaseFragment2.A0();
            if (!(A0 == null || (logViewConfig2 = getLogViewConfig()) == null || (g12 = logViewConfig2.g()) == null)) {
                String str19 = (String) g12.put("parent_track_id", A0);
            }
            String z02 = uGCVideoDetailBaseFragment2.z0();
            if (z02 != null && (logViewConfig = getLogViewConfig()) != null && (g11 = logViewConfig.g()) != null) {
                String str20 = (String) g11.put("parent_content_id", z02);
            }
        }
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String str = this.f68270c;
        if (str == null) {
            str = "/ugc_video/detail";
        }
        return new hj.b(str, false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f68273f = null;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    /* renamed from: p0 */
    public d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        d c11 = d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void receiveArguments() {
        Serializable serializable;
        UGCVideoDetailParams uGCVideoDetailParams;
        String str;
        String str2;
        this.f68274g = System.currentTimeMillis();
        Bundle arguments = getArguments();
        String str3 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("video_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof UGCVideoDetailParams) {
            uGCVideoDetailParams = (UGCVideoDetailParams) serializable;
        } else {
            uGCVideoDetailParams = null;
        }
        this.f68269b = uGCVideoDetailParams;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("page_name");
        } else {
            str = null;
        }
        this.f68270c = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str2 = arguments3.getString(WebConstants.PAGE_FROM);
        } else {
            str2 = null;
        }
        this.f68271d = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString("from_opt_id");
        }
        this.f68272e = str3;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
