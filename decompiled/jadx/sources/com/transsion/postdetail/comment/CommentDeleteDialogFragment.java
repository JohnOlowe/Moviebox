package com.transsion.postdetail.comment;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.usercenterapi.ReportType;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001M\u0018\u0000 Q2\u00020\u0001:\u0002'*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b%\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00103\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0018\u00105\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u0010;\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "g0", "(Landroid/view/View;)V", "initViewModel", "p0", "", "f0", "()F", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "", "isMaster", "q0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Z)V", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroy", "commentId", "e0", "(Ljava/lang/String;)V", "n0", "", "a", "J", "showDuration", "b", "respDuration", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "copyText", "d", "deleteText", "e", "cancelText", "f", "reportText", "g", "Ljava/lang/String;", "h", "topicType", "i", "commentContent", "j", "Z", "k", "Landroid/view/View;", "line", "Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment$b;", "l", "Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment$b;", "getMOnCommentDeleteListener", "()Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment$b;", "o0", "(Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment$b;)V", "mOnCommentDeleteListener", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "m", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "mCommentViewModel", "com/transsion/postdetail/comment/CommentDeleteDialogFragment$d", "n", "Lcom/transsion/postdetail/comment/CommentDeleteDialogFragment$d;", "shareItemCallback", "o", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CommentDeleteDialogFragment extends DialogFragment {

    /* renamed from: o  reason: collision with root package name */
    public static final a f57558o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private long f57559a;

    /* renamed from: b  reason: collision with root package name */
    private long f57560b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f57561c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f57562d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f57563e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f57564f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f57565g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f57566h = CommentTopicType.POST.getValue();

    /* renamed from: i  reason: collision with root package name */
    private String f57567i = "";

    /* renamed from: j  reason: collision with root package name */
    private boolean f57568j;

    /* renamed from: k  reason: collision with root package name */
    private View f57569k;

    /* renamed from: l  reason: collision with root package name */
    private b f57570l;

    /* renamed from: m  reason: collision with root package name */
    private CommentViewModel f57571m;

    /* renamed from: n  reason: collision with root package name */
    private d f57572n = new d(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CommentDeleteDialogFragment a(String str, String str2, String str3) {
            Intrinsics.h(str3, "content");
            CommentDeleteDialogFragment commentDeleteDialogFragment = new CommentDeleteDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("commentId", str);
            bundle.putString("TOPIC_TYPE", str2);
            bundle.putString("comment_content", str3);
            commentDeleteDialogFragment.setArguments(bundle);
            return commentDeleteDialogFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(String str);
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f57573a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f57573a = function1;
        }

        public final Function a() {
            return this.f57573a;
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
            this.f57573a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class d implements com.transsion.share.share.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentDeleteDialogFragment f57574a;

        d(CommentDeleteDialogFragment commentDeleteDialogFragment) {
            this.f57574a = commentDeleteDialogFragment;
        }

        public void a(String str, PostType postType) {
            Intrinsics.h(str, "id");
        }

        public void b(String str) {
            CommentDeleteDialogFragment commentDeleteDialogFragment = this.f57574a;
            commentDeleteDialogFragment.n0(commentDeleteDialogFragment.f57565g);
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
    }

    public CommentDeleteDialogFragment() {
        super(R$layout.dialog_delete_comments);
    }

    private final float f0() {
        if (this.f57568j) {
            return 249.0f;
        }
        return 201.0f;
    }

    private final void g0(View view) {
        this.f57561c = (TextView) view.findViewById(R$id.tv_copy_comment);
        this.f57564f = (TextView) view.findViewById(R$id.tv_report_comment);
        this.f57562d = (TextView) view.findViewById(R$id.tv_delete_comment);
        this.f57563e = (TextView) view.findViewById(R$id.tv_cancel);
        this.f57569k = view.findViewById(R$id.line);
        TextView textView = this.f57561c;
        if (textView != null) {
            textView.setOnClickListener(new c(this, view));
        }
        TextView textView2 = this.f57562d;
        if (textView2 != null) {
            textView2.setOnClickListener(new d(this));
        }
        TextView textView3 = this.f57564f;
        if (textView3 != null) {
            textView3.setOnClickListener(new e(this));
        }
        TextView textView4 = this.f57563e;
        if (textView4 != null) {
            textView4.setOnClickListener(new f(this));
        }
        TextView textView5 = this.f57561c;
        if (textView5 != null) {
            textView5.setText(R$string.comment_copy_tips);
        }
        TextView textView6 = this.f57564f;
        if (textView6 != null) {
            textView6.setText(R$string.comment_report_tips);
        }
        TextView textView7 = this.f57562d;
        if (textView7 != null) {
            textView7.setText(R$string.comment_delete_tips);
        }
        TextView textView8 = this.f57563e;
        if (textView8 != null) {
            textView8.setText(R$string.player_delete_video_cancel);
        }
        p0();
    }

    /* access modifiers changed from: private */
    public static final void h0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view, View view2) {
        Object obj;
        ClipData newPlainText = ClipData.newPlainText("Simple test", commentDeleteDialogFragment.f57567i);
        Context context = view.getContext();
        if (context != null) {
            obj = context.getSystemService("clipboard");
        } else {
            obj = null;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) obj).setPrimaryClip(newPlainText);
        uh.b.f35468a.f(commentDeleteDialogFragment.getString(R$string.comment_copy_success), 17);
        commentDeleteDialogFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void i0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        if (!m.f34545a.e()) {
            commentDeleteDialogFragment.f57560b = 0;
            uh.b.f35468a.e(commentDeleteDialogFragment.getString(R$string.player_no_network_tip2));
        } else if (TextUtils.isEmpty(commentDeleteDialogFragment.f57565g)) {
            commentDeleteDialogFragment.dismiss();
        } else {
            commentDeleteDialogFragment.f57560b = System.currentTimeMillis();
            commentDeleteDialogFragment.e0(commentDeleteDialogFragment.f57565g);
        }
    }

    private final void initViewModel() {
        CommentViewModel commentViewModel = (CommentViewModel) new v0((y0) this).a(CommentViewModel.class);
        commentViewModel.j().j(this, new c(new a(this)));
        commentViewModel.o().j(this, new c(new b(this)));
        this.f57571m = commentViewModel;
    }

    /* access modifiers changed from: private */
    public static final void j0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        ReportDialog a11 = ReportDialog.f69347h.a(ReportType.COMMENT.getValue(), commentDeleteDialogFragment.f57565g);
        a11.k0(commentDeleteDialogFragment.requireContext(), "report");
        a11.A0(commentDeleteDialogFragment.f57572n);
    }

    /* access modifiers changed from: private */
    public static final void k0(CommentDeleteDialogFragment commentDeleteDialogFragment, View view) {
        commentDeleteDialogFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final Unit l0(CommentDeleteDialogFragment commentDeleteDialogFragment, BaseDto baseDto) {
        String str;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "0")) {
            b bVar = commentDeleteDialogFragment.f57570l;
            if (bVar != null) {
                bVar.a((String) baseDto.getData());
            }
            uh.b.f35468a.f(commentDeleteDialogFragment.getString(R$string.comment_delete_success), 17);
            commentDeleteDialogFragment.dismiss();
        } else {
            uh.b.f35468a.f(commentDeleteDialogFragment.getString(R$string.comment_delete_failed), 17);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(CommentDeleteDialogFragment commentDeleteDialogFragment, String str) {
        commentDeleteDialogFragment.dismiss();
        b bVar = commentDeleteDialogFragment.f57570l;
        if (bVar != null) {
            bVar.a(str);
        }
        return Unit.f74408a;
    }

    private final void p0() {
        if (this.f57568j) {
            TextView textView = this.f57562d;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.f57562d;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        View view = this.f57569k;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void e0(String str) {
        Intrinsics.h(str, "commentId");
        CommentViewModel commentViewModel = this.f57571m;
        if (commentViewModel != null) {
            commentViewModel.g(this.f57566h, str);
        }
    }

    public final void n0(String str) {
        Intrinsics.h(str, "commentId");
        CommentViewModel commentViewModel = this.f57571m;
        if (commentViewModel != null) {
            commentViewModel.t(str);
        }
    }

    public final void o0(b bVar) {
        this.f57570l = bVar;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setDimAmount(0.42f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = a0.a(f0());
            window.setAttributes(attributes);
        }
        return cVar;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        String string;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        g0(view);
        initViewModel();
        this.f57559a = System.currentTimeMillis();
        Bundle arguments = getArguments();
        String str3 = "";
        if (arguments == null || (str = arguments.getString("comment_content")) == null) {
            str = str3;
        }
        this.f57567i = str;
        Bundle arguments2 = getArguments();
        if (!(arguments2 == null || (string = arguments2.getString("commentId")) == null)) {
            str3 = string;
        }
        this.f57565g = str3;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (str2 = arguments3.getString("TOPIC_TYPE")) == null) {
            str2 = CommentTopicType.POST.getValue();
        }
        this.f57566h = str2;
    }

    public final void q0(FragmentManager fragmentManager, String str, boolean z10) {
        Intrinsics.h(fragmentManager, "manager");
        this.f57568j = z10;
        p0();
        show(fragmentManager, str);
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
    }
}
