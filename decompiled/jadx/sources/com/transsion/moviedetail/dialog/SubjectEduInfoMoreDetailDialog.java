package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import cn.e;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import hj.b;
import java.io.Serializable;
import java.util.HashMap;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/transsion/moviedetail/dialog/SubjectEduInfoMoreDetailDialog;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lcn/e;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "s0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "subject", "r0", "Landroid/view/LayoutInflater;", "inflater", "p0", "(Landroid/view/LayoutInflater;)Lcn/e;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "c", "Ljava/lang/String;", "mSubjectId", "d", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectEduInfoMoreDetailDialog extends BaseBottomDialogFragment<e> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f55870d = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private Subject f55871b;

    /* renamed from: c  reason: collision with root package name */
    private String f55872c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(SubjectEduInfoMoreDetailDialog subjectEduInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectEduInfoMoreDetailDialog, false, 1, (Object) null);
    }

    private final void r0(Subject subject) {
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
            e eVar = (e) getMViewBinding();
            if (eVar != null && (infoExtendView = eVar.f50758c) != null) {
                c.g(infoExtendView);
                return;
            }
            return;
        }
        e eVar2 = (e) getMViewBinding();
        if (!(eVar2 == null || (infoExtendView3 = eVar2.f50758c) == null)) {
            infoExtendView3.showData(subject);
        }
        e eVar3 = (e) getMViewBinding();
        if (eVar3 != null && (infoExtendView2 = eVar3.f50758c) != null) {
            c.k(infoExtendView2);
        }
    }

    private final void s0(Subject subject) {
        long j11;
        e eVar;
        CustomTextViewGroup customTextViewGroup;
        e eVar2;
        CustomTextViewGroup customTextViewGroup2;
        e eVar3;
        CustomTextViewGroup customTextViewGroup3;
        e eVar4;
        CustomTextViewGroup customTextViewGroup4;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        this.f55871b = subject;
        e eVar5 = (e) getMViewBinding();
        if (!(eVar5 == null || (appCompatTextView = eVar5.f50766k) == null)) {
            appCompatTextView.setText(subject.getTitle());
        }
        r0(subject);
        int a11 = g.a(subject.getSubjectType());
        e eVar6 = (e) getMViewBinding();
        if (!(eVar6 == null || (appCompatImageView = eVar6.f50759d) == null)) {
            appCompatImageView.setImageResource(a11);
        }
        String category = subject.getCategory();
        if (!(category == null || (eVar4 = (e) getMViewBinding()) == null || (customTextViewGroup4 = eVar4.f50761f) == null)) {
            customTextViewGroup4.setText(category);
        }
        String genre = subject.getGenre();
        if (!(genre == null || (eVar3 = (e) getMViewBinding()) == null || (customTextViewGroup3 = eVar3.f50764i) == null)) {
            customTextViewGroup3.setText(genre);
        }
        String a12 = defpackage.a.a(this.f55871b);
        if (!(a12 == null || (eVar2 = (e) getMViewBinding()) == null || (customTextViewGroup2 = eVar2.f50763h) == null)) {
            customTextViewGroup2.setText(a12);
        }
        Context context = getContext();
        if (context != null) {
            int i11 = R$string.movie_detail_students;
            Long viewers = subject.getViewers();
            if (viewers != null) {
                j11 = viewers.longValue();
            } else {
                j11 = 0;
            }
            String string = context.getString(i11, new Object[]{Long.valueOf(j11)});
            if (string != null && (eVar = (e) getMViewBinding()) != null && (customTextViewGroup = eVar.f50767l) != null) {
                customTextViewGroup.setText(string);
            }
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        e eVar = (e) getMViewBinding();
        if (eVar != null && (appCompatImageView = eVar.f50762g) != null) {
            appCompatImageView.setOnClickListener(new dn.a(this));
        }
    }

    public void initViewData() {
        Serializable serializable;
        Subject subject;
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        HashMap g11;
        HashMap g12;
        Integer num;
        HashMap g13;
        String str2;
        Bundle arguments = getArguments();
        Boolean bool = null;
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
        this.f55871b = subject;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        this.f55872c = str;
        b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g13 = logViewConfig2.g()) == null)) {
            Subject subject2 = this.f55871b;
            if (subject2 == null || (str2 = subject2.getSubjectId()) == null) {
                str2 = "";
            }
            g13.put("subject_id", str2);
        }
        b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            Subject subject3 = this.f55871b;
            if (subject3 != null) {
                num = subject3.getSubjectType();
            } else {
                num = null;
            }
            g12.put("subject_type", String.valueOf(num));
        }
        b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            Subject subject4 = this.f55871b;
            if (subject4 != null) {
                bool = subject4.getHasResource();
            }
            g11.put("has_resource", String.valueOf(bool));
        }
        Subject subject5 = this.f55871b;
        if (subject5 != null) {
            int a11 = g.a(subject5.getSubjectType());
            e eVar = (e) getMViewBinding();
            if (!(eVar == null || (appCompatImageView = eVar.f50759d) == null)) {
                appCompatImageView.setImageResource(a11);
            }
            e eVar2 = (e) getMViewBinding();
            if (!(eVar2 == null || (appCompatTextView = eVar2.f50766k) == null)) {
                appCompatTextView.setText(subject5.getTitle());
            }
            s0(subject5);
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

    /* renamed from: p0 */
    public e getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        e c11 = e.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
