package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import bg.c;
import cn.i;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import dn.d;
import dn.e;
import ej.f;
import hj.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/transsion/moviedetail/dialog/SubjectMusicInfoMoreDetailDialog;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lcn/i;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "", "u0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "movieDetailBean", "v0", "Lcom/transsion/moviedetailapi/bean/Staff;", "staff", "t0", "(Lcom/transsion/moviedetailapi/bean/Staff;)V", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lcn/i;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "c", "Ljava/lang/String;", "mSubjectId", "d", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectMusicInfoMoreDetailDialog extends BaseBottomDialogFragment<i> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f55876d = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private Subject f55877b;

    /* renamed from: c  reason: collision with root package name */
    private String f55878c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectMusicInfoMoreDetailDialog, false, 1, (Object) null);
    }

    private final void t0(Staff staff) {
        Navigator J = TheRouter.c("/movie/staff").J("staff", staff);
        Context context = getContext();
        if (context != null) {
            Navigator.x(J, context, (c) null, 2, (Object) null);
        }
    }

    private final void u0(Subject subject) {
        String str;
        InfoExtendView infoExtendView;
        InfoExtendView infoExtendView2;
        InfoExtendView infoExtendView3;
        if (subject != null) {
            str = subject.getDescription();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            i iVar = (i) getMViewBinding();
            if (iVar != null && (infoExtendView = iVar.f50795b) != null) {
                jg.c.g(infoExtendView);
                return;
            }
            return;
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (infoExtendView3 = iVar2.f50795b) == null)) {
            infoExtendView3.showData(subject);
        }
        i iVar3 = (i) getMViewBinding();
        if (iVar3 != null && (infoExtendView2 = iVar3.f50795b) != null) {
            jg.c.k(infoExtendView2);
        }
    }

    private final void v0(Subject subject) {
        int i11;
        int i12;
        String str;
        this.f55877b = subject;
        u0(subject);
        i iVar = (i) getMViewBinding();
        if (iVar != null) {
            iVar.f50800g.setText(subject.getTitle());
            g.a(subject.getSubjectType());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(" | ");
            if (!TextUtils.isEmpty(subject.getCountryName())) {
                spannableStringBuilder.append(subject.getCountryName());
            }
            if (!TextUtils.isEmpty(subject.getGenre())) {
                if (spannableStringBuilder.length() > 2) {
                    spannableStringBuilder.append(" | ");
                }
                spannableStringBuilder.append(subject.getGenre());
            }
            if (!TextUtils.isEmpty(subject.getReleaseDate())) {
                if (spannableStringBuilder.length() > 2) {
                    spannableStringBuilder.append(" | ");
                }
                String releaseDate = subject.getReleaseDate();
                if (releaseDate != null) {
                    str = StringsKt.y1(releaseDate, 4);
                } else {
                    str = null;
                }
                spannableStringBuilder.append(str);
            }
            Integer durationSeconds = subject.getDurationSeconds();
            if (durationSeconds != null) {
                i11 = durationSeconds.intValue();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                spannableStringBuilder.append(" | ");
                Integer durationSeconds2 = subject.getDurationSeconds();
                if (durationSeconds2 != null) {
                    i12 = durationSeconds2.intValue();
                } else {
                    i12 = 0;
                }
                spannableStringBuilder.append(TimeUtilKt.n(((long) i12) * 1000));
            }
            iVar.f50802i.setText(spannableStringBuilder);
            List<Staff> staffList = subject.getStaffList();
            if (staffList == null) {
                return;
            }
            if (!staffList.isEmpty()) {
                Staff staff = staffList.get(0);
                if (TextUtils.isEmpty(staff.getAvatarUrl())) {
                    iVar.f50796c.setVisibility(8);
                    iVar.f50798e.setVisibility(8);
                    return;
                }
                f.a aVar = f.f61182a;
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.g(requireActivity, "requireActivity(...)");
                f.b m11 = aVar.m(requireActivity);
                String avatarUrl = staff.getAvatarUrl();
                if (avatarUrl == null) {
                    avatarUrl = "";
                }
                f.b g11 = m11.g(avatarUrl);
                ShapeableImageView shapeableImageView = iVar.f50796c;
                Intrinsics.g(shapeableImageView, "ivAvatar");
                g11.d(shapeableImageView);
                iVar.f50796c.setOnClickListener(new e(this, staff));
                iVar.f50798e.setOnClickListener(new dn.f(this, staff));
                iVar.f50798e.setText(staff.getName());
                return;
            }
            iVar.f50796c.setVisibility(8);
            iVar.f50798e.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        subjectMusicInfoMoreDetailDialog.t0(staff);
    }

    /* access modifiers changed from: private */
    public static final void x0(SubjectMusicInfoMoreDetailDialog subjectMusicInfoMoreDetailDialog, Staff staff, View view) {
        subjectMusicInfoMoreDetailDialog.t0(staff);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (appCompatImageView = iVar.f50797d) != null) {
            appCompatImageView.setOnClickListener(new d(this));
        }
    }

    public void initViewData() {
        Serializable serializable;
        Subject subject;
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Drawable drawable;
        HashMap g11;
        Boolean bool;
        HashMap g12;
        Integer num;
        HashMap g13;
        String str2;
        Bundle arguments = getArguments();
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
        this.f55877b = subject;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        this.f55878c = str;
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g13 = logViewConfig2.g()) == null)) {
            Subject subject2 = this.f55877b;
            if (subject2 == null || (str2 = subject2.getSubjectId()) == null) {
                str2 = "";
            }
            g13.put("subject_id", str2);
        }
        b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            Subject subject3 = this.f55877b;
            if (subject3 != null) {
                num = subject3.getSubjectType();
            } else {
                num = null;
            }
            g12.put("subject_type", String.valueOf(num));
        }
        b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            Subject subject4 = this.f55877b;
            if (subject4 != null) {
                bool = subject4.getHasResource();
            } else {
                bool = null;
            }
            g11.put("has_resource", String.valueOf(bool));
        }
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (appCompatTextView2 = iVar.f50802i) == null)) {
            Context context = getContext();
            if (context != null) {
                drawable = g.a.b(context, R$drawable.ic_tag_music);
            } else {
                drawable = null;
            }
            appCompatTextView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        Subject subject5 = this.f55877b;
        if (subject5 != null) {
            g.a(subject5.getSubjectType());
            i iVar2 = (i) getMViewBinding();
            if (!(iVar2 == null || (appCompatTextView = iVar2.f50800g) == null)) {
                appCompatTextView.setText(subject5.getTitle());
            }
            v0(subject5);
        }
    }

    public b newLogViewConfig() {
        return new b("detail_info", false, 2, (DefaultConstructorMarker) null);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    /* renamed from: r0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
