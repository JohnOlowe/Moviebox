/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.profile.see.adapter.b;
import com.transsion.usercenter.profile.see.bean.ProfileSeeSubjectItem;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import ej.f$a;
import ej.f$b;
import jg.c;
import jn.e;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class a$b
extends BaseItemProvider {
    private final int e;
    private final int f;

    public a$b() {
        int n8;
        this.e = n8 = a0.a(72.0f);
        this.f = n8 = a0.a(98.0f);
    }

    private final void A(BaseViewHolder baseViewHolder, ProfileSeeSubjectItem profileSeeSubjectItem) {
        int n8 = R$id.desTv;
        c.g((AppCompatTextView)baseViewHolder.getView(n8));
        View view = baseViewHolder.itemView;
        b b9 = new b(profileSeeSubjectItem, this, baseViewHolder);
        view.setOnClickListener(b9);
    }

    private static final void B(ProfileSeeSubjectItem object, a$b object2, BaseViewHolder object3, View object4) {
        Object object5 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object4).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object5).a(n8, l8) ? 1 : 0)) == 0) {
            object4 = ((Subject)object).getSubjectType();
            object5 = SubjectType.SHORT_TV;
            int n9 = ((SubjectType)((Object)object5)).getValue();
            if (object4 != null && (n8 = ((Integer)object4).intValue()) == n9) {
                object5 = DownloadManagerApi.j.a();
                object2 = ((BaseItemProvider)object2).k();
                object3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                Intrinsics.f(object2, (String)object3);
                Object object6 = object2;
                object6 = (FragmentActivity)object2;
                String string2 = ((Subject)object).getOps();
                int n10 = 384;
                String string3 = "movie_audio_archies";
                String string4 = "";
                String string5 = "download_subject";
                DownloadManagerApi.e0((DownloadManagerApi)object5, (FragmentActivity)object6, string3, string4, string2, string5, false, (Subject)object, null, null, n10, null);
            } else {
                object2 = TheRouter.c("/movie/detail");
                object4 = ((Subject)object).getSubjectType();
                if (object4 != null) {
                    n8 = (Integer)object4;
                } else {
                    object4 = SubjectType.MOVIE;
                    n8 = ((SubjectType)((Object)object4)).getValue();
                }
                object2 = ((Navigator)object2).F("subject_type", n8);
                object5 = ((Subject)object).getSubjectId();
                object2 = ((Navigator)object2).K("id", (String)object5);
                object = ((Subject)object).getOps();
                object = ((Navigator)object2).K("ops", (String)object);
                object2 = ((RecyclerView$b0)object3).itemView.getContext();
                int n11 = 2;
                n8 = 0;
                object4 = null;
                Navigator.x((Navigator)object, (Context)object2, null, n11, null);
            }
        }
    }

    private final void C(BaseViewHolder baseViewHolder, ProfileSeeSubjectItem object) {
        int n8;
        int n9 = R$id.coverIv;
        View view = (ImageView)baseViewHolder.getView(n9);
        Object object2 = ej.f.a;
        Object object3 = view.getContext();
        Intrinsics.g(object3, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((Subject)object).getCover();
        Object object4 = "";
        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n10 = this.e;
        object2 = ((f$b)object2).m(n10);
        n10 = this.f;
        object2 = ((f$b)object2).c(n10);
        object3 = ((Subject)object).getCover();
        if (object3 != null && (object3 = ((Cover)object3).getThumbnail()) != null) {
            object4 = object3;
        }
        ((f$b)object2).l((String)object4).d((ImageView)view);
        n9 = R$id.nameTv;
        object2 = ((Subject)object).getTitle();
        baseViewHolder.setText(n9, (CharSequence)object2);
        n9 = R$id.maskTv;
        object2 = ((Subject)object).getCorner();
        baseViewHolder.setText(n9, (CharSequence)object2);
        n9 = R$id.maskTv;
        view = baseViewHolder.getView(n9);
        object2 = ((Subject)object).getCorner();
        n10 = 0;
        object3 = null;
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = 1;
        }
        if (n8 != 0) {
            n10 = 8;
        }
        view.setVisibility(n10);
        n9 = R$id.tagTv;
        view = (AppCompatTextView)baseViewHolder.getView(n9);
        object = jn.e.a.f((Subject)object);
        ((TextView)view).setText((CharSequence)object);
        int n11 = R$id.desTv;
        c.g(baseViewHolder.getView(n11));
    }

    public static /* synthetic */ void y(ProfileSeeSubjectItem profileSeeSubjectItem, a$b a$b, BaseViewHolder baseViewHolder, View view) {
        a$b.B(profileSeeSubjectItem, a$b, baseViewHolder, view);
    }

    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.profile_item_see_content;
    }

    public void z(BaseViewHolder baseViewHolder, a a9) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(a9, "item");
        a9 = (ProfileSeeSubjectItem)a9;
        this.C(baseViewHolder, (ProfileSeeSubjectItem)a9);
        this.A(baseViewHolder, (ProfileSeeSubjectItem)a9);
    }
}

