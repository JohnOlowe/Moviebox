package com.transsion.publish.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.transsion.baseui.util.c;
import com.transsion.publish.PublishManager;
import com.transsion.publish.R$drawable;
import com.transsion.publish.R$id;
import com.transsion.publish.R$layout;
import com.transsion.publish.api.IPublishApi;
import com.transsion.publish.bean.PublishResult;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import np.k;
import np.l;
import np.m;
import np.n;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0005Je\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\t¢\u0006\u0004\b&\u0010$R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00128\u0002XD¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010*R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010*R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010*R\u0016\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0016\u0010\u0018\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010*R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010*R\u0016\u0010\u0019\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010*R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010L\u001a\u0004\u0018\u00010H8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010I\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/transsion/publish/view/PublishStateView;", "Lcom/transsion/publish/view/BaseFloatView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "o", "q", "()V", "u", "sourceType", "", "subjectId", "cover", "title", "description", "groupId", "groupName", "groupImage", "", "showIcTxt", "publishSource", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/transsion/publish/bean/PublishResult;", "eventBean", "showFloatView", "(Lcom/transsion/publish/bean/PublishResult;)V", "resource", "setImageResource", "(I)V", "color", "setProgressColor", "e", "Lcom/transsion/publish/bean/PublishResult;", "f", "Ljava/lang/String;", "TAG", "Lcom/transsion/publish/view/CircleProgressBar;", "g", "Lcom/transsion/publish/view/CircleProgressBar;", "progressBar", "Landroid/widget/ImageView;", "h", "Landroid/widget/ImageView;", "ivBg", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "icTxt", "Landroid/widget/RelativeLayout;", "j", "Landroid/widget/RelativeLayout;", "layout", "k", "I", "l", "m", "n", "p", "r", "s", "Z", "t", "Ljava/lang/Integer;", "ivBgResource", "Lcom/transsion/publish/api/IPublishApi;", "Lkotlin/Lazy;", "getPublishedApi", "()Lcom/transsion/publish/api/IPublishApi;", "publishedApi", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PublishStateView extends BaseFloatView {

    /* renamed from: e  reason: collision with root package name */
    private PublishResult f59539e;

    /* renamed from: f  reason: collision with root package name */
    private final String f59540f = PublishManager.TAG;

    /* renamed from: g  reason: collision with root package name */
    private CircleProgressBar f59541g;

    /* renamed from: h  reason: collision with root package name */
    private ImageView f59542h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f59543i;

    /* renamed from: j  reason: collision with root package name */
    private RelativeLayout f59544j;

    /* renamed from: k  reason: collision with root package name */
    private int f59545k = 2;

    /* renamed from: l  reason: collision with root package name */
    private String f59546l = "";

    /* renamed from: m  reason: collision with root package name */
    private String f59547m = "";

    /* renamed from: n  reason: collision with root package name */
    private String f59548n = "";

    /* renamed from: o  reason: collision with root package name */
    private String f59549o = "";

    /* renamed from: p  reason: collision with root package name */
    private String f59550p = "";

    /* renamed from: q  reason: collision with root package name */
    private String f59551q = "";

    /* renamed from: r  reason: collision with root package name */
    private String f59552r = "";

    /* renamed from: s  reason: collision with root package name */
    private boolean f59553s = true;

    /* renamed from: t  reason: collision with root package name */
    private Integer f59554t;

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f59555u = LazyKt.b(new k());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublishStateView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        o(context);
    }

    private final IPublishApi getPublishedApi() {
        return (IPublishApi) this.f59555u.getValue();
    }

    private final void o(Context context) {
        int i11;
        LayoutInflater.from(context).inflate(R$layout.view_publish_state, this);
        this.f59541g = (CircleProgressBar) findViewById(R$id.circles_bar);
        this.f59542h = (ImageView) findViewById(R$id.iv_btn);
        TextView textView = (TextView) findViewById(R$id.tvContent);
        this.f59543i = textView;
        if (textView != null) {
            if (this.f59553s) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_layout);
        this.f59544j = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new m(this, context));
        }
        q();
        CircleProgressBar circleProgressBar = this.f59541g;
        if (circleProgressBar != null) {
            circleProgressBar.setProgress(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void p(PublishStateView publishStateView, Context context, View view) {
        IPublishApi publishedApi;
        PublishStateView publishStateView2 = publishStateView;
        Context context2 = context;
        if (!c.f52699a.a(R$id.rl_layout, 2000)) {
            IPublishApi publishedApi2 = publishStateView.getPublishedApi();
            if (publishedApi2 == null || !publishedApi2.d() || !nh.m.f34545a.e() || (publishedApi = publishStateView.getPublishedApi()) == null || publishedApi.f()) {
                IPublishApi publishedApi3 = publishStateView.getPublishedApi();
                if (publishedApi3 != null) {
                    publishedApi3.c();
                }
                int i11 = publishStateView2.f59545k;
                if (i11 == 2) {
                    IPublishApi publishedApi4 = publishStateView.getPublishedApi();
                    if (publishedApi4 != null) {
                        publishedApi4.b(context2);
                    }
                    a.C0299a.f(a.f27369a, publishStateView2.f59540f, "click type_post_publish", false, 4, (Object) null);
                } else if (i11 == 1) {
                    IPublishApi publishedApi5 = publishStateView.getPublishedApi();
                    if (publishedApi5 != null) {
                        publishedApi5.g(context, publishStateView2.f59546l, publishStateView2.f59547m, publishStateView2.f59548n, publishStateView2.f59549o, publishStateView2.f59545k);
                    }
                    a.C0299a.f(a.f27369a, publishStateView2.f59540f, "click type_star_publish", false, 4, (Object) null);
                } else if (i11 == 3) {
                    IPublishApi publishedApi6 = publishStateView.getPublishedApi();
                    if (publishedApi6 != null) {
                        publishedApi6.e(context, publishStateView2.f59546l, publishStateView2.f59547m, publishStateView2.f59548n, publishStateView2.f59549o, publishStateView2.f59545k);
                    }
                    com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "subjectdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                    a.C0299a.f(a.f27369a, publishStateView2.f59540f, "click type_post_detail", false, 4, (Object) null);
                } else if (i11 == 4) {
                    IPublishApi publishedApi7 = publishStateView.getPublishedApi();
                    if (publishedApi7 != null) {
                        publishedApi7.a(context2, publishStateView2.f59551q, publishStateView2.f59550p, publishStateView2.f59552r);
                    }
                    com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "roomdetail", "post", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                    a.C0299a.f(a.f27369a, publishStateView2.f59540f, "click type_room_detail", false, 4, (Object) null);
                }
            } else {
                publishStateView.u(context);
            }
        }
    }

    public static /* synthetic */ void publishSource$default(PublishStateView publishStateView, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, int i12, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        boolean z11;
        int i13 = i12;
        String str14 = "";
        if ((i13 & 2) != 0) {
            str8 = str14;
        } else {
            str8 = str;
        }
        if ((i13 & 4) != 0) {
            str9 = str14;
        } else {
            str9 = str2;
        }
        if ((i13 & 8) != 0) {
            str10 = str14;
        } else {
            str10 = str3;
        }
        if ((i13 & 16) != 0) {
            str11 = str14;
        } else {
            str11 = str4;
        }
        if ((i13 & 32) != 0) {
            str12 = str14;
        } else {
            str12 = str5;
        }
        if ((i13 & 64) != 0) {
            str13 = str14;
        } else {
            str13 = str6;
        }
        if ((i13 & 128) == 0) {
            str14 = str7;
        }
        if ((i13 & 256) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        publishStateView.publishSource(i11, str8, str9, str10, str11, str12, str13, str14, z11);
    }

    private final void q() {
        Context context = getContext();
        if (context instanceof ComponentActivity) {
            n nVar = new n(this);
            FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String name = PublishResult.class.getName();
            Intrinsics.g(name, "getName(...)");
            flowEventBus.observeEvent((u) context, name, Lifecycle.State.CREATED, y0.c().d(), false, nVar);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r(PublishStateView publishStateView, PublishResult publishResult) {
        Intrinsics.h(publishResult, "it");
        publishStateView.showFloatView(publishResult);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IPublishApi s() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void t(PublishStateView publishStateView) {
        Context context = publishStateView.getContext();
        Intrinsics.g(context, "getContext(...)");
        publishStateView.u(context);
    }

    private final void u(Context context) {
        UploadView uploadView = new UploadView(context);
        if (!uploadView.isShow()) {
            uploadView.setVisibility(0);
            uploadView.setAlpha(1.0f);
            Activity b11 = com.blankj.utilcode.util.a.b();
            if (b11 == null || b11.isFinishing() || b11.isDestroyed()) {
                b11 = com.blankj.utilcode.util.a.b();
            }
            if (b11 != null && !b11.isFinishing() && !b11.isDestroyed()) {
                uploadView.show(b11);
            } else {
                return;
            }
        }
        uploadView.showFloatView(this.f59539e);
    }

    public final void publishSource(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10) {
        int i12;
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "cover");
        Intrinsics.h(str3, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str4, TrackingKey.DESCRIPTION);
        Intrinsics.h(str5, "groupId");
        Intrinsics.h(str6, "groupName");
        Intrinsics.h(str7, "groupImage");
        this.f59545k = i11;
        this.f59546l = str;
        this.f59547m = str2;
        this.f59548n = str3;
        this.f59549o = str4;
        this.f59551q = str5;
        this.f59550p = str6;
        this.f59552r = str7;
        this.f59553s = z10;
        TextView textView = this.f59543i;
        if (textView != null) {
            if (z10) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            textView.setVisibility(i12);
        }
    }

    public final void setImageResource(int i11) {
        this.f59554t = Integer.valueOf(i11);
        ImageView imageView = this.f59542h;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
    }

    public final void setProgressColor(int i11) {
        CircleProgressBar circleProgressBar = this.f59541g;
        if (circleProgressBar != null) {
            circleProgressBar.setRingColor(i11);
        }
    }

    public final void showFloatView(PublishResult publishResult) {
        Integer num;
        int i11;
        int i12;
        CircleProgressBar circleProgressBar;
        int i13;
        int i14;
        int i15;
        this.f59539e = publishResult;
        if (publishResult != null) {
            num = Integer.valueOf(publishResult.getState());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 2) {
            CircleProgressBar circleProgressBar2 = this.f59541g;
            if (circleProgressBar2 != null) {
                circleProgressBar2.setVisibility(8);
            }
            ImageView imageView = this.f59542h;
            if (imageView != null) {
                Integer num2 = this.f59554t;
                if (num2 != null) {
                    i15 = num2.intValue();
                } else {
                    i15 = R$drawable.ic_floating_state_comm;
                }
                imageView.setImageResource(i15);
            }
        } else if (num != null && num.intValue() == 1) {
            CircleProgressBar circleProgressBar3 = this.f59541g;
            if (circleProgressBar3 != null) {
                circleProgressBar3.setVisibility(8);
            }
            CircleProgressBar circleProgressBar4 = this.f59541g;
            if (circleProgressBar4 != null) {
                circleProgressBar4.setProgress(0);
            }
            ImageView imageView2 = this.f59542h;
            if (imageView2 != null) {
                Integer num3 = this.f59554t;
                if (num3 != null) {
                    i14 = num3.intValue();
                } else {
                    i14 = R$drawable.ic_floating_state_comm;
                }
                imageView2.setImageResource(i14);
            }
        } else if (num != null && num.intValue() == 0) {
            CircleProgressBar circleProgressBar5 = this.f59541g;
            if (circleProgressBar5 == null || circleProgressBar5.getVisibility() != 0) {
                CircleProgressBar circleProgressBar6 = this.f59541g;
                if (circleProgressBar6 != null) {
                    circleProgressBar6.setVisibility(0);
                }
                CircleProgressBar circleProgressBar7 = this.f59541g;
                if (circleProgressBar7 != null) {
                    circleProgressBar7.setProgress(0);
                }
            }
            ImageView imageView3 = this.f59542h;
            if (imageView3 != null) {
                Integer num4 = this.f59554t;
                if (num4 != null) {
                    i13 = num4.intValue();
                } else {
                    i13 = R$drawable.ic_floating_state_ing;
                }
                imageView3.setImageResource(i13);
            }
            ImageView imageView4 = this.f59542h;
            if (imageView4 != null) {
                imageView4.postDelayed(new l(this), 1500);
            }
        } else if (num != null && num.intValue() == 3) {
            CircleProgressBar circleProgressBar8 = this.f59541g;
            if ((circleProgressBar8 == null || circleProgressBar8.getVisibility() != 0) && (circleProgressBar = this.f59541g) != null) {
                circleProgressBar.setVisibility(0);
            }
            CircleProgressBar circleProgressBar9 = this.f59541g;
            if (circleProgressBar9 != null) {
                circleProgressBar9.setProgress(publishResult.getProgress());
            }
            ImageView imageView5 = this.f59542h;
            if (imageView5 != null) {
                Integer num5 = this.f59554t;
                if (num5 != null) {
                    i12 = num5.intValue();
                } else {
                    i12 = R$drawable.ic_floating_state_ing;
                }
                imageView5.setImageResource(i12);
            }
        } else if (num != null && num.intValue() == 4) {
            CircleProgressBar circleProgressBar10 = this.f59541g;
            if (circleProgressBar10 != null) {
                circleProgressBar10.setVisibility(8);
            }
            ImageView imageView6 = this.f59542h;
            if (imageView6 != null) {
                Integer num6 = this.f59554t;
                if (num6 != null) {
                    i11 = num6.intValue();
                } else {
                    i11 = R$drawable.ic_floating_state_comm;
                }
                imageView6.setImageResource(i11);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublishStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        o(context);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublishStateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        o(context);
    }
}
