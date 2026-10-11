package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tn.lib.widget.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.s0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ'\u0010\u0011\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0012JW\u0010\u001a\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/transsion/postdetail/ui/view/PostDetailOperationView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "onCLickLike", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postSubjectItem", "x", "(Lkotlin/jvm/functions/Function0;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "onCLickComment", "p", "onCLickShare", "z", "(Lkotlin/jvm/functions/Function0;)V", "onCLickDownload", "v", "showData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "commentCount", "updateCommentNum", "(J)V", "Lso/s0;", "a", "Lso/s0;", "mViewBinding", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostDetailOperationView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private s0 f58867a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostDetailOperationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f58867a = s0.c(LayoutInflater.from(context));
        ConstraintLayout.b bVar = new ConstraintLayout.b(-1, -2);
        s0 s0Var = this.f58867a;
        addView(s0Var != null ? s0Var.getRoot() : null, bVar);
    }

    /* access modifiers changed from: private */
    public static final void A(Function0 function0, View view) {
        function0.invoke();
    }

    private final void p(Function0 function0, PostSubjectItem postSubjectItem) {
        long j11;
        AppCompatTextView appCompatTextView;
        Stat stat;
        Long commentCount;
        View view;
        s0 s0Var = this.f58867a;
        if (!(s0Var == null || (view = s0Var.f63550h) == null)) {
            view.setOnClickListener(new j1(function0));
        }
        if (postSubjectItem == null || (stat = postSubjectItem.getStat()) == null || (commentCount = stat.getCommentCount()) == null) {
            j11 = 0;
        } else {
            j11 = commentCount.longValue();
        }
        String a11 = j.a(j11);
        s0 s0Var2 = this.f58867a;
        if (s0Var2 != null && (appCompatTextView = s0Var2.f63548f) != null) {
            appCompatTextView.setText(a11);
        }
    }

    /* access modifiers changed from: private */
    public static final void q(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final Unit r() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit s() {
        return Unit.f74408a;
    }

    public static /* synthetic */ void showData$default(PostDetailOperationView postDetailOperationView, PostSubjectItem postSubjectItem, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            new d1
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0006: CONSTRUCTOR  (r8v5 ? I:com.transsion.postdetail.ui.view.d1) =  call: com.transsion.postdetail.ui.view.d1.<init>():void type: CONSTRUCTOR in method: com.transsion.postdetail.ui.view.PostDetailOperationView.showData$default(com.transsion.postdetail.ui.view.PostDetailOperationView, com.transsion.moviedetailapi.bean.PostSubjectItem, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.Object):void, dex: classes7.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v5 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                r13 = r12 & 2
                if (r13 == 0) goto L_0x0009
                com.transsion.postdetail.ui.view.d1 r8 = new com.transsion.postdetail.ui.view.d1
                r8.<init>()
            L_0x0009:
                r2 = r8
                r8 = r12 & 4
                if (r8 == 0) goto L_0x0013
                com.transsion.postdetail.ui.view.e1 r9 = new com.transsion.postdetail.ui.view.e1
                r9.<init>()
            L_0x0013:
                r3 = r9
                r8 = r12 & 8
                if (r8 == 0) goto L_0x001d
                com.transsion.postdetail.ui.view.f1 r10 = new com.transsion.postdetail.ui.view.f1
                r10.<init>()
            L_0x001d:
                r4 = r10
                r8 = r12 & 16
                if (r8 == 0) goto L_0x0027
                com.transsion.postdetail.ui.view.g1 r11 = new com.transsion.postdetail.ui.view.g1
                r11.<init>()
            L_0x0027:
                r5 = r11
                r0 = r6
                r1 = r7
                r0.showData(r1, r2, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PostDetailOperationView.showData$default(com.transsion.postdetail.ui.view.PostDetailOperationView, com.transsion.moviedetailapi.bean.PostSubjectItem, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.Object):void");
        }

        /* access modifiers changed from: private */
        public static final Unit t() {
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit u() {
            return Unit.f74408a;
        }

        private final void v(Function0 function0, PostSubjectItem postSubjectItem) {
            String str;
            View view;
            Media media;
            String value = MediaType.AUDIO.getValue();
            if (postSubjectItem == null || (media = postSubjectItem.getMedia()) == null) {
                str = null;
            } else {
                str = media.getMediaType();
            }
            if (TextUtils.equals(value, str)) {
                s0 s0Var = this.f58867a;
                if (s0Var != null && (view = s0Var.f63551i) != null) {
                    view.setOnClickListener(new h1(function0));
                    return;
                }
                return;
            }
            s0 s0Var2 = this.f58867a;
            if (s0Var2 != null) {
                s0Var2.f63551i.setVisibility(8);
                s0Var2.f63545c.setVisibility(8);
            }
        }

        /* access modifiers changed from: private */
        public static final void w(Function0 function0, View view) {
            function0.invoke();
        }

        private final void x(Function0 function0, PostSubjectItem postSubjectItem) {
            boolean z10;
            int i11;
            long j11;
            Stat stat;
            Long likeCount;
            View view;
            s0 s0Var = this.f58867a;
            if (!(s0Var == null || (view = s0Var.f63552j) == null)) {
                view.setOnClickListener(new k1(function0));
            }
            if (postSubjectItem != null) {
                z10 = Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                i11 = R$mipmap.movie_detail_icon_liked;
            } else {
                i11 = R$drawable.ic_movie_like;
            }
            if (postSubjectItem == null || (stat = postSubjectItem.getStat()) == null || (likeCount = stat.getLikeCount()) == null) {
                j11 = 0;
            } else {
                j11 = likeCount.longValue();
            }
            String a11 = j.a(j11);
            if (TextUtils.equals("0", a11)) {
                a11 = "";
            }
            s0 s0Var2 = this.f58867a;
            if (s0Var2 != null) {
                s0Var2.f63546d.setImageResource(i11);
                s0Var2.f63549g.setText(a11);
            }
        }

        /* access modifiers changed from: private */
        public static final void y(Function0 function0, View view) {
            if (!c.f52699a.a(view.getId(), 2000)) {
                function0.invoke();
            }
        }

        private final void z(Function0 function0) {
            View view;
            s0 s0Var = this.f58867a;
            if (s0Var != null && (view = s0Var.f63553k) != null) {
                view.setOnClickListener(new i1(function0));
            }
        }

        public final void showData(PostSubjectItem postSubjectItem, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
            Intrinsics.h(function0, "onCLickLike");
            Intrinsics.h(function02, "onCLickComment");
            Intrinsics.h(function03, "onCLickShare");
            Intrinsics.h(function04, "onCLickDownload");
            x(function0, postSubjectItem);
            p(function02, postSubjectItem);
            z(function03);
            v(function04, postSubjectItem);
        }

        public final void updateCommentNum(long j11) {
            AppCompatTextView appCompatTextView;
            AppCompatTextView appCompatTextView2;
            AppCompatTextView appCompatTextView3;
            if (j11 > 0) {
                s0 s0Var = this.f58867a;
                if (!(s0Var == null || (appCompatTextView3 = s0Var.f63548f) == null)) {
                    appCompatTextView3.setText(j.a(j11));
                }
                s0 s0Var2 = this.f58867a;
                if (s0Var2 != null && (appCompatTextView2 = s0Var2.f63548f) != null) {
                    appCompatTextView2.setVisibility(0);
                    return;
                }
                return;
            }
            s0 s0Var3 = this.f58867a;
            if (s0Var3 != null && (appCompatTextView = s0Var3.f63548f) != null) {
                appCompatTextView.setVisibility(8);
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public PostDetailOperationView(Context context) {
            this(context, (AttributeSet) null);
            Intrinsics.h(context, "context");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public PostDetailOperationView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
            Intrinsics.h(context, "context");
        }
    }
