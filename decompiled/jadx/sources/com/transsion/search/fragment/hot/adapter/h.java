package com.transsion.search.fragment.hot.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import bg.c;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.HotCover;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.fragment.hot.SearchHotFragment;
import com.transsion.search.widget.d;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import ej.f;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r6.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006#"}, d2 = {"Lcom/transsion/search/fragment/hot/adapter/h;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/search/bean/HotSubject;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "parentCategory", "", "parentIndex", "", "isTabLayout", "sugSource", "<init>", "(Ljava/lang/String;IZLjava/lang/String;)V", "Landroid/view/View;", "view", "subject", "position", "", "F1", "(Landroid/view/View;Lcom/transsion/search/bean/HotSubject;I)V", "E1", "()I", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/search/bean/HotSubject;)V", "F", "Ljava/lang/String;", "G", "I", "H", "Z", "J", "mIsLowDevice", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class h extends BaseQuickAdapter implements i {
    private final String F;
    private final int G;
    private final boolean H;
    private final String I;
    private final boolean J;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, int i11, boolean z10, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, z10, (i12 & 8) != 0 ? "mb_sug" : str2);
    }

    /* access modifiers changed from: private */
    public static final void D1(h hVar, HotSubject hotSubject, int i11, View view) {
        Intrinsics.e(view);
        hVar.F1(view, hotSubject, i11);
    }

    private final int E1() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return GravityCompat.END;
        }
        return GravityCompat.START;
    }

    private final void F1(View view, HotSubject hotSubject, int i11) {
        int i12;
        d.f61074a.o(hotSubject, i11, this.F, this.G, this.J, this.I);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
            if (KeyboardUtils.g((Activity) context)) {
                Context context2 = getContext();
                Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
                KeyboardUtils.d((Activity) context2);
            }
        }
        Integer subjectType = hotSubject.getSubjectType();
        int value = SubjectType.SHORT_TV.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context3 = getContext();
            Intrinsics.f(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context3, SearchHotFragment.PAGE_NAME, "", hotSubject.getOps(), "download_subject", false, (Subject) null, hotSubject.getSubjectId(), (Boolean) null, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, (Object) null);
            return;
        }
        Navigator c11 = TheRouter.c("/movie/detail");
        Integer subjectType2 = hotSubject.getSubjectType();
        if (subjectType2 != null) {
            i12 = subjectType2.intValue();
        } else {
            i12 = SubjectType.MOVIE.getValue();
        }
        Navigator.x(c11.F("subject_type", i12).K("id", hotSubject.getSubjectId()).K("ops", hotSubject.getOps()), view.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, HotSubject hotSubject) {
        boolean z10;
        List list;
        int i11;
        String str;
        String str2;
        Integer requireMemberType;
        String str3;
        int i12;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(hotSubject, WebConstants.FIELD_ITEM);
        int g02 = g0(hotSubject);
        if (hotSubject.isMusicType()) {
            View view = baseViewHolder.getView(R$id.search_hot_rank_item_image_linear);
            if (this.H) {
                i12 = 2;
            } else {
                i12 = 1;
            }
            float f11 = (float) i12;
            view.getLayoutParams().width = a0.a(80.0f * f11);
            view.getLayoutParams().height = a0.a(f11 * 45.0f);
            view.setLayoutParams(view.getLayoutParams());
            ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_title_text)).setMaxLines(1);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_vip_type);
        TextView textView = (TextView) baseViewHolder.getView(R$id.search_hot_rank_item_index_text);
        VipInfo vipInfo = hotSubject.getVipInfo();
        String str4 = "";
        if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
            imageView.setVisibility(8);
            textView.setVisibility(0);
            int i13 = R$drawable.bg_hot_subject_no4;
            if (g02 == 0) {
                i13 = R$drawable.bg_hot_subject_no1;
            } else if (g02 == 1) {
                i13 = R$drawable.bg_hot_subject_no2;
            } else if (g02 == 2) {
                i13 = R$drawable.bg_hot_subject_no3;
            }
            baseViewHolder.setText(R$id.search_hot_rank_item_index_text, (CharSequence) String.valueOf(g02 + 1));
            baseViewHolder.setBackgroundResource(R$id.search_hot_rank_item_index_text, i13);
        } else {
            imageView.setVisibility(0);
            textView.setVisibility(8);
            RequestManager with = Glide.with(getContext());
            VipInfo vipInfo2 = hotSubject.getVipInfo();
            if (vipInfo2 == null || (str3 = vipInfo2.getMemberIcon()) == null) {
                str3 = str4;
            }
            Intrinsics.e(((RequestBuilder) with.load(str3).placeholder(com.tn.lib.widget.R$drawable.icon_subject_premium)).into(imageView));
        }
        if (this.J) {
            baseViewHolder.setGone(R$id.search_hot_rank_item_image_linear, true);
        } else {
            f.b m11 = f.f61182a.m(getContext());
            HotCover cover = hotSubject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str4;
            }
            f.b g11 = m11.g(str);
            HotCover cover2 = hotSubject.getCover();
            if (cover2 == null || (str2 = cover2.getThumbnail()) == null) {
                str2 = str4;
            }
            g11.l(str2).m(a0.a(50.0f)).d((ImageView) baseViewHolder.getView(R$id.search_hot_rank_item_image));
        }
        baseViewHolder.setText(R$id.search_hot_rank_item_title_text, (CharSequence) hotSubject.getTitle());
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_title_text)).setGravity(E1());
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_subtitle_text)).setGravity(E1());
        baseViewHolder.itemView.setOnClickListener(new g(this, hotSubject, g02));
        int i14 = R$id.search_hot_rank_item_corner;
        String corner = hotSubject.getCorner();
        if (corner == null || corner.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        baseViewHolder.setGone(i14, z10);
        int i15 = R$id.search_hot_rank_item_corner;
        String corner2 = hotSubject.getCorner();
        if (corner2 == null) {
            corner2 = str4;
        }
        baseViewHolder.setText(i15, (CharSequence) corner2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ImageSpan a11 = com.transsion.search.f.a(getContext(), g.a(hotSubject.getSubjectType()));
        spannableStringBuilder.append("￼");
        spannableStringBuilder.setSpan(a11, 0, 1, 33);
        spannableStringBuilder.append("￼");
        spannableStringBuilder.setSpan(com.transsion.search.f.b(getContext()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        if (hotSubject.getImdbRatingValue() != null && !hotSubject.isMusicType()) {
            ImageSpan a12 = com.transsion.search.f.a(getContext(), R$drawable.ic_search_result_star);
            spannableStringBuilder.append("￼");
            spannableStringBuilder.setSpan(a12, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append(" ");
            spannableStringBuilder.append(hotSubject.getImdbRatingValue());
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(com.blankj.utilcode.util.h.a(R$color.yellow_60));
            String imdbRatingValue = hotSubject.getImdbRatingValue();
            if (imdbRatingValue != null) {
                i11 = imdbRatingValue.length();
            } else {
                i11 = 0;
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, spannableStringBuilder.length() - i11, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append("￼");
            spannableStringBuilder.setSpan(com.transsion.search.f.b(getContext()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        if (hotSubject.getReleaseDate() != null) {
            String releaseDate = hotSubject.getReleaseDate();
            if (releaseDate != null) {
                str4 = releaseDate;
            }
            if (str4.length() >= 4) {
                str4 = str4.substring(0, 4);
                Intrinsics.g(str4, "substring(...)");
            }
            spannableStringBuilder.append(str4);
            spannableStringBuilder.append("￼");
            spannableStringBuilder.setSpan(com.transsion.search.f.b(getContext()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        if (hotSubject.getCountryName() != null) {
            spannableStringBuilder.append(hotSubject.getCountryName());
            spannableStringBuilder.append("￼");
            spannableStringBuilder.setSpan(com.transsion.search.f.b(getContext()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        if (hotSubject.getGenre() != null) {
            String genre = hotSubject.getGenre();
            if (genre == null || (list = StringsKt.S0(genre, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                list = CollectionsKt.l();
            }
            if (!list.isEmpty()) {
                spannableStringBuilder.append((CharSequence) list.get(0));
            }
        }
        ((TextView) baseViewHolder.getView(R$id.search_hot_rank_item_subtitle_text)).setText(spannableStringBuilder);
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return r6.h.a(this, baseQuickAdapter);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(String str, int i11, boolean z10, String str2) {
        super(R$layout.item_search_hot_rank_inner, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(str, "parentCategory");
        Intrinsics.h(str2, "sugSource");
        this.F = str;
        this.G = i11;
        this.H = z10;
        this.I = str2;
        this.J = ak.h.f50099a.a();
    }
}
