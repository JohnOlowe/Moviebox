package com.transsion.search.widget;

import ak.t;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.CornerTextView;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.adapter.a;
import com.transsion.search.bean.AccurateSubject;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.Season;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ig.b;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oh.h;
import rq.m;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00101\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u00103\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u0010,R\u0014\u00105\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u0010,R\u0014\u00107\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b6\u0010,¨\u00068"}, d2 = {"Lcom/transsion/search/widget/AccurateSubjectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "k", "()V", "Landroid/text/SpannableStringBuilder;", "span", "i", "(Landroid/text/SpannableStringBuilder;)V", "Landroid/view/ViewGroup;", "root", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "j", "(Landroid/view/ViewGroup;Lcom/transsion/moviedetailapi/bean/Subject;)V", "position", "Lcom/transsion/search/bean/SearchSubject;", "Lcom/transsion/search/bean/Season;", "item", "l", "(ILcom/transsion/search/bean/SearchSubject;Lcom/transsion/search/bean/Season;)V", "Lcom/transsion/search/bean/AccurateSubject;", "accurateSubject", "setData", "(Lcom/transsion/search/bean/AccurateSubject;)V", "Lcom/transsion/search/adapter/a;", "a", "Lcom/transsion/search/adapter/a;", "seasonsAdapter", "Lrq/m;", "b", "Lrq/m;", "mViewBinding", "c", "I", "movieDesignW", "d", "movieDesignH", "e", "size48", "f", "screenW", "g", "size16", "h", "showMaxSeasonsSize", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AccurateSubjectView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f61060a;

    /* renamed from: b  reason: collision with root package name */
    private m f61061b;

    /* renamed from: c  reason: collision with root package name */
    private final int f61062c;

    /* renamed from: d  reason: collision with root package name */
    private final int f61063d;

    /* renamed from: e  reason: collision with root package name */
    private final int f61064e;

    /* renamed from: f  reason: collision with root package name */
    private final int f61065f;

    /* renamed from: g  reason: collision with root package name */
    private final int f61066g;

    /* renamed from: h  reason: collision with root package name */
    private final int f61067h;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AccurateSubjectView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void i(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append(" / ");
        }
    }

    private final void j(ViewGroup viewGroup, Subject subject) {
        String[] a11;
        if (viewGroup != null && subject != null && (a11 = u.a(subject.getGenre(), ",")) != null) {
            for (String text : a11) {
                View a12 = s6.a.a(this, R$layout.item_search_subject_tag);
                ((TextView) a12.findViewById(R$id.tagTV)).setText(text);
                viewGroup.addView(a12);
            }
        }
    }

    private final void k() {
        this.f61061b = m.a(View.inflate(getContext(), R$layout.item_search_values_accurate_layout, this));
        setClipChildren(false);
    }

    private final void l(int i11, SearchSubject searchSubject, Season season) {
        AccurateSubjectView accurateSubjectView;
        int i12;
        int i13;
        String str;
        String str2;
        String str3;
        String str4;
        Integer subjectType;
        Integer se2 = season.getSe();
        int i14 = 0;
        if (se2 != null) {
            i12 = se2.intValue();
            accurateSubjectView = this;
        } else {
            accurateSubjectView = this;
            i12 = 0;
        }
        if (i11 != accurateSubjectView.f61067h - 1) {
            i14 = i12;
        }
        Navigator c11 = TheRouter.c("/movie/detail");
        if (searchSubject == null || (subjectType = searchSubject.getSubjectType()) == null) {
            i13 = SubjectType.MOVIE.getValue();
        } else {
            i13 = subjectType.intValue();
        }
        Navigator F = c11.F("subject_type", i13);
        if (searchSubject != null) {
            str = searchSubject.getSubjectId();
        } else {
            str = null;
        }
        Navigator F2 = F.K("id", str).F("season", i14);
        if (searchSubject != null) {
            str2 = searchSubject.getOps();
        } else {
            str2 = null;
        }
        Navigator.x(F2.K("ops", str2), getContext(), (c) null, 2, (Object) null);
        SearchValuesFragment.a aVar = SearchValuesFragment.f60957j;
        if (searchSubject != null) {
            str3 = searchSubject.getSubjectId();
        } else {
            str3 = null;
        }
        if (searchSubject != null) {
            str4 = searchSubject.getOps();
        } else {
            str4 = null;
        }
        aVar.b("", str3, "", str4, i11, 4, aVar.a(), String.valueOf(season.getSe()));
    }

    /* access modifiers changed from: private */
    public static final void m(AccurateSubjectView accurateSubjectView, SearchSubject searchSubject, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Season season;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        a aVar = accurateSubjectView.f61060a;
        if (aVar != null) {
            season = (Season) aVar.getItem(i11);
        } else {
            season = null;
        }
        if (season != null) {
            accurateSubjectView.l(i11, searchSubject, season);
        }
    }

    public final void setData(AccurateSubject accurateSubject) {
        ShapeableImageView shapeableImageView;
        Cover cover;
        int i11;
        List list;
        LinearLayout linearLayout;
        boolean z10;
        String str;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        DownloadView downloadView;
        m mVar;
        DownloadView downloadView2;
        boolean z11;
        AppCompatTextView appCompatTextView;
        int i12;
        boolean z12;
        ImageSpan imageSpan;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        CornerTextView cornerTextView;
        Intrinsics.h(accurateSubject, "accurateSubject");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i13 = this.f61066g;
        boolean z13 = false;
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(-i13, 0, -i13, 0);
        SearchSubject subject = accurateSubject.getSubject();
        m mVar2 = this.f61061b;
        String str2 = null;
        if (mVar2 != null) {
            shapeableImageView = mVar2.f63164b;
        } else {
            shapeableImageView = null;
        }
        if (subject != null) {
            cover = subject.getCover();
        } else {
            cover = null;
        }
        if (cover != null) {
            String url = cover.getUrl();
            if (!(url == null || shapeableImageView == null)) {
                f.a aVar = f.f61182a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b g11 = aVar.m(context).g(url);
                String thumbnail = cover.getThumbnail();
                if (thumbnail == null) {
                    thumbnail = "";
                }
                g11.l(thumbnail).d(shapeableImageView);
            }
            m mVar3 = this.f61061b;
            if (!(mVar3 == null || (cornerTextView = mVar3.f63165c) == null)) {
                cornerTextView.setTextWithType(subject.getCorner(), subject.getSubjectType());
            }
            m mVar4 = this.f61061b;
            if (!(mVar4 == null || (appCompatTextView3 = mVar4.f63170h) == null)) {
                appCompatTextView3.setText(subject.getTitle());
            }
            m mVar5 = this.f61061b;
            if (!(mVar5 == null || (appCompatTextView2 = mVar5.f63171i) == null)) {
                appCompatTextView2.setText(subject.getImdbRate());
            }
            m mVar6 = this.f61061b;
            if (!(mVar6 == null || (appCompatTextView = mVar6.f63172j) == null)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append("  ");
                String releaseDate = subject.getReleaseDate();
                if (!(releaseDate == null || releaseDate.length() == 0)) {
                    Date l11 = c0.l(subject.getReleaseDate(), "yyyy-MM-dd");
                    Calendar instance = Calendar.getInstance();
                    instance.setTime(l11);
                    spannableStringBuilder.append(String.valueOf(instance.get(1)));
                }
                String countryName = subject.getCountryName();
                if (!(countryName == null || countryName.length() == 0)) {
                    i(spannableStringBuilder);
                    spannableStringBuilder.append(subject.getCountryName());
                }
                Integer durationSeconds = subject.getDurationSeconds();
                if (durationSeconds != null) {
                    i12 = durationSeconds.intValue();
                } else {
                    i12 = 0;
                }
                if (i12 > 0 && !subject.isEPType()) {
                    i(spannableStringBuilder);
                    spannableStringBuilder.append(j.b(subject.getDurationSeconds()));
                }
                List<Staff> staffList = subject.getStaffList();
                if (staffList != null) {
                    int i14 = 2;
                    for (Staff staff : staffList) {
                        if (i14 != 0) {
                            i14--;
                            i(spannableStringBuilder);
                            spannableStringBuilder.append(staff.getName());
                        }
                    }
                }
                String duration = subject.getDuration();
                if (duration == null || duration.length() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12 && !subject.isSeries()) {
                    i(spannableStringBuilder);
                    spannableStringBuilder.append(subject.getDuration());
                }
                int a11 = g.a(subject.getSubjectType());
                if (Build.VERSION.SDK_INT >= 29) {
                    imageSpan = new ImageSpan(appCompatTextView.getContext(), a11, 2);
                } else {
                    imageSpan = new ImageSpan(appCompatTextView.getContext(), a11, 1);
                }
                spannableStringBuilder.setSpan(imageSpan, 0, 1, 34);
                appCompatTextView.setText(spannableStringBuilder);
            }
            m mVar7 = this.f61061b;
            if (!(mVar7 == null || (downloadView = mVar7.f63167e) == null)) {
                Integer subjectType = subject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    jg.c.k(downloadView);
                }
                if (Intrinsics.c(subject.getHasResource(), Boolean.TRUE)) {
                    jg.c.k(downloadView);
                    if (t.f50110a.b()) {
                        downloadView.setShowPlayType();
                    } else {
                        List<ResourceDetectors> resourceDetectors = subject.getResourceDetectors();
                        if (!(resourceDetectors == null || resourceDetectors.isEmpty() || (mVar = this.f61061b) == null || (downloadView2 = mVar.f63167e) == null)) {
                            String subjectId = subject.getSubjectId();
                            String resourceId = resourceDetectors.get(0).getResourceId();
                            Integer type = resourceDetectors.get(0).getType();
                            if (type != null && type.intValue() == 1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            DownloadView.setShowType$default(downloadView2, subjectId, resourceId, Boolean.valueOf(z11), false, 0, 24, (Object) null);
                        }
                    }
                } else {
                    jg.c.h(downloadView);
                }
            }
        }
        List<Season> seasons = accurateSubject.getSeasons();
        if (seasons != null) {
            i11 = seasons.size();
        } else {
            i11 = 0;
        }
        List<Season> seasons2 = accurateSubject.getSeasons();
        if (seasons2 != null) {
            list = CollectionsKt.K0(seasons2, 6);
        } else {
            list = null;
        }
        m mVar8 = this.f61061b;
        if (mVar8 != null) {
            linearLayout = mVar8.f63169g;
        } else {
            linearLayout = null;
        }
        j(linearLayout, accurateSubject.getSubject());
        if (list == null || !(!list.isEmpty())) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || list.size() <= 1) {
            m mVar9 = this.f61061b;
            if (!(mVar9 == null || (recyclerView = mVar9.f63168f) == null)) {
                recyclerView.setVisibility(8);
            }
        } else {
            m mVar10 = this.f61061b;
            if (!(mVar10 == null || (recyclerView3 = mVar10.f63168f) == null)) {
                recyclerView3.setVisibility(0);
            }
            m mVar11 = this.f61061b;
            if (!(mVar11 == null || (recyclerView2 = mVar11.f63168f) == null)) {
                recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getContext(), 3));
                a aVar2 = new a(0, 1, (DefaultConstructorMarker) null);
                aVar2.w1(new a(this, subject));
                this.f61060a = aVar2;
                recyclerView2.setAdapter(aVar2);
                a aVar3 = this.f61060a;
                if (aVar3 != null) {
                    aVar3.n1(list);
                }
                a aVar4 = this.f61060a;
                if (aVar4 != null) {
                    if (i11 >= 7) {
                        z13 = true;
                    }
                    aVar4.C1(z13);
                }
                recyclerView2.addItemDecoration(new b(a0.a(4.0f), a0.a(4.0f), a0.a(8.0f), a0.a(8.0f)));
            }
        }
        SearchValuesFragment.a aVar5 = SearchValuesFragment.f60957j;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        if (subject != null) {
            str2 = subject.getOps();
        }
        aVar5.d("", str, "", str2, 0, 4);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AccurateSubjectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AccurateSubjectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f61062c = a0.a(104.0f);
        this.f61063d = a0.a(149.0f);
        this.f61064e = a0.a(48.0f);
        h hVar = h.f34729a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        this.f61065f = hVar.e(a11);
        this.f61066g = a0.a(16.0f);
        this.f61067h = 6;
        k();
    }
}
