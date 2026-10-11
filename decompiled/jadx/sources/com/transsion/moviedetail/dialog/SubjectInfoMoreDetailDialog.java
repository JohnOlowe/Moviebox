package com.transsion.moviedetail.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import cn.p;
import com.blankj.utilcode.util.Utils;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.fragment.StarringFragment;
import com.transsion.moviedetail.view.CustomTextViewGroup;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import dn.b;
import ej.f;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/transsion/moviedetail/dialog/SubjectInfoMoreDetailDialog;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lcn/p;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "", "u0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "mMovieDetailBean", "v0", "", "releaseDate", "q0", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lcn/p;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "retryLoadData", "initListener", "", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "b", "Lcom/transsion/moviedetailapi/bean/Subject;", "c", "Ljava/lang/String;", "mSubjectId", "d", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectInfoMoreDetailDialog extends BaseBottomDialogFragment<p> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f55873d = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private Subject f55874b;

    /* renamed from: c  reason: collision with root package name */
    private String f55875c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final String q0(String str) {
        if (str.length() < 4) {
            return str;
        }
        String substring = str.substring(0, 4);
        Intrinsics.g(substring, "substring(...)");
        return substring;
    }

    /* access modifiers changed from: private */
    public static final void s0(SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog, View view) {
        Cover cover;
        float f11;
        Subject subject = subjectInfoMoreDetailDialog.f55874b;
        if (subject != null && (cover = subject.getCover()) != null) {
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "detail_info", "preview", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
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
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.a(context, 0, q11);
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(SubjectInfoMoreDetailDialog subjectInfoMoreDetailDialog, View view) {
        BaseBottomDialogFragment.m0(subjectInfoMoreDetailDialog, false, 1, (Object) null);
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
            p pVar = (p) getMViewBinding();
            if (pVar != null && (infoExtendView = pVar.f50851d) != null) {
                c.g(infoExtendView);
                return;
            }
            return;
        }
        p pVar2 = (p) getMViewBinding();
        if (!(pVar2 == null || (infoExtendView3 = pVar2.f50851d) == null)) {
            infoExtendView3.showData(subject);
        }
        p pVar3 = (p) getMViewBinding();
        if (pVar3 != null && (infoExtendView2 = pVar3.f50851d) != null) {
            c.k(infoExtendView2);
        }
    }

    private final void v0(Subject subject) {
        List<Staff> list;
        Integer subjectType;
        if (!(subject == null || (subjectType = subject.getSubjectType()) == null)) {
            int intValue = subjectType.intValue();
            int value = SubjectType.AUDIO.getValue();
            if (intValue <= SubjectType.MUSIC.getValue() && value <= intValue) {
                return;
            }
        }
        if (subject != null) {
            list = subject.getStaffList();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            p11.s(R$id.fl_starring, new StarringFragment());
            p11.j();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        ShapeableImageView shapeableImageView;
        p pVar = (p) getMViewBinding();
        if (!(pVar == null || (shapeableImageView = pVar.f50853f) == null)) {
            shapeableImageView.setOnClickListener(new b(this));
        }
        p pVar2 = (p) getMViewBinding();
        if (pVar2 != null && (appCompatImageView = pVar2.f50857j) != null) {
            appCompatImageView.setOnClickListener(new dn.c(this));
        }
    }

    public void initViewData() {
        Serializable serializable;
        Subject subject;
        String str;
        AppCompatTextView appCompatTextView;
        CustomTextViewGroup customTextViewGroup;
        p pVar;
        CustomTextViewGroup customTextViewGroup2;
        p pVar2;
        CustomTextViewGroup customTextViewGroup3;
        p pVar3;
        CustomTextViewGroup customTextViewGroup4;
        p pVar4;
        CustomTextViewGroup customTextViewGroup5;
        CustomTextViewGroup customTextViewGroup6;
        p pVar5;
        CustomTextViewGroup customTextViewGroup7;
        AppCompatTextView appCompatTextView2;
        AppCompatImageView appCompatImageView;
        int i11;
        View view;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        List S0;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        AppCompatImageView appCompatImageView2;
        ShapeableImageView shapeableImageView;
        String str2;
        String str3;
        Cover cover;
        Cover cover2;
        HashMap g11;
        Boolean bool;
        HashMap g12;
        Integer num;
        HashMap g13;
        String str4;
        Bundle arguments = getArguments();
        String str5 = null;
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
        this.f55874b = subject;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        this.f55875c = str;
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        String str6 = "";
        if (!(logViewConfig2 == null || (g13 = logViewConfig2.g()) == null)) {
            Subject subject2 = this.f55874b;
            if (subject2 == null || (str4 = subject2.getSubjectId()) == null) {
                str4 = str6;
            }
            g13.put("subject_id", str4);
        }
        hj.b logViewConfig3 = getLogViewConfig();
        if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
            Subject subject3 = this.f55874b;
            if (subject3 != null) {
                num = subject3.getSubjectType();
            } else {
                num = null;
            }
            g12.put("subject_type", String.valueOf(num));
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            Subject subject4 = this.f55874b;
            if (subject4 != null) {
                bool = subject4.getHasResource();
            } else {
                bool = null;
            }
            g11.put("has_resource", String.valueOf(bool));
        }
        p pVar6 = (p) getMViewBinding();
        if (!(pVar6 == null || (shapeableImageView = pVar6.f50853f) == null)) {
            f.a aVar = f.f61182a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            f.b m11 = aVar.m(requireContext);
            Subject subject5 = this.f55874b;
            if (subject5 == null || (cover2 = subject5.getCover()) == null || (str2 = cover2.getUrl()) == null) {
                str2 = str6;
            }
            f.b g14 = m11.g(str2);
            Subject subject6 = this.f55874b;
            if (subject6 == null || (cover = subject6.getCover()) == null || (str3 = cover.getThumbnail()) == null) {
                str3 = str6;
            }
            g14.l(str3).d(shapeableImageView);
        }
        Subject subject7 = this.f55874b;
        if (subject7 != null) {
            int a11 = g.a(subject7.getSubjectType());
            p pVar7 = (p) getMViewBinding();
            if (!(pVar7 == null || (appCompatImageView2 = pVar7.f50852e) == null)) {
                appCompatImageView2.setImageResource(a11);
            }
            p pVar8 = (p) getMViewBinding();
            if (!(pVar8 == null || (appCompatTextView7 = pVar8.f50860m) == null)) {
                appCompatTextView7.setText(subject7.getTitle());
            }
            Integer seNum = subject7.getSeNum();
            if (seNum != null) {
                int intValue = seNum.intValue();
                if (intValue > 1) {
                    Context context = getContext();
                    if (context != null) {
                        str5 = context.getString(R$string.movie_detail_seasons, new Object[]{Integer.valueOf(intValue)});
                    }
                    p pVar9 = (p) getMViewBinding();
                    if (!(pVar9 == null || (appCompatTextView6 = pVar9.f50863p) == null)) {
                        if (str5 != null) {
                            str6 = str5;
                        }
                        appCompatTextView6.setText(str6);
                    }
                } else {
                    String subtitles = subject7.getSubtitles();
                    if (subtitles == null || (S0 = StringsKt.S0(subtitles, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                        i11 = 0;
                    } else {
                        i11 = S0.size();
                    }
                    if (i11 > 10) {
                        p pVar10 = (p) getMViewBinding();
                        if (!(pVar10 == null || (appCompatTextView5 = pVar10.f50863p) == null)) {
                            appCompatTextView5.setText(Utils.a().getString(R$string.movie_detail_subtitles_count, new Object[]{"10+"}));
                        }
                    } else if (i11 > 1) {
                        p pVar11 = (p) getMViewBinding();
                        if (!(pVar11 == null || (appCompatTextView4 = pVar11.f50863p) == null)) {
                            appCompatTextView4.setText(Utils.a().getString(R$string.movie_detail_subtitles_count, new Object[]{String.valueOf(i11)}));
                        }
                    } else {
                        p pVar12 = (p) getMViewBinding();
                        if (!(pVar12 == null || (appCompatTextView3 = pVar12.f50863p) == null)) {
                            c.g(appCompatTextView3);
                        }
                        p pVar13 = (p) getMViewBinding();
                        if (!(pVar13 == null || (view = pVar13.f50866s) == null)) {
                            c.g(view);
                        }
                    }
                }
            }
            if (subject7.isMusicType()) {
                p pVar14 = (p) getMViewBinding();
                if (!(pVar14 == null || (appCompatImageView = pVar14.f50855h) == null)) {
                    c.g(appCompatImageView);
                }
                p pVar15 = (p) getMViewBinding();
                if (!(pVar15 == null || (appCompatTextView2 = pVar15.f50862o) == null)) {
                    c.g(appCompatTextView2);
                }
                String countryName = subject7.getCountryName();
                if (!(countryName == null || (pVar5 = (p) getMViewBinding()) == null || (customTextViewGroup7 = pVar5.f50858k) == null)) {
                    customTextViewGroup7.setText(countryName);
                }
                String genre = subject7.getGenre();
                if (genre != null) {
                    String obj = StringsKt.n1((String) StringsKt.S0(genre, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                    p pVar16 = (p) getMViewBinding();
                    if (!(pVar16 == null || (customTextViewGroup6 = pVar16.f50865r) == null)) {
                        customTextViewGroup6.setText(obj);
                    }
                }
                String releaseDate = subject7.getReleaseDate();
                if (!(releaseDate == null || (pVar4 = (p) getMViewBinding()) == null || (customTextViewGroup5 = pVar4.f50864q) == null)) {
                    customTextViewGroup5.setText(q0(releaseDate));
                }
            } else {
                String restrictLevel = subject7.getRestrictLevel();
                if (!(restrictLevel == null || (pVar3 = (p) getMViewBinding()) == null || (customTextViewGroup4 = pVar3.f50861n) == null)) {
                    customTextViewGroup4.setText(restrictLevel);
                }
                String releaseDate2 = subject7.getReleaseDate();
                if (!(releaseDate2 == null || (pVar2 = (p) getMViewBinding()) == null || (customTextViewGroup3 = pVar2.f50864q) == null)) {
                    customTextViewGroup3.setText(q0(releaseDate2));
                }
                String countryName2 = subject7.getCountryName();
                if (!(countryName2 == null || (pVar = (p) getMViewBinding()) == null || (customTextViewGroup2 = pVar.f50858k) == null)) {
                    customTextViewGroup2.setText(countryName2);
                }
                String genre2 = subject7.getGenre();
                if (genre2 != null) {
                    String obj2 = StringsKt.n1((String) StringsKt.S0(genre2, new String[]{","}, false, 0, 6, (Object) null).get(0)).toString();
                    p pVar17 = (p) getMViewBinding();
                    if (!(pVar17 == null || (customTextViewGroup = pVar17.f50865r) == null)) {
                        customTextViewGroup.setText(obj2);
                    }
                }
                p pVar18 = (p) getMViewBinding();
                if (!(pVar18 == null || (appCompatTextView = pVar18.f50862o) == null)) {
                    appCompatTextView.setText(subject7.getImdbRate());
                }
            }
            u0(this.f55874b);
            v0(this.f55874b);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("detail_info", false, 2, (DefaultConstructorMarker) null);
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
    public p getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p c11 = p.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
