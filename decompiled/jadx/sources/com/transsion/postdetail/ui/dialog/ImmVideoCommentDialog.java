package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.web.api.WebConstants;
import hj.b;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import so.g;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u001f\u001a\u00020\u00072:\u0010\u001e\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00107\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00103R$\u0010?\u001a\u0004\u0018\u0001088\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R0\u0010B\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/transsion/postdetail/ui/dialog/ImmVideoCommentDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "s0", "()I", "", "w0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "commentId", "", "likeStatu", "callback", "z0", "(Lkotlin/jvm/functions/Function2;)V", "B0", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "commentBean", "y0", "(Lcom/transsion/moviedetailapi/bean/CommentBean;)V", "Lso/g;", "c", "Lso/g;", "viewBinding", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "d", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "data", "Lcom/transsion/postdetail/ui/fragment/CommentFragment;", "e", "Lcom/transsion/postdetail/ui/fragment/CommentFragment;", "commentFragment", "f", "Ljava/lang/String;", "g", "pageName", "h", "pageFrom", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "i", "Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "r0", "()Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;", "A0", "(Lcom/transsion/postdetail/ui/fragment/CommentFragment$b;)V", "onCommentCountChangedListener", "j", "Lkotlin/jvm/functions/Function2;", "mCommentCallback", "k", "Z", "isOpenEdittext", "l", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "mCommentBean", "m", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ImmVideoCommentDialog extends BaseDialog {

    /* renamed from: m  reason: collision with root package name */
    public static final a f58302m = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private g f58303c;

    /* renamed from: d  reason: collision with root package name */
    private PostSubjectItem f58304d;

    /* renamed from: e  reason: collision with root package name */
    private CommentFragment f58305e;

    /* renamed from: f  reason: collision with root package name */
    private String f58306f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f58307g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f58308h = "";

    /* renamed from: i  reason: collision with root package name */
    private CommentFragment.b f58309i;

    /* renamed from: j  reason: collision with root package name */
    private Function2 f58310j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f58311k;

    /* renamed from: l  reason: collision with root package name */
    private CommentBean f58312l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ImmVideoCommentDialog b(a aVar, PostSubjectItem postSubjectItem, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str = "";
            }
            if ((i11 & 4) != 0) {
                str2 = null;
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            return aVar.a(postSubjectItem, str, str2, str3);
        }

        public final ImmVideoCommentDialog a(PostSubjectItem postSubjectItem, String str, String str2, String str3) {
            Intrinsics.h(str, "commentId");
            ImmVideoCommentDialog immVideoCommentDialog = new ImmVideoCommentDialog();
            immVideoCommentDialog.setArguments(d.b(TuplesKt.a("POST_ITEM", postSubjectItem), TuplesKt.a("comment_id", str), TuplesKt.a("PAGE_NAME", str2), TuplesKt.a(WebConstants.PAGE_FROM, str3)));
            return immVideoCommentDialog;
        }

        private a() {
        }
    }

    public ImmVideoCommentDialog() {
        super(R$layout.dialog_imm_video_comment);
    }

    private final int s0() {
        int i11 = getResources().getDisplayMetrics().heightPixels;
        return i11 - (i11 / 3);
    }

    /* access modifiers changed from: private */
    public static final void t0(ImmVideoCommentDialog immVideoCommentDialog, View view) {
        immVideoCommentDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void u0(ImmVideoCommentDialog immVideoCommentDialog, View view) {
        CommentFragment commentFragment = immVideoCommentDialog.f58305e;
        if (commentFragment != null) {
            commentFragment.s(view);
        }
        CommentFragment commentFragment2 = immVideoCommentDialog.f58305e;
        if (commentFragment2 != null) {
            commentFragment2.d1((CommentBean) null);
        }
        com.transsion.postdetail.helper.a.f(com.transsion.postdetail.helper.a.f57755a, immVideoCommentDialog.f58304d, (String) null, (String) null, 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit v0(ImmVideoCommentDialog immVideoCommentDialog, String str, Boolean bool) {
        Function2 function2 = immVideoCommentDialog.f58310j;
        if (function2 != null) {
            Unit unit = (Unit) function2.invoke(str, bool);
        }
        return Unit.f74408a;
    }

    private final void w0() {
        AppCompatTextView appCompatTextView;
        g gVar = this.f58303c;
        if (gVar != null && (appCompatTextView = gVar.f63363e) != null) {
            appCompatTextView.postDelayed(new d(this, appCompatTextView), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(ImmVideoCommentDialog immVideoCommentDialog, AppCompatTextView appCompatTextView) {
        CommentFragment commentFragment = immVideoCommentDialog.f58305e;
        if (commentFragment != null) {
            commentFragment.s(appCompatTextView);
        }
        CommentFragment commentFragment2 = immVideoCommentDialog.f58305e;
        if (commentFragment2 != null) {
            commentFragment2.d1(immVideoCommentDialog.f58312l);
        }
        com.transsion.postdetail.helper.a.f(com.transsion.postdetail.helper.a.f57755a, immVideoCommentDialog.f58304d, (String) null, (String) null, 6, (Object) null);
    }

    public void A0(CommentFragment.b bVar) {
        this.f58309i = bVar;
    }

    public final void B0() {
        this.f58311k = true;
    }

    public b newLogViewConfig() {
        return new b("videocomment", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f58304d = (PostSubjectItem) arguments.getSerializable("POST_ITEM");
            String string = arguments.getString("comment_id", "");
            Intrinsics.g(string, "getString(...)");
            this.f58306f = string;
            String string2 = arguments.getString("PAGE_NAME", "");
            Intrinsics.g(string2, "getString(...)");
            this.f58307g = string2;
            String string3 = arguments.getString(WebConstants.PAGE_FROM, "");
            Intrinsics.g(string3, "getString(...)");
            this.f58308h = string3;
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        c cVar = new c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = s0();
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        long j11;
        Stat stat;
        Long commentCount;
        AppCompatTextView appCompatTextView;
        ImageView imageView;
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        g a11 = g.a(view);
        this.f58303c = a11;
        if (!(a11 == null || (frameLayout = a11.f63361c) == null || (layoutParams = frameLayout.getLayoutParams()) == null)) {
            layoutParams.height = s0();
        }
        g gVar = this.f58303c;
        if (!(gVar == null || (imageView = gVar.f63362d) == null)) {
            imageView.setOnClickListener(new a(this));
        }
        g gVar2 = this.f58303c;
        if (!(gVar2 == null || (appCompatTextView = gVar2.f63363e) == null)) {
            appCompatTextView.setOnClickListener(new b(this));
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        w p11 = childFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        CommentFragment.a aVar = CommentFragment.O;
        PostSubjectItem postSubjectItem = this.f58304d;
        if (postSubjectItem != null) {
            str = postSubjectItem.getPostId();
        } else {
            str = null;
        }
        String str2 = str;
        String value = CommentTopicType.POST.getValue();
        PostSubjectItem postSubjectItem2 = this.f58304d;
        if (postSubjectItem2 == null || (stat = postSubjectItem2.getStat()) == null || (commentCount = stat.getCommentCount()) == null) {
            j11 = 0;
        } else {
            j11 = commentCount.longValue();
        }
        CommentFragment b11 = CommentFragment.a.b(aVar, str2, value, j11, false, false, this.f58306f, this.f58308h, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8088, (Object) null);
        p11.s(R$id.fl_comment_container, b11);
        this.f58305e = b11;
        p11.i();
        CommentFragment commentFragment = this.f58305e;
        if (commentFragment != null) {
            commentFragment.b1(r0());
        }
        CommentFragment commentFragment2 = this.f58305e;
        if (commentFragment2 != null) {
            commentFragment2.Z0(new c(this));
        }
        if (this.f58311k) {
            w0();
        }
    }

    public CommentFragment.b r0() {
        return this.f58309i;
    }

    public final void y0(CommentBean commentBean) {
        this.f58312l = commentBean;
    }

    public final void z0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.f58310j = function2;
    }
}
