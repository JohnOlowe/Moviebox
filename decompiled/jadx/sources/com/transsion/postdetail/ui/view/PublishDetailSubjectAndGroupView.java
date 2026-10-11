package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f;
import ej.g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJO\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00172\u0012\b\u0002\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00107\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010$R\u0018\u00109\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010$R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010,R\u0018\u0010A\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/transsion/postdetail/ui/view/PublishDetailSubjectAndGroupView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p", "()V", "l", "q", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postSubjectItem", "", "pageName", "", "showDownload", "Lkotlin/Function0;", "onItemClick", "onGroupClick", "showData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/jvm/functions/Function0;", "mOnItemClick", "b", "mOnGroupClick", "c", "Ljava/lang/String;", "d", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSubjectRoot", "Lcom/transsnet/downloader/widget/DownloadView;", "e", "Lcom/transsnet/downloader/widget/DownloadView;", "llDownload", "Landroidx/appcompat/widget/AppCompatTextView;", "f", "Landroidx/appcompat/widget/AppCompatTextView;", "tvSubjectYear", "g", "tvSubjectTitle", "Landroidx/appcompat/widget/AppCompatImageView;", "h", "Landroidx/appcompat/widget/AppCompatImageView;", "ivCover", "i", "ivGaussianBlur", "j", "clSubject", "k", "clGroup", "Landroid/view/View;", "Landroid/view/View;", "lineView", "m", "tvGroupName", "n", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "mPostSubjectItem", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PublishDetailSubjectAndGroupView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private Function0 f58882a;

    /* renamed from: b  reason: collision with root package name */
    private Function0 f58883b;

    /* renamed from: c  reason: collision with root package name */
    private String f58884c;

    /* renamed from: d  reason: collision with root package name */
    private ConstraintLayout f58885d;

    /* renamed from: e  reason: collision with root package name */
    private DownloadView f58886e;

    /* renamed from: f  reason: collision with root package name */
    private AppCompatTextView f58887f;

    /* renamed from: g  reason: collision with root package name */
    private AppCompatTextView f58888g;

    /* renamed from: h  reason: collision with root package name */
    private AppCompatImageView f58889h;

    /* renamed from: i  reason: collision with root package name */
    private AppCompatImageView f58890i;

    /* renamed from: j  reason: collision with root package name */
    private ConstraintLayout f58891j;

    /* renamed from: k  reason: collision with root package name */
    private ConstraintLayout f58892k;

    /* renamed from: l  reason: collision with root package name */
    private View f58893l;

    /* renamed from: m  reason: collision with root package name */
    private AppCompatTextView f58894m;

    /* renamed from: n  reason: collision with root package name */
    private PostSubjectItem f58895n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublishDetailSubjectAndGroupView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(context, R$layout.view_post_detail_subject_and_group_layout, this);
        p();
        l();
    }

    private final void l() {
        DownloadView downloadView = this.f58886e;
        if (downloadView != null) {
            downloadView.setOnClickListener(new r1(this));
        }
        ConstraintLayout constraintLayout = this.f58891j;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new s1(this));
        }
        ConstraintLayout constraintLayout2 = this.f58892k;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new t1(this));
        }
    }

    /* JADX WARNING: type inference failed for: r17v0, types: [com.transsion.moviedetailapi.bean.Subject] */
    /* JADX WARNING: type inference failed for: r9v4, types: [com.transsion.moviedetailapi.bean.Subject] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void m(com.transsion.postdetail.ui.view.PublishDetailSubjectAndGroupView r35, android.view.View r36) {
        /*
            r0 = r35
            android.content.Context r1 = r35.getContext()
            boolean r1 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r1 == 0) goto L_0x0157
            com.transsnet.downloader.DownloadManagerApi$a r1 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r2 = r1.a()
            com.transsion.moviedetailapi.bean.PostSubjectItem r3 = r0.f58895n
            r9 = 0
            if (r3 == 0) goto L_0x0020
            com.transsion.moviedetailapi.bean.Subject r3 = r3.getSubject()
            if (r3 == 0) goto L_0x0020
            java.lang.String r3 = r3.getSubjectId()
            goto L_0x0021
        L_0x0020:
            r3 = r9
        L_0x0021:
            com.transsion.moviedetailapi.bean.PostSubjectItem r4 = r0.f58895n
            if (r4 == 0) goto L_0x0036
            com.transsion.moviedetailapi.bean.Subject r4 = r4.getSubject()
            if (r4 == 0) goto L_0x0036
            com.transsion.moviedetailapi.bean.ResourceDetectors r4 = r4.getResourceDetector()
            if (r4 == 0) goto L_0x0036
            java.lang.String r4 = r4.getResourceId()
            goto L_0x0037
        L_0x0036:
            r4 = r9
        L_0x0037:
            com.transsion.moviedetailapi.bean.PostSubjectItem r5 = r0.f58895n
            if (r5 == 0) goto L_0x0046
            com.transsion.moviedetailapi.bean.Subject r5 = r5.getSubject()
            if (r5 == 0) goto L_0x0046
            boolean r5 = r5.isSeries()
            goto L_0x0047
        L_0x0046:
            r5 = 0
        L_0x0047:
            r7 = 8
            r8 = 0
            r6 = 0
            boolean r2 = com.transsnet.downloader.DownloadManagerApi.x0(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L_0x0077
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58895n
            if (r2 == 0) goto L_0x0157
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            if (r2 == 0) goto L_0x0157
            java.lang.String r4 = r2.getSubjectId()
            if (r4 == 0) goto L_0x0157
            com.transsnet.downloader.DownloadManagerApi r3 = r1.a()
            android.content.Context r5 = r35.getContext()
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.lang.String r6 = r0.f58884c
            r8 = 8
            r9 = 0
            r7 = 0
            com.transsnet.downloader.DownloadManagerApi.z0(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0157
        L_0x0077:
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58895n
            java.lang.String r3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            if (r2 == 0) goto L_0x00dd
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            if (r2 == 0) goto L_0x00dd
            java.lang.Integer r2 = r2.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r4 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r4 = r4.getValue()
            if (r2 != 0) goto L_0x0090
            goto L_0x00dd
        L_0x0090:
            int r2 = r2.intValue()
            if (r2 != r4) goto L_0x00dd
            com.transsnet.downloader.DownloadManagerApi r10 = r1.a()
            android.content.Context r1 = r35.getContext()
            kotlin.jvm.internal.Intrinsics.f(r1, r3)
            r11 = r1
            androidx.fragment.app.FragmentActivity r11 = (androidx.fragment.app.FragmentActivity) r11
            java.lang.String r12 = r0.f58884c
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58895n
            if (r1 == 0) goto L_0x00b6
            com.transsion.moviedetailapi.bean.Group r1 = r1.getGroup()
            if (r1 == 0) goto L_0x00b6
            java.lang.String r1 = r1.getGroupId()
            r13 = r1
            goto L_0x00b7
        L_0x00b6:
            r13 = r9
        L_0x00b7:
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58895n
            if (r1 == 0) goto L_0x00c1
            java.lang.String r1 = r1.getOps()
            r14 = r1
            goto L_0x00c2
        L_0x00c1:
            r14 = r9
        L_0x00c2:
            com.transsion.moviedetailapi.bean.PostSubjectItem r0 = r0.f58895n
            if (r0 == 0) goto L_0x00ca
            com.transsion.moviedetailapi.bean.Subject r9 = r0.getSubject()
        L_0x00ca:
            r17 = r9
            r20 = 384(0x180, float:5.38E-43)
            r21 = 0
            java.lang.String r15 = "download_subject"
            r16 = 1
            r18 = 0
            r19 = 0
            com.transsnet.downloader.DownloadManagerApi.e0(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L_0x0157
        L_0x00dd:
            com.transsnet.downloader.DownloadManagerApi r22 = r1.a()
            android.content.Context r1 = r35.getContext()
            kotlin.jvm.internal.Intrinsics.f(r1, r3)
            r23 = r1
            androidx.fragment.app.FragmentActivity r23 = (androidx.fragment.app.FragmentActivity) r23
            com.transsion.moviedetailapi.bean.PostSubjectItem r1 = r0.f58895n
            if (r1 == 0) goto L_0x00f7
            com.transsion.moviedetailapi.bean.Subject r1 = r1.getSubject()
            r24 = r1
            goto L_0x00f9
        L_0x00f7:
            r24 = r9
        L_0x00f9:
            java.lang.String r1 = r0.f58884c
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58895n
            if (r2 == 0) goto L_0x010c
            com.transsion.moviedetailapi.bean.Group r2 = r2.getGroup()
            if (r2 == 0) goto L_0x010c
            java.lang.String r2 = r2.getGroupId()
            r26 = r2
            goto L_0x010e
        L_0x010c:
            r26 = r9
        L_0x010e:
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58895n
            if (r2 == 0) goto L_0x0119
            java.lang.String r2 = r2.getOps()
            r27 = r2
            goto L_0x011b
        L_0x0119:
            r27 = r9
        L_0x011b:
            com.transsion.moviedetailapi.bean.PostSubjectItem r2 = r0.f58895n
            if (r2 == 0) goto L_0x0135
            com.transsion.moviedetailapi.bean.Subject r2 = r2.getSubject()
            if (r2 == 0) goto L_0x0135
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r2.getResourceDetector()
            if (r2 == 0) goto L_0x0135
            java.lang.String r2 = r2.getResourceLink()
            if (r2 != 0) goto L_0x0132
            goto L_0x0135
        L_0x0132:
            r28 = r2
            goto L_0x0138
        L_0x0135:
            java.lang.String r2 = ""
            goto L_0x0132
        L_0x0138:
            com.transsion.moviedetailapi.bean.PostSubjectItem r0 = r0.f58895n
            if (r0 == 0) goto L_0x0146
            com.transsion.moviedetailapi.bean.User r0 = r0.getUser()
            if (r0 == 0) goto L_0x0146
            java.lang.String r9 = r0.getNickname()
        L_0x0146:
            r31 = r9
            r33 = 704(0x2c0, float:9.87E-43)
            r34 = 0
            r29 = 0
            r30 = 0
            r32 = 0
            r25 = r1
            com.transsnet.downloader.DownloadManagerApi.M(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
        L_0x0157:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PublishDetailSubjectAndGroupView.m(com.transsion.postdetail.ui.view.PublishDetailSubjectAndGroupView, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void n(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        Function0 function0;
        if (!c.f52699a.a(view.getId(), 2000) && (function0 = publishDetailSubjectAndGroupView.f58882a) != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void o(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, View view) {
        Function0 function0;
        if (!c.f52699a.a(view.getId(), 2000) && (function0 = publishDetailSubjectAndGroupView.f58883b) != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    private final void p() {
        this.f58890i = (AppCompatImageView) findViewById(R$id.ivGaussianBlur);
        this.f58889h = (AppCompatImageView) findViewById(R$id.ivCover);
        this.f58888g = (AppCompatTextView) findViewById(R$id.tvSubjectTitle);
        this.f58887f = (AppCompatTextView) findViewById(R$id.tvSubjectYear);
        this.f58886e = (DownloadView) findViewById(R$id.llDownload);
        this.f58885d = (ConstraintLayout) findViewById(R$id.clSubjectRoot);
        this.f58891j = (ConstraintLayout) findViewById(R$id.clSubject);
        this.f58892k = (ConstraintLayout) findViewById(R$id.clGroup);
        this.f58893l = findViewById(R$id.view_line);
        this.f58894m = (AppCompatTextView) findViewById(R$id.tvGroupName);
    }

    private final void q() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        u1 u1Var = new u1(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, u1Var);
    }

    /* access modifiers changed from: private */
    public static final Unit r(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, AddToDownloadEvent addToDownloadEvent) {
        String str;
        String str2;
        String str3;
        Boolean bool;
        Subject subject;
        Subject subject2;
        ResourceDetectors resourceDetector;
        Subject subject3;
        Subject subject4;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            String subjectId = addToDownloadEvent.getSubjectId();
            PostSubjectItem postSubjectItem = publishDetailSubjectAndGroupView.f58895n;
            if (postSubjectItem == null || (subject4 = postSubjectItem.getSubject()) == null) {
                str = null;
            } else {
                str = subject4.getSubjectId();
            }
            if (!TextUtils.equals(subjectId, str)) {
                return Unit.f74408a;
            }
            DownloadView downloadView = publishDetailSubjectAndGroupView.f58886e;
            if (downloadView != null) {
                PostSubjectItem postSubjectItem2 = publishDetailSubjectAndGroupView.f58895n;
                if (postSubjectItem2 == null || (subject3 = postSubjectItem2.getSubject()) == null) {
                    str2 = null;
                } else {
                    str2 = subject3.getSubjectId();
                }
                PostSubjectItem postSubjectItem3 = publishDetailSubjectAndGroupView.f58895n;
                if (postSubjectItem3 == null || (subject2 = postSubjectItem3.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null) {
                    str3 = null;
                } else {
                    str3 = resourceDetector.getResourceId();
                }
                PostSubjectItem postSubjectItem4 = publishDetailSubjectAndGroupView.f58895n;
                if (postSubjectItem4 == null || (subject = postSubjectItem4.getSubject()) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(subject.isSeries());
                }
                DownloadView.setShowType$default(downloadView, str2, str3, bool, false, 0, 24, (Object) null);
            }
            return Unit.f74408a;
        } catch (Exception unused) {
            a.C0299a.g(a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
    }

    public static /* synthetic */ void showData$default(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView, PostSubjectItem postSubjectItem, String str, boolean z10, Function0 function0, Function0 function02, int i11, Object obj) {
        Function0 function03;
        Function0 function04;
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i11 & 8) != 0) {
            function03 = null;
        } else {
            function03 = function0;
        }
        if ((i11 & 16) != 0) {
            function04 = null;
        } else {
            function04 = function02;
        }
        publishDetailSubjectAndGroupView.showData(postSubjectItem, str, z11, function03, function04);
    }

    public final void showData(PostSubjectItem postSubjectItem, String str, boolean z10, Function0<Unit> function0, Function0<Unit> function02) {
        String str2;
        boolean z11;
        Group group;
        AppCompatTextView appCompatTextView;
        String str3;
        String str4;
        Subject subject;
        Subject subject2;
        ResourceDetectors resourceDetector;
        Subject subject3;
        Subject subject4;
        Object obj;
        String str5;
        Integer num;
        String str6;
        String str7;
        DownloadView downloadView;
        Subject subject5;
        String str8;
        String str9;
        String str10;
        ConstraintLayout constraintLayout;
        Group group2;
        Subject subject6;
        Group group3;
        Subject subject7;
        PostSubjectItem postSubjectItem2 = postSubjectItem;
        String str11 = str;
        Intrinsics.h(postSubjectItem2, "postSubjectItem");
        Intrinsics.h(str11, "pageName");
        this.f58884c = str11;
        this.f58895n = postSubjectItem2;
        this.f58882a = function0;
        this.f58883b = function02;
        Boolean bool = null;
        if (postSubjectItem2 == null || (subject7 = postSubjectItem.getSubject()) == null) {
            str2 = null;
        } else {
            str2 = subject7.getSubjectId();
        }
        if (TextUtils.isEmpty(str2)) {
            ConstraintLayout constraintLayout2 = this.f58891j;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
            View view = this.f58893l;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            PostSubjectItem postSubjectItem3 = this.f58895n;
            if (postSubjectItem3 == null || (group3 = postSubjectItem3.getGroup()) == null) {
                str8 = null;
            } else {
                str8 = group3.getGroupId();
            }
            if (str8 == null || str8.length() == 0) {
                ConstraintLayout constraintLayout3 = this.f58892k;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(8);
                }
                View view2 = this.f58893l;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                ConstraintLayout constraintLayout4 = this.f58891j;
                if (constraintLayout4 != null) {
                    constraintLayout4.setLayoutParams(new ConstraintLayout.b(-1, -2));
                }
            } else {
                PostSubjectItem postSubjectItem4 = this.f58895n;
                if (postSubjectItem4 == null || (subject6 = postSubjectItem4.getSubject()) == null) {
                    str9 = null;
                } else {
                    str9 = subject6.getSubjectId();
                }
                if (TextUtils.isEmpty(str9)) {
                    PostSubjectItem postSubjectItem5 = this.f58895n;
                    if (postSubjectItem5 == null || (group2 = postSubjectItem5.getGroup()) == null) {
                        str10 = null;
                    } else {
                        str10 = group2.getGroupId();
                    }
                    if ((str10 == null || str10.length() == 0) && (constraintLayout = this.f58885d) != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
            }
        }
        PostSubjectItem postSubjectItem6 = this.f58895n;
        if (postSubjectItem6 == null || (subject5 = postSubjectItem6.getSubject()) == null) {
            z11 = false;
        } else {
            z11 = Intrinsics.c(subject5.getHasResource(), Boolean.FALSE);
        }
        if ((z11 || !z10) && (downloadView = this.f58886e) != null) {
            downloadView.setVisibility(8);
        }
        DownloadView downloadView2 = this.f58886e;
        if (downloadView2 != null) {
            downloadView2.setPageFrom(str11);
        }
        PostSubjectItem postSubjectItem7 = this.f58895n;
        if (!(postSubjectItem7 == null || (subject4 = postSubjectItem7.getSubject()) == null)) {
            AppCompatImageView appCompatImageView = this.f58890i;
            String str12 = "";
            if (appCompatImageView != null) {
                g gVar = g.f61214a;
                Cover cover = subject4.getCover();
                if (cover == null || (str7 = cover.getUrl()) == null) {
                    str7 = str12;
                }
                ((RequestBuilder) Glide.with(appCompatImageView.getContext()).load(g.e(gVar, str7, a0.a(42.0f), true, true, 0, false, false, 0, 240, (Object) null)).transform((Transformation<Bitmap>) new hg.a(50, 1, true))).into((ImageView) appCompatImageView);
            }
            AppCompatImageView appCompatImageView2 = this.f58889h;
            if (appCompatImageView2 != null) {
                int a11 = a0.a(42.0f);
                f.a aVar = f.f61182a;
                Context context = appCompatImageView2.getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Cover cover2 = subject4.getCover();
                if (cover2 == null || (str6 = cover2.getUrl()) == null) {
                    str6 = str12;
                }
                m11.g(str6).i(R$mipmap.home_ic_default_res).m(a11).c(a11).d(appCompatImageView2);
            }
            AppCompatTextView appCompatTextView2 = this.f58888g;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(subject4.getTitle());
            }
            try {
                Result.Companion companion = Result.Companion;
                AppCompatTextView appCompatTextView3 = this.f58887f;
                if (appCompatTextView3 != null) {
                    String releaseDate = subject4.getReleaseDate();
                    if (releaseDate != null) {
                        str5 = releaseDate.substring(0, 4);
                        Intrinsics.g(str5, "substring(...)");
                    } else {
                        str5 = null;
                    }
                    if (!TextUtils.isEmpty(subject4.getCountryName())) {
                        str12 = " · " + subject4.getCountryName();
                    }
                    appCompatTextView3.setText(str5 + str12);
                    Subject subject8 = postSubjectItem.getSubject();
                    if (subject8 != null) {
                        num = subject8.getSubjectType();
                    } else {
                        num = null;
                    }
                    appCompatTextView3.setCompoundDrawablesRelativeWithIntrinsicBounds(com.transsion.moviedetailapi.g.a(num), 0, 0, 0);
                } else {
                    appCompatTextView3 = null;
                }
                obj = Result.m1constructorimpl(appCompatTextView3);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
        DownloadView downloadView3 = this.f58886e;
        if (downloadView3 != null) {
            PostSubjectItem postSubjectItem8 = this.f58895n;
            if (postSubjectItem8 == null || (subject3 = postSubjectItem8.getSubject()) == null) {
                str3 = null;
            } else {
                str3 = subject3.getSubjectId();
            }
            PostSubjectItem postSubjectItem9 = this.f58895n;
            if (postSubjectItem9 == null || (subject2 = postSubjectItem9.getSubject()) == null || (resourceDetector = subject2.getResourceDetector()) == null) {
                str4 = null;
            } else {
                str4 = resourceDetector.getResourceId();
            }
            PostSubjectItem postSubjectItem10 = this.f58895n;
            if (!(postSubjectItem10 == null || (subject = postSubjectItem10.getSubject()) == null)) {
                bool = Boolean.valueOf(subject.isSeries());
            }
            DownloadView.setShowType$default(downloadView3, str3, str4, bool, false, 0, 24, (Object) null);
        }
        q();
        PostSubjectItem postSubjectItem11 = this.f58895n;
        if (postSubjectItem11 != null && (group = postSubjectItem11.getGroup()) != null && (appCompatTextView = this.f58894m) != null) {
            appCompatTextView.setText(group.getName());
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PublishDetailSubjectAndGroupView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PublishDetailSubjectAndGroupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
