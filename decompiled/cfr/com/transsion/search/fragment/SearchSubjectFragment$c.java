/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import ak.k;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.SearchSubjectFragment;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$b;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import rq.i;

public final class SearchSubjectFragment$c
implements SearchSuggestFragment$b {
    final /* synthetic */ SearchSubjectFragment a;

    SearchSubjectFragment$c(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(SuggestEntity suggestEntity, int n8, String string2, String string3) {
        int n9;
        int n10;
        int n11;
        SearchSubjectFragment$c searchSubjectFragment$c = this;
        Object object = string2;
        Object object2 = string3;
        Intrinsics.h(string2, "keyWord");
        Intrinsics.h(string3, "mOps");
        Object object3 = (i)this.a.getMViewBinding();
        if (object3 != null && (object3 = ((i)object3).b) != null) {
            KeyboardUtils.e((View)object3);
        }
        object3 = null;
        if (suggestEntity == null) return;
        Object object4 = suggestEntity.getType();
        int n12 = 2;
        if (object4 != null && (n11 = ((Integer)object4).intValue()) == n12) {
            object = suggestEntity.getVerticalRank();
            if (object == null) return;
            if ((object = ((VerticalRank)object).getDeeplink()) == null) return;
            object3 = b.a;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append("&ops=");
            ((StringBuilder)object4).append((String)object2);
            object = Uri.parse(((StringBuilder)object4).toString());
            object = ((b)object3).g((Uri)object);
            if (object == null) return;
            k.o((Uri)object);
            return;
        }
        Object object5 = "";
        int n13 = 1;
        if (object4 != null && (n10 = ((Integer)object4).intValue()) == n13) {
            try {
                object = suggestEntity.getSubject();
                if (object != null) {
                    int n15;
                    object = ((Subject)object).getSubjectType();
                    object4 = SubjectType.SHORT_TV;
                    int n14 = ((SubjectType)((Object)object4)).getValue();
                    if (object != null && (n15 = ((Integer)object).intValue()) == n14) {
                        object = DownloadManagerApi.j;
                        object4 = ((DownloadManagerApi$a)object).a();
                        object = searchSubjectFragment$c.a;
                        object = ((Fragment)object).getContext();
                        object2 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
                        Intrinsics.f(object, (String)object2);
                        Object object7 = object;
                        object7 = (FragmentActivity)object;
                        object5 = "searchpage";
                        String string4 = "";
                        object = suggestEntity.getSubject();
                        if (object != null) {
                            object3 = ((Subject)object).getOps();
                        }
                        String string5 = "download_subject";
                        Subject subject = suggestEntity.getSubject();
                        int n16 = 384;
                        DownloadManagerApi.e0((DownloadManagerApi)object4, (FragmentActivity)object7, (String)object5, string4, (String)object3, string5, false, subject, null, null, n16, null);
                        return;
                    }
                }
                object = "/movie/detail";
                object = TheRouter.c((String)object);
                object4 = "subject_type";
                Object object6 = suggestEntity.getSubject();
                if (object6 != null && (object6 = ((Subject)object6).getSubjectType()) != null) {
                    n13 = (Integer)object6;
                } else {
                    object6 = SubjectType.MOVIE;
                    n13 = ((SubjectType)((Object)object6)).getValue();
                }
                object = ((Navigator)object).F((String)object4, n13);
                object4 = "id";
                object6 = suggestEntity.getSubject();
                if (object6 != null && (object6 = ((Subject)object6).getSubjectId()) != null) {
                    object5 = object6;
                }
                object = ((Navigator)object).K((String)object4, (String)object5);
                object4 = "ops";
                object = ((Navigator)object).K((String)object4, (String)object2);
                object2 = searchSubjectFragment$c.a;
                object2 = ((Fragment)object2).requireContext();
                Navigator.x((Navigator)object, (Context)object2, null, n12, null);
                return;
            }
            catch (Exception exception) {
                return;
            }
        }
        if (object4 != null && (n9 = ((Integer)object4).intValue()) == 0) {
            SearchSubjectFragment.n0(searchSubjectFragment$c.a, (String)object);
            SearchSubjectFragment.o0(searchSubjectFragment$c.a, n13 != 0);
            object = searchSubjectFragment$c.a;
            object2 = suggestEntity.getWord();
            if (object2 != null) {
                object5 = object2;
            }
            SearchSubjectFragment.p0((SearchSubjectFragment)object, (String)object5);
            object = searchSubjectFragment$c.a;
            object2 = "suggest";
            ((SearchSubjectFragment)object).E0((String)object2);
            return;
        }
        if (object4 == null) {
            return;
        }
        int n17 = (Integer)object4;
        if (n17 != (n9 = 3)) return;
        object = suggestEntity.getStaff();
        if (object == null) return;
        object2 = searchSubjectFragment$c.a;
        object4 = TheRouter.c("/movie/staff");
        object5 = "staff";
        object = ((Navigator)object4).J((String)object5, (Serializable)object);
        object2 = ((Fragment)object2).requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, n12, null);
    }
}

