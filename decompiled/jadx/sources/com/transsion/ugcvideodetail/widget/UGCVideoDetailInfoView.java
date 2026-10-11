package com.transsion.ugcvideodetail.widget;

import ak.o;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.j;
import com.transsion.push.PushConstants;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.a;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.adapter.i;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import ov.d;
import qv.p;
import sv.b0;
import sv.d0;
import sv.e0;
import sv.f0;
import sv.g0;
import sv.h0;
import sv.i0;
import sv.j0;
import sv.k0;
import sv.l0;
import sv.m0;
import sv.n0;
import sv.o0;
import sv.p0;
import sv.z;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b0\u0010\u0014J\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eJ\r\u00102\u001a\u00020\u0018¢\u0006\u0004\b2\u00103R\u0014\u00106\u001a\u00020,8\u0002XD¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u00105R\u001b\u0010K\u001a\u00020F8BX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010P\u001a\u0004\u0018\u00010L8BX\u0002¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/transsion/ugcvideodetail/widget/UGCVideoDetailInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "L", "()V", "O", "y", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "video", "setupHashTags", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "S", "R", "U", "", "isLiked", "b0", "(Z)V", "c0", "isFavorited", "Z", "a0", "show", "Y", "isSubscribed", "d0", "T", "Q", "V", "W", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailFragment;", "fragment", "setParentFragment", "(Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailFragment;)V", "", "pageName", "setPageName", "(Ljava/lang/String;)V", "setData", "removeAutoPlay", "isAutoPlayShowing", "()Z", "a", "Ljava/lang/String;", "TAG", "Lqv/p;", "b", "Lqv/p;", "viewBinding", "c", "Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailFragment;", "parentFragment", "Lcom/transsion/share/share/ShareDialogFragment;", "d", "Lcom/transsion/share/share/ShareDialogFragment;", "shareDialog", "e", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ugcVideo", "f", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "g", "Lkotlin/Lazy;", "getViewModel", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "viewModel", "Lcom/transsnet/loginapi/ILoginApi;", "h", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCVideoDetailInfoView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f68671a;

    /* renamed from: b  reason: collision with root package name */
    private final p f68672b;

    /* renamed from: c  reason: collision with root package name */
    private UGCVideoDetailFragment f68673c;

    /* renamed from: d  reason: collision with root package name */
    private ShareDialogFragment f68674d;

    /* renamed from: e  reason: collision with root package name */
    private UGCVideo f68675e;

    /* renamed from: f  reason: collision with root package name */
    private String f68676f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f68677g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f68678h;

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68679a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68679a = function1;
        }

        public final Function a() {
            return this.f68679a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f68679a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailInfoView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void A(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "more_details", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        uGCVideoDetailInfoView.W();
    }

    /* access modifiers changed from: private */
    public static final void B(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, "like", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.S();
        }
    }

    /* access modifiers changed from: private */
    public static final void C(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, "favorite", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.R();
        }
    }

    /* access modifiers changed from: private */
    public static final void D(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, PushConstants.TOPIC_SUBSCRIBE, uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.U();
        }
    }

    /* access modifiers changed from: private */
    public static final void E(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, "share", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.T();
        }
    }

    /* access modifiers changed from: private */
    public static final void F(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, "download", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.Q();
        }
    }

    /* access modifiers changed from: private */
    public static final void G(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        if (!c.f52699a.a(view.getId(), 500)) {
            String str4 = uGCVideoDetailInfoView.f68676f;
            if (str4 != null) {
                h hVar = h.f68502a;
                UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
                if (uGCVideoDetailBaseFragment != null) {
                    str = uGCVideoDetailBaseFragment.C0();
                } else {
                    str = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str2 = uGCVideoDetailBaseFragment.A0();
                } else {
                    str2 = null;
                }
                if (uGCVideoDetailBaseFragment != null) {
                    str3 = uGCVideoDetailBaseFragment.z0();
                } else {
                    str3 = null;
                }
                h.b(hVar, str4, "download", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
            }
            uGCVideoDetailInfoView.Q();
        }
    }

    /* access modifiers changed from: private */
    public static final void H(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "user", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        uGCVideoDetailInfoView.V();
    }

    /* access modifiers changed from: private */
    public static final void I(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "user", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        uGCVideoDetailInfoView.V();
    }

    /* access modifiers changed from: private */
    public static final void J(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "autoplay_go", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        Navigator.x(TheRouter.c("/profile/setting"), uGCVideoDetailInfoView.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void K(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "autoplay_close", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        Group group = uGCVideoDetailInfoView.f68672b.f76902d;
        Intrinsics.g(group, "groupAutoplay");
        jg.c.g(group);
    }

    private final void L() {
        RecyclerView recyclerView = this.f68672b.f76910l;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new ig.c(dk.a.b(12), dk.a.b(8)));
        if (!com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false)) {
            Group group = this.f68672b.f76902d;
            Intrinsics.g(group, "groupAutoplay");
            jg.c.k(group);
        }
        LiveData R = getViewModel().R();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        R.j((FragmentActivity) context, new b(new f0(this)));
        O();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0077, code lost:
        if (r5 == null) goto L_0x0079;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit M(com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView r4, kotlin.Pair r5) {
        /*
            r0 = 0
            r4.Y(r0)
            if (r5 == 0) goto L_0x0079
            java.lang.Object r0 = r5.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4.d0(r0)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r4.f68675e
            if (r0 == 0) goto L_0x0026
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r0 = r0.getCreator()
            if (r0 == 0) goto L_0x0026
            java.lang.Object r1 = r5.getSecond()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r0.setHasSubscribe(r1)
        L_0x0026:
            java.lang.Object r0 = r5.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0035
            int r0 = com.transsion.baseui.R$string.ugc_video_detail_followed
            goto L_0x0037
        L_0x0035:
            int r0 = com.transsion.baseui.R$string.ugc_video_detail_unfollowed
        L_0x0037:
            com.transsion.baseui.util.m.c(r0)
            com.transsion.ugcvideodetail.api.bean.UGCVideo r0 = r4.f68675e
            if (r0 == 0) goto L_0x0076
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r0 = r0.getCreator()
            if (r0 == 0) goto L_0x0076
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto L_0x0076
            ov.d r1 = new ov.d
            java.lang.Object r5 = r5.getSecond()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r1.<init>(r0, r5)
            com.transsnet.flow.event.AppScopeVMlProvider r5 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r0 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r5 = r5.getApplicationScopeViewModel(r0)
            com.transsnet.flow.event.FlowEventBus r5 = (com.transsnet.flow.event.FlowEventBus) r5
            java.lang.Class<ov.d> r0 = ov.d.class
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            r2 = 0
            r5.postEvent(r0, r1, r2)
            kotlin.Unit r5 = kotlin.Unit.f74408a
            goto L_0x0077
        L_0x0076:
            r5 = 0
        L_0x0077:
            if (r5 != 0) goto L_0x0090
        L_0x0079:
            com.transsion.ugcvideodetail.api.bean.UGCVideo r5 = r4.f68675e
            if (r5 == 0) goto L_0x0090
            com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r5 = r5.getCreator()
            if (r5 == 0) goto L_0x0090
            java.lang.Boolean r5 = r5.getHasSubscribe()
            if (r5 == 0) goto L_0x0090
            boolean r5 = r5.booleanValue()
            r4.d0(r5)
        L_0x0090:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView.M(com.transsion.ugcvideodetail.widget.UGCVideoDetailInfoView, kotlin.Pair):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final ILoginApi N() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void O() {
        AppCompatActivity appCompatActivity;
        try {
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            AppCompatActivity appCompatActivity2 = appCompatActivity;
            if (appCompatActivity2 != null) {
                g0 g0Var = new g0(this);
                String name = d.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(appCompatActivity2, name, Lifecycle.State.CREATED, y0.c().d(), false, g0Var);
            }
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f68671a;
            String message = exc.getMessage();
            a.C0299a.k(aVar, str, "observeSubscribeEvent init error: " + message, exc, false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P(UGCVideoDetailInfoView uGCVideoDetailInfoView, d dVar) {
        String str;
        UGCVideoCreator creator;
        UGCVideoCreator creator2;
        Intrinsics.h(dVar, NotificationCompat.CATEGORY_EVENT);
        try {
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideo == null || (creator2 = uGCVideo.getCreator()) == null) {
                str = null;
            } else {
                str = creator2.getUid();
            }
            if (str != null && Intrinsics.c(str, dVar.a())) {
                uGCVideoDetailInfoView.d0(dVar.b());
                UGCVideo uGCVideo2 = uGCVideoDetailInfoView.f68675e;
                if (!(uGCVideo2 == null || (creator = uGCVideo2.getCreator()) == null)) {
                    creator.setHasSubscribe(Boolean.valueOf(dVar.b()));
                }
            }
        } catch (Exception e11) {
            Exception exc = e11;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = uGCVideoDetailInfoView.f68671a;
            String message = exc.getMessage();
            a.C0299a.k(aVar, str2, "observeSubscribeEvent error: " + message, exc, false, 8, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void Q() {
        FragmentActivity fragmentActivity;
        String str;
        String str2;
        String str3;
        String str4;
        Context context = getContext();
        String str5 = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null && fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            UGCVideoDetailFragment uGCVideoDetailFragment = this.f68673c;
            if (!(uGCVideoDetailFragment instanceof UGCVideoDetailBaseFragment)) {
                uGCVideoDetailFragment = null;
            }
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            if (belongToCollection != null) {
                str = belongToCollection.getCollectionId();
            } else {
                str = null;
            }
            String ugcVideoId = uGCVideo.getUgcVideoId();
            UGCVideoBelongToCollection belongToCollection2 = uGCVideo.getBelongToCollection();
            if (belongToCollection2 != null) {
                str2 = belongToCollection2.getCollectionName();
            } else {
                str2 = null;
            }
            String category = uGCVideo.getCategory();
            String str6 = this.f68676f;
            String ops = uGCVideo.getOps();
            String subjectId = uGCVideo.getSubjectId();
            if (uGCVideoDetailFragment != null) {
                str3 = uGCVideoDetailFragment.C0();
            } else {
                str3 = null;
            }
            if (uGCVideoDetailFragment != null) {
                str4 = uGCVideoDetailFragment.A0();
            } else {
                str4 = null;
            }
            if (uGCVideoDetailFragment != null) {
                str5 = uGCVideoDetailFragment.z0();
            }
            DownloadManagerApi.g0(a11, fragmentActivity, str, ugcVideoId, str2, category, str6, ops, subjectId, str3, str4, str5, false, (Function4) null, 4096, (Object) null);
        }
    }

    private final void R() {
        String ugcVideoId;
        boolean z10;
        int i11;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null && (ugcVideoId = uGCVideo.getUgcVideoId()) != null) {
            UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
            if (interactiveInfo != null) {
                z10 = Intrinsics.c(interactiveInfo.getHasFavorite(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            boolean z11 = !z10;
            if (!z10) {
                i11 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_added_to_list;
            } else {
                i11 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_removed_from_list;
            }
            com.transsion.baseui.util.m.c(i11);
            a0(z11);
            getViewModel().l0(ugcVideoId, z11);
        }
    }

    private final void S() {
        String ugcVideoId;
        boolean z10;
        int i11;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null && (ugcVideoId = uGCVideo.getUgcVideoId()) != null) {
            UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
            if (interactiveInfo != null) {
                z10 = Intrinsics.c(interactiveInfo.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            boolean z11 = !z10;
            if (!z10) {
                i11 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_liked;
            } else {
                i11 = com.transsion.ugcvideodetail.R$string.ugc_video_detail_like_removed;
            }
            com.transsion.baseui.util.m.c(i11);
            c0(z11);
            getViewModel().m0(ugcVideoId, z11);
        }
    }

    private final void T() {
        UGCVideoDetailFragment uGCVideoDetailFragment;
        FragmentManager childFragmentManager;
        ShareDialogFragment shareDialogFragment;
        UserInfo userInfo;
        String str;
        String str2;
        String str3;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        if (this.f68674d == null) {
            ILoginApi loginApi = getLoginApi();
            String str4 = null;
            if (loginApi != null) {
                userInfo = loginApi.i();
            } else {
                userInfo = null;
            }
            ShareDialogFragment.a aVar = ShareDialogFragment.f64753s;
            PostType postType = PostType.UGC_VIDEO;
            UGCVideo uGCVideo = this.f68675e;
            if (uGCVideo != null) {
                str = uGCVideo.getUgcVideoId();
            } else {
                str = null;
            }
            if (userInfo != null) {
                str2 = userInfo.getUserId();
            } else {
                str2 = null;
            }
            String value = ReportType.UFC_VIDEO.getValue();
            UGCVideo uGCVideo2 = this.f68675e;
            if (uGCVideo2 != null) {
                str3 = uGCVideo2.getTitle();
            } else {
                str3 = null;
            }
            UGCVideo uGCVideo3 = this.f68675e;
            if (uGCVideo3 != null) {
                str4 = uGCVideo3.getOps();
            }
            ShareDialogFragment b11 = ShareDialogFragment.a.b(aVar, postType, str, str2, value, str3, (String) null, false, false, false, "UGCVideoDetail", str4, (String) null, 2048, (Object) null);
            this.f68674d = b11;
            if (b11 != null) {
                b11.G0(new a());
            }
        }
        try {
            UGCVideoDetailFragment uGCVideoDetailFragment2 = this.f68673c;
            if (uGCVideoDetailFragment2 != null && uGCVideoDetailFragment2.isAdded() && (uGCVideoDetailFragment = this.f68673c) != null && (childFragmentManager = uGCVideoDetailFragment.getChildFragmentManager()) != null) {
                childFragmentManager.g0();
                ShareDialogFragment shareDialogFragment2 = this.f68674d;
                if (shareDialogFragment2 != null && shareDialogFragment2.isAdded()) {
                    return;
                }
                if (childFragmentManager.k0("share") == null && (shareDialogFragment = this.f68674d) != null) {
                    shareDialogFragment.show(childFragmentManager, "share");
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private final void U() {
        UGCVideoCreator creator;
        String uid;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return;
        }
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null && (creator = uGCVideo.getCreator()) != null && (uid = creator.getUid()) != null) {
            Y(true);
            getViewModel().n0(uid, !Intrinsics.c(creator.getHasSubscribe(), Boolean.TRUE));
        }
    }

    private final void V() {
        FragmentActivity fragmentActivity;
        UGCVideoCreator creator;
        String uid;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null && fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && (creator = uGCVideo.getCreator()) != null && (uid = creator.getUid()) != null) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", uid), getContext(), (bg.c) null, 2, (Object) null);
        }
    }

    private final void W() {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.f68673c;
        if (uGCVideoDetailFragment != null) {
            UGCVideoDialogInfoDialogFragment.f68303c.a().n0(uGCVideoDetailFragment, R$id.flBottomDialogContainer);
        }
    }

    /* access modifiers changed from: private */
    public static final void X(UGCVideo uGCVideo, UGCVideoDetailInfoView uGCVideoDetailInfoView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideoHashTag uGCVideoHashTag;
        String str;
        String str2;
        String str3;
        String str4;
        UGCVideoDetailInfoView uGCVideoDetailInfoView2 = uGCVideoDetailInfoView;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<UGCVideoHashTag> filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags != null) {
            uGCVideoHashTag = (UGCVideoHashTag) CollectionsKt.l0(filteredHashTags, i11);
        } else {
            uGCVideoHashTag = null;
        }
        UGCVideoDetailFragment uGCVideoDetailFragment = uGCVideoDetailInfoView2.f68673c;
        if (!(uGCVideoDetailFragment instanceof UGCVideoDetailBaseFragment)) {
            uGCVideoDetailFragment = null;
        }
        String str5 = uGCVideoDetailInfoView2.f68676f;
        if (str5 != null) {
            h hVar = h.f68502a;
            if (uGCVideoHashTag != null) {
                str = uGCVideoHashTag.getTag();
            } else {
                str = null;
            }
            if (uGCVideoDetailFragment != null) {
                str2 = uGCVideoDetailFragment.C0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailFragment != null) {
                str3 = uGCVideoDetailFragment.A0();
            } else {
                str3 = null;
            }
            if (uGCVideoDetailFragment != null) {
                str4 = uGCVideoDetailFragment.z0();
            } else {
                str4 = null;
            }
            h.b(hVar, str5, "hash_tag", uGCVideo, str, str2, str3, str4, (Boolean) null, (Integer) null, 384, (Object) null);
        }
        List<UGCVideoHashTag> filteredHashTags2 = uGCVideo.getFilteredHashTags();
        if (filteredHashTags2 != null) {
            new ArrayList(filteredHashTags2);
        } else {
            new ArrayList();
        }
        Navigator.x(TheRouter.c("/home/hashtag").I("titleHashTag", uGCVideoHashTag).K("UGCVideoId", uGCVideo.getUgcVideoId()), uGCVideoDetailInfoView.getContext(), (bg.c) null, 2, (Object) null);
    }

    private final void Y(boolean z10) {
        int i11;
        ProgressBar progressBar = this.f68672b.f76909k;
        if (z10) {
            i11 = 0;
        } else {
            i11 = 4;
        }
        progressBar.setVisibility(i11);
        BLTextView bLTextView = this.f68672b.f76918t;
        if (z10) {
            bLTextView.setText("");
            bLTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    private final void Z(boolean z10) {
        int i11;
        if (z10) {
            i11 = R$drawable.ugc_video_detail_ic_res_post_favorite_selected;
        } else {
            i11 = R$drawable.ugc_video_detail_ic_res_post_favorite;
        }
        this.f68672b.f76911m.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, androidx.core.content.b.getDrawable(getContext(), i11), (Drawable) null, (Drawable) null);
    }

    private final void a0(boolean z10) {
        int i11;
        int i12;
        String favoriteNum;
        Integer v11;
        Z(z10);
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null) {
            UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
            if (interactiveInfo == null || (favoriteNum = interactiveInfo.getFavoriteNum()) == null || (v11 = StringsKt.v(favoriteNum)) == null) {
                i11 = 0;
            } else {
                i11 = v11.intValue();
            }
            if (z10) {
                i12 = i11 + 1;
            } else {
                i12 = Math.max(0, i11 - 1);
            }
            this.f68672b.f76911m.setText(String.valueOf(i12));
            UGCVideoInteractiveInfo interactiveInfo2 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo2 != null) {
                interactiveInfo2.setFavoriteNum(String.valueOf(i12));
            }
            UGCVideoInteractiveInfo interactiveInfo3 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo3 != null) {
                interactiveInfo3.setHasFavorite(Boolean.valueOf(z10));
            }
        }
    }

    private final void b0(boolean z10) {
        int i11;
        if (z10) {
            i11 = R$drawable.ugc_video_detail_ic_res_post_like_selected;
        } else {
            i11 = R$drawable.ugc_video_detail_ic_res_post_like;
        }
        this.f68672b.f76919u.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, androidx.core.content.b.getDrawable(getContext(), i11), (Drawable) null, (Drawable) null);
    }

    private final void c0(boolean z10) {
        int i11;
        int i12;
        String likeNum;
        Integer v11;
        b0(z10);
        UGCVideo uGCVideo = this.f68675e;
        if (uGCVideo != null) {
            UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
            if (interactiveInfo == null || (likeNum = interactiveInfo.getLikeNum()) == null || (v11 = StringsKt.v(likeNum)) == null) {
                i11 = 0;
            } else {
                i11 = v11.intValue();
            }
            if (z10) {
                i12 = i11 + 1;
            } else {
                i12 = Math.max(0, i11 - 1);
            }
            this.f68672b.f76919u.setText(String.valueOf(i12));
            UGCVideoInteractiveInfo interactiveInfo2 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo2 != null) {
                interactiveInfo2.setLikeNum(String.valueOf(i12));
            }
            UGCVideoInteractiveInfo interactiveInfo3 = uGCVideo.getInteractiveInfo();
            if (interactiveInfo3 != null) {
                interactiveInfo3.setHasLike(Boolean.valueOf(z10));
            }
        }
    }

    private final void d0(boolean z10) {
        BLTextView bLTextView = this.f68672b.f76918t;
        if (z10) {
            bLTextView.setBackground(new DrawableCreator.Builder().setSolidColor(androidx.core.content.b.getColor(bLTextView.getContext(), R$color.white_10)).setCornersRadius((float) a0.a(4.0f)).build());
            bLTextView.setTextColor(androidx.core.content.b.getColor(bLTextView.getContext(), R$color.white));
            bLTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ugc_video_detail_ic_subscribed_hook, 0, 0, 0);
            bLTextView.setText(bLTextView.getContext().getString(com.transsion.baseui.R$string.str_Subscribed));
            return;
        }
        bLTextView.setBackground(new DrawableCreator.Builder().setSolidColor(androidx.core.content.b.getColor(bLTextView.getContext(), R$color.white)).setCornersRadius((float) a0.a(4.0f)).build());
        bLTextView.setTextColor(androidx.core.content.b.getColor(bLTextView.getContext(), R$color.gray_dark_00));
        bLTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ugc_video_detail_ic_subscribe_add, 0, 0, 0);
        bLTextView.setText(bLTextView.getContext().getString(com.transsion.baseui.R$string.str_Subscribe));
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailViewModel e0(UGCVideoDetailInfoView uGCVideoDetailInfoView) {
        Context context = uGCVideoDetailInfoView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (UGCVideoDetailViewModel) new v0((androidx.lifecycle.y0) (FragmentActivity) context).a(UGCVideoDetailViewModel.class);
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f68678h.getValue();
    }

    private final UGCVideoDetailViewModel getViewModel() {
        return (UGCVideoDetailViewModel) this.f68677g.getValue();
    }

    private final void setupHashTags(UGCVideo uGCVideo) {
        Collection filteredHashTags = uGCVideo.getFilteredHashTags();
        if (filteredHashTags == null || filteredHashTags.isEmpty()) {
            this.f68672b.f76910l.setVisibility(8);
            return;
        }
        this.f68672b.f76910l.setVisibility(0);
        List<UGCVideoHashTag> filteredHashTags2 = uGCVideo.getFilteredHashTags();
        Intrinsics.e(filteredHashTags2);
        i iVar = new i(filteredHashTags2, false, 2, (DefaultConstructorMarker) null);
        this.f68672b.f76910l.setAdapter(iVar);
        iVar.w1(new z(uGCVideo, this));
    }

    private final void y() {
        UGCVideoDetailFragment uGCVideoDetailFragment = this.f68673c;
        if (!(uGCVideoDetailFragment instanceof UGCVideoDetailBaseFragment)) {
            uGCVideoDetailFragment = null;
        }
        this.f68672b.f76914p.setOnClickListener(new j0(this, uGCVideoDetailFragment));
        this.f68672b.f76915q.setOnClickListener(new m0(this, uGCVideoDetailFragment));
        this.f68672b.f76919u.setOnClickListener(new n0(this, uGCVideoDetailFragment));
        this.f68672b.f76911m.setOnClickListener(new o0(this, uGCVideoDetailFragment));
        this.f68672b.f76918t.setOnClickListener(new p0(this, uGCVideoDetailFragment));
        this.f68672b.f76920v.setOnClickListener(new sv.a0(this, uGCVideoDetailFragment));
        this.f68672b.f76916r.setOnClickListener(new b0(this, uGCVideoDetailFragment));
        this.f68672b.f76917s.setOnClickListener(new sv.c0(this, uGCVideoDetailFragment));
        this.f68672b.f76907i.setOnClickListener(new d0(this, uGCVideoDetailFragment));
        this.f68672b.f76923y.setOnClickListener(new e0(this, uGCVideoDetailFragment));
        this.f68672b.f76912n.setOnClickListener(new k0(this, uGCVideoDetailFragment));
        this.f68672b.f76904f.setOnClickListener(new l0(this, uGCVideoDetailFragment));
    }

    /* access modifiers changed from: private */
    public static final void z(UGCVideoDetailInfoView uGCVideoDetailInfoView, UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment, View view) {
        String str;
        String str2;
        String str3;
        String str4 = uGCVideoDetailInfoView.f68676f;
        if (str4 != null) {
            h hVar = h.f68502a;
            UGCVideo uGCVideo = uGCVideoDetailInfoView.f68675e;
            if (uGCVideoDetailBaseFragment != null) {
                str = uGCVideoDetailBaseFragment.C0();
            } else {
                str = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.A0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.z0();
            } else {
                str3 = null;
            }
            h.b(hVar, str4, "more_details", uGCVideo, (String) null, str, str2, str3, (Boolean) null, (Integer) null, 392, (Object) null);
        }
        uGCVideoDetailInfoView.W();
    }

    public final boolean isAutoPlayShowing() {
        Group group = this.f68672b.f76902d;
        Intrinsics.g(group, "groupAutoplay");
        return jg.c.i(group);
    }

    public final void removeAutoPlay() {
        Group group = this.f68672b.f76902d;
        Intrinsics.g(group, "groupAutoplay");
        jg.c.g(group);
    }

    public final void setData(UGCVideo uGCVideo) {
        long j11;
        Intrinsics.h(uGCVideo, "video");
        this.f68675e = uGCVideo;
        this.f68672b.f76922x.setText(uGCVideo.getTitle());
        AppCompatImageView appCompatImageView = this.f68672b.f76906h;
        Intrinsics.g(appCompatImageView, "ivPostType");
        String str = null;
        UGCVideoTypeKt.i(appCompatImageView, uGCVideo, (Integer) null, 4, (Object) null);
        AppCompatTextView appCompatTextView = this.f68672b.f76924z;
        UGCVideo uGCVideo2 = this.f68675e;
        if (uGCVideo2 != null) {
            str = uGCVideo2.getWatchNum();
        }
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        appCompatTextView.setText(j.c(str, context));
        AppCompatTextView appCompatTextView2 = this.f68672b.f76921w;
        Long publishTime = uGCVideo.getPublishTime();
        if (publishTime != null) {
            j11 = publishTime.longValue();
        } else {
            j11 = 0;
        }
        appCompatTextView2.setText(TimeUtilKt.i(j11));
        UGCVideoCreator creator = uGCVideo.getCreator();
        if (creator != null) {
            f.a aVar = f.f61182a;
            Context context2 = getContext();
            Intrinsics.g(context2, "getContext(...)");
            f.b m11 = aVar.m(context2);
            String avatar = creator.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            f.b i11 = m11.g(avatar).i(com.transsion.wrapperad.R$color.white_20);
            ShapeableImageView shapeableImageView = this.f68672b.f76907i;
            Intrinsics.g(shapeableImageView, "ivUserCover");
            i11.d(shapeableImageView);
            this.f68672b.f76923y.setText(creator.getNickname());
        }
        String description = uGCVideo.getDescription();
        if (description == null || description.length() == 0) {
            this.f68672b.f76914p.setVisibility(8);
            this.f68672b.f76915q.setVisibility(8);
        } else {
            this.f68672b.f76914p.setText(uGCVideo.getDescription());
            this.f68672b.f76914p.setVisibility(0);
            this.f68672b.f76915q.setVisibility(0);
        }
        setupHashTags(uGCVideo);
        UGCVideoInteractiveInfo interactiveInfo = uGCVideo.getInteractiveInfo();
        if (interactiveInfo != null) {
            AppCompatTextView appCompatTextView3 = this.f68672b.f76919u;
            String likeNum = interactiveInfo.getLikeNum();
            String str2 = "0";
            if (likeNum == null) {
                likeNum = str2;
            }
            appCompatTextView3.setText(likeNum);
            Boolean hasLike = interactiveInfo.getHasLike();
            Boolean bool = Boolean.TRUE;
            b0(Intrinsics.c(hasLike, bool));
            AppCompatTextView appCompatTextView4 = this.f68672b.f76911m;
            String favoriteNum = interactiveInfo.getFavoriteNum();
            if (favoriteNum != null) {
                str2 = favoriteNum;
            }
            appCompatTextView4.setText(str2);
            Z(Intrinsics.c(interactiveInfo.getHasFavorite(), bool));
        }
        UGCVideoCreator creator2 = uGCVideo.getCreator();
        if (creator2 != null) {
            d0(Intrinsics.c(creator2.getHasSubscribe(), Boolean.TRUE));
        }
        if (o.f50104a.i()) {
            Group group = this.f68672b.f76903e;
            Intrinsics.g(group, "groupStandardButtons");
            jg.c.g(group);
            LinearLayout linearLayout = this.f68672b.f76908j;
            Intrinsics.g(linearLayout, "llKidsModeButtons");
            jg.c.k(linearLayout);
            RecyclerView recyclerView = this.f68672b.f76910l;
            Intrinsics.g(recyclerView, "recyclerTag");
            jg.c.g(recyclerView);
            BLTextView bLTextView = this.f68672b.f76918t;
            Intrinsics.g(bLTextView, "tvFollow");
            jg.c.g(bLTextView);
            ProgressBar progressBar = this.f68672b.f76909k;
            Intrinsics.g(progressBar, "pbSubscribeLoading");
            jg.c.g(progressBar);
            Group group2 = this.f68672b.f76902d;
            Intrinsics.g(group2, "groupAutoplay");
            jg.c.g(group2);
            return;
        }
        Group group3 = this.f68672b.f76903e;
        Intrinsics.g(group3, "groupStandardButtons");
        jg.c.k(group3);
        LinearLayout linearLayout2 = this.f68672b.f76908j;
        Intrinsics.g(linearLayout2, "llKidsModeButtons");
        jg.c.g(linearLayout2);
    }

    public final void setPageName(String str) {
        Intrinsics.h(str, "pageName");
        this.f68676f = str;
    }

    public final void setParentFragment(UGCVideoDetailFragment uGCVideoDetailFragment) {
        Intrinsics.h(uGCVideoDetailFragment, "fragment");
        this.f68673c = uGCVideoDetailFragment;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCVideoDetailInfoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f68671a = "ResPostDetailInfoView";
        this.f68677g = LazyKt.b(new h0(this));
        this.f68678h = LazyKt.b(new i0());
        View.inflate(context, R$layout.layout_ugc_video_detail_info, this);
        p a11 = p.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f68672b = a11;
        L();
        y();
    }

    /* compiled from: source */
    public static final class a implements com.transsion.share.share.a {
        a() {
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void c(String str, String str2, String str3, String str4) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "fileName");
            Intrinsics.h(str3, "fileSize");
            Intrinsics.h(str4, "fileImage");
        }

        public void d(String str) {
            Intrinsics.h(str, "id");
        }

        public void e(String str) {
            a.C0741a.c(this, str);
        }

        public void b(String str) {
        }
    }
}
