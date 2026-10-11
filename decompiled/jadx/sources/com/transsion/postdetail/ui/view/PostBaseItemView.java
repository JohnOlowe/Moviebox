package com.transsion.postdetail.ui.view;

import ak.g;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.y;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLLinearLayout;
import com.noober.background.view.BLTextView;
import com.tn.lib.view.NoScrollRecyclerView2;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$drawable;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.j;
import com.transsion.baseui.util.l;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.adapter.RoomPostContentImageAdapter;
import com.transsion.postdetail.util.n;
import com.transsion.postdetail.video.PostFeedVideoView;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import ej.f;
import hj.i;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import so.w;
import uh.b;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b$\b&\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0013J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0013J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0013J+\u0010&\u001a\u00020\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b-\u0010+J'\u0010/\u001a\u00020\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b/\u0010+J'\u00101\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b1\u0010+J\u001d\u00103\u001a\u00020\f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\fH\u0014¢\u0006\u0004\b5\u0010\u000eJ\u0011\u00107\u001a\u0004\u0018\u000106H\u0004¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J!\u0010?\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010\u001c2\b\u0010>\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bA\u0010\u0013J\u0015\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ!\u0010H\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\f2\u0006\u0010J\u001a\u00020F2\u0006\u0010K\u001a\u00020FH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010\u0013J\u0015\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u0001\u0010T\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u0010S\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0#¢\u0006\u0004\bT\u0010UJ'\u0010V\u001a\u00020\f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\bV\u0010+J\r\u0010W\u001a\u00020\f¢\u0006\u0004\bW\u0010\u000eJ\u0015\u0010Y\u001a\u00020\f2\u0006\u0010X\u001a\u00020F¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b[\u0010\u0013J\u001d\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u00020F2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b_\u0010\u0013J\u0017\u0010`\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b`\u0010\u0013R\u001a\u0010d\u001a\u00020\t8\u0004X\u0004¢\u0006\f\n\u0004\ba\u0010\u001e\u001a\u0004\bb\u0010cR\u001a\u0010g\u001a\u00020\t8\u0004X\u0004¢\u0006\f\n\u0004\be\u0010\u001e\u001a\u0004\bf\u0010cR\u001a\u0010j\u001a\u00020\t8\u0004X\u0004¢\u0006\f\n\u0004\bh\u0010\u001e\u001a\u0004\bi\u0010cR\u0014\u0010l\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010\u001eR\u0014\u0010n\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bm\u0010\u001eR\u0014\u0010p\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\bo\u0010\u001eR\u001a\u0010v\u001a\u00020q8\u0004X\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010{\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010X\u001a\u00020F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010}R(\u0010=\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u000e¢\u0006\u0016\n\u0004\b~\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010>\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u000e¢\u0006\u0017\n\u0005\b\u0001\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R0\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0005\b\u0001\u00104R0\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0005\b\u0001\u00104¨\u0006\u0001"}, d2 = {"Lcom/transsion/postdetail/ui/view/PostBaseItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "G", "()V", "V", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "setBottomDownLoadStatus", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "setPostContent", "setPostContentDes", "setHotComment", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "hotComment", "F", "(Lcom/transsion/moviedetailapi/bean/CommentBean;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "H", "", "moduleName", "I", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "setBottomBarContent", "setPostImage", "setPostVideo", "Lkotlin/Function0;", "onCLickHeader", "onClickNegativeFeedback", "c0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCLickGroup", "postSubjectItem", "i0", "(Lkotlin/jvm/functions/Function0;Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "onCLickSubject", "m0", "onCLickLike", "g0", "onCLickComment", "Y", "onCLickShare", "k0", "(Lkotlin/jvm/functions/Function0;)V", "onAttachedToWindow", "Landroidx/fragment/app/FragmentActivity;", "E", "()Landroidx/fragment/app/FragmentActivity;", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "viewModel", "setCommentViewModel", "(Lcom/transsion/postdetail/viewmodel/CommentViewModel;)V", "pageName", "pageFrom", "setPage", "(Ljava/lang/String;Ljava/lang/String;)V", "setData", "Landroidx/recyclerview/widget/RecyclerView$s;", "rvPool", "setRecycledViewPool", "(Landroidx/recyclerview/widget/RecyclerView$s;)V", "", "showDistance", "setHeaderPostData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Z)V", "isShowSubject", "isShowRoom", "setBottomSubjectAndRoomVisibility", "(ZZ)V", "setBottomSubjectModuleData", "", "count", "setCommentCount", "(J)V", "onClickDownload", "setBottomBarClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "a0", "setContentMaxLine", "isDetail", "setIsDetail", "(Z)V", "setBottomRoomModuleData", "like", "refreshLike", "(ZLcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "setHeaderData", "setSubjectAndRoomContent", "a", "getDp36", "()I", "dp36", "b", "getDp16", "dp16", "c", "getDp32", "dp32", "d", "rootWidth", "e", "dp78", "f", "dp280", "Lso/w;", "g", "Lso/w;", "getViewBinding", "()Lso/w;", "viewBinding", "h", "Landroidx/recyclerview/widget/RecyclerView$s;", "i", "Lcom/transsion/postdetail/viewmodel/CommentViewModel;", "mCommentViewModel", "j", "Z", "k", "Ljava/lang/String;", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "l", "getPageFrom", "setPageFrom", "m", "mPostId", "n", "mAuthorId", "o", "Lkotlin/jvm/functions/Function0;", "getOnNegativeFeedbackSuccess", "()Lkotlin/jvm/functions/Function0;", "setOnNegativeFeedbackSuccess", "onNegativeFeedbackSuccess", "p", "getOnNegativeFeedbackClick", "setOnNegativeFeedbackClick", "onNegativeFeedbackClick", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class PostBaseItemView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final int f58842a;

    /* renamed from: b  reason: collision with root package name */
    private final int f58843b;

    /* renamed from: c  reason: collision with root package name */
    private final int f58844c;

    /* renamed from: d  reason: collision with root package name */
    private final int f58845d;

    /* renamed from: e  reason: collision with root package name */
    private final int f58846e;

    /* renamed from: f  reason: collision with root package name */
    private final int f58847f;

    /* renamed from: g  reason: collision with root package name */
    private final w f58848g;

    /* renamed from: h  reason: collision with root package name */
    private RecyclerView.s f58849h;

    /* renamed from: i  reason: collision with root package name */
    private CommentViewModel f58850i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f58851j;

    /* renamed from: k  reason: collision with root package name */
    private String f58852k;

    /* renamed from: l  reason: collision with root package name */
    private String f58853l;

    /* renamed from: m  reason: collision with root package name */
    private String f58854m;

    /* renamed from: n  reason: collision with root package name */
    private String f58855n;

    /* renamed from: o  reason: collision with root package name */
    private Function0 f58856o;

    /* renamed from: p  reason: collision with root package name */
    private Function0 f58857p;

    /* compiled from: source */
    public static final class a extends DiffUtil.e {
        a() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(Image image, Image image2) {
            Intrinsics.h(image, "oldItem");
            Intrinsics.h(image2, "newItem");
            return Intrinsics.c(image.getUrl(), image2.getUrl());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(Image image, Image image2) {
            Intrinsics.h(image, "oldItem");
            Intrinsics.h(image2, "newItem");
            return Intrinsics.c(image.getUrl(), image2.getUrl());
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostBaseItemView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void F(CommentBean commentBean, PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        if (!m.f34545a.e()) {
            b.f35468a.d(R$string.base_net_err);
            return;
        }
        Boolean likeStatu = commentBean.getLikeStatu();
        Boolean bool = Boolean.TRUE;
        boolean c11 = Intrinsics.c(likeStatu, bool);
        AppCompatImageView appCompatImageView = this.f58848g.f63577h;
        if (appCompatImageView != null) {
            if (appCompatImageView.isEnabled()) {
                appCompatImageView.setEnabled(false);
                commentBean.setLikeStatu(Boolean.FALSE);
                if (commentBean.getLikeCnt() > 0) {
                    commentBean.setLikeCnt(commentBean.getLikeCnt() - 1);
                }
            } else {
                appCompatImageView.setEnabled(true);
                commentBean.setLikeStatu(bool);
                commentBean.setLikeCnt(commentBean.getLikeCnt() + 1);
            }
        }
        AppCompatTextView appCompatTextView = this.f58848g.f63589t;
        if (appCompatTextView != null) {
            if (commentBean.getLikeCnt() == 0) {
                str2 = "";
            } else {
                str2 = j.a((long) commentBean.getLikeCnt());
            }
            appCompatTextView.setText(str2);
        }
        String commentId = commentBean.getCommentId();
        if (commentId != null) {
            if (this.f58850i == null) {
                G();
            }
            CommentLikeBody commentLikeBody = new CommentLikeBody(commentId, Integer.valueOf(c11 ? 1 : 0));
            if (c11) {
                str = "dislike_hot_comment";
            } else {
                str = "like_hot_comment";
            }
            I(str, postSubjectItem);
            in.b bVar = new in.b(!c11, commentId, commentBean.getLikeCnt());
            String name = in.b.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, bVar, 0);
            CommentViewModel commentViewModel = this.f58850i;
            if (commentViewModel != null) {
                commentViewModel.q(commentLikeBody);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        if ((r0 instanceof androidx.lifecycle.y0) != false) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void G() {
        /*
            r3 = this;
            com.transsion.postdetail.viewmodel.CommentViewModel r0 = r3.f58850i
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            android.content.Context r0 = r3.getContext()
            boolean r1 = r0 instanceof androidx.lifecycle.y0
            r2 = 0
            if (r1 == 0) goto L_0x0011
            androidx.lifecycle.y0 r0 = (androidx.lifecycle.y0) r0
            goto L_0x0012
        L_0x0011:
            r0 = r2
        L_0x0012:
            if (r0 != 0) goto L_0x001c
            androidx.fragment.app.FragmentActivity r0 = r3.E()
            boolean r1 = r0 instanceof androidx.lifecycle.y0
            if (r1 == 0) goto L_0x001d
        L_0x001c:
            r2 = r0
        L_0x001d:
            if (r2 == 0) goto L_0x002e
            androidx.lifecycle.v0 r0 = new androidx.lifecycle.v0
            r0.<init>((androidx.lifecycle.y0) r2)
            java.lang.Class<com.transsion.postdetail.viewmodel.CommentViewModel> r1 = com.transsion.postdetail.viewmodel.CommentViewModel.class
            androidx.lifecycle.t0 r0 = r0.a(r1)
            com.transsion.postdetail.viewmodel.CommentViewModel r0 = (com.transsion.postdetail.viewmodel.CommentViewModel) r0
            r3.f58850i = r0
        L_0x002e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PostBaseItemView.G():void");
    }

    private final void H(PostSubjectItem postSubjectItem) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer subjectType;
        String postId = postSubjectItem.getPostId();
        String str7 = "";
        if (postId == null) {
            postId = str7;
        }
        Pair a11 = TuplesKt.a("post_id", postId);
        Pair a12 = TuplesKt.a(WebConstants.PAGE_FROM, this.f58853l);
        Pair a13 = TuplesKt.a("module_name", "hot_comment");
        Pair a14 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        User user = postSubjectItem.getUser();
        if (user == null || (str = user.getUserId()) == null) {
            str = str7;
        }
        Pair a15 = TuplesKt.a("user_id", str);
        Group group = postSubjectItem.getGroup();
        if (group == null || (str2 = group.getGroupId()) == null) {
            str2 = str7;
        }
        Pair a16 = TuplesKt.a("group_id", str2);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str3 = subject.getSubjectId()) == null) {
            str3 = str7;
        }
        Pair a17 = TuplesKt.a("subject_id", str3);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str4 = subjectType.toString()) == null) {
            str4 = str7;
        }
        Pair a18 = TuplesKt.a("subject_type", str4);
        if (postSubjectItem.getBuiltIn()) {
            str5 = "1";
        } else {
            str5 = "0";
        }
        Pair a19 = TuplesKt.a("builtin", str5);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str6 = media.getMediaType()) == null) {
            str6 = MediaType.TEXT.getValue();
        }
        Pair a20 = TuplesKt.a("post_media_type", str6);
        String ops = postSubjectItem.getOps();
        if (ops != null) {
            str7 = ops;
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, TuplesKt.a("ops", str7));
        String str8 = this.f58852k;
        if (str8 != null) {
            i.f61672a.D(str8, m11);
        }
    }

    private final void I(String str, PostSubjectItem postSubjectItem) {
        String str2;
        String str3;
        String groupId;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        CommentBean hotComment = postSubjectItem.getHotComment();
        String str4 = "";
        if (hotComment == null || (str2 = hotComment.getCommentId()) == null) {
            str2 = str4;
        }
        hashMap.put("comment_id", str2);
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = str4;
        }
        hashMap.put("post_id", postId);
        String ops = postSubjectItem.getOps();
        if (ops == null) {
            ops = str4;
        }
        hashMap.put("ops", ops);
        Group group = postSubjectItem.getGroup();
        if (!(group == null || (groupId = group.getGroupId()) == null)) {
            str4 = groupId;
        }
        hashMap.put("group_id", str4);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str3 = media.getMediaType()) == null) {
            str3 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str3);
        String str5 = this.f58853l;
        if (!(str5 == null || str5.length() == 0)) {
            String str6 = this.f58853l;
            Intrinsics.e(str6);
            hashMap.put(WebConstants.PAGE_FROM, str6);
        }
        String str7 = this.f58852k;
        if (str7 != null) {
            com.transsion.baselib.helper.a.f52514a.i(str7, hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit J() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit M() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit N() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit O() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void R(PostBaseItemView postBaseItemView, CommentBean commentBean, PostSubjectItem postSubjectItem, View view) {
        postBaseItemView.F(commentBean, postSubjectItem);
    }

    /* access modifiers changed from: private */
    public static final Unit S(CommentBean commentBean, PostBaseItemView postBaseItemView, in.b bVar) {
        String str;
        Intrinsics.h(bVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (Intrinsics.c(bVar.a(), commentBean.getCommentId())) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = bVar.a();
            a.C0299a.r(aVar, "hotCommentLikeEvent", new String[]{"commentId=" + a11}, false, 4, (Object) null);
            commentBean.setLikeStatu(Boolean.valueOf(bVar.c()));
            commentBean.setLikeCnt(bVar.b());
            AppCompatTextView appCompatTextView = postBaseItemView.f58848g.f63589t;
            if (appCompatTextView != null) {
                if (bVar.b() == 0) {
                    str = "";
                } else {
                    str = j.a((long) bVar.b());
                }
                appCompatTextView.setText(str);
            }
            AppCompatImageView appCompatImageView = postBaseItemView.f58848g.f63577h;
            if (appCompatImageView != null) {
                appCompatImageView.setEnabled(bVar.c());
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void T(PostBaseItemView postBaseItemView, String str) {
        AppCompatTextView appCompatTextView = postBaseItemView.f58848g.f63591v;
        Intrinsics.e(appCompatTextView);
        l.h(appCompatTextView, str, 3, (Function2) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void U(PostSubjectItem postSubjectItem, PostBaseItemView postBaseItemView, boolean z10) {
        FirstFrame firstFrame;
        String url;
        int i11;
        int i12;
        String str;
        Cover cover;
        Media media = postSubjectItem.getMedia();
        if (media != null && (firstFrame = media.getFirstFrame()) != null && (url = firstFrame.getUrl()) != null) {
            if (postSubjectItem.getBuiltIn()) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PostBaseItemView$setPostVideo$2$1$1(postBaseItemView, url, (Continuation<? super PostBaseItemView$setPostVideo$2$1$1>) null), 3, (Object) null);
                return;
            }
            f.a aVar = f.f61182a;
            Context context = postBaseItemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b g11 = aVar.m(context).g(url);
            if (z10) {
                i11 = dk.a.b(280);
            } else {
                i11 = dk.a.b(162);
            }
            f.b c11 = g11.c(i11);
            if (z10) {
                i12 = dk.a.b(Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE);
            } else {
                i12 = dk.a.b(280);
            }
            f.b m11 = c11.m(i12);
            Media media2 = postSubjectItem.getMedia();
            if (media2 == null || (cover = media2.getCover()) == null || (str = cover.getThumbnail()) == null) {
                str = "";
            }
            f.b l11 = m11.l(str);
            ShapeableImageView shapeableImageView = postBaseItemView.f58848g.f63585p.f63368d;
            Intrinsics.g(shapeableImageView, "ivCover");
            l11.d(shapeableImageView);
        }
    }

    private final void V() {
        AppCompatImageView appCompatImageView = this.f58848g.f63579j;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new w0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void W(PostBaseItemView postBaseItemView, View view) {
        FragmentActivity E;
        String str;
        String str2;
        if (!c.f52699a.a(view.getId(), 500) && (E = postBaseItemView.E()) != null && (str = postBaseItemView.f58854m) != null) {
            String str3 = postBaseItemView.f58855n;
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3;
            }
            Function0 function0 = postBaseItemView.f58857p;
            if (function0 != null) {
                function0.invoke();
            }
            NegativeFeedbackHelper negativeFeedbackHelper = NegativeFeedbackHelper.f57738a;
            LifecycleCoroutineScope a11 = v.a(E);
            String str4 = postBaseItemView.f58852k;
            if (str4 == null) {
                str4 = "";
            }
            negativeFeedbackHelper.k(str, str2, E, a11, str4, new s0(postBaseItemView));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit X(PostBaseItemView postBaseItemView) {
        Function0 function0 = postBaseItemView.f58856o;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    private final void Y(Function0 function0, PostSubjectItem postSubjectItem) {
        this.f58848g.E.setOnClickListener(new t0(function0));
    }

    /* access modifiers changed from: private */
    public static final void Z(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void b0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void c0(Function0 function0, Function0 function02) {
        this.f58848g.f63595z.setOnClickListener(new n0(function0));
        this.f58848g.f63574e.setOnClickListener(new o0(function0));
        this.f58848g.f63592w.setOnClickListener(new q0(function0));
    }

    /* access modifiers changed from: private */
    public static final void d0(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void e0(Function0 function0, View view) {
        function0.invoke();
    }

    /* access modifiers changed from: private */
    public static final void f0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void g0(Function0 function0, PostSubjectItem postSubjectItem) {
        this.f58848g.G.setOnClickListener(new z0(function0));
        if (postSubjectItem != null) {
            setBottomBarContent(postSubjectItem);
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(Function0 function0, View view) {
        if (!c.f52699a.a(view.getId(), 2000)) {
            function0.invoke();
        }
    }

    private final void i0(Function0 function0, PostSubjectItem postSubjectItem) {
        this.f58848g.f63584o.f63338f.setOnClickListener(new e0(function0));
    }

    /* access modifiers changed from: private */
    public static final void j0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void k0(Function0 function0) {
        View view;
        w wVar = this.f58848g;
        if (wVar != null && (view = wVar.H) != null) {
            view.setOnClickListener(new v0(function0));
        }
    }

    /* access modifiers changed from: private */
    public static final void l0(Function0 function0, View view) {
        function0.invoke();
    }

    private final void m0(Function0 function0, PostSubjectItem postSubjectItem) {
        this.f58848g.f63584o.f63334b.setOnClickListener(new p0(function0));
    }

    /* access modifiers changed from: private */
    public static final void n0(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void setBottomBarClick$default(PostBaseItemView postBaseItemView, PostSubjectItem postSubjectItem, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, int i11, Object obj) {
        Function0 function09;
        Function0 function010;
        Function0 function011;
        Function0 function012;
        Function0 function013;
        Function0 function014;
        Function0 function015;
        Function0 function016;
        int i12 = i11;
        if (obj == null) {
            if ((i12 & 2) != 0) {
                new a1
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000a: CONSTRUCTOR  (r1v4 ? I:com.transsion.postdetail.ui.view.a1) =  call: com.transsion.postdetail.ui.view.a1.<init>():void type: CONSTRUCTOR in method: com.transsion.postdetail.ui.view.PostBaseItemView.setBottomBarClick$default(com.transsion.postdetail.ui.view.PostBaseItemView, com.transsion.moviedetailapi.bean.PostSubjectItem, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.Object):void, dex: classes7.dex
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                    	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v4 ?
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                    	... 41 more
                    */
                /*
                    r0 = r18
                    if (r19 != 0) goto L_0x0070
                    r1 = r0 & 2
                    if (r1 == 0) goto L_0x000e
                    com.transsion.postdetail.ui.view.a1 r1 = new com.transsion.postdetail.ui.view.a1
                    r1.<init>()
                    goto L_0x000f
                L_0x000e:
                    r1 = r10
                L_0x000f:
                    r2 = r0 & 4
                    if (r2 == 0) goto L_0x0019
                    com.transsion.postdetail.ui.view.f0 r2 = new com.transsion.postdetail.ui.view.f0
                    r2.<init>()
                    goto L_0x001a
                L_0x0019:
                    r2 = r11
                L_0x001a:
                    r3 = r0 & 8
                    if (r3 == 0) goto L_0x0024
                    com.transsion.postdetail.ui.view.g0 r3 = new com.transsion.postdetail.ui.view.g0
                    r3.<init>()
                    goto L_0x0025
                L_0x0024:
                    r3 = r12
                L_0x0025:
                    r4 = r0 & 16
                    if (r4 == 0) goto L_0x002f
                    com.transsion.postdetail.ui.view.h0 r4 = new com.transsion.postdetail.ui.view.h0
                    r4.<init>()
                    goto L_0x0030
                L_0x002f:
                    r4 = r13
                L_0x0030:
                    r5 = r0 & 32
                    if (r5 == 0) goto L_0x003a
                    com.transsion.postdetail.ui.view.i0 r5 = new com.transsion.postdetail.ui.view.i0
                    r5.<init>()
                    goto L_0x003b
                L_0x003a:
                    r5 = r14
                L_0x003b:
                    r6 = r0 & 64
                    if (r6 == 0) goto L_0x0045
                    com.transsion.postdetail.ui.view.j0 r6 = new com.transsion.postdetail.ui.view.j0
                    r6.<init>()
                    goto L_0x0046
                L_0x0045:
                    r6 = r15
                L_0x0046:
                    r7 = r0 & 128(0x80, float:1.8E-43)
                    if (r7 == 0) goto L_0x0050
                    com.transsion.postdetail.ui.view.k0 r7 = new com.transsion.postdetail.ui.view.k0
                    r7.<init>()
                    goto L_0x0052
                L_0x0050:
                    r7 = r16
                L_0x0052:
                    r0 = r0 & 256(0x100, float:3.59E-43)
                    if (r0 == 0) goto L_0x005c
                    com.transsion.postdetail.ui.view.l0 r0 = new com.transsion.postdetail.ui.view.l0
                    r0.<init>()
                    goto L_0x005e
                L_0x005c:
                    r0 = r17
                L_0x005e:
                    r10 = r8
                    r11 = r9
                    r12 = r1
                    r13 = r2
                    r14 = r3
                    r15 = r4
                    r16 = r5
                    r17 = r6
                    r18 = r7
                    r19 = r0
                    r10.setBottomBarClick(r11, r12, r13, r14, r15, r16, r17, r18, r19)
                    return
                L_0x0070:
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "Super calls with default arguments not supported in this target, function: setBottomBarClick"
                    r0.<init>(r1)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PostBaseItemView.setBottomBarClick$default(com.transsion.postdetail.ui.view.PostBaseItemView, com.transsion.moviedetailapi.bean.PostSubjectItem, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, java.lang.Object):void");
            }

            private final void setBottomBarContent(PostSubjectItem postSubjectItem) {
                Long l11;
                String str;
                Long l12;
                String str2;
                AppCompatTextView appCompatTextView = this.f58848g.f63593x;
                Stat stat = postSubjectItem.getStat();
                Long l13 = null;
                if (stat != null) {
                    l11 = stat.getLikeCount();
                } else {
                    l11 = null;
                }
                String str3 = "";
                if (l11 == null || l11.longValue() == 0) {
                    str = str3;
                } else {
                    str = j.a(l11.longValue());
                }
                appCompatTextView.setText(str);
                if (Intrinsics.c(postSubjectItem.getHasLike(), Boolean.TRUE)) {
                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_post_like_select, 0, 0, 0);
                } else {
                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_post_like, 0, 0, 0);
                }
                Stat stat2 = postSubjectItem.getStat();
                if (stat2 != null) {
                    l12 = stat2.getCommentCount();
                } else {
                    l12 = null;
                }
                AppCompatTextView appCompatTextView2 = this.f58848g.f63590u;
                if (l12 == null || l12.longValue() == 0) {
                    str2 = str3;
                } else {
                    str2 = j.a(l12.longValue());
                }
                appCompatTextView2.setText(str2);
                Stat stat3 = postSubjectItem.getStat();
                if (stat3 != null) {
                    l13 = stat3.getShareCount();
                }
                AppCompatTextView appCompatTextView3 = this.f58848g.f63594y;
                if (appCompatTextView3 != null) {
                    if (!(l13 == null || l13.longValue() == 0)) {
                        str3 = j.a(l13.longValue());
                    }
                    appCompatTextView3.setText(str3);
                }
            }

            private final void setBottomDownLoadStatus(PostSubjectItem postSubjectItem) {
                String str;
                String str2;
                Media media = postSubjectItem.getMedia();
                String str3 = null;
                if (media != null) {
                    str = media.getMediaType();
                } else {
                    str = null;
                }
                if (!Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                    Media media2 = postSubjectItem.getMedia();
                    if (media2 != null) {
                        str2 = media2.getMediaType();
                    } else {
                        str2 = null;
                    }
                    if (!Intrinsics.c(str2, MediaType.IMAGE.getValue())) {
                        Media media3 = postSubjectItem.getMedia();
                        if (media3 != null) {
                            str3 = media3.getMediaType();
                        }
                        if (!Intrinsics.c(str3, MediaType.IMAGE_SINGLE.getValue())) {
                            View view = this.f58848g.F;
                            if (view != null) {
                                jg.c.g(view);
                            }
                            AppCompatImageView appCompatImageView = this.f58848g.f63580k;
                            if (appCompatImageView != null) {
                                jg.c.g(appCompatImageView);
                                return;
                            }
                            return;
                        }
                    }
                }
                View view2 = this.f58848g.F;
                if (view2 != null) {
                    jg.c.k(view2);
                }
                AppCompatImageView appCompatImageView2 = this.f58848g.f63580k;
                if (appCompatImageView2 != null) {
                    jg.c.k(appCompatImageView2);
                }
            }

            public static /* synthetic */ void setHeaderPostData$default(PostBaseItemView postBaseItemView, PostSubjectItem postSubjectItem, boolean z10, int i11, Object obj) {
                if (obj == null) {
                    if ((i11 & 2) != 0) {
                        z10 = false;
                    }
                    postBaseItemView.setHeaderPostData(postSubjectItem, z10);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderPostData");
            }

            private final void setHotComment(PostSubjectItem postSubjectItem) {
                String str;
                String str2;
                ShapeableImageView shapeableImageView;
                CommentBean hotComment = postSubjectItem.getHotComment();
                if (hotComment != null) {
                    str = hotComment.getContent();
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0 || (this instanceof PostDetailItemView)) {
                    BLConstraintLayout bLConstraintLayout = this.f58848g.f63571b;
                    if (bLConstraintLayout != null) {
                        jg.c.g(bLConstraintLayout);
                        return;
                    }
                    return;
                }
                H(postSubjectItem);
                BLConstraintLayout bLConstraintLayout2 = this.f58848g.f63571b;
                if (bLConstraintLayout2 != null) {
                    jg.c.k(bLConstraintLayout2);
                }
                AppCompatTextView appCompatTextView = this.f58848g.f63587r;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(str);
                }
                String avatarUrl = hotComment.getAvatarUrl();
                String str3 = "";
                if (avatarUrl == null) {
                    avatarUrl = str3;
                }
                if (avatarUrl.length() > 0 && (shapeableImageView = this.f58848g.f63575f) != null) {
                    f.a aVar = f.f61182a;
                    Context context = getContext();
                    Intrinsics.g(context, "getContext(...)");
                    aVar.m(context).g(avatarUrl).m(dk.a.b(20)).c(dk.a.b(20)).d(shapeableImageView);
                }
                Collection imageList = hotComment.getImageList();
                if (imageList == null || imageList.isEmpty()) {
                    ShapeableImageView shapeableImageView2 = this.f58848g.f63572c;
                    if (shapeableImageView2 != null) {
                        jg.c.g(shapeableImageView2);
                    }
                } else {
                    ShapeableImageView shapeableImageView3 = this.f58848g.f63572c;
                    if (shapeableImageView3 != null) {
                        shapeableImageView3.setVisibility(0);
                        f.a aVar2 = f.f61182a;
                        Context context2 = shapeableImageView3.getContext();
                        Intrinsics.g(context2, "getContext(...)");
                        f.b m11 = aVar2.m(context2);
                        List<Cover> imageList2 = hotComment.getImageList();
                        Intrinsics.e(imageList2);
                        Cover cover = imageList2.get(0);
                        if (cover == null || (str2 = cover.getUrl()) == null) {
                            str2 = str3;
                        }
                        m11.g(str2).m(dk.a.b(20)).c(dk.a.b(20)).d(shapeableImageView3);
                    }
                }
                AppCompatTextView appCompatTextView2 = this.f58848g.f63589t;
                if (appCompatTextView2 != null) {
                    if (hotComment.getLikeCnt() != 0) {
                        str3 = j.a((long) hotComment.getLikeCnt());
                    }
                    appCompatTextView2.setText(str3);
                }
                AppCompatImageView appCompatImageView = this.f58848g.f63577h;
                if (appCompatImageView != null) {
                    appCompatImageView.setEnabled(Intrinsics.c(hotComment.getLikeStatu(), Boolean.TRUE));
                }
                View view = this.f58848g.C;
                if (view != null) {
                    view.setOnClickListener(new x0(this, hotComment, postSubjectItem));
                }
                Context context3 = getContext();
                Intrinsics.f(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                y0 y0Var = new y0(hotComment, this);
                FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                String name = in.b.class.getName();
                Intrinsics.g(name, "getName(...)");
                flowEventBus.observeEvent((AppCompatActivity) context3, name, Lifecycle.State.CREATED, y0.c().d(), false, y0Var);
            }

            private final void setPostContent(PostSubjectItem postSubjectItem) {
                String str;
                int i11;
                boolean z10;
                List<Image> image;
                setPostContentDes(postSubjectItem);
                Media media = postSubjectItem.getMedia();
                if (media != null) {
                    str = media.getMediaType();
                } else {
                    str = null;
                }
                if (Intrinsics.c(str, MediaType.TEXT.getValue())) {
                    FrameLayout frameLayout = this.f58848g.f63573d;
                    Intrinsics.g(frameLayout, "flContent");
                    jg.c.g(frameLayout);
                } else if (Intrinsics.c(str, MediaType.IMAGE.getValue())) {
                    FrameLayout frameLayout2 = this.f58848g.f63573d;
                    Intrinsics.g(frameLayout2, "flContent");
                    Media media2 = postSubjectItem.getMedia();
                    int i12 = 0;
                    if (media2 == null || (image = media2.getImage()) == null) {
                        i11 = 0;
                    } else {
                        i11 = image.size();
                    }
                    if (i11 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        i12 = 8;
                    }
                    frameLayout2.setVisibility(i12);
                    setPostImage(postSubjectItem);
                } else if (Intrinsics.c(str, MediaType.AUDIO.getValue())) {
                    FrameLayout frameLayout3 = this.f58848g.f63573d;
                    Intrinsics.g(frameLayout3, "flContent");
                    jg.c.g(frameLayout3);
                } else if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                    FrameLayout frameLayout4 = this.f58848g.f63573d;
                    Intrinsics.g(frameLayout4, "flContent");
                    jg.c.k(frameLayout4);
                    setPostVideo(postSubjectItem);
                } else {
                    FrameLayout frameLayout5 = this.f58848g.f63573d;
                    Intrinsics.g(frameLayout5, "flContent");
                    jg.c.g(frameLayout5);
                }
                setHotComment(postSubjectItem);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
                if (r4 == null) goto L_0x002d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
                if (r4 == null) goto L_0x002d;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private final void setPostContentDes(com.transsion.moviedetailapi.bean.PostSubjectItem r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = r4.getContent()
                    java.lang.String r1 = ""
                    java.lang.String r2 = "tvPostContent"
                    if (r0 == 0) goto L_0x001a
                    int r0 = r0.length()
                    if (r0 != 0) goto L_0x0011
                    goto L_0x001a
                L_0x0011:
                    java.lang.String r4 = r4.getContent()
                    if (r4 != 0) goto L_0x0018
                    goto L_0x002d
                L_0x0018:
                    r1 = r4
                    goto L_0x002d
                L_0x001a:
                    java.lang.String r0 = r4.getTitle()
                    if (r0 == 0) goto L_0x0054
                    int r0 = r0.length()
                    if (r0 != 0) goto L_0x0027
                    goto L_0x0054
                L_0x0027:
                    java.lang.String r4 = r4.getTitle()
                    if (r4 != 0) goto L_0x0018
                L_0x002d:
                    so.w r4 = r3.f58848g
                    androidx.appcompat.widget.AppCompatTextView r4 = r4.f63591v
                    kotlin.jvm.internal.Intrinsics.g(r4, r2)
                    jg.c.k(r4)
                    boolean r4 = r3.f58851j
                    if (r4 == 0) goto L_0x0047
                    so.w r4 = r3.f58848g
                    androidx.appcompat.widget.AppCompatTextView r4 = r4.f63591v
                    kotlin.jvm.internal.Intrinsics.e(r4)
                    r0 = 0
                    com.transsion.baseui.util.l.e(r4, r1, r0)
                    return
                L_0x0047:
                    so.w r4 = r3.f58848g
                    androidx.appcompat.widget.AppCompatTextView r4 = r4.f63591v
                    com.transsion.postdetail.ui.view.r0 r0 = new com.transsion.postdetail.ui.view.r0
                    r0.<init>(r3, r1)
                    r4.post(r0)
                    return
                L_0x0054:
                    so.w r4 = r3.f58848g
                    androidx.appcompat.widget.AppCompatTextView r4 = r4.f63591v
                    kotlin.jvm.internal.Intrinsics.g(r4, r2)
                    jg.c.g(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.view.PostBaseItemView.setPostContentDes(com.transsion.moviedetailapi.bean.PostSubjectItem):void");
            }

            private final void setPostImage(PostSubjectItem postSubjectItem) {
                int i11;
                List<Image> image;
                List<Image> image2;
                Media media = postSubjectItem.getMedia();
                if (media == null || (image2 = media.getImage()) == null) {
                    i11 = 0;
                } else {
                    i11 = image2.size();
                }
                CardView cardView = this.f58848g.f63585p.f63367c;
                Intrinsics.g(cardView, "flVideo");
                jg.c.g(cardView);
                if (i11 == 0) {
                    NoScrollRecyclerView2 noScrollRecyclerView2 = this.f58848g.f63586q;
                    Intrinsics.g(noScrollRecyclerView2, "recyclerViewPost");
                    jg.c.g(noScrollRecyclerView2);
                    return;
                }
                NoScrollRecyclerView2 noScrollRecyclerView22 = this.f58848g.f63586q;
                Intrinsics.g(noScrollRecyclerView22, "recyclerViewPost");
                jg.c.k(noScrollRecyclerView22);
                int i12 = 1;
                if (i11 != 1) {
                    i12 = 2;
                    if (!(i11 == 2 || i11 == 4)) {
                        i12 = 3;
                    }
                }
                Media media2 = postSubjectItem.getMedia();
                if (media2 != null && (image = media2.getImage()) != null) {
                    Context context = getContext();
                    Intrinsics.g(context, "getContext(...)");
                    RoomPostContentImageAdapter roomPostContentImageAdapter = new RoomPostContentImageAdapter(i12, com.transsion.baseui.util.b.a(context), this.f58852k, this.f58853l, postSubjectItem);
                    roomPostContentImageAdapter.R0(new a());
                    NoScrollRecyclerView2 noScrollRecyclerView23 = this.f58848g.f63586q;
                    RecyclerView.s sVar = this.f58849h;
                    if (sVar != null) {
                        noScrollRecyclerView23.setRecycledViewPool(sVar);
                    }
                    noScrollRecyclerView23.setLayoutManager(new NpaGridLayoutManager(noScrollRecyclerView23.getContext(), i12));
                    if (noScrollRecyclerView23.getItemDecorationCount() == 0) {
                        noScrollRecyclerView23.addItemDecoration(new ig.a(dk.a.b(3), dk.a.b(3), 0, 0));
                    }
                    noScrollRecyclerView23.setAdapter(roomPostContentImageAdapter);
                    roomPostContentImageAdapter.n1(image);
                }
            }

            private final void setPostVideo(PostSubjectItem postSubjectItem) {
                int i11;
                int i12;
                int i13;
                int i14;
                int i15;
                int i16;
                int i17;
                boolean z10;
                int i18;
                int i19;
                Video video;
                Integer duration;
                List<Video> video2;
                Video video3;
                Integer height;
                FirstFrame firstFrame;
                Integer height2;
                Cover cover;
                Integer height3;
                List<Video> video4;
                Video video5;
                Integer width;
                FirstFrame firstFrame2;
                Integer width2;
                Cover cover2;
                Integer width3;
                PostFeedVideoView postFeedVideoView;
                NoScrollRecyclerView2 noScrollRecyclerView2 = this.f58848g.f63586q;
                Intrinsics.g(noScrollRecyclerView2, "recyclerViewPost");
                jg.c.g(noScrollRecyclerView2);
                CardView cardView = this.f58848g.f63585p.f63367c;
                Intrinsics.g(cardView, "flVideo");
                jg.c.k(cardView);
                ShapeableImageView shapeableImageView = this.f58848g.f63585p.f63368d;
                Intrinsics.g(shapeableImageView, "ivCover");
                jg.c.k(shapeableImageView);
                BLTextView bLTextView = this.f58848g.f63585p.f63370f;
                Intrinsics.g(bLTextView, "tvVideoDuration");
                jg.c.k(bLTextView);
                AppCompatImageView appCompatImageView = this.f58848g.f63585p.f63369e;
                Intrinsics.g(appCompatImageView, "ivVideoPlay");
                jg.c.k(appCompatImageView);
                FrameLayout frameLayout = this.f58848g.f63585p.f63366b;
                Intrinsics.g(frameLayout, "flPlayer");
                List<Video> list = null;
                int i20 = 0;
                if (frameLayout.getChildCount() != 0) {
                    View childAt = this.f58848g.f63585p.f63366b.getChildAt(0);
                    if (childAt instanceof PostFeedVideoView) {
                        postFeedVideoView = (PostFeedVideoView) childAt;
                    } else {
                        postFeedVideoView = null;
                    }
                    if (postFeedVideoView != null) {
                        postFeedVideoView.removePlayer();
                    }
                }
                Media media = postSubjectItem.getMedia();
                if (media == null || (cover2 = media.getCover()) == null || (width3 = cover2.getWidth()) == null) {
                    i11 = 0;
                } else {
                    i11 = width3.intValue();
                }
                Media media2 = postSubjectItem.getMedia();
                if (media2 == null || (firstFrame2 = media2.getFirstFrame()) == null || (width2 = firstFrame2.getWidth()) == null) {
                    i12 = 0;
                } else {
                    i12 = width2.intValue();
                }
                Media media3 = postSubjectItem.getMedia();
                if (media3 == null || (video4 = media3.getVideo()) == null || (video5 = (Video) CollectionsKt.k0(video4)) == null || (width = video5.getWidth()) == null) {
                    i13 = 0;
                } else {
                    i13 = width.intValue();
                }
                if (i11 > 0) {
                    i14 = i11;
                } else if (i12 > 0) {
                    i14 = i12;
                } else if (i13 > 0) {
                    i14 = i13;
                } else {
                    i14 = 0;
                }
                Media media4 = postSubjectItem.getMedia();
                if (media4 == null || (cover = media4.getCover()) == null || (height3 = cover.getHeight()) == null) {
                    i15 = 0;
                } else {
                    i15 = height3.intValue();
                }
                Media media5 = postSubjectItem.getMedia();
                if (media5 == null || (firstFrame = media5.getFirstFrame()) == null || (height2 = firstFrame.getHeight()) == null) {
                    i16 = 0;
                } else {
                    i16 = height2.intValue();
                }
                Media media6 = postSubjectItem.getMedia();
                if (media6 == null || (video2 = media6.getVideo()) == null || (video3 = (Video) CollectionsKt.k0(video2)) == null || (height = video3.getHeight()) == null) {
                    i17 = 0;
                } else {
                    i17 = height.intValue();
                }
                if (i11 <= 0) {
                    if (i12 > 0) {
                        i15 = i16;
                    } else if (i13 > 0) {
                        i15 = i17;
                    } else {
                        i15 = 0;
                    }
                }
                if (i15 > i14) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ViewGroup.LayoutParams layoutParams = this.f58848g.f63585p.f63367c.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (i14 / i15 < 1) {
                    i18 = this.f58845d - dk.a.b(38);
                } else {
                    i18 = this.f58845d;
                }
                marginLayoutParams.width = i18;
                int i21 = (i15 * i18) / i14;
                if (i21 > (i18 * 36) / 26) {
                    i21 = (i18 * 36) / 26;
                }
                marginLayoutParams.height = i21;
                this.f58848g.f63585p.f63367c.setLayoutParams(marginLayoutParams);
                this.f58848g.f63585p.f63367c.post(new m0(postSubjectItem, this, z10));
                BLTextView bLTextView2 = this.f58848g.f63585p.f63370f;
                Media media7 = postSubjectItem.getMedia();
                if (media7 != null) {
                    list = media7.getVideo();
                }
                if (list != null) {
                    i19 = list.size();
                } else {
                    i19 = 0;
                }
                if (i19 > 0) {
                    if (!(list == null || (video = list.get(0)) == null || (duration = video.getDuration()) == null)) {
                        i20 = duration.intValue();
                    }
                    if (i20 > 0) {
                        bLTextView2.setText(TimeUtilKt.o((long) i20));
                        Intrinsics.e(bLTextView2);
                        jg.c.k(bLTextView2);
                        return;
                    }
                    Intrinsics.e(bLTextView2);
                    jg.c.g(bLTextView2);
                    return;
                }
                Intrinsics.e(bLTextView2);
                jg.c.g(bLTextView2);
            }

            /* access modifiers changed from: protected */
            public final FragmentActivity E() {
                for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                    if (context instanceof FragmentActivity) {
                        return (FragmentActivity) context;
                    }
                }
                return null;
            }

            /* access modifiers changed from: protected */
            public void a0(Function0 function0, PostSubjectItem postSubjectItem) {
                Intrinsics.h(function0, "onClickDownload");
                View view = this.f58848g.F;
                if (view != null) {
                    view.setOnClickListener(new u0(function0));
                }
            }

            /* access modifiers changed from: protected */
            public final int getDp16() {
                return this.f58843b;
            }

            /* access modifiers changed from: protected */
            public final int getDp32() {
                return this.f58844c;
            }

            /* access modifiers changed from: protected */
            public final int getDp36() {
                return this.f58842a;
            }

            public final Function0<Unit> getOnNegativeFeedbackClick() {
                return this.f58857p;
            }

            public final Function0<Unit> getOnNegativeFeedbackSuccess() {
                return this.f58856o;
            }

            /* access modifiers changed from: protected */
            public final String getPageFrom() {
                return this.f58853l;
            }

            /* access modifiers changed from: protected */
            public final String getPageName() {
                return this.f58852k;
            }

            /* access modifiers changed from: protected */
            public final w getViewBinding() {
                return this.f58848g;
            }

            /* access modifiers changed from: protected */
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                G();
            }

            public final void refreshLike(boolean z10, PostSubjectItem postSubjectItem) {
                Long l11;
                String str;
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                AppCompatTextView appCompatTextView = this.f58848g.f63593x;
                Stat stat = postSubjectItem.getStat();
                if (stat != null) {
                    l11 = stat.getLikeCount();
                } else {
                    l11 = null;
                }
                if (l11 == null || l11.longValue() == 0) {
                    str = "";
                } else {
                    str = j.a(l11.longValue());
                }
                appCompatTextView.setText(str);
                if (z10) {
                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_post_like_select, 0, 0, 0);
                } else {
                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_post_like, 0, 0, 0);
                }
            }

            public final void setBottomBarClick(PostSubjectItem postSubjectItem, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, Function0<Unit> function07, Function0<Unit> function08) {
                Intrinsics.h(function0, "onCLickLike");
                Intrinsics.h(function02, "onCLickComment");
                Intrinsics.h(function03, "onCLickShare");
                Intrinsics.h(function04, "onCLickSubject");
                Intrinsics.h(function05, "onCLickGroup");
                Intrinsics.h(function06, "onClickDownload");
                Intrinsics.h(function07, "onCLickHeader");
                Intrinsics.h(function08, "onClickNegativeFeedback");
                g0(function0, postSubjectItem);
                Y(function02, postSubjectItem);
                k0(function03);
                a0(function06, postSubjectItem);
                m0(function04, postSubjectItem);
                i0(function05, postSubjectItem);
                c0(function07, function08);
            }

            public void setBottomRoomModuleData(PostSubjectItem postSubjectItem) {
                String str;
                String str2;
                Cover cover;
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                AppCompatTextView appCompatTextView = this.f58848g.f63584o.f63339g;
                Group group = postSubjectItem.getGroup();
                String str3 = null;
                if (group != null) {
                    str = group.getName();
                } else {
                    str = null;
                }
                appCompatTextView.setText(str);
                if (postSubjectItem.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PostBaseItemView$setBottomRoomModuleData$1(postSubjectItem, this, (Continuation<? super PostBaseItemView$setBottomRoomModuleData$1>) null), 3, (Object) null);
                    return;
                }
                f.a aVar = f.f61182a;
                Context context = getContext();
                Intrinsics.g(context, "getContext(...)");
                f.b m11 = aVar.m(context);
                Group group2 = postSubjectItem.getGroup();
                if (group2 == null || (str2 = group2.getAvatar()) == null) {
                    Group group3 = postSubjectItem.getGroup();
                    if (!(group3 == null || (cover = group3.getCover()) == null)) {
                        str3 = cover.getUrl();
                    }
                    if (str3 == null) {
                        str2 = "";
                    } else {
                        str2 = str3;
                    }
                }
                f.b c11 = m11.g(str2).m(this.f58844c).c(this.f58844c);
                ShapeableImageView shapeableImageView = this.f58848g.f63584o.f63335c;
                Intrinsics.g(shapeableImageView, "ivRoomCover");
                c11.d(shapeableImageView);
            }

            public void setBottomSubjectAndRoomVisibility(boolean z10, boolean z11) {
                int i11;
                int i12;
                int i13;
                int i14 = 8;
                if (g.f50097a.b()) {
                    BLLinearLayout b11 = this.f58848g.f63584o.getRoot();
                    Intrinsics.g(b11, "getRoot(...)");
                    if (z11) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    b11.setVisibility(i13);
                    ConstraintLayout constraintLayout = this.f58848g.f63584o.f63334b;
                    Intrinsics.g(constraintLayout, "clSubjectContent");
                    jg.c.g(constraintLayout);
                    View view = this.f58848g.f63584o.f63345m;
                    Intrinsics.g(view, "vSubjectRoomLine");
                    jg.c.g(view);
                    LinearLayout linearLayout = this.f58848g.f63584o.f63338f;
                    Intrinsics.g(linearLayout, "llRoomTag");
                    if (z11) {
                        i14 = 0;
                    }
                    linearLayout.setVisibility(i14);
                } else if (z10) {
                    BLLinearLayout b12 = this.f58848g.f63584o.getRoot();
                    Intrinsics.g(b12, "getRoot(...)");
                    jg.c.k(b12);
                    ConstraintLayout constraintLayout2 = this.f58848g.f63584o.f63334b;
                    Intrinsics.g(constraintLayout2, "clSubjectContent");
                    jg.c.k(constraintLayout2);
                    View view2 = this.f58848g.f63584o.f63345m;
                    Intrinsics.g(view2, "vSubjectRoomLine");
                    if (z11) {
                        i12 = 0;
                    } else {
                        i12 = 8;
                    }
                    view2.setVisibility(i12);
                    LinearLayout linearLayout2 = this.f58848g.f63584o.f63338f;
                    Intrinsics.g(linearLayout2, "llRoomTag");
                    if (z11) {
                        i14 = 0;
                    }
                    linearLayout2.setVisibility(i14);
                } else {
                    BLLinearLayout b13 = this.f58848g.f63584o.getRoot();
                    Intrinsics.g(b13, "getRoot(...)");
                    if (z11) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    b13.setVisibility(i11);
                    ConstraintLayout constraintLayout3 = this.f58848g.f63584o.f63334b;
                    Intrinsics.g(constraintLayout3, "clSubjectContent");
                    jg.c.g(constraintLayout3);
                    View view3 = this.f58848g.f63584o.f63345m;
                    Intrinsics.g(view3, "vSubjectRoomLine");
                    jg.c.g(view3);
                    LinearLayout linearLayout3 = this.f58848g.f63584o.f63338f;
                    Intrinsics.g(linearLayout3, "llRoomTag");
                    if (z11) {
                        i14 = 0;
                    }
                    linearLayout3.setVisibility(i14);
                }
            }

            public void setBottomSubjectModuleData(PostSubjectItem postSubjectItem) {
                String str;
                Integer num;
                String str2;
                boolean z10;
                int i11;
                Subject subject;
                String genre;
                List S0;
                String str3;
                String str4;
                String str5;
                Cover cover;
                Cover cover2;
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                String str6 = null;
                String str7 = "";
                if (postSubjectItem.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PostBaseItemView$setBottomSubjectModuleData$1(postSubjectItem, this, (Continuation<? super PostBaseItemView$setBottomSubjectModuleData$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    Subject subject2 = postSubjectItem.getSubject();
                    if (subject2 == null || (cover2 = subject2.getCover()) == null || (str4 = cover2.getUrl()) == null) {
                        str4 = str7;
                    }
                    f.b c11 = m11.g(str4).m(this.f58844c).c(this.f58844c);
                    Subject subject3 = postSubjectItem.getSubject();
                    if (subject3 == null || (cover = subject3.getCover()) == null || (str5 = cover.getThumbnail()) == null) {
                        str5 = str7;
                    }
                    f.b l11 = c11.l(str5);
                    ShapeableImageView shapeableImageView = this.f58848g.f63584o.f63336d;
                    Intrinsics.g(shapeableImageView, "ivSubjectCover");
                    l11.d(shapeableImageView);
                }
                AppCompatTextView appCompatTextView = this.f58848g.f63584o.f63342j;
                Subject subject4 = postSubjectItem.getSubject();
                if (subject4 == null || (str = subject4.getTitle()) == null) {
                    str = str7;
                }
                appCompatTextView.setText(str);
                Subject subject5 = postSubjectItem.getSubject();
                if (subject5 != null) {
                    num = subject5.getSubjectType();
                } else {
                    num = null;
                }
                this.f58848g.f63584o.f63337e.setImageResource(com.transsion.moviedetailapi.g.a(num));
                Subject subject6 = postSubjectItem.getSubject();
                if (subject6 != null) {
                    str2 = subject6.getReleaseDate();
                } else {
                    str2 = null;
                }
                Date l12 = c0.l(str2, "yyyy-MM-dd");
                Calendar instance = Calendar.getInstance();
                instance.setTime(l12);
                boolean z11 = true;
                this.f58848g.f63584o.f63340h.setText(String.valueOf(instance.get(1)));
                Subject subject7 = postSubjectItem.getSubject();
                if (subject7 != null) {
                    str6 = subject7.getGenre();
                }
                if (!(str6 == null || str6.length() == 0 || (subject = postSubjectItem.getSubject()) == null || (genre = subject.getGenre()) == null || (S0 = StringsKt.S0(genre, new String[]{", "}, false, 0, 6, (Object) null)) == null || (str3 = (String) CollectionsKt.k0(S0)) == null)) {
                    str7 = str3;
                }
                AppCompatTextView appCompatTextView2 = this.f58848g.f63584o.f63341i;
                Intrinsics.g(appCompatTextView2, "tvSubjectGenre");
                int i12 = 0;
                if (str7.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                appCompatTextView2.setVisibility(i11);
                AppCompatTextView appCompatTextView3 = this.f58848g.f63584o.f63341i;
                Intrinsics.g(appCompatTextView3, "tvSubjectGenre");
                if (str7.length() <= 0) {
                    z11 = false;
                }
                if (!z11) {
                    i12 = 8;
                }
                appCompatTextView3.setVisibility(i12);
                this.f58848g.f63584o.f63341i.setText(str7);
            }

            public final void setCommentCount(long j11) {
                AppCompatTextView appCompatTextView;
                String str;
                w wVar = this.f58848g;
                if (wVar != null && (appCompatTextView = wVar.f63590u) != null) {
                    if (j11 == 0) {
                        str = "";
                    } else {
                        str = j.a(j11);
                    }
                    appCompatTextView.setText(str);
                }
            }

            public final void setCommentViewModel(CommentViewModel commentViewModel) {
                this.f58850i = commentViewModel;
            }

            public final void setContentMaxLine() {
                this.f58848g.f63591v.setMaxLines(Integer.MAX_VALUE);
            }

            public final void setData(PostSubjectItem postSubjectItem) {
                String str;
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                this.f58854m = postSubjectItem.getPostId();
                User user = postSubjectItem.getUser();
                if (user != null) {
                    str = user.getUserId();
                } else {
                    str = null;
                }
                this.f58855n = str;
                setBottomDownLoadStatus(postSubjectItem);
                setHeaderData(postSubjectItem);
                setPostContent(postSubjectItem);
                setSubjectAndRoomContent(postSubjectItem);
                setBottomBarContent(postSubjectItem);
                V();
            }

            public abstract void setHeaderData(PostSubjectItem postSubjectItem);

            public void setHeaderPostData(PostSubjectItem postSubjectItem, boolean z10) {
                long j11;
                String str;
                Long x10;
                String nickname;
                String str2;
                Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
                String str3 = "";
                if (postSubjectItem.getBuiltIn()) {
                    t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PostBaseItemView$setHeaderPostData$1(postSubjectItem, this, (Continuation<? super PostBaseItemView$setHeaderPostData$1>) null), 3, (Object) null);
                } else {
                    f.a aVar = f.f61182a;
                    Context context = getContext();
                    Intrinsics.g(context, "getContext(...)");
                    f.b m11 = aVar.m(context);
                    User user = postSubjectItem.getUser();
                    if (user == null || (str2 = user.getAvatar()) == null) {
                        str2 = str3;
                    }
                    f.b c11 = m11.g(str2).m(this.f58843b).c(this.f58843b);
                    ShapeableImageView shapeableImageView = this.f58848g.f63583n;
                    Intrinsics.g(shapeableImageView, "ivUserAvatar2");
                    c11.d(shapeableImageView);
                }
                AppCompatTextView appCompatTextView = this.f58848g.f63595z;
                User user2 = postSubjectItem.getUser();
                if (!(user2 == null || (nickname = user2.getNickname()) == null)) {
                    str3 = nickname;
                }
                appCompatTextView.setText(str3);
                AppCompatTextView appCompatTextView2 = this.f58848g.f63592w;
                String createdAt = postSubjectItem.getCreatedAt();
                if (createdAt == null || (x10 = StringsKt.x(createdAt)) == null) {
                    j11 = 0;
                } else {
                    j11 = x10.longValue();
                }
                appCompatTextView2.setText(n.b(j11));
                if (!this.f58851j) {
                    AppCompatImageView appCompatImageView = this.f58848g.f63579j;
                    if (appCompatImageView != null) {
                        jg.c.k(appCompatImageView);
                    }
                } else {
                    AppCompatImageView appCompatImageView2 = this.f58848g.f63579j;
                    if (appCompatImageView2 != null) {
                        jg.c.g(appCompatImageView2);
                    }
                }
                View view = this.f58848g.D;
                Intrinsics.g(view, "vLocationLine");
                jg.c.g(view);
                String poiName = postSubjectItem.getPoiName();
                if (poiName == null || poiName.length() == 0) {
                    AppCompatImageView appCompatImageView3 = this.f58848g.f63578i;
                    Intrinsics.g(appCompatImageView3, "ivLocationIcon");
                    jg.c.g(appCompatImageView3);
                    AppCompatTextView appCompatTextView3 = this.f58848g.A;
                    Intrinsics.g(appCompatTextView3, "tvUserNameOrLocation");
                    jg.c.g(appCompatTextView3);
                    return;
                }
                AppCompatTextView appCompatTextView4 = this.f58848g.A;
                Intrinsics.g(appCompatTextView4, "tvUserNameOrLocation");
                jg.c.k(appCompatTextView4);
                AppCompatImageView appCompatImageView4 = this.f58848g.f63578i;
                Intrinsics.g(appCompatImageView4, "ivLocationIcon");
                jg.c.k(appCompatImageView4);
                String distanceStr = postSubjectItem.getDistanceStr();
                if (distanceStr == null || distanceStr.length() == 0 || !z10) {
                    str = postSubjectItem.getPoiName();
                } else {
                    str = postSubjectItem.getPoiName() + " " + postSubjectItem.getDistanceStr();
                }
                this.f58848g.A.setText(str);
            }

            public final void setIsDetail(boolean z10) {
                this.f58851j = z10;
            }

            public final void setOnNegativeFeedbackClick(Function0<Unit> function0) {
                this.f58857p = function0;
            }

            public final void setOnNegativeFeedbackSuccess(Function0<Unit> function0) {
                this.f58856o = function0;
            }

            public final void setPage(String str, String str2) {
                this.f58852k = str;
                this.f58853l = str2;
            }

            /* access modifiers changed from: protected */
            public final void setPageFrom(String str) {
                this.f58853l = str;
            }

            /* access modifiers changed from: protected */
            public final void setPageName(String str) {
                this.f58852k = str;
            }

            public final void setRecycledViewPool(RecyclerView.s sVar) {
                Intrinsics.h(sVar, "rvPool");
                this.f58849h = sVar;
            }

            public abstract void setSubjectAndRoomContent(PostSubjectItem postSubjectItem);

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public PostBaseItemView(Context context, AttributeSet attributeSet) {
                this(context, attributeSet, 0);
                Intrinsics.h(context, "context");
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public PostBaseItemView(Context context, AttributeSet attributeSet, int i11) {
                super(context, attributeSet, i11);
                Intrinsics.h(context, "context");
                this.f58842a = dk.a.b(36);
                this.f58843b = dk.a.b(16);
                this.f58844c = dk.a.b(32);
                Context context2 = getContext();
                Intrinsics.g(context2, "getContext(...)");
                this.f58845d = com.transsion.baseui.util.b.a(context2) ? dk.a.b(300) : y.e() - dk.a.b(72);
                this.f58846e = dk.a.b(78);
                this.f58847f = dk.a.b(280);
                View.inflate(getContext(), R$layout.item_provider_room_post_base_layout, this);
                setPadding(0, 0, 0, dk.a.b(4));
                w a11 = w.a(this);
                Intrinsics.g(a11, "bind(...)");
                this.f58848g = a11;
            }
        }
