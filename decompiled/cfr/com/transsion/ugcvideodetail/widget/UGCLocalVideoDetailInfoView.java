/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import qv.n;
import sv.r;
import sv.s;
import uh.b;
import uh.b$a;

public final class UGCLocalVideoDetailInfoView
extends ConstraintLayout {
    private final String a;
    private final n b;
    private DownloadBean c;
    private String d;
    private UGCVideoDetailBaseFragment e;

    public UGCLocalVideoDetailInfoView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCLocalVideoDetailInfoView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCLocalVideoDetailInfoView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = "ResPostDetailInfoView";
        int n9 = R$layout.layout_ugc_local_video_detail_info;
        View.inflate((Context)object, n9, this);
        object = n.a(this);
        Intrinsics.g(object, "bind(...)");
        this.b = object;
        this.j();
    }

    public static /* synthetic */ void h(UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView, View view) {
        UGCLocalVideoDetailInfoView.l(uGCLocalVideoDetailInfoView, view);
    }

    public static /* synthetic */ void i(UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView, View view) {
        UGCLocalVideoDetailInfoView.k(uGCLocalVideoDetailInfoView, view);
    }

    private final void j() {
        AppCompatTextView appCompatTextView = this.b.h;
        View.OnClickListener onClickListener = new r(this);
        appCompatTextView.setOnClickListener(onClickListener);
        appCompatTextView = this.b.i;
        onClickListener = new s(this);
        appCompatTextView.setOnClickListener(onClickListener);
    }

    private static final void k(UGCLocalVideoDetailInfoView object, View object2) {
        Object object3;
        Object object4;
        object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        Object object5 = ((UGCLocalVideoDetailInfoView)object).d;
        boolean bl = false;
        object2 = null;
        if (object5 != null) {
            object4 = h.a;
            DownloadBean downloadBean = ((UGCLocalVideoDetailInfoView)object).c;
            object3 = ((UGCLocalVideoDetailInfoView)object).e;
            Object object6 = object3 != null ? (object3 = ((UGCVideoDetailBaseFragment)object3).C0()) : null;
            object3 = ((UGCLocalVideoDetailInfoView)object).e;
            Object object7 = object3 != null ? (object3 = ((UGCVideoDetailBaseFragment)object3).A0()) : null;
            object3 = ((UGCLocalVideoDetailInfoView)object).e;
            Object object8 = object3 != null ? (object3 = ((UGCVideoDetailBaseFragment)object3).z0()) : null;
            object3 = "details";
            ((h)object4).e((String)object5, (String)object3, downloadBean, (String)object6, (String)object7, (String)object8);
        }
        object4 = TheRouter.c("/ugc_video/detail");
        object5 = ((UGCLocalVideoDetailInfoView)object).c;
        object5 = object5 != null ? ((DownloadBean)object5).getUgcVideoId() : null;
        object3 = "id";
        object4 = ((Navigator)object4).K((String)object3, (String)object5);
        object5 = ((UGCLocalVideoDetailInfoView)object).c;
        object5 = object5 != null ? ((DownloadBean)object5).getUgcVideoCollectionId() : null;
        object3 = "collection_id";
        object4 = ((Navigator)object4).K((String)object3, (String)object5);
        object5 = ((UGCLocalVideoDetailInfoView)object).c;
        object5 = object5 != null ? ((DownloadBean)object5).getOps() : null;
        object4 = ((Navigator)object4).K("ops", (String)object5);
        object3 = ((UGCLocalVideoDetailInfoView)object).d;
        object4 = ((Navigator)object4).K("page_from", (String)object3);
        object5 = ((UGCLocalVideoDetailInfoView)object).c;
        object5 = object5 != null ? ((DownloadBean)object5).getUgcVideoId() : null;
        object3 = "parent_video_id";
        object4 = ((Navigator)object4).K((String)object3, (String)object5);
        object5 = ((UGCLocalVideoDetailInfoView)object).e;
        object5 = object5 != null ? ((UGCVideoDetailBaseFragment)object5).C0() : null;
        object4 = ((Navigator)object4).K("parent_track_id", (String)object5);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object4, (Context)object, null, 2, null);
    }

    private static final void l(UGCLocalVideoDetailInfoView object, View object2) {
        object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.no_network_toast;
            ((b$a)object).d(n9);
            return;
        }
        String string2 = ((UGCLocalVideoDetailInfoView)object).d;
        if (string2 != null) {
            h h9 = h.a;
            DownloadBean downloadBean = ((UGCLocalVideoDetailInfoView)object).c;
            object2 = ((UGCLocalVideoDetailInfoView)object).e;
            String string3 = null;
            Object object3 = object2 != null ? (object2 = ((UGCVideoDetailBaseFragment)object2).C0()) : null;
            object2 = ((UGCLocalVideoDetailInfoView)object).e;
            Object object4 = object2 != null ? (object2 = ((UGCVideoDetailBaseFragment)object2).A0()) : null;
            object2 = ((UGCLocalVideoDetailInfoView)object).e;
            Object object5 = object2 != null ? (object2 = ((UGCVideoDetailBaseFragment)object2).z0()) : null;
            string3 = "download";
            h9.e(string2, string3, downloadBean, (String)object3, (String)object4, (String)object5);
        }
        super.m();
    }

    private final void m() {
        Context context;
        UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView = this;
        Object object = this.getContext();
        boolean bl = object instanceof FragmentActivity;
        String string2 = null;
        if (bl) {
            object = (FragmentActivity)object;
            context = object;
        } else {
            context = null;
        }
        object = uGCLocalVideoDetailInfoView.c;
        if (object == null) {
            return;
        }
        if (context != null && !(bl = ((Activity)context).isFinishing()) && !(bl = ((Activity)context).isDestroyed())) {
            DownloadManagerApi$a downloadManagerApi$a = DownloadManagerApi.j;
            DownloadManagerApi downloadManagerApi = downloadManagerApi$a.a();
            String string3 = ((DownloadBean)object).getUgcVideoCollectionId();
            String string4 = ((DownloadBean)object).getUgcVideoId();
            String string5 = ((DownloadBean)object).getUgcVideoCollectionName();
            String string6 = ((DownloadBean)object).getUgcVideoType();
            String string7 = uGCLocalVideoDetailInfoView.d;
            String string8 = ((DownloadBean)object).getOps();
            String string9 = ((DownloadBean)object).getSubjectId();
            object = uGCLocalVideoDetailInfoView.e;
            Object object2 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).C0()) : null;
            object = uGCLocalVideoDetailInfoView.e;
            Object object3 = object != null ? (object = ((UGCVideoDetailBaseFragment)object).A0()) : null;
            object = uGCLocalVideoDetailInfoView.e;
            if (object != null) {
                string2 = ((UGCVideoDetailBaseFragment)object).z0();
            }
            int n8 = 6144;
            DownloadManagerApi.g0(downloadManagerApi, (FragmentActivity)context, string3, string4, string5, string6, string7, string8, string9, (String)object2, (String)object3, string2, false, null, n8, null);
        }
    }

    public final void setData(DownloadBean object) {
        Intrinsics.h(object, "video");
        this.c = object;
        Object object2 = this.b.j;
        Object object3 = ((DownloadBean)object).getUgcVideoName();
        if (object3 == null) {
            object3 = ((DownloadBean)object).getName();
        }
        ((TextView)object2).setText((CharSequence)object3);
        boolean bl = ((DownloadBean)object).isInnerRes();
        if (!bl) {
            object2 = this.b.d;
            Intrinsics.g(object2, "groupDetails");
            jg.c.g((View)object2);
            object2 = this.b.e;
            object3 = "groupDownload";
            Intrinsics.g(object2, (String)object3);
            jg.c.g((View)object2);
        }
        if ((object = ((DownloadBean)object).getCover()) != null) {
            object2 = f.a;
            object3 = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object3, string2);
            object = ((f$a)object2).m((Context)object3).g((String)object);
            object2 = this.b.f;
            object3 = "ivAvatar";
            Intrinsics.g(object2, (String)object3);
            ((f$b)object).d((ImageView)object2);
        }
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "pageName");
        this.d = string2;
    }

    public final void setParentFragment(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        Intrinsics.h(uGCVideoDetailBaseFragment, "fragment");
        this.e = uGCVideoDetailBaseFragment;
    }
}

