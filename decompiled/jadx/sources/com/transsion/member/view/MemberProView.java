package com.transsion.member.view;

import ak.k;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.member.MemberViewModel;
import com.transsion.member.ObserveLoginAction;
import com.transsion.member.R$string;
import com.transsion.member.adapter.e;
import com.transsion.member.promotion.PromotionSelectionHelper;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberFeatureData;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import com.transsion.web.api.WebConstants;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import hj.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import wm.u;
import zm.f;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0001`B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ[\u0010\u0019\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u001c\b\u0002\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0017¢\u0006\u0004\b,\u0010*J\u0015\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0017¢\u0006\u0004\b.\u0010*J\u0015\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u0017¢\u0006\u0004\b0\u0010*J\u0015\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020\u0017¢\u0006\u0004\b2\u0010*J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010\u001eJ+\u00109\u001a\u00020\r2\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\u000e\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000104¢\u0006\u0004\b9\u0010:J\u001d\u0010=\u001a\u00020\r2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;04H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010\u001eJ\u0017\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u001eJ\u000f\u0010I\u001a\u00020\rH\u0002¢\u0006\u0004\bI\u0010\u001eJ\u0019\u0010L\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010JH\u0002¢\u0006\u0004\bL\u0010MJ!\u0010P\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00172\b\b\u0002\u0010O\u001a\u00020DH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\rH\u0002¢\u0006\u0004\bR\u0010\u001eJ\u000f\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\bS\u0010\u001eJ\u000f\u0010T\u001a\u00020\rH\u0002¢\u0006\u0004\bT\u0010\u001eJ\u000f\u0010U\u001a\u00020\rH\u0002¢\u0006\u0004\bU\u0010\u001eJ\u0011\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u0017H\u0002¢\u0006\u0004\bZ\u0010*J+\u0010]\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00172\b\u0010[\u001a\u0004\u0018\u00010\u00072\b\u0010\\\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020_8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001b\u0010h\u001a\u00020c8BX\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR*\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001d\u0010t\u001a\u0004\u0018\u00010p8BX\u0002¢\u0006\f\n\u0004\bq\u0010e\u001a\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010xR\u0018\u0010|\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010~\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010}R\u0017\u0010\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010R\u0019\u0010\u0001\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u0018\u0010\u0001\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010R\u0017\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bU\u0010\u0001R\u0017\u0010-\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bS\u0010\u0001R\u0017\u0010(\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b]\u0010\u0001R\u0017\u0010/\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u0001R\u0017\u00101\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bW\u0010\u0001R\u0018\u0010+\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bP\u0010\u0001R \u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010e\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\"\u0010\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/member/view/MemberProView;", "Landroid/widget/LinearLayout;", "Ldz/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/app/Activity;", "activity", "", "setActivity", "(Landroid/app/Activity;)V", "Lkotlin/Function0;", "onClose", "onPurchaseSucceed", "Lcom/transsion/memberapi/MemberSource;", "source", "Lkotlin/Function2;", "Landroidx/fragment/app/DialogFragment;", "", "showDialog", "init", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/MemberSource;Lkotlin/jvm/functions/Function2;)V", "getScreenState", "()I", "onDestroy", "()V", "screenState", "setScreenState", "(I)V", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "Lzm/f;", "listener", "setOnPurchaseListener", "(Lzm/f;)V", "traceId", "setTraceId", "(Ljava/lang/String;)V", "moduleName", "setModuleName", "sceneId", "setSceneId", "subjectId", "setSubjectId", "pageName", "setPageName", "updateZeroTreasureState", "", "Lcom/transsion/memberapi/MemberPriceItem;", "data", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItems", "setMemberGoodsData", "(Ljava/util/List;Ljava/util/List;)V", "Lcom/transsion/memberapi/MemberFeatureData;", "featureData", "setFeatureData", "(Ljava/util/List;)V", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "onLogin", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "onLogout", "", "isVisible", "onVisibilityAggregated", "(Z)V", "l", "i", "Lcom/transsion/memberapi/MemberDetail;", "detail", "setMemberDetail", "(Lcom/transsion/memberapi/MemberDetail;)V", "productId", "isSubscription", "w", "(Ljava/lang/String;Z)V", "k", "q", "h", "p", "Landroidx/appcompat/app/AppCompatActivity;", "t", "()Landroidx/appcompat/app/AppCompatActivity;", "skuId", "s", "code", "message", "r", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lwm/u;", "a", "Lwm/u;", "binding", "Lcom/transsion/member/MemberViewModel;", "b", "Lkotlin/Lazy;", "getMemberViewModel", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "c", "Lkotlin/jvm/functions/Function0;", "d", "e", "Lcom/transsion/memberapi/MemberSource;", "f", "Lkotlin/jvm/functions/Function2;", "Lcom/transsnet/loginapi/ILoginApi;", "g", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/memberapi/MemberDetail;", "memberDetail", "Lcom/transsion/member/adapter/e;", "Lcom/transsion/member/adapter/e;", "memberGoodsInfoAdapter", "j", "Lcom/transsion/memberapi/MemberPriceItem;", "selectedSkuItem", "Lcom/transsion/memberapi/SkuPromotionItem;", "selectedPromotionItem", "Z", "countDownFinished", "m", "I", "defaultSelectedPosition", "n", "shouldRefreshPurchasedInfo", "o", "isPremium", "Ljava/lang/String;", "u", "v", "orderId", "Ljava/lang/Boolean;", "lastVisible", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "x", "getMLoadingDialog", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "mLoadingDialog", "y", "Lzm/f;", "purchaseListener", "Ljava/lang/ref/WeakReference;", "z", "Ljava/lang/ref/WeakReference;", "hostActivity", "Companion", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberProView extends LinearLayout implements dz.a {
    public static final int $stable = 8;
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int SCREEN_ALL = 0;
    public static final int SCREEN_HALF = 1;

    /* renamed from: a  reason: collision with root package name */
    private final u f55725a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f55726b;

    /* renamed from: c  reason: collision with root package name */
    private Function0 f55727c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public Function0 f55728d;

    /* renamed from: e  reason: collision with root package name */
    private MemberSource f55729e;

    /* renamed from: f  reason: collision with root package name */
    private Function2 f55730f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f55731g;

    /* renamed from: h  reason: collision with root package name */
    private MemberDetail f55732h;

    /* renamed from: i  reason: collision with root package name */
    private e f55733i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public MemberPriceItem f55734j;

    /* renamed from: k  reason: collision with root package name */
    private SkuPromotionItem f55735k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f55736l;

    /* renamed from: m  reason: collision with root package name */
    private int f55737m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f55738n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f55739o;

    /* renamed from: p  reason: collision with root package name */
    private int f55740p;

    /* renamed from: q  reason: collision with root package name */
    private String f55741q;

    /* renamed from: r  reason: collision with root package name */
    private String f55742r;

    /* renamed from: s  reason: collision with root package name */
    private String f55743s;

    /* renamed from: t  reason: collision with root package name */
    private String f55744t;

    /* renamed from: u  reason: collision with root package name */
    private String f55745u;

    /* renamed from: v  reason: collision with root package name */
    private String f55746v;

    /* renamed from: w  reason: collision with root package name */
    private Boolean f55747w;

    /* renamed from: x  reason: collision with root package name */
    private final Lazy f55748x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public f f55749y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public WeakReference f55750z;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f55751a;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.memberapi.MemberSource[] r0 = com.transsion.memberapi.MemberSource.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_LANDSCAPE_PLAY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_HDDL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_AD_DIALOG     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_DOWNLOAD_DIALOG     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.memberapi.MemberSource r1 = com.transsion.memberapi.MemberSource.SOURCE_MULTI_DL     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f55751a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.MemberProView.b.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberProView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final BaseMemberLoadingDialog getMLoadingDialog() {
        return (BaseMemberLoadingDialog) this.f55748x.getValue();
    }

    /* access modifiers changed from: private */
    public final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f55731g.getValue();
    }

    private final MemberViewModel getMemberViewModel() {
        return (MemberViewModel) this.f55726b.getValue();
    }

    private final void h() {
        String str;
        int i11;
        String str2;
        if (this.f55739o) {
            str = getContext().getString(R$string.member_successfully_renewed);
        } else {
            str = getContext().getString(R$string.member_successfully_upgraded_to_premium);
        }
        Intrinsics.e(str);
        MemberSource memberSource = this.f55729e;
        if (memberSource == null) {
            i11 = -1;
        } else {
            i11 = b.f55751a[memberSource.ordinal()];
        }
        switch (i11) {
            case 1:
                str2 = getContext().getString(R$string.member_back_to_watch);
                break;
            case 2:
                str2 = getContext().getString(R$string.member_back);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                str2 = getContext().getString(R$string.member_back_to_download);
                break;
            default:
                str2 = getContext().getString(R$string.member_explore_now);
                break;
        }
        Intrinsics.e(str2);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MemberProView$handlePurchaseSucceed$1(this, str, str2, (Continuation<? super MemberProView$handlePurchaseSucceed$1>) null), 3, (Object) null);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.a(iMemberApi, (Function0) null, 1, (Object) null);
        }
        ObserveLoginAction.f1963c.a().i();
    }

    private final void i() {
        GradientTextView gradientTextView = this.f55725a.f64208q;
        Intrinsics.g(gradientTextView, "tvPayBtn");
        c.c(gradientTextView, 0, new a0(this), 1, (Object) null);
    }

    public static /* synthetic */ void init$default(MemberProView memberProView, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        if ((i11 & 2) != 0) {
            function02 = null;
        }
        if ((i11 & 4) != 0) {
            memberSource = null;
        }
        if ((i11 & 8) != 0) {
            function2 = null;
        }
        memberProView.init(function0, function02, memberSource, function2);
    }

    /* access modifiers changed from: private */
    public static final Unit j(MemberProView memberProView, View view) {
        Intrinsics.h(view, "it");
        MemberPriceItem memberPriceItem = memberProView.f55734j;
        if (memberPriceItem != null) {
            String skuId = memberPriceItem.getSkuId();
            if (skuId == null) {
                skuId = "";
            }
            x(memberProView, skuId, false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void k() {
        k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", (String) null, 1, (Object) null);
    }

    private final void l() {
        boolean z10;
        int i11;
        Class<IPremiumApi> cls = IPremiumApi.class;
        try {
            Result.Companion companion = Result.Companion;
            boolean z11 = false;
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi != null) {
                z10 = iPremiumApi.k();
            } else {
                z10 = false;
            }
            IPremiumApi iPremiumApi2 = (IPremiumApi) TheRouter.d(cls, new Object[0]);
            if (iPremiumApi2 != null) {
                z11 = iPremiumApi2.u();
            }
            GradientTextView gradientTextView = this.f55725a.f64208q;
            Context context = getContext();
            if (z11) {
                i11 = R$string.member_retention_dialog_renew;
            } else if (z10) {
                i11 = com.tn.lib.widget.R$string.me_vip_upgrade;
            } else {
                i11 = R$string.member_pay_now;
            }
            gradientTextView.setText(context.getString(i11));
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog m() {
        return new BaseMemberLoadingDialog();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi n() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final MemberViewModel o(MemberProView memberProView, Context context) {
        Activity activity;
        androidx.lifecycle.y0 y0Var;
        WeakReference weakReference = memberProView.f55750z;
        androidx.lifecycle.y0 y0Var2 = null;
        if (weakReference != null) {
            activity = (Activity) weakReference.get();
        } else {
            activity = null;
        }
        if (activity instanceof androidx.lifecycle.y0) {
            y0Var = (androidx.lifecycle.y0) activity;
        } else {
            y0Var = null;
        }
        if (y0Var == null) {
            if (context instanceof androidx.lifecycle.y0) {
                y0Var2 = (androidx.lifecycle.y0) context;
            }
            if (y0Var2 != null) {
                y0Var = y0Var2;
            } else {
                throw new IllegalStateException("MemberProView 必须在 ViewModelStoreOwner 上下文中使用，当前 context: " + context.getClass().getSimpleName() + "。若在 Dialog 中使用请先调用 setActivity()。");
            }
        }
        return (MemberViewModel) new v0(y0Var).a(MemberViewModel.class);
    }

    private final void p() {
        getMemberViewModel().w();
    }

    private final void q() {
        if (this.f55738n) {
            h();
            this.f55738n = false;
        }
    }

    /* access modifiers changed from: private */
    public final void r(String str, Integer num, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("sku_id", str);
        hashMap.put("fail_code", String.valueOf(num));
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("fail_message", str2);
        hashMap.put("order_id", this.f55746v);
        hashMap.put("trace_id", this.f55742r);
        hashMap.put("result_type", "result_fail");
        hashMap.put("scene_id", this.f55741q);
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str3 = iPremiumApi.m()) == null) {
            str3 = "non-vip";
        }
        hashMap.put("membership_status", str3);
        i.f61672a.s(this.f55744t, "purchase", hashMap);
    }

    /* access modifiers changed from: private */
    public final void s(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("opt_type", "pay_result");
        hashMap.put("sku_id", str);
        hashMap.put("order_id", this.f55746v);
        hashMap.put("trace_id", this.f55742r);
        hashMap.put("result_type", "result_success");
        hashMap.put("scene_id", this.f55741q);
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str2 = iPremiumApi.m()) == null) {
            str2 = "non-vip";
        }
        hashMap.put("membership_status", str2);
        i.f61672a.s(this.f55744t, "purchase", hashMap);
    }

    private final void setMemberDetail(MemberDetail memberDetail) {
        updateZeroTreasureState();
        q();
    }

    public static /* synthetic */ void setOnClose$default(MemberProView memberProView, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            function0 = null;
        }
        memberProView.setOnClose(function0);
    }

    /* access modifiers changed from: private */
    public final AppCompatActivity t() {
        AppCompatActivity appCompatActivity;
        Context context = getContext();
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity == null || appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
            return null;
        }
        return appCompatActivity;
    }

    /* access modifiers changed from: private */
    public static final Unit u(MemberProView memberProView, MemberPriceItem memberPriceItem, SkuPromotionItem skuPromotionItem, boolean z10, View view) {
        Intrinsics.h(memberPriceItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(view, "<unused var>");
        memberProView.f55734j = memberPriceItem;
        memberProView.f55735k = skuPromotionItem;
        memberProView.f55736l = z10;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v(MemberProView memberProView, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(skuPromotionItem, "it");
        memberProView.f55736l = true;
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [android.app.Activity] */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0043, code lost:
        if (r0 != false) goto L_0x0047;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void w(java.lang.String r12, boolean r13) {
        /*
            r11 = this;
            com.transsion.memberapi.SkuPromotionItem r0 = r11.f55735k
            r1 = 0
            if (r0 == 0) goto L_0x001b
            boolean r0 = r11.f55736l
            if (r0 == 0) goto L_0x001b
            com.tn.lib.widget.toast.core.h r12 = com.tn.lib.widget.toast.core.h.f33286a
            android.content.Context r13 = r11.getContext()
            if (r13 == 0) goto L_0x0017
            int r0 = com.transsion.member.R$string.member_promotion_end
            java.lang.String r1 = r13.getString(r0)
        L_0x0017:
            r12.l(r1)
            return
        L_0x001b:
            com.transsion.memberapi.MemberDetail r0 = r11.f55732h
            r2 = 0
            if (r0 == 0) goto L_0x002b
            com.transsion.memberapi.MemberInfo r0 = r0.getMemberInfo()
            if (r0 == 0) goto L_0x002b
            boolean r0 = r0.isActive()
            goto L_0x002c
        L_0x002b:
            r0 = r2
        L_0x002c:
            r3 = 2
            if (r0 == 0) goto L_0x0046
            com.transsion.memberapi.MemberDetail r0 = r11.f55732h
            r4 = 1
            if (r0 == 0) goto L_0x0042
            com.transsion.memberapi.MemberInfo r0 = r0.getMemberInfo()
            if (r0 == 0) goto L_0x0042
            int r0 = r0.getMemberType()
            if (r0 != r3) goto L_0x0042
            r0 = r4
            goto L_0x0043
        L_0x0042:
            r0 = r2
        L_0x0043:
            if (r0 == 0) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r4 = r2
        L_0x0047:
            r11.f55739o = r4
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "MemberLayoutView before pay isPremium: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            lg.a.C0299a.g(r0, r4, r2, r3, r1)
            com.transsion.memberapi.MemberPriceItem r0 = r11.f55734j
            if (r0 == 0) goto L_0x0068
            java.lang.Double r0 = r0.getPrice()
            goto L_0x0069
        L_0x0068:
            r0 = r1
        L_0x0069:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            com.transsion.memberapi.SkuPromotionItem r2 = r11.f55735k
            if (r2 == 0) goto L_0x00a5
            boolean r3 = r11.f55736l
            if (r3 != 0) goto L_0x00a5
            if (r2 == 0) goto L_0x0084
            com.transsion.memberapi.SkuPromotionSku r0 = r2.getSku()
            if (r0 == 0) goto L_0x0084
            java.lang.Double r0 = r0.getDiscountPrice()
            if (r0 != 0) goto L_0x0094
        L_0x0084:
            com.transsion.memberapi.SkuPromotionItem r0 = r11.f55735k
            if (r0 == 0) goto L_0x0093
            com.transsion.memberapi.SkuPromotionSku r0 = r0.getSku()
            if (r0 == 0) goto L_0x0093
            java.lang.Double r0 = r0.getPrice()
            goto L_0x0094
        L_0x0093:
            r0 = r1
        L_0x0094:
            com.transsion.memberapi.SkuPromotionItem r2 = r11.f55735k
            if (r2 == 0) goto L_0x009e
            java.lang.String r2 = r2.getMarketingActivityId()
            if (r2 != 0) goto L_0x00a0
        L_0x009e:
            java.lang.String r2 = ""
        L_0x00a0:
            java.lang.String r3 = "marketingActivityId"
            r8.put(r3, r2)
        L_0x00a5:
            r5 = r0
            com.transsion.payment.lib.f$a r0 = com.transsion.payment.lib.f.f56683b
            com.transsion.payment.lib.f r2 = r0.a()
            java.lang.ref.WeakReference r0 = r11.f55750z
            if (r0 == 0) goto L_0x00b7
            java.lang.Object r0 = r0.get()
            r1 = r0
            android.app.Activity r1 = (android.app.Activity) r1
        L_0x00b7:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity"
            kotlin.jvm.internal.Intrinsics.f(r1, r0)
            r3 = r1
            androidx.appcompat.app.AppCompatActivity r3 = (androidx.appcompat.app.AppCompatActivity) r3
            com.transsion.member.view.MemberProView$startPay$1 r9 = new com.transsion.member.view.MemberProView$startPay$1
            r9.<init>(r11, r12)
            com.transsion.member.view.e0 r10 = new com.transsion.member.view.e0
            r10.<init>(r11, r12)
            r6 = 0
            r4 = r12
            r7 = r13
            r2.e(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.MemberProView.w(java.lang.String, boolean):void");
    }

    static /* synthetic */ void x(MemberProView memberProView, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        memberProView.w(str, z10);
    }

    /* access modifiers changed from: private */
    public static final Unit y(MemberProView memberProView, String str, String str2) {
        Intrinsics.h(str2, "orderId");
        memberProView.f55746v = str2;
        com.transsion.baselib.helper.f.f52521a.a(memberProView.f55744t, memberProView.f55741q, str2, memberProView.f55742r, str, memberProView.f55745u);
        return Unit.f74408a;
    }

    public final int getScreenState() {
        return this.f55740p;
    }

    public final void init(Function0<Unit> function0, Function0<Unit> function02, MemberSource memberSource, Function2<? super DialogFragment, ? super String, Unit> function2) {
        this.f55727c = function0;
        this.f55728d = function02;
        this.f55729e = memberSource;
        this.f55730f = function2;
        i();
        updateZeroTreasureState();
        l();
    }

    public final void onDestroy() {
        this.f55727c = null;
        this.f55728d = null;
        this.f55730f = null;
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        p();
    }

    public void onLogout() {
        p();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        if (!Intrinsics.c(this.f55747w, Boolean.valueOf(z10))) {
            this.f55747w = Boolean.valueOf(z10);
            if (z10) {
                RecyclerView recyclerView = this.f55725a.f64194c;
                Intrinsics.g(recyclerView, "ivSkuList");
                if (recyclerView.getVisibility() == 0) {
                    if (TextUtils.isEmpty(this.f55742r)) {
                        String uuid = UUID.randomUUID().toString();
                        Intrinsics.g(uuid, "toString(...)");
                        this.f55742r = uuid;
                    }
                    com.transsion.baselib.helper.f.f52521a.d(this.f55744t, this.f55741q, this.f55742r, this.f55745u, this.f55743s);
                }
            }
        }
    }

    public final void setActivity(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.f55750z = new WeakReference(activity);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setFeatureData(List<MemberFeatureData> list) {
        int i11;
        Intrinsics.h(list, "featureData");
        u uVar = this.f55725a;
        List o11 = CollectionsKt.o(uVar.f64201j, uVar.f64202k, uVar.f64203l, uVar.f64204m, uVar.f64205n);
        u uVar2 = this.f55725a;
        List o12 = CollectionsKt.o(uVar2.f64196e, uVar2.f64197f, uVar2.f64198g, uVar2.f64199h, uVar2.f64200i);
        u uVar3 = this.f55725a;
        List o13 = CollectionsKt.o(uVar3.f64210s, uVar3.f64211t, uVar3.f64209r, uVar3.f64212u, uVar3.f64213v);
        int i12 = 0;
        for (Object next : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            MemberFeatureData memberFeatureData = (MemberFeatureData) next;
            if (i12 < o11.size()) {
                ((RequestBuilder) Glide.with(getContext()).load(memberFeatureData.getFeatureIcon()).override(gk.b.a(20), gk.b.a(20))).into((ImageView) o11.get(i12));
                ((TextView) o12.get(i12)).setText(memberFeatureData.getFeatureName());
                Integer pro = memberFeatureData.getPro();
                if (pro != null) {
                    i11 = pro.intValue();
                } else {
                    i11 = 0;
                }
                if (i11 < 2) {
                    Object obj = o13.get(i12);
                    Intrinsics.g(obj, "get(...)");
                    ((View) obj).setVisibility(8);
                } else {
                    ((TextView) o13.get(i12)).setText("x" + i11);
                }
            }
            i12 = i13;
        }
    }

    public final void setMemberGoodsData(List<MemberPriceItem> list, List<SkuPromotionItem> list2) {
        Object obj;
        double d11;
        double d12;
        Object obj2;
        double d13;
        double d14;
        Object obj3;
        double d15;
        double d16;
        Object obj4;
        double d17;
        double d18;
        Object obj5;
        Pair pair;
        String str;
        List<Object> list3;
        Intrinsics.h(list, "data");
        if (!list.isEmpty()) {
            e eVar = this.f55733i;
            if (eVar == null) {
                e eVar2 = new e(CollectionsKt.U0(list));
                eVar2.I1(new y(this));
                eVar2.J1(new z(this));
                eVar2.L1(2);
                this.f55733i = eVar2;
                RecyclerView recyclerView = this.f55725a.f64194c;
                recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 3));
                if (recyclerView.getItemDecorationCount() <= 0) {
                    recyclerView.addItemDecoration(new com.transsion.member.adapter.a(3, a0.a(8.0f)));
                }
                recyclerView.setAdapter(this.f55733i);
            } else {
                if (eVar != null) {
                    list3 = eVar.getData();
                } else {
                    list3 = null;
                }
                Collection collection = list;
                if (!Intrinsics.c(list3, CollectionsKt.U0(collection))) {
                    e eVar3 = this.f55733i;
                    if (eVar3 != null) {
                        eVar3.n1(collection);
                    }
                } else {
                    return;
                }
            }
            e eVar4 = this.f55733i;
            if (eVar4 != null) {
                eVar4.M1(list2);
            }
            Collection collection2 = list2;
            if (collection2 == null || collection2.isEmpty()) {
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    obj = null;
                } else {
                    obj = it.next();
                    if (it.hasNext()) {
                        Double price = ((MemberPriceItem) obj).getPrice();
                        if (price != null) {
                            d11 = price.doubleValue();
                        } else {
                            d11 = Double.MAX_VALUE;
                        }
                        do {
                            Object next = it.next();
                            Double price2 = ((MemberPriceItem) next).getPrice();
                            if (price2 != null) {
                                d12 = price2.doubleValue();
                            } else {
                                d12 = Double.MAX_VALUE;
                            }
                            if (Double.compare(d11, d12) > 0) {
                                obj = next;
                                d11 = d12;
                            }
                        } while (it.hasNext());
                    }
                }
                MemberPriceItem memberPriceItem = (MemberPriceItem) obj;
                this.f55737m = RangesKt.f(CollectionsKt.n0(list, memberPriceItem), 0);
                this.f55734j = memberPriceItem;
                this.f55735k = null;
            } else {
                Iterable<MemberPriceItem> iterable = list;
                ArrayList arrayList = new ArrayList();
                for (MemberPriceItem memberPriceItem2 : iterable) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj5 = null;
                            break;
                        }
                        obj5 = it2.next();
                        SkuPromotionSku sku = ((SkuPromotionItem) obj5).getSku();
                        if (sku != null) {
                            str = sku.getSkuId();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.c(str, memberPriceItem2.getSkuId())) {
                            break;
                        }
                    }
                    SkuPromotionItem skuPromotionItem = (SkuPromotionItem) obj5;
                    if (skuPromotionItem != null) {
                        pair = TuplesKt.a(memberPriceItem2, skuPromotionItem);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                if (arrayList.isEmpty()) {
                    Iterator it3 = iterable.iterator();
                    if (!it3.hasNext()) {
                        obj4 = null;
                    } else {
                        obj4 = it3.next();
                        if (it3.hasNext()) {
                            Double price3 = ((MemberPriceItem) obj4).getPrice();
                            if (price3 != null) {
                                d17 = price3.doubleValue();
                            } else {
                                d17 = Double.MAX_VALUE;
                            }
                            do {
                                Object next2 = it3.next();
                                Double price4 = ((MemberPriceItem) next2).getPrice();
                                if (price4 != null) {
                                    d18 = price4.doubleValue();
                                } else {
                                    d18 = Double.MAX_VALUE;
                                }
                                if (Double.compare(d17, d18) > 0) {
                                    obj4 = next2;
                                    d17 = d18;
                                }
                            } while (it3.hasNext());
                        }
                    }
                    MemberPriceItem memberPriceItem3 = (MemberPriceItem) obj4;
                    this.f55737m = RangesKt.f(CollectionsKt.n0(list, memberPriceItem3), 0);
                    this.f55734j = memberPriceItem3;
                    this.f55735k = null;
                } else if (arrayList.size() == 1) {
                    Pair pair2 = (Pair) CollectionsKt.i0(arrayList);
                    MemberPriceItem memberPriceItem4 = (MemberPriceItem) pair2.component1();
                    SkuPromotionItem skuPromotionItem2 = (SkuPromotionItem) pair2.component2();
                    if (PromotionSelectionHelper.f55581a.b(skuPromotionItem2)) {
                        Iterator it4 = iterable.iterator();
                        if (!it4.hasNext()) {
                            obj3 = null;
                        } else {
                            obj3 = it4.next();
                            if (it4.hasNext()) {
                                Double price5 = ((MemberPriceItem) obj3).getPrice();
                                if (price5 != null) {
                                    d15 = price5.doubleValue();
                                } else {
                                    d15 = Double.MAX_VALUE;
                                }
                                do {
                                    Object next3 = it4.next();
                                    Double price6 = ((MemberPriceItem) next3).getPrice();
                                    if (price6 != null) {
                                        d16 = price6.doubleValue();
                                    } else {
                                        d16 = Double.MAX_VALUE;
                                    }
                                    if (Double.compare(d15, d16) > 0) {
                                        obj3 = next3;
                                        d15 = d16;
                                    }
                                } while (it4.hasNext());
                            }
                        }
                        MemberPriceItem memberPriceItem5 = (MemberPriceItem) obj3;
                        this.f55737m = RangesKt.f(CollectionsKt.n0(list, memberPriceItem5), 0);
                        this.f55734j = memberPriceItem5;
                        this.f55735k = null;
                    } else {
                        this.f55737m = list.indexOf(memberPriceItem4);
                        this.f55734j = memberPriceItem4;
                        this.f55735k = skuPromotionItem2;
                    }
                } else {
                    Pair a11 = PromotionSelectionHelper.f55581a.a(arrayList);
                    if (a11 != null) {
                        MemberPriceItem memberPriceItem6 = (MemberPriceItem) a11.component1();
                        this.f55737m = list.indexOf(memberPriceItem6);
                        this.f55734j = memberPriceItem6;
                        this.f55735k = (SkuPromotionItem) a11.component2();
                    } else {
                        Iterator it5 = iterable.iterator();
                        if (!it5.hasNext()) {
                            obj2 = null;
                        } else {
                            obj2 = it5.next();
                            if (it5.hasNext()) {
                                Double price7 = ((MemberPriceItem) obj2).getPrice();
                                if (price7 != null) {
                                    d13 = price7.doubleValue();
                                } else {
                                    d13 = Double.MAX_VALUE;
                                }
                                do {
                                    Object next4 = it5.next();
                                    Double price8 = ((MemberPriceItem) next4).getPrice();
                                    if (price8 != null) {
                                        d14 = price8.doubleValue();
                                    } else {
                                        d14 = Double.MAX_VALUE;
                                    }
                                    if (Double.compare(d13, d14) > 0) {
                                        obj2 = next4;
                                        d13 = d14;
                                    }
                                } while (it5.hasNext());
                            }
                        }
                        MemberPriceItem memberPriceItem7 = (MemberPriceItem) obj2;
                        this.f55737m = RangesKt.f(CollectionsKt.n0(list, memberPriceItem7), 0);
                        this.f55734j = memberPriceItem7;
                        this.f55735k = null;
                    }
                }
            }
            e eVar5 = this.f55733i;
            if (eVar5 != null) {
                eVar5.K1(this.f55737m);
            }
        }
    }

    public final void setModuleName(String str) {
        Intrinsics.h(str, "moduleName");
        this.f55745u = str;
    }

    public final void setOnClose(Function0<Unit> function0) {
        this.f55727c = function0;
    }

    public final void setOnPurchaseListener(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55749y = fVar;
    }

    public final void setPageName(String str) {
        Intrinsics.h(str, "pageName");
        this.f55744t = str;
    }

    public final void setSceneId(String str) {
        Intrinsics.h(str, "sceneId");
        this.f55741q = str;
    }

    public final void setScreenState(int i11) {
        this.f55740p = i11;
    }

    public final void setSubjectId(String str) {
        Intrinsics.h(str, "subjectId");
        this.f55743s = str;
    }

    public final void setTraceId(String str) {
        Intrinsics.h(str, "traceId");
        this.f55742r = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v1 */
    /* JADX WARNING: type inference failed for: r2v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateZeroTreasureState() {
        /*
            r5 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.transsion.rewardscenterapi.IRewardsCenterApi> r2 = com.transsion.rewardscenterapi.IRewardsCenterApi.class
            java.lang.Object r1 = com.therouter.TheRouter.d(r2, r1)
            com.transsion.rewardscenterapi.IRewardsCenterApi r1 = (com.transsion.rewardscenterapi.IRewardsCenterApi) r1
            r2 = 0
            if (r1 == 0) goto L_0x0013
            com.transsion.rewardscenterapi.RewardsCenterData r1 = r1.a()
            goto L_0x0014
        L_0x0013:
            r1 = r2
        L_0x0014:
            if (r1 == 0) goto L_0x0022
            com.transsion.rewardscenterapi.Lottery r3 = r1.getLottery()
            if (r3 == 0) goto L_0x0022
            java.lang.String r3 = r3.getActivityId()
            if (r3 != 0) goto L_0x0024
        L_0x0022:
            java.lang.String r3 = "0"
        L_0x0024:
            int r3 = java.lang.Integer.parseInt(r3)
            java.lang.String r4 = "ivZeroTreasure"
            if (r3 <= 0) goto L_0x007c
            wm.u r3 = r5.f55725a
            android.widget.ImageView r3 = r3.f64195d
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            r3.setVisibility(r0)
            wm.u r0 = r5.f55725a
            com.transsion.baseui.widget.GradientTextView r0 = r0.f64208q
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r3 = r0 instanceof android.widget.LinearLayout.LayoutParams
            if (r3 == 0) goto L_0x0045
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            goto L_0x0046
        L_0x0045:
            r0 = r2
        L_0x0046:
            if (r0 == 0) goto L_0x0050
            r3 = -20
            int r3 = gk.b.a(r3)
            r0.topMargin = r3
        L_0x0050:
            android.content.Context r0 = r5.getContext()
            com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with((android.content.Context) r0)
            if (r1 == 0) goto L_0x0064
            com.transsion.rewardscenterapi.Lottery r1 = r1.getLottery()
            if (r1 == 0) goto L_0x0064
            java.lang.String r2 = r1.getBgImage()
        L_0x0064:
            com.bumptech.glide.RequestBuilder r0 = r0.load((java.lang.String) r2)
            int r1 = com.tn.lib.widget.R$color.transparent
            com.bumptech.glide.request.BaseRequestOptions r0 = r0.placeholder((int) r1)
            com.bumptech.glide.RequestBuilder r0 = (com.bumptech.glide.RequestBuilder) r0
            wm.u r1 = r5.f55725a
            android.widget.ImageView r1 = r1.f64195d
            com.bumptech.glide.request.target.ViewTarget r0 = r0.into((android.widget.ImageView) r1)
            kotlin.jvm.internal.Intrinsics.e(r0)
            goto L_0x00a1
        L_0x007c:
            wm.u r0 = r5.f55725a
            android.widget.ImageView r0 = r0.f64195d
            kotlin.jvm.internal.Intrinsics.g(r0, r4)
            r1 = 8
            r0.setVisibility(r1)
            wm.u r0 = r5.f55725a
            com.transsion.baseui.widget.GradientTextView r0 = r0.f64208q
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r1 = r0 instanceof android.widget.LinearLayout.LayoutParams
            if (r1 == 0) goto L_0x0097
            r2 = r0
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
        L_0x0097:
            if (r2 == 0) goto L_0x00a1
            r0 = 12
            int r0 = gk.b.a(r0)
            r2.topMargin = r0
        L_0x00a1:
            wm.u r0 = r5.f55725a
            com.transsion.baseui.widget.GradientTextView r0 = r0.f64208q
            r0.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.view.MemberProView.updateZeroTreasureState():void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberProView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberProView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberProView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        u c11 = u.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f55725a = c11;
        this.f55726b = LazyKt.b(new b0(this, context));
        this.f55731g = LazyKt.b(new c0());
        this.f55737m = -1;
        this.f55741q = "";
        this.f55742r = "";
        this.f55743s = "";
        this.f55744t = "";
        this.f55745u = "";
        this.f55746v = "";
        this.f55748x = LazyKt.b(new d0());
        setOrientation(1);
    }
}
