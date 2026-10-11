package com.transsion.usercenter.profile.see.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.profile.see.bean.ProfileSeeStaffItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;
import com.transsion.usercenter.profile.see.bean.ProfileSeeTimeItem;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import java.util.List;
import jn.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004\r\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/transsion/usercenter/profile/see/adapter/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Ln6/a;", "Lr6/i;", "<init>", "()V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "G", "a", "d", "b", "c", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<n6.a> implements i {
    public static final C0768a G = new C0768a((DefaultConstructorMarker) null);
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;

    /* renamed from: com.transsion.usercenter.profile.see.adapter.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0768a {
        public /* synthetic */ C0768a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0768a() {
        }
    }

    /* compiled from: source */
    public static final class b extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final int f69379e = a0.a(72.0f);

        /* renamed from: f  reason: collision with root package name */
        private final int f69380f = a0.a(98.0f);

        private final void A(BaseViewHolder baseViewHolder, ProfileSeeSubjectItem profileSeeSubjectItem) {
            jg.c.g((AppCompatTextView) baseViewHolder.getView(R$id.desTv));
            baseViewHolder.itemView.setOnClickListener(new b(profileSeeSubjectItem, this, baseViewHolder));
        }

        /* access modifiers changed from: private */
        public static final void B(ProfileSeeSubjectItem profileSeeSubjectItem, b bVar, BaseViewHolder baseViewHolder, View view) {
            int i11;
            if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
                Integer subjectType = profileSeeSubjectItem.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context k11 = bVar.k();
                    Intrinsics.f(k11, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    DownloadManagerApi.e0(a11, (FragmentActivity) k11, "movie_audio_archies", "", profileSeeSubjectItem.getOps(), "download_subject", false, profileSeeSubjectItem, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
                Navigator c11 = TheRouter.c("/movie/detail");
                Integer subjectType2 = profileSeeSubjectItem.getSubjectType();
                if (subjectType2 != null) {
                    i11 = subjectType2.intValue();
                } else {
                    i11 = SubjectType.MOVIE.getValue();
                }
                Navigator.x(c11.F("subject_type", i11).K("id", profileSeeSubjectItem.getSubjectId()).K("ops", profileSeeSubjectItem.getOps()), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
            }
        }

        private final void C(BaseViewHolder baseViewHolder, ProfileSeeSubjectItem profileSeeSubjectItem) {
            String str;
            boolean z10;
            String thumbnail;
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.coverIv);
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            Cover cover = profileSeeSubjectItem.getCover();
            String str2 = "";
            if (cover == null || (str = cover.getUrl()) == null) {
                str = str2;
            }
            f.b c11 = m11.g(str).m(this.f69379e).c(this.f69380f);
            Cover cover2 = profileSeeSubjectItem.getCover();
            if (!(cover2 == null || (thumbnail = cover2.getThumbnail()) == null)) {
                str2 = thumbnail;
            }
            c11.l(str2).d(imageView);
            baseViewHolder.setText(R$id.nameTv, (CharSequence) profileSeeSubjectItem.getTitle());
            baseViewHolder.setText(R$id.maskTv, (CharSequence) profileSeeSubjectItem.getCorner());
            View view = baseViewHolder.getView(R$id.maskTv);
            String corner = profileSeeSubjectItem.getCorner();
            int i11 = 0;
            if (corner == null || corner.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = 8;
            }
            view.setVisibility(i11);
            ((AppCompatTextView) baseViewHolder.getView(R$id.tagTv)).setText(e.f62268a.f(profileSeeSubjectItem));
            jg.c.g(baseViewHolder.getView(R$id.desTv));
        }

        public int l() {
            return 2;
        }

        public int m() {
            return R$layout.profile_item_see_content;
        }

        /* renamed from: z */
        public void b(BaseViewHolder baseViewHolder, n6.a aVar) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            ProfileSeeSubjectItem profileSeeSubjectItem = (ProfileSeeSubjectItem) aVar;
            C(baseViewHolder, profileSeeSubjectItem);
            A(baseViewHolder, profileSeeSubjectItem);
        }
    }

    /* compiled from: source */
    public static final class c extends BaseItemProvider {

        /* renamed from: e  reason: collision with root package name */
        private final int f69381e = a0.a(72.0f);

        /* renamed from: f  reason: collision with root package name */
        private final int f69382f = a0.a(98.0f);

        private final void A(BaseViewHolder baseViewHolder, ProfileSeeStaffItem profileSeeStaffItem) {
            ((ImageView) baseViewHolder.getView(R$id.jumpTv)).setImageResource(R$mipmap.ic_btn_arrow_transparent);
            baseViewHolder.itemView.setOnClickListener(new c(profileSeeStaffItem, baseViewHolder));
        }

        /* access modifiers changed from: private */
        public static final void B(ProfileSeeStaffItem profileSeeStaffItem, BaseViewHolder baseViewHolder, View view) {
            if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 1000)) {
                Navigator.x(TheRouter.c("/movie/staff").J("staff", profileSeeStaffItem), baseViewHolder.itemView.getContext(), (bg.c) null, 2, (Object) null);
            }
        }

        private final void C(BaseViewHolder baseViewHolder, ProfileSeeStaffItem profileSeeStaffItem) {
            boolean z10;
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.coverIv);
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            String avatarUrl = profileSeeStaffItem.getAvatarUrl();
            String str = "";
            if (avatarUrl == null) {
                avatarUrl = str;
            }
            m11.g(avatarUrl).i(com.transsion.usercenter.R$mipmap.profile_staff_default_avatar).m(this.f69381e).c(this.f69382f).d(imageView);
            baseViewHolder.setText(R$id.nameTv, (CharSequence) profileSeeStaffItem.getName());
            int i11 = 8;
            baseViewHolder.getView(R$id.maskTv).setVisibility(8);
            AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getView(R$id.tagTv);
            List<StaffType> staffTypes = profileSeeStaffItem.getStaffTypes();
            if (staffTypes != null) {
                for (StaffType staffType : staffTypes) {
                    if (str.length() > 0) {
                        str = str + " I ";
                    }
                    str = str + staffType.getName();
                }
            }
            appCompatTextView.setTextColor(k().getResources().getColor(R$color.white_60));
            appCompatTextView.setText(str);
            appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(com.transsion.usercenter.R$mipmap.profile_ic_staff, 0, 0, 0);
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getView(R$id.desTv);
            appCompatTextView2.setText(profileSeeStaffItem.getDescription());
            String description = profileSeeStaffItem.getDescription();
            if (description == null || description.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 0;
            }
            appCompatTextView2.setVisibility(i11);
        }

        public int l() {
            return 3;
        }

        public int m() {
            return R$layout.profile_item_see_content;
        }

        /* renamed from: z */
        public void b(BaseViewHolder baseViewHolder, n6.a aVar) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            ProfileSeeStaffItem profileSeeStaffItem = (ProfileSeeStaffItem) aVar;
            C(baseViewHolder, profileSeeStaffItem);
            A(baseViewHolder, profileSeeStaffItem);
        }
    }

    /* compiled from: source */
    public static final class d extends BaseItemProvider {
        public int l() {
            return 1;
        }

        public int m() {
            return R$layout.profile_item_see_time;
        }

        /* renamed from: y */
        public void b(BaseViewHolder baseViewHolder, n6.a aVar) {
            Intrinsics.h(baseViewHolder, "helper");
            Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
            ((TextView) baseViewHolder.getView(R$id.tv_time)).setText(((ProfileSeeTimeItem) aVar).getDate());
        }
    }

    public a() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new d());
        F1(new b());
        F1(new c());
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends n6.a> list, int i11) {
        Intrinsics.h(list, "data");
        return ((n6.a) list.get(i11)).getItemType();
    }

    public /* bridge */ /* synthetic */ r6.f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
