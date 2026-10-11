package com.transsion.moviedetail.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import bg.c;
import cn.w;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.edcation.CourseManager;
import com.transsion.mbwidget.d;
import com.transsion.moviedetail.R$drawable;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.p006enum.SeenStatus;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.usercenterapi.ReportType;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import tp.e;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010+R\u0016\u00103\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010+R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/transsion/moviedetail/view/HeaderExtensionFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lcn/w;", "<init>", "()V", "", "x0", "P0", "Lcom/transsion/moviedetailapi/bean/Staff;", "staff", "M0", "(Lcom/transsion/moviedetailapi/bean/Staff;)V", "I0", "", "L0", "()Z", "T0", "", "subjectId", "N0", "(Ljava/lang/String;)V", "", "addStatus", "O0", "(Ljava/lang/Integer;)V", "seeStatus", "S0", "Landroid/view/LayoutInflater;", "inflater", "K0", "(Landroid/view/LayoutInflater;)Lcn/w;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "receiveArguments", "Lcom/transsion/moviedetailapi/bean/Subject;", "a", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "b", "Ljava/lang/String;", "moduleName", "c", "I", "curSeason", "d", "ops", "e", "pageName", "Lcom/transsion/share/share/ShareDialogFragment;", "f", "Lcom/transsion/share/share/ShareDialogFragment;", "mShareDialog", "Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "g", "Lkotlin/Lazy;", "J0", "()Lcom/transsion/moviedetail/viewmodel/MovieDetailViewModel;", "movieDetailViewModel", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class HeaderExtensionFragment extends PageStatusFragment<w> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Subject f56279a;

    /* renamed from: b  reason: collision with root package name */
    private String f56280b;

    /* renamed from: c  reason: collision with root package name */
    private int f56281c = 1;

    /* renamed from: d  reason: collision with root package name */
    private String f56282d;

    /* renamed from: e  reason: collision with root package name */
    private String f56283e = "subjectdetail";

    /* renamed from: f  reason: collision with root package name */
    private ShareDialogFragment f56284f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f56285g = FragmentViewModelLazyKt.a(this, Reflection.b(MovieDetailViewModel.class), new HeaderExtensionFragment$special$$inlined$activityViewModels$default$1(this), new HeaderExtensionFragment$special$$inlined$activityViewModels$default$2(this));

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f56286a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f56286a = function1;
        }

        public final Function a() {
            return this.f56286a;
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
            this.f56286a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsion.share.share.a {
        b() {
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void b(String str) {
            a.C0741a.b(this, str);
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
            d.t(d.f55196a, (Function0) null, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(HeaderExtensionFragment headerExtensionFragment, BaseDto baseDto) {
        long j11;
        String subjectId;
        String subjectId2;
        Long wantToSeeCount;
        if (baseDto != null && Intrinsics.c(baseDto.getCode(), "0")) {
            Subject subject = headerExtensionFragment.f56279a;
            if (subject == null || (wantToSeeCount = subject.getWantToSeeCount()) == null) {
                j11 = 0;
            } else {
                j11 = wantToSeeCount.longValue();
            }
            if (headerExtensionFragment.L0()) {
                Subject subject2 = headerExtensionFragment.f56279a;
                if (subject2 != null) {
                    subject2.setSeenStatus(Integer.valueOf(SeenStatus.NOT_SEEN.ordinal()));
                }
                headerExtensionFragment.S0(Integer.valueOf(SeenStatus.NOT_SEEN.ordinal()));
                Subject subject3 = headerExtensionFragment.f56279a;
                if (subject3 != null) {
                    subject3.setWantToSeeCount(Long.valueOf(j11 - 1));
                }
                Subject subject4 = headerExtensionFragment.f56279a;
                if (!(subject4 == null || (subjectId2 = subject4.getSubjectId()) == null)) {
                    ty.b.f77254a.a().i(0, subjectId2);
                }
            } else {
                d.t(d.f55196a, (Function0) null, 1, (Object) null);
                Subject subject5 = headerExtensionFragment.f56279a;
                if (subject5 != null) {
                    subject5.setSeenStatus(Integer.valueOf(SeenStatus.WANT_TO_SEE.ordinal()));
                }
                headerExtensionFragment.S0(Integer.valueOf(SeenStatus.WANT_TO_SEE.ordinal()));
                Subject subject6 = headerExtensionFragment.f56279a;
                if (subject6 != null) {
                    subject6.setWantToSeeCount(Long.valueOf(j11 + 1));
                }
                Subject subject7 = headerExtensionFragment.f56279a;
                if (!(subject7 == null || (subjectId = subject7.getSubjectId()) == null)) {
                    ty.b.f77254a.a().i(1, subjectId);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void B0(HeaderExtensionFragment headerExtensionFragment, View view) {
        com.transsion.baseui.util.d.b(0, new m(headerExtensionFragment), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit C0(HeaderExtensionFragment headerExtensionFragment) {
        CourseManager.v(CourseManager.f53240a, headerExtensionFragment.f56279a, (Boolean) null, 2, (Object) null);
        wk.a.b(headerExtensionFragment.f56279a, headerExtensionFragment.f56283e, "opt_detail_addcourse");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void D0(HeaderExtensionFragment headerExtensionFragment, View view) {
        com.transsion.baseui.util.d.b(0, new l(headerExtensionFragment), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit E0(HeaderExtensionFragment headerExtensionFragment) {
        headerExtensionFragment.T0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void F0(HeaderExtensionFragment headerExtensionFragment, View view) {
        ResourceDetectors resourceDetector;
        List<DownloadItem> resolutionList;
        Integer num;
        Subject subject;
        ResourceDetectors resourceDetector2;
        ResourceDetectors resourceDetector3;
        List<DownloadItem> resolutionList2;
        Subject subject2 = headerExtensionFragment.f56279a;
        if (!(subject2 == null || (resourceDetector = subject2.getResourceDetector()) == null || (resolutionList = resourceDetector.getResolutionList()) == null || !(!resolutionList.isEmpty()))) {
            Subject subject3 = headerExtensionFragment.f56279a;
            if (subject3 == null || (resourceDetector3 = subject3.getResourceDetector()) == null || (resolutionList2 = resourceDetector3.getResolutionList()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(resolutionList2.size());
            }
            Intrinsics.e(num);
            if (!(num.intValue() <= 1 || (subject = headerExtensionFragment.f56279a) == null || (resourceDetector2 = subject.getResourceDetector()) == null)) {
                resourceDetector2.setType(1);
            }
        }
        headerExtensionFragment.I0();
    }

    /* access modifiers changed from: private */
    public static final void G0(HeaderExtensionFragment headerExtensionFragment, View view) {
        String str;
        com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
        String str2 = headerExtensionFragment.f56283e;
        Subject subject = headerExtensionFragment.f56279a;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        aVar.h(str2, "view_download", "", str, (String) null, headerExtensionFragment.f56282d);
        Navigator.x(TheRouter.c("/download/panel_activity").F("extra_page_index", 0), headerExtensionFragment.requireContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit H0(HeaderExtensionFragment headerExtensionFragment, Integer num) {
        Intrinsics.e(num);
        headerExtensionFragment.f56281c = num.intValue();
        return Unit.f74408a;
    }

    private final void I0() {
        String str;
        boolean z10;
        String str2;
        List<ResourceDetectors> resourceDetectors;
        String str3;
        if (getContext() != null) {
            Subject subject = this.f56279a;
            boolean z11 = true;
            String str4 = "";
            if (subject == null || (resourceDetectors = subject.getResourceDetectors()) == null) {
                str = str4;
                z10 = false;
            } else {
                if (!resourceDetectors.isEmpty()) {
                    str3 = resourceDetectors.get(0).getResourceLink();
                    if (str3 == null) {
                        str3 = str4;
                    }
                    String resourceId = resourceDetectors.get(0).getResourceId();
                    if (resourceId != null) {
                        str4 = resourceId;
                    }
                    if (resourceDetectors.get(0).isMultiResolution()) {
                        z10 = true;
                        str = str3;
                    }
                } else {
                    str3 = str4;
                }
                z10 = false;
                str = str3;
            }
            DownloadManagerApi.a aVar = DownloadManagerApi.f2153j;
            DownloadManagerApi a11 = aVar.a();
            Subject subject2 = this.f56279a;
            String str5 = null;
            if (subject2 != null) {
                str2 = subject2.getSubjectId();
            } else {
                str2 = null;
            }
            Subject subject3 = this.f56279a;
            if (subject3 == null || !subject3.isSeries()) {
                z11 = false;
            }
            a11.w0(str2, str4, z11, z10);
            Subject subject4 = this.f56279a;
            if (subject4 != null) {
                Integer subjectType = subject4.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a12 = aVar.a();
                    Context context = getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    String str6 = this.f56283e;
                    Subject subject5 = this.f56279a;
                    if (subject5 != null) {
                        str5 = subject5.getOps();
                    }
                    DownloadManagerApi.e0(a12, fragmentActivity, str6, "", str5, "download_subject", true, this.f56279a, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
            }
            DownloadManagerApi a13 = aVar.a();
            Context context2 = getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.N(a13, (FragmentActivity) context2, this.f56279a, this.f56283e, "", "", str, (String) null, this.f56280b, (String) null, false, this.f56281c, false, 832, (Object) null);
        }
    }

    private final MovieDetailViewModel J0() {
        return (MovieDetailViewModel) this.f56285g.getValue();
    }

    private final boolean L0() {
        Subject subject = this.f56279a;
        if (subject == null) {
            return false;
        }
        Integer seenStatus = subject.getSeenStatus();
        int ordinal = SeenStatus.WANT_TO_SEE.ordinal();
        if (seenStatus != null && seenStatus.intValue() == ordinal) {
            return true;
        }
        return false;
    }

    private final void M0(Staff staff) {
        Navigator.x(TheRouter.c("/movie/staff").J("staff", staff), requireContext(), (c) null, 2, (Object) null);
    }

    private final void N0(String str) {
        String str2;
        ShareDialogFragment shareDialogFragment;
        String str3;
        Subject subject = this.f56279a;
        if (subject != null) {
            com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
            String str4 = this.f56283e;
            String str5 = null;
            if (subject != null) {
                str2 = subject.getSubjectId();
            } else {
                str2 = null;
            }
            com.transsion.baselib.helper.a.j(aVar, str4, "share", "", str2, (String) null, this.f56282d, 16, (Object) null);
            if (this.f56284f == null) {
                ShareDialogFragment.a aVar2 = ShareDialogFragment.f64753s;
                PostType postType = PostType.SUBJECT_TYPE;
                String value = ReportType.SUBJECT.getValue();
                Subject subject2 = this.f56279a;
                if (subject2 != null) {
                    str3 = subject2.getTitle();
                } else {
                    str3 = null;
                }
                Subject subject3 = this.f56279a;
                if (subject3 != null) {
                    str5 = subject3.getImdbRate();
                }
                ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar2, postType, str, "", value, str3, String.valueOf(str5), false, false, false, this.f56283e, (String) null, (String) null, 3072, (Object) null);
                this.f56284f = b11;
                if (b11 != null) {
                    b11.G0(new b());
                }
            }
            try {
                if (isAdded()) {
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    childFragmentManager.g0();
                    ShareDialogFragment shareDialogFragment2 = this.f56284f;
                    if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                        return;
                    }
                    if (childFragmentManager.k0("share") == null && (shareDialogFragment = this.f56284f) != null) {
                        shareDialogFragment.show(childFragmentManager, "share");
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void O0(Integer num) {
        AppCompatTextView appCompatTextView;
        boolean z10;
        w wVar = (w) getMViewBinding();
        if (wVar != null && (appCompatTextView = wVar.f50940c) != null) {
            int ordinal = SeenStatus.WANT_TO_SEE.ordinal();
            if (num != null && ordinal == num.intValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
            appCompatTextView.setSelected(z10);
        }
    }

    private final void P0() {
        List<Staff> staffList;
        ConstraintLayout constraintLayout;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        Subject subject = this.f56279a;
        if (subject != null && (staffList = subject.getStaffList()) != null) {
            if (!staffList.isEmpty()) {
                Staff staff = staffList.get(0);
                if (TextUtils.isEmpty(staff.getAvatarUrl())) {
                    w wVar = (w) getMViewBinding();
                    if (wVar != null && (constraintLayout3 = wVar.f50944g) != null) {
                        jg.c.g(constraintLayout3);
                        return;
                    }
                    return;
                }
                w wVar2 = (w) getMViewBinding();
                if (!(wVar2 == null || (constraintLayout2 = wVar2.f50944g) == null)) {
                    jg.c.k(constraintLayout2);
                }
                w wVar3 = (w) getMViewBinding();
                if (!(wVar3 == null || (shapeableImageView2 = wVar3.f50939b) == null)) {
                    f.a aVar = f.f61182a;
                    FragmentActivity requireActivity = requireActivity();
                    Intrinsics.g(requireActivity, "requireActivity(...)");
                    f.b m11 = aVar.m(requireActivity);
                    String avatarUrl = staff.getAvatarUrl();
                    if (avatarUrl == null) {
                        avatarUrl = "";
                    }
                    m11.g(avatarUrl).d(shapeableImageView2);
                }
                w wVar4 = (w) getMViewBinding();
                if (!(wVar4 == null || (shapeableImageView = wVar4.f50939b) == null)) {
                    shapeableImageView.setOnClickListener(new c(this, staff));
                }
                w wVar5 = (w) getMViewBinding();
                if (!(wVar5 == null || (appCompatTextView2 = wVar5.f50941d) == null)) {
                    appCompatTextView2.setOnClickListener(new d(this, staff));
                }
                w wVar6 = (w) getMViewBinding();
                if (wVar6 != null && (appCompatTextView = wVar6.f50941d) != null) {
                    appCompatTextView.setText(staff.getName());
                    return;
                }
                return;
            }
            w wVar7 = (w) getMViewBinding();
            if (wVar7 != null && (constraintLayout = wVar7.f50944g) != null) {
                jg.c.g(constraintLayout);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        headerExtensionFragment.M0(staff);
    }

    /* access modifiers changed from: private */
    public static final void R0(HeaderExtensionFragment headerExtensionFragment, Staff staff, View view) {
        headerExtensionFragment.M0(staff);
    }

    private final void S0(Integer num) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        if (isAdded() && !isDetached() && !isRemoving()) {
            int ordinal = SeenStatus.WANT_TO_SEE.ordinal();
            String str = null;
            if (num != null && num.intValue() == ordinal) {
                w wVar = (w) getMViewBinding();
                if (!(wVar == null || (appCompatTextView4 = wVar.f50945h) == null)) {
                    appCompatTextView4.setSelected(true);
                }
                w wVar2 = (w) getMViewBinding();
                if (wVar2 != null && (appCompatTextView3 = wVar2.f50945h) != null) {
                    Context context = getContext();
                    if (context != null) {
                        str = context.getString(R$string.movie_detail_added);
                    }
                    appCompatTextView3.setText(str);
                    return;
                }
                return;
            }
            w wVar3 = (w) getMViewBinding();
            if (!(wVar3 == null || (appCompatTextView2 = wVar3.f50945h) == null)) {
                appCompatTextView2.setSelected(false);
            }
            w wVar4 = (w) getMViewBinding();
            if (wVar4 != null && (appCompatTextView = wVar4.f50945h) != null) {
                Context context2 = getContext();
                if (context2 != null) {
                    str = context2.getString(R$string.movie_detail_add_to_list);
                }
                appCompatTextView.setText(str);
            }
        }
    }

    private final void T0() {
        String subjectId;
        Subject subject = this.f56279a;
        if (subject != null && (subjectId = subject.getSubjectId()) != null) {
            if (L0()) {
                J0().d0(subjectId, 0);
                uh.b.f35468a.d(R$string.movie_detail_favorite_cancel_toast);
                com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, this.f56283e, "want_to_see_cancel ", "", subjectId, (String) null, this.f56282d, 16, (Object) null);
                return;
            }
            J0().d0(subjectId, 1);
            uh.b.f35468a.d(R$string.movie_detail_favorite_open_toast);
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, this.f56283e, "want_to_see", "", subjectId, (String) null, this.f56282d, 16, (Object) null);
            e.f63736a.e(this, NoticePermissionFrom.WANT_TO_SEE);
        }
    }

    private final void x0() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        VipInfo vipInfo;
        Integer requireMemberType;
        AppCompatTextView appCompatTextView4;
        boolean z10;
        Integer num;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        Integer num2;
        AppCompatTextView appCompatTextView8;
        AppCompatTextView appCompatTextView9;
        AppCompatTextView appCompatTextView10;
        AppCompatTextView appCompatTextView11;
        w wVar = (w) getMViewBinding();
        if (!(wVar == null || (appCompatTextView11 = wVar.f50946i) == null)) {
            appCompatTextView11.setOnClickListener(new b(this));
        }
        Subject subject = this.f56279a;
        if (subject == null || !subject.isEduType()) {
            Subject subject2 = this.f56279a;
            if (subject2 == null || !subject2.isMusicType()) {
                w wVar2 = (w) getMViewBinding();
                if (!(wVar2 == null || (appCompatTextView5 = wVar2.f50945h) == null)) {
                    appCompatTextView5.setOnClickListener(new f(this));
                }
                Subject subject3 = this.f56279a;
                if (subject3 != null) {
                    num = subject3.getSeenStatus();
                } else {
                    num = null;
                }
                S0(num);
            } else {
                w wVar3 = (w) getMViewBinding();
                if (!(wVar3 == null || (appCompatTextView7 = wVar3.f50940c) == null)) {
                    jg.c.g(appCompatTextView7);
                }
                w wVar4 = (w) getMViewBinding();
                if (!(wVar4 == null || (appCompatTextView6 = wVar4.f50945h) == null)) {
                    jg.c.g(appCompatTextView6);
                }
                P0();
            }
        } else {
            w wVar5 = (w) getMViewBinding();
            if (!(wVar5 == null || (appCompatTextView10 = wVar5.f50940c) == null)) {
                appCompatTextView10.setOnClickListener(new e(this));
            }
            wk.a.a(this.f56279a, this.f56283e, "opt_detail_addcourse");
            w wVar6 = (w) getMViewBinding();
            if (!(wVar6 == null || (appCompatTextView9 = wVar6.f50940c) == null)) {
                jg.c.k(appCompatTextView9);
            }
            w wVar7 = (w) getMViewBinding();
            if (!(wVar7 == null || (appCompatTextView8 = wVar7.f50945h) == null)) {
                jg.c.g(appCompatTextView8);
            }
            Subject subject4 = this.f56279a;
            if (subject4 != null) {
                num2 = subject4.getSeenStatus();
            } else {
                num2 = null;
            }
            O0(num2);
        }
        w wVar8 = (w) getMViewBinding();
        if (!(wVar8 == null || (appCompatTextView4 = wVar8.f50942e) == null)) {
            Subject subject5 = this.f56279a;
            int i11 = 0;
            if (subject5 != null) {
                z10 = Intrinsics.c(subject5.getHasResource(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 8;
            }
            appCompatTextView4.setVisibility(i11);
        }
        w wVar9 = (w) getMViewBinding();
        if (!(wVar9 == null || (appCompatTextView3 = wVar9.f50942e) == null)) {
            Subject subject6 = this.f56279a;
            if (subject6 == null || (vipInfo = subject6.getVipInfo()) == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                appCompatTextView3.setBackgroundResource(R$drawable.bg_info_icon);
                appCompatTextView3.setCompoundDrawablesWithIntrinsicBounds(androidx.core.content.b.getDrawable(appCompatTextView3.getContext(), R$mipmap.movie_detail_ic_info_download), (Drawable) null, (Drawable) null, (Drawable) null);
                appCompatTextView3.setTextColor(androidx.core.content.b.getColor(appCompatTextView3.getContext(), R$color.white_80));
            } else {
                appCompatTextView3.setBackgroundResource(com.transsion.baseui.R$drawable.p_v2_bg_info_icon);
                appCompatTextView3.setCompoundDrawablesWithIntrinsicBounds(androidx.core.content.b.getDrawable(appCompatTextView3.getContext(), R$mipmap.p_v2_premium_2), (Drawable) null, (Drawable) null, (Drawable) null);
                appCompatTextView3.setTextColor(Color.parseColor("#FFDFB0"));
            }
        }
        w wVar10 = (w) getMViewBinding();
        if (!(wVar10 == null || (appCompatTextView2 = wVar10.f50942e) == null)) {
            appCompatTextView2.setOnClickListener(new g(this));
        }
        w wVar11 = (w) getMViewBinding();
        if (!(wVar11 == null || (appCompatTextView = wVar11.f50943f) == null)) {
            appCompatTextView.setOnClickListener(new h(this));
        }
        J0().K().j(this, new a(new i(this)));
        J0().F().j(this, new a(new j(this)));
        J0().Q().j(this, new a(new k(this)));
        Subject subject7 = this.f56279a;
        if (subject7 != null && subject7.isEduType()) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new HeaderExtensionFragment$addListeners$10(this, (Continuation<? super HeaderExtensionFragment$addListeners$10>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void y0(HeaderExtensionFragment headerExtensionFragment, View view) {
        String subjectId;
        a.C0299a.g(lg.a.f27369a, "HeaderExtensionFragment click -- share", false, 2, (Object) null);
        Subject subject = headerExtensionFragment.f56279a;
        if (subject != null && (subjectId = subject.getSubjectId()) != null) {
            headerExtensionFragment.N0(subjectId);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit z0(HeaderExtensionFragment headerExtensionFragment, Pair pair) {
        HashMap g11;
        HashMap g12;
        Subject subject = (Subject) pair.getSecond();
        a.C0299a aVar = lg.a.f27369a;
        aVar.c(PageStatusFragment.TAG, "get movie detail data==" + pair, true);
        if (subject != null) {
            headerExtensionFragment.f56279a = subject;
            hj.b logViewConfig = headerExtensionFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = headerExtensionFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.n(headerExtensionFragment.f56282d);
            }
            hj.b logViewConfig3 = headerExtensionFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                String subjectId = subject.getSubjectId();
                if (subjectId == null) {
                    subjectId = "";
                }
                g12.put("subject_id", subjectId);
            }
            hj.b logViewConfig4 = headerExtensionFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
                g11.put("has_resource", String.valueOf(subject.getHasResource()));
            }
        }
        return Unit.f74408a;
    }

    /* renamed from: K0 */
    public w getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        w c11 = w.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        x0();
    }

    public void initViewData() {
        Integer num;
        Subject subject = this.f56279a;
        Integer num2 = null;
        if (subject != null) {
            num = subject.getSeenStatus();
        } else {
            num = null;
        }
        S0(num);
        Subject subject2 = this.f56279a;
        if (subject2 != null) {
            num2 = subject2.getSeenStatus();
        }
        O0(num2);
    }

    public void receiveArguments() {
        Serializable serializable;
        Subject subject;
        String str;
        int i11;
        String str2;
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
        this.f56279a = subject;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("module_name");
        } else {
            str = null;
        }
        this.f56280b = str;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt("season");
        } else {
            i11 = 1;
        }
        this.f56281c = i11;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str2 = arguments4.getString(WebConstants.PAGE_FROM)) == null) {
            str2 = "subjectdetail";
        }
        this.f56283e = str2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str3 = arguments5.getString("ops");
        }
        this.f56282d = str3;
        if (this.f56281c <= 0) {
            this.f56281c = 1;
        }
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
