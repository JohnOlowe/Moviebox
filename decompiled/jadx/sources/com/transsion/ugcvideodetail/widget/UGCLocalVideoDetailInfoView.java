package com.transsion.ugcvideodetail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import bg.c;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import qv.n;
import sv.r;
import sv.s;
import uh.b;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00108\u0002XD¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0018\u0010)\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/transsion/ugcvideodetail/widget/UGCLocalVideoDetailInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "j", "()V", "m", "", "pageName", "setPageName", "(Ljava/lang/String;)V", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;", "fragment", "setParentFragment", "(Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;)V", "Lcom/transsion/baselib/db/download/DownloadBean;", "video", "setData", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "a", "Ljava/lang/String;", "TAG", "Lqv/n;", "b", "Lqv/n;", "viewBinding", "c", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "d", "e", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailBaseFragment;", "parentFragment", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCLocalVideoDetailInfoView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f68662a;

    /* renamed from: b  reason: collision with root package name */
    private final n f68663b;

    /* renamed from: c  reason: collision with root package name */
    private DownloadBean f68664c;

    /* renamed from: d  reason: collision with root package name */
    private String f68665d;

    /* renamed from: e  reason: collision with root package name */
    private UGCVideoDetailBaseFragment f68666e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCLocalVideoDetailInfoView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void j() {
        this.f68663b.f76886h.setOnClickListener(new r(this));
        this.f68663b.f76887i.setOnClickListener(new s(this));
    }

    /* access modifiers changed from: private */
    public static final void k(UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView, View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.no_network_toast);
            return;
        }
        String str9 = uGCLocalVideoDetailInfoView.f68665d;
        if (str9 != null) {
            h hVar = h.f68502a;
            DownloadBean downloadBean = uGCLocalVideoDetailInfoView.f68664c;
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment != null) {
                str6 = uGCVideoDetailBaseFragment.C0();
            } else {
                str6 = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment2 = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment2 != null) {
                str7 = uGCVideoDetailBaseFragment2.A0();
            } else {
                str7 = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment3 = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment3 != null) {
                str8 = uGCVideoDetailBaseFragment3.z0();
            } else {
                str8 = null;
            }
            hVar.e(str9, "details", downloadBean, str6, str7, str8);
        }
        Navigator c11 = TheRouter.c("/ugc_video/detail");
        DownloadBean downloadBean2 = uGCLocalVideoDetailInfoView.f68664c;
        if (downloadBean2 != null) {
            str = downloadBean2.getUgcVideoId();
        } else {
            str = null;
        }
        Navigator K = c11.K("id", str);
        DownloadBean downloadBean3 = uGCLocalVideoDetailInfoView.f68664c;
        if (downloadBean3 != null) {
            str2 = downloadBean3.getUgcVideoCollectionId();
        } else {
            str2 = null;
        }
        Navigator K2 = K.K("collection_id", str2);
        DownloadBean downloadBean4 = uGCLocalVideoDetailInfoView.f68664c;
        if (downloadBean4 != null) {
            str3 = downloadBean4.getOps();
        } else {
            str3 = null;
        }
        Navigator K3 = K2.K("ops", str3).K(WebConstants.PAGE_FROM, uGCLocalVideoDetailInfoView.f68665d);
        DownloadBean downloadBean5 = uGCLocalVideoDetailInfoView.f68664c;
        if (downloadBean5 != null) {
            str4 = downloadBean5.getUgcVideoId();
        } else {
            str4 = null;
        }
        Navigator K4 = K3.K("parent_video_id", str4);
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment4 = uGCLocalVideoDetailInfoView.f68666e;
        if (uGCVideoDetailBaseFragment4 != null) {
            str5 = uGCVideoDetailBaseFragment4.C0();
        } else {
            str5 = null;
        }
        Navigator.x(K4.K("parent_track_id", str5), uGCLocalVideoDetailInfoView.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void l(UGCLocalVideoDetailInfoView uGCLocalVideoDetailInfoView, View view) {
        String str;
        String str2;
        String str3;
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.no_network_toast);
            return;
        }
        String str4 = uGCLocalVideoDetailInfoView.f68665d;
        if (str4 != null) {
            h hVar = h.f68502a;
            DownloadBean downloadBean = uGCLocalVideoDetailInfoView.f68664c;
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment2 = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment2 != null) {
                str2 = uGCVideoDetailBaseFragment2.A0();
            } else {
                str2 = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment3 = uGCLocalVideoDetailInfoView.f68666e;
            if (uGCVideoDetailBaseFragment3 != null) {
                str3 = uGCVideoDetailBaseFragment3.z0();
            } else {
                str3 = null;
            }
            hVar.e(str4, "download", downloadBean, str, str2, str3);
        }
        uGCLocalVideoDetailInfoView.m();
    }

    private final void m() {
        FragmentActivity fragmentActivity;
        String str;
        String str2;
        Context context = getContext();
        String str3 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        DownloadBean downloadBean = this.f68664c;
        if (downloadBean != null && fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            String ugcVideoId = downloadBean.getUgcVideoId();
            String ugcVideoCollectionName = downloadBean.getUgcVideoCollectionName();
            String ugcVideoType = downloadBean.getUgcVideoType();
            String str4 = this.f68665d;
            String ops = downloadBean.getOps();
            String subjectId = downloadBean.getSubjectId();
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment = this.f68666e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment2 = this.f68666e;
            if (uGCVideoDetailBaseFragment2 != null) {
                str2 = uGCVideoDetailBaseFragment2.A0();
            } else {
                str2 = null;
            }
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment3 = this.f68666e;
            if (uGCVideoDetailBaseFragment3 != null) {
                str3 = uGCVideoDetailBaseFragment3.z0();
            }
            DownloadManagerApi.g0(a11, fragmentActivity, ugcVideoCollectionId, ugcVideoId, ugcVideoCollectionName, ugcVideoType, str4, ops, subjectId, str, str2, str3, false, (Function4) null, 6144, (Object) null);
        }
    }

    public final void setData(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "video");
        this.f68664c = downloadBean;
        AppCompatTextView appCompatTextView = this.f68663b.f76888j;
        String ugcVideoName = downloadBean.getUgcVideoName();
        if (ugcVideoName == null) {
            ugcVideoName = downloadBean.getName();
        }
        appCompatTextView.setText(ugcVideoName);
        if (!downloadBean.isInnerRes()) {
            Group group = this.f68663b.f76882d;
            Intrinsics.g(group, "groupDetails");
            jg.c.g(group);
            Group group2 = this.f68663b.f76883e;
            Intrinsics.g(group2, "groupDownload");
            jg.c.g(group2);
        }
        String cover = downloadBean.getCover();
        if (cover != null) {
            f.a aVar = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b g11 = aVar.m(context).g(cover);
            ShapeableImageView shapeableImageView = this.f68663b.f76884f;
            Intrinsics.g(shapeableImageView, "ivAvatar");
            g11.d(shapeableImageView);
        }
    }

    public final void setPageName(String str) {
        Intrinsics.h(str, "pageName");
        this.f68665d = str;
    }

    public final void setParentFragment(UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment) {
        Intrinsics.h(uGCVideoDetailBaseFragment, "fragment");
        this.f68666e = uGCVideoDetailBaseFragment;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCLocalVideoDetailInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCLocalVideoDetailInfoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f68662a = "ResPostDetailInfoView";
        View.inflate(context, R$layout.layout_ugc_local_video_detail_info, this);
        n a11 = n.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f68663b = a11;
        j();
    }
}
