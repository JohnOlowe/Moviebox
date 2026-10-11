/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog$a;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.ui.view.ImmVideoItemView$e$a;
import com.transsion.postdetail.util.u;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a$a;
import com.transsnet.downloader.DownloadManagerApi;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoItemView$e
implements com.transsion.share.share.a {
    final /* synthetic */ View a;
    final /* synthetic */ ImmVideoItemView b;

    ImmVideoItemView$e(View view, ImmVideoItemView immVideoItemView) {
        this.a = view;
        this.b = immVideoItemView;
    }

    public void a(String object, PostType object2) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "id");
        object = new PostConfirmDialog();
        Object object3 = this.b;
        object2 = new ImmVideoItemView$e$a((ImmVideoItemView)object3);
        ((PostConfirmDialog)object).r0((PostConfirmDialog$a)object2);
        object2 = ImmVideoItemView.access$getFragment$p(this.b);
        if (object2 != null && (bl2 = ((Fragment)object2).isAdded()) == (bl = true) && (object2 = ImmVideoItemView.access$getFragment$p(this.b)) != null && (object2 = ((Fragment)object2).getChildFragmentManager()) != null) {
            Fragment fragment;
            ((FragmentManager)object2).g0();
            bl = ((Fragment)object).isAdded();
            if (!bl && (fragment = ((FragmentManager)object2).k0((String)(object3 = "PostConfirmDialog"))) == null) {
                ((BaseDialog)object).show((FragmentManager)object2, (String)object3);
            }
        }
    }

    public void b(String string2) {
        ImmVideoItemView.access$finishAfterReport(this.b, string2);
    }

    public void c(String string2, String string3, String string4, String string5) {
        boolean bl;
        Object object;
        Object object2;
        ImmVideoItemView$e immVideoItemView$e = this;
        Object object3 = string2;
        Intrinsics.h(string2, "url");
        object3 = string3;
        Intrinsics.h(string3, "fileName");
        object3 = string4;
        Intrinsics.h(string4, "fileSize");
        object3 = string5;
        Intrinsics.h(string5, "fileImage");
        Object object4 = c.a;
        object3 = this.a;
        int n8 = ((View)object3).getId();
        long l8 = 500L;
        boolean n9 = ((c)object4).a(n8, l8);
        if (n9) {
            return;
        }
        object4 = ImmVideoItemView.access$getData$p(this.b);
        n8 = 0;
        object3 = null;
        if (object4 != null && (object4 = ((PostSubjectItem)object4).getMedia()) != null) {
            object4 = ((Media)object4).getVideo();
        } else {
            boolean bl2 = false;
            object4 = null;
        }
        object4 = u.a((List)object4);
        Object object5 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        object5 = object5 != null ? ((PostSubjectItem)object5).getTitle() : null;
        boolean bl3 = TextUtils.isEmpty((CharSequence)object5);
        if (bl3) {
            object5 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
            object5 = object5 != null ? ((PostSubjectItem)object5).getContent() : null;
        }
        Object object6 = object5;
        object5 = "";
        Object object7 = object4 != null && (object2 = ((Video)object4).getUrl()) != null ? object2 : object5;
        Object object8 = object4 != null && (object2 = ((Video)object4).getUrl()) != null ? object2 : object5;
        object2 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        Object object9 = object2 != null && (object2 = ((PostSubjectItem)object2).getMedia()) != null && (object2 = ((Media)object2).getCover()) != null && (object2 = ((Cover)object2).getUrl()) != null ? object2 : object5;
        if (object4 != null && (object4 = ((Video)object4).getSize()) != null) {
            int n10 = (Integer)object4;
            long l9 = n10;
            object = object4 = Long.valueOf(l9);
        } else {
            object = null;
        }
        object4 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        Object object10 = object4 != null ? (object4 = ((PostSubjectItem)object4).getPostId()) : null;
        object4 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        Object object11 = object4 != null ? (object4 = ((PostSubjectItem)object4).getPostId()) : null;
        object2 = object4;
        char c9 = (char)-1;
        DownloadManagerApi downloadManagerApi = null;
        Object object12 = null;
        String string6 = null;
        long l10 = 0L;
        int n11 = 0;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        long l16 = 0L;
        int n12 = -134217792;
        int n13 = -1;
        object4 = new DownloadBean((String)object7, (String)object8, (String)object6, (String)object9, (Long)object, (String)object11, null, null, null, null, l10, 0, 0, 0, l11, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String)object10, null, null, null, l13, 0, 0, null, null, l14, null, null, l15, 0, l16, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n12, n13, c9, null);
        object2 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        if (object2 != null && (object2 = ((PostSubjectItem)object2).getMedia()) != null && (object2 = ((Media)object2).getCover()) != null) {
            object2 = ((Cover)object2).getThumbnail();
        } else {
            bl3 = false;
            object2 = null;
        }
        ((DownloadBean)object4).setThumbnail((String)object2);
        object2 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        if (object2 != null && (bl3 = ((PostSubjectItem)object2).getBuiltIn()) == (bl = true)) {
            object3 = immVideoItemView$e.b;
            ImmVideoItemView.access$saveBuiltInVideo((ImmVideoItemView)object3, (DownloadBean)object4);
        } else {
            downloadManagerApi = DownloadManagerApi.j.a();
            object2 = immVideoItemView$e.b.getContext();
            object7 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
            Intrinsics.f(object2, (String)object7);
            object12 = object2;
            object12 = (FragmentActivity)object2;
            object2 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
            if (object2 != null) {
                object3 = ((PostSubjectItem)object2).getOps();
            }
            Object object13 = object3;
            object3 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
            Object object14 = object3 != null && (object3 = ((PostSubjectItem)object3).getSubject()) != null && (object3 = ((Subject)object3).getResourceDetector()) != null && (object3 = ((ResourceDetectors)object3).getResourceLink()) != null ? object3 : object5;
            n11 = 96;
            string6 = "postdetail_video";
            DownloadManagerApi.P(downloadManagerApi, (FragmentActivity)object12, (DownloadBean)object4, string6, (String)object13, (String)object14, null, null, n11, null);
        }
        object4 = com.transsion.postdetail.helper.a.a;
        object3 = ImmVideoItemView.access$getData$p(immVideoItemView$e.b);
        object5 = ImmVideoItemView.access$getPageFrom$p(immVideoItemView$e.b);
        ((a)object4).i((PostSubjectItem)object3, "postdetail_video", (String)object5);
    }

    public void d(String string2) {
        Intrinsics.h(string2, "id");
    }

    public void e(String string2) {
        a$a.c(this, string2);
    }
}

