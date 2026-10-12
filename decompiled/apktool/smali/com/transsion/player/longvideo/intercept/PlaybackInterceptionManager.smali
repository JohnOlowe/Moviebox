.class public final Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;
.super Ljava/lang/Object;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$a;
    }
.end annotation


# instance fields
.field private a:Lcom/transsion/player/longvideo/ui/LongVodUiType;

.field private b:Z

.field private c:Lho/j;

.field private d:Lgo/a;

.field private e:Landroid/widget/FrameLayout;

.field private f:Lcom/transsion/player/longvideo/intercept/d;

.field private g:I

.field private h:Ljava/lang/String;

.field private i:Z

.field private j:Z

.field private k:Z

.field private l:Ljava/lang/String;

.field private m:Ljava/lang/String;

.field private n:Ljava/lang/String;

.field private o:Lkotlin/jvm/functions/Function0;

.field private p:Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/transsion/player/longvideo/ui/LongVodUiType;->PORTRAIT:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->a:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 7
    .line 8
    const/16 v0, 0x1388

    .line 9
    .line 10
    iput v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->g:I

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 14
    .line 15
    return-void
.end method

.method private static final A(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private final B(Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/ui/LongVodUiType;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 8

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p4, p3

    .line 10
    :goto_0
    instance-of v0, p4, Landroidx/appcompat/app/AppCompatActivity;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object p3, p4

    .line 15
    check-cast p3, Landroidx/appcompat/app/AppCompatActivity;

    .line 16
    .line 17
    :cond_1
    move-object v1, p3

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-static {v1}, Landroidx/lifecycle/v;->a(Landroidx/lifecycle/u;)Landroidx/lifecycle/LifecycleCoroutineScope;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    new-instance p4, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$loadLandPauseAd$1$1;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move-object v0, p4

    .line 28
    move-object v2, p0

    .line 29
    move-object v3, p1

    .line 30
    move-object v4, p2

    .line 31
    invoke-direct/range {v0 .. v5}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$loadLandPauseAd$1$1;-><init>(Landroidx/appcompat/app/AppCompatActivity;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    const/4 v6, 0x3

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    move-object v2, p3

    .line 39
    move-object v5, p4

    .line 40
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->d(Lkotlinx/coroutines/n0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/t1;

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method private static final E(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static final F(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method private static final I(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    iput-boolean p0, p1, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 8
    .line 9
    return-void
.end method

.method private static final J(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    iput-boolean p0, p1, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 8
    .line 9
    return-void
.end method

.method private static final K(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    iput-boolean p0, p1, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 8
    .line 9
    return-void
.end method

.method private static final L(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    iput-boolean p0, p1, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 8
    .line 9
    return-void
.end method

.method private static final U(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final V(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic X(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;ZLjava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->W(ZLjava/lang/String;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final Y(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b:Z

    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private static final Z()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final a0(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b:Z

    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public static synthetic b(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->L(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final b0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic c(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->J(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->Z()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->a0(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->Y(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->U(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->K(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->I(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->V(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->F(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->A(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->z(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->E(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lcom/transsion/player/longvideo/intercept/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->f:Lcom/transsion/player/longvideo/intercept/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic p(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->p:Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic r(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lho/j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic t(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic u(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->p:Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic v(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 2
    .line 3
    return-void
.end method

.method private final x()Ljava/lang/String;
    .locals 2

    .line 1
    const-class v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getSimpleName(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method private static final z(Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/transsion/player/longvideo/intercept/d;->onComplete()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method


# virtual methods
.method public final C()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->f:Lcom/transsion/player/longvideo/intercept/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/transsion/player/longvideo/intercept/d;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final D(Lao/e;Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 8

    .line 1
    sget-object p1, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, " --> onCompletion()"

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "premium_p"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    move-object v0, p1

    .line 30
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p2}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectType()Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/4 v1, 0x5

    .line 53
    if-ne v0, v1, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :goto_0
    if-eqz p2, :cond_3

    .line 57
    .line 58
    invoke-virtual {p2}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectType()Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x6

    .line 76
    if-ne v0, v1, :cond_3

    .line 77
    .line 78
    :goto_1
    const/4 v4, 0x4

    .line 79
    const/4 v5, 0x0

    .line 80
    const-string v1, "premium_p"

    .line 81
    .line 82
    const-string v2, "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u6559\u80b2\u3001\u97f3\u4e50\u4e0d\u5c55\u793a -- \u7ed3\u675f\u5e7f\u544a"

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    move-object v0, p1

    .line 86
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    :goto_2
    const-wide/16 v6, 0xc8

    .line 91
    .line 92
    if-nez p2, :cond_5

    .line 93
    .line 94
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p2, " --> onCompletion() --> bean ==null"

    .line 107
    .line 108
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    const/4 v4, 0x4

    .line 116
    const/4 v5, 0x0

    .line 117
    const-string v1, "premium_p"

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    move-object v0, p1

    .line 121
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    if-eqz p3, :cond_4

    .line 125
    .line 126
    new-instance p1, Lcom/transsion/player/longvideo/intercept/v;

    .line 127
    .line 128
    invoke-direct {p1, p4}, Lcom/transsion/player/longvideo/intercept/v;-><init>(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p3, p1, v6, v7}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 132
    .line 133
    .line 134
    :cond_4
    return-void

    .line 135
    :cond_5
    if-eqz p3, :cond_6

    .line 136
    .line 137
    invoke-virtual {p3}, Landroid/view/View;->getVisibility()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-nez p1, :cond_6

    .line 142
    .line 143
    new-instance p1, Lcom/transsion/player/longvideo/intercept/w;

    .line 144
    .line 145
    invoke-direct {p1, p4}, Lcom/transsion/player/longvideo/intercept/w;-><init>(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3, p1, v6, v7}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    sget-object p1, Lak/o;->a:Lak/o;

    .line 153
    .line 154
    invoke-virtual {p1}, Lak/o;->g()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-nez p1, :cond_8

    .line 159
    .line 160
    sget-object p1, Lak/g;->a:Lak/g;

    .line 161
    .line 162
    invoke-virtual {p1}, Lak/g;->b()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_7

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_7
    if-eqz p3, :cond_8

    .line 170
    .line 171
    new-instance p1, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$c;

    .line 172
    .line 173
    invoke-direct {p1, p0, p3, p4}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$c;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 174
    .line 175
    .line 176
    const-string p4, "VideoEndBidScene"

    .line 177
    .line 178
    invoke-virtual {p3, p4, p0, p2, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->loadNativeAd(Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 179
    .line 180
    .line 181
    :cond_8
    :goto_3
    return-void
.end method

.method public final G(JLgo/a;Lcom/transsion/player/ui/longvideo/a;Lho/j;)V
    .locals 14

    .line 1
    move-object v6, p0

    .line 2
    move-wide v0, p1

    .line 3
    move-object/from16 v2, p3

    .line 4
    .line 5
    move-object/from16 v3, p5

    .line 6
    .line 7
    const-string v4, "viewBinding"

    .line 8
    .line 9
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v4, Lcom/transsion/player/longvideo/intercept/h0;->a:Lcom/transsion/player/longvideo/intercept/h0;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual/range {p3 .. p3}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v5, 0x0

    .line 22
    :goto_0
    invoke-virtual {v4, v5}, Lcom/transsion/player/longvideo/intercept/h0;->d(Lcom/transsion/moviedetailapi/bean/Subject;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-boolean v4, v6, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 30
    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    sget-object v7, Llg/a;->a:Llg/a$a;

    .line 34
    .line 35
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, " --> onProgress() --> \u5f53\u524d\u4e0d\u5904\u7406\uff0cisStartInterceptWorking = true"

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    const/4 v11, 0x4

    .line 57
    const/4 v12, 0x0

    .line 58
    const-string v8, "premium_p"

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    invoke-static/range {v7 .. v12}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    iget-boolean v4, v6, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->j:Z

    .line 66
    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    const-class v4, Lcom/transsion/memberapi/IPremiumApi;

    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    new-array v7, v5, [Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v4, v7}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Lcom/transsion/memberapi/IPremiumApi;

    .line 80
    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    invoke-interface {v4}, Lcom/transsion/memberapi/IPremiumApi;->c()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    :cond_4
    if-eqz v5, :cond_5

    .line 88
    .line 89
    return-void

    .line 90
    :cond_5
    iget-boolean v4, v6, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->k:Z

    .line 91
    .line 92
    if-nez v4, :cond_6

    .line 93
    .line 94
    return-void

    .line 95
    :cond_6
    iget v4, v6, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->g:I

    .line 96
    .line 97
    int-to-long v4, v4

    .line 98
    const-wide/16 v7, 0x3e8

    .line 99
    .line 100
    mul-long/2addr v4, v7

    .line 101
    cmp-long v7, v0, v4

    .line 102
    .line 103
    if-lez v7, :cond_8

    .line 104
    .line 105
    sget-object v8, Llg/a;->a:Llg/a$a;

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    new-instance v9, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v7, " --> onProgress() --> \u514d\u8d39\u89c2\u770b\u65f6\u957f\u7528\u5b8c\uff0c\u6fc0\u52b1\u62e6\u622a --> preview = "

    .line 120
    .line 121
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v4, " -- progress = "

    .line 128
    .line 129
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v9, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v0, " "

    .line 136
    .line 137
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v10

    .line 144
    const/4 v12, 0x4

    .line 145
    const/4 v13, 0x0

    .line 146
    const-string v9, "premium_p"

    .line 147
    .line 148
    const/4 v11, 0x0

    .line 149
    invoke-static/range {v8 .. v13}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    if-eqz p4, :cond_7

    .line 153
    .line 154
    invoke-interface/range {p4 .. p4}, Lcom/transsion/player/orplayer/g;->pause()V

    .line 155
    .line 156
    .line 157
    :cond_7
    new-instance v0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 158
    .line 159
    invoke-direct {v0}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;-><init>()V

    .line 160
    .line 161
    .line 162
    new-instance v5, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;

    .line 163
    .line 164
    invoke-direct {v5, p0, v3, v2}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lho/j;Lgo/a;)V

    .line 165
    .line 166
    .line 167
    move-object/from16 v1, p3

    .line 168
    .line 169
    move-object/from16 v2, p5

    .line 170
    .line 171
    move-object/from16 v3, p4

    .line 172
    .line 173
    move-object v4, p0

    .line 174
    invoke-virtual/range {v0 .. v5}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->n(Lgo/a;Lho/j;Lcom/transsion/player/ui/longvideo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 175
    .line 176
    .line 177
    :cond_8
    return-void
.end method

.method public final H(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 10

    .line 1
    sget-object v0, Lcom/transsion/player/longvideo/intercept/h0;->a:Lcom/transsion/player/longvideo/intercept/h0;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {v0, v1}, Lcom/transsion/player/longvideo/intercept/h0;->d(Lcom/transsion/moviedetailapi/bean/Subject;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-wide/16 v1, 0xc8

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 20
    .line 21
    const/4 v7, 0x4

    .line 22
    const/4 v8, 0x0

    .line 23
    const-string v4, "premium_p"

    .line 24
    .line 25
    const-string v5, "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u975e\u7535\u5f71\u7535\u89c6\u5267 -- \u542f\u64ad\u5e7f\u544a"

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-static/range {v3 .. v8}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    new-instance p2, Lcom/transsion/player/longvideo/intercept/m;

    .line 34
    .line 35
    invoke-direct {p2, p4, p0}, Lcom/transsion/player/longvideo/intercept/m;-><init>(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    const-class v0, Lcom/transsion/memberapi/IPremiumApi;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    new-array v4, v3, [Ljava/lang/Object;

    .line 46
    .line 47
    invoke-static {v0, v4}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/transsion/memberapi/IPremiumApi;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-interface {v0}, Lcom/transsion/memberapi/IPremiumApi;->c()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    :cond_3
    if-eqz v3, :cond_6

    .line 60
    .line 61
    sget-object v4, Llg/a;->a:Llg/a$a;

    .line 62
    .line 63
    const/4 v8, 0x4

    .line 64
    const/4 v9, 0x0

    .line 65
    const-string v5, "premium_p"

    .line 66
    .line 67
    const-string v6, "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u5f53\u524d\u662f\u4f1a\u5458\uff0c\u4e0d\u8fdb\u884c\u62e6\u622a"

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    invoke-static/range {v4 .. v9}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 74
    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    iget-object p2, p2, Lho/j;->o:Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    invoke-virtual {p2}, Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;->setPremiumTip()V

    .line 82
    .line 83
    .line 84
    :cond_4
    if-eqz p1, :cond_5

    .line 85
    .line 86
    new-instance p2, Lcom/transsion/player/longvideo/intercept/n;

    .line 87
    .line 88
    invoke-direct {p2, p4, p0}, Lcom/transsion/player/longvideo/intercept/n;-><init>(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 92
    .line 93
    .line 94
    :cond_5
    return-void

    .line 95
    :cond_6
    if-nez p3, :cond_8

    .line 96
    .line 97
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 98
    .line 99
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    new-instance p3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string p2, " --> onRenderFirstFrame() --> bean ==null"

    .line 112
    .line 113
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const/4 v7, 0x4

    .line 121
    const/4 v8, 0x0

    .line 122
    const-string v4, "premium_p"

    .line 123
    .line 124
    const/4 v6, 0x0

    .line 125
    invoke-static/range {v3 .. v8}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    new-instance p2, Lcom/transsion/player/longvideo/intercept/o;

    .line 131
    .line 132
    invoke-direct {p2, p4, p0}, Lcom/transsion/player/longvideo/intercept/o;-><init>(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, p2, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 136
    .line 137
    .line 138
    :cond_7
    return-void

    .line 139
    :cond_8
    sget-object v0, Lak/o;->a:Lak/o;

    .line 140
    .line 141
    invoke-virtual {v0}, Lak/o;->i()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_b

    .line 146
    .line 147
    sget-object v0, Lak/g;->a:Lak/g;

    .line 148
    .line 149
    invoke-virtual {v0}, Lak/g;->b()Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_9
    if-eqz p1, :cond_a

    .line 157
    .line 158
    new-instance v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$e;

    .line 159
    .line 160
    move-object v3, v0

    .line 161
    move-object v4, p0

    .line 162
    move-object v5, p3

    .line 163
    move-object v6, p1

    .line 164
    move-object v7, p2

    .line 165
    move-object v8, p4

    .line 166
    invoke-direct/range {v3 .. v8}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$e;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 167
    .line 168
    .line 169
    const-string p2, "VideoStartBidScene"

    .line 170
    .line 171
    invoke-virtual {p1, p2, p0, p3, v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->loadNativeAd(Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 172
    .line 173
    .line 174
    :cond_a
    return-void

    .line 175
    :cond_b
    :goto_1
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 176
    .line 177
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    new-instance p3, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string p2, " --> onRenderFirstFrame() --> \u7279\u6b8a\u6a21\u5f0f"

    .line 190
    .line 191
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    const/4 v7, 0x4

    .line 199
    const/4 v8, 0x0

    .line 200
    const-string v4, "premium_p"

    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    invoke-static/range {v3 .. v8}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    if-eqz p1, :cond_c

    .line 207
    .line 208
    new-instance p2, Lcom/transsion/player/longvideo/intercept/p;

    .line 209
    .line 210
    invoke-direct {p2, p4, p0}, Lcom/transsion/player/longvideo/intercept/p;-><init>(Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1, p2, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 214
    .line 215
    .line 216
    :cond_c
    return-void
.end method

.method public final M(Lcom/transsion/player/longvideo/ui/LongVodUiType;Lho/j;)V
    .locals 7

    .line 1
    const-string v0, "uiType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewBinding"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Llg/a;->a:Llg/a$a;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " --> onUiTypeChanged()"

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v5, 0x4

    .line 35
    const/4 v6, 0x0

    .line 36
    const-string v2, "premium_p"

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->a:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 43
    .line 44
    iget-boolean v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b:Z

    .line 45
    .line 46
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->m:Ljava/lang/String;

    .line 47
    .line 48
    const-string v2, ""

    .line 49
    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    move-object v1, v2

    .line 53
    :cond_0
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->n:Ljava/lang/String;

    .line 54
    .line 55
    if-nez v3, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move-object v2, v3

    .line 59
    :goto_0
    const/4 v3, 0x1

    .line 60
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->W(ZLjava/lang/String;Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p2, Lho/j;->p:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 64
    .line 65
    invoke-virtual {v0, p1, p2}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->onUiTypeChanged(Lcom/transsion/player/longvideo/ui/LongVodUiType;Lho/j;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final N(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;)V
    .locals 6

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, " --> onVideoPause()"

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "premium_p"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final O(Lao/e;Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lcom/transsion/player/ui/longvideo/a;)V
    .locals 6

    .line 1
    const-string p1, "playbackInterceptView"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "playerControl"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " --> onVideoStart()"

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v4, 0x4

    .line 35
    const/4 v5, 0x0

    .line 36
    const-string v1, "premium_p"

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->p:Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/transsion/ad/bidding/base/AbsAdBidding;->V()V

    .line 47
    .line 48
    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->p:Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;

    .line 51
    .line 52
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p1, Lho/j;->p:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->cannelPauseAd()V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public final P()V
    .locals 6

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " --> onViewPause()"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "premium_p"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final Q()V
    .locals 6

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " --> onViewResume()"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "premium_p"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final R(Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->o:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->h:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Lcom/transsion/player/longvideo/intercept/h0;->a:Lcom/transsion/player/longvideo/intercept/h0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->d:Lgo/a;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, v1, p1}, Lcom/transsion/player/longvideo/intercept/h0;->e(Lcom/transsion/moviedetailapi/bean/Subject;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput-boolean v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->k:Z

    .line 20
    .line 21
    sget-object v1, Llg/a;->a:Llg/a$a;

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-boolean v2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->k:Z

    .line 28
    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, " --> setCurPlayStream() --> isVipResolutionRatio = "

    .line 38
    .line 39
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, " --> resolutions = "

    .line 46
    .line 47
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p1, " --> msg = "

    .line 54
    .line 55
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const/4 v5, 0x4

    .line 66
    const/4 v6, 0x0

    .line 67
    const-string v2, "premium_p"

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final T(Lgo/a;Lho/j;Landroid/widget/FrameLayout;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 6

    .line 1
    const-string v0, "bean"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewBinding"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->d:Lgo/a;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iput-object p5, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->f:Lcom/transsion/player/longvideo/intercept/d;

    .line 18
    .line 19
    iput-object p4, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->l:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    new-instance p4, Lcom/transsion/player/longvideo/intercept/x;

    .line 24
    .line 25
    invoke-direct {p4}, Lcom/transsion/player/longvideo/intercept/x;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p3, p2, Lho/j;->o:Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;

    .line 32
    .line 33
    new-instance p4, Lcom/transsion/player/longvideo/intercept/y;

    .line 34
    .line 35
    invoke-direct {p4}, Lcom/transsion/player/longvideo/intercept/y;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    sget-object p3, Lcom/transsion/player/longvideo/intercept/h0;->a:Lcom/transsion/player/longvideo/intercept/h0;

    .line 42
    .line 43
    invoke-virtual {p1}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    invoke-virtual {p3, p4}, Lcom/transsion/player/longvideo/intercept/h0;->b(Lcom/transsion/moviedetailapi/bean/Subject;)I

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    iput p4, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->g:I

    .line 52
    .line 53
    invoke-virtual {p1}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    invoke-virtual {p3, p4}, Lcom/transsion/player/longvideo/intercept/h0;->f(Lcom/transsion/moviedetailapi/bean/Subject;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 62
    .line 63
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    iget p5, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->g:I

    .line 68
    .line 69
    new-instance v1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string p4, " --> setDataSource(\u8bbe\u7f6e\u64ad\u653e\u8d44\u6e90) --> previewSeconds = "

    .line 78
    .line 79
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p4, " --> isVipSource = "

    .line 86
    .line 87
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string p3, " --> playBean = "

    .line 94
    .line 95
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string p1, " "

    .line 102
    .line 103
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    const/4 v4, 0x4

    .line 111
    const/4 v5, 0x0

    .line 112
    const-string v1, "premium_p"

    .line 113
    .line 114
    const/4 v3, 0x0

    .line 115
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const-string p1, ""

    .line 119
    .line 120
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->m:Ljava/lang/String;

    .line 121
    .line 122
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->n:Ljava/lang/String;

    .line 123
    .line 124
    const/4 p1, 0x0

    .line 125
    iput-boolean p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->j:Z

    .line 126
    .line 127
    const/4 p3, 0x1

    .line 128
    iput-boolean p3, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->i:Z

    .line 129
    .line 130
    iput-boolean p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->k:Z

    .line 131
    .line 132
    iget-object p1, p2, Lho/j;->j:Lho/i;

    .line 133
    .line 134
    iget-object p1, p1, Lho/i;->g:Landroid/widget/TextView;

    .line 135
    .line 136
    const/16 p3, 0x8

    .line 137
    .line 138
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p2, Lho/j;->n:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;

    .line 142
    .line 143
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    iget-object p1, p2, Lho/j;->p:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 147
    .line 148
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 149
    .line 150
    .line 151
    iget-object p1, p2, Lho/j;->p:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 152
    .line 153
    invoke-virtual {p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->destroy()V

    .line 154
    .line 155
    .line 156
    return-void
.end method

.method public final W(ZLjava/lang/String;Ljava/lang/String;Z)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    move-object/from16 v9, p3

    .line 8
    .line 9
    const-string v2, "sceneId"

    .line 10
    .line 11
    invoke-static {v10, v2}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "traceId"

    .line 15
    .line 16
    invoke-static {v9, v2}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b:Z

    .line 20
    .line 21
    iput-object v10, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->m:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v9, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->n:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 26
    .line 27
    invoke-direct/range {p0 .. p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-boolean v4, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->b:Z

    .line 32
    .line 33
    iget-object v5, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->a:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 34
    .line 35
    new-instance v6, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, " --> setPremiumViewShowState() --> isShowPremiumView = "

    .line 44
    .line 45
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, " -- uiType = "

    .line 52
    .line 53
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const/4 v7, 0x4

    .line 64
    const/4 v8, 0x0

    .line 65
    const-string v4, "premium_p"

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    invoke-static/range {v3 .. v8}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const/16 v14, 0x8

    .line 72
    .line 73
    if-eqz v1, :cond_13

    .line 74
    .line 75
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->o:Lkotlin/jvm/functions/Function0;

    .line 76
    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    :cond_0
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->a:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 83
    .line 84
    sget-object v2, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$a;->a:[I

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    aget v1, v2, v1

    .line 91
    .line 92
    const/4 v2, 0x1

    .line 93
    const/4 v15, -0x1

    .line 94
    const-class v3, Lcom/transsion/memberapi/IPremiumApi;

    .line 95
    .line 96
    const/4 v13, 0x0

    .line 97
    const/16 v16, 0x0

    .line 98
    .line 99
    if-eq v1, v2, :cond_a

    .line 100
    .line 101
    const/4 v2, 0x2

    .line 102
    if-eq v1, v2, :cond_2

    .line 103
    .line 104
    const/4 v2, 0x3

    .line 105
    if-ne v1, v2, :cond_1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    .line 109
    .line 110
    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_2
    :goto_0
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 115
    .line 116
    if-eqz v1, :cond_8

    .line 117
    .line 118
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    if-eqz v2, :cond_8

    .line 123
    .line 124
    new-array v1, v13, [Ljava/lang/Object;

    .line 125
    .line 126
    invoke-static {v3, v1}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/transsion/memberapi/IPremiumApi;

    .line 131
    .line 132
    if-eqz v1, :cond_4

    .line 133
    .line 134
    new-instance v4, Lcom/transsion/player/longvideo/intercept/t;

    .line 135
    .line 136
    invoke-direct {v4, v0}, Lcom/transsion/player/longvideo/intercept/t;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 137
    .line 138
    .line 139
    new-instance v5, Lcom/transsion/player/longvideo/intercept/u;

    .line 140
    .line 141
    invoke-direct {v5}, Lcom/transsion/player/longvideo/intercept/u;-><init>()V

    .line 142
    .line 143
    .line 144
    sget-object v6, Lcom/transsion/memberapi/MemberSource;->SOURCE_LANDSCAPE_PLAY:Lcom/transsion/memberapi/MemberSource;

    .line 145
    .line 146
    iget-object v8, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->l:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v3, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->d:Lgo/a;

    .line 149
    .line 150
    if-eqz v3, :cond_3

    .line 151
    .line 152
    invoke-virtual {v3}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    if-eqz v3, :cond_3

    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    move-object v11, v3

    .line 163
    goto :goto_1

    .line 164
    :cond_3
    move-object/from16 v11, v16

    .line 165
    .line 166
    :goto_1
    const/16 v12, 0x20

    .line 167
    .line 168
    const/16 v17, 0x0

    .line 169
    .line 170
    const/4 v3, 0x0

    .line 171
    const/4 v7, 0x0

    .line 172
    move-object/from16 v9, p3

    .line 173
    .line 174
    move-object/from16 v10, p2

    .line 175
    .line 176
    move-object/from16 v13, v17

    .line 177
    .line 178
    invoke-static/range {v1 .. v13}, Lcom/transsion/memberapi/IPremiumApi$a;->a(Lcom/transsion/memberapi/IPremiumApi;Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/MemberSource;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    goto :goto_2

    .line 183
    :cond_4
    move-object/from16 v1, v16

    .line 184
    .line 185
    :goto_2
    if-eqz v1, :cond_8

    .line 186
    .line 187
    iget-object v2, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 188
    .line 189
    if-eqz v2, :cond_8

    .line 190
    .line 191
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eq v2, v15, :cond_5

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 203
    .line 204
    if-eqz v3, :cond_6

    .line 205
    .line 206
    move-object/from16 v16, v2

    .line 207
    .line 208
    check-cast v16, Landroid/view/ViewGroup;

    .line 209
    .line 210
    :cond_6
    move-object/from16 v2, v16

    .line 211
    .line 212
    if-eqz v2, :cond_7

    .line 213
    .line 214
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 215
    .line 216
    .line 217
    :cond_7
    iget-object v2, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 218
    .line 219
    if-eqz v2, :cond_8

    .line 220
    .line 221
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 222
    .line 223
    .line 224
    :cond_8
    :goto_3
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 225
    .line 226
    if-eqz v1, :cond_9

    .line 227
    .line 228
    iget-object v1, v1, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 229
    .line 230
    if-eqz v1, :cond_9

    .line 231
    .line 232
    invoke-virtual {v1, v14}, Landroid/view/View;->setVisibility(I)V

    .line 233
    .line 234
    .line 235
    :cond_9
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 236
    .line 237
    if-eqz v1, :cond_15

    .line 238
    .line 239
    const/4 v13, 0x0

    .line 240
    invoke-virtual {v1, v13}, Landroid/view/View;->setVisibility(I)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_7

    .line 244
    .line 245
    :cond_a
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 246
    .line 247
    if-eqz v1, :cond_10

    .line 248
    .line 249
    iget-object v1, v1, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 250
    .line 251
    if-eqz v1, :cond_10

    .line 252
    .line 253
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    if-eqz v2, :cond_10

    .line 258
    .line 259
    new-array v1, v13, [Ljava/lang/Object;

    .line 260
    .line 261
    invoke-static {v3, v1}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    check-cast v1, Lcom/transsion/memberapi/IPremiumApi;

    .line 266
    .line 267
    if-eqz v1, :cond_c

    .line 268
    .line 269
    new-instance v4, Lcom/transsion/player/longvideo/intercept/r;

    .line 270
    .line 271
    invoke-direct {v4, v0}, Lcom/transsion/player/longvideo/intercept/r;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 272
    .line 273
    .line 274
    new-instance v5, Lcom/transsion/player/longvideo/intercept/s;

    .line 275
    .line 276
    invoke-direct {v5}, Lcom/transsion/player/longvideo/intercept/s;-><init>()V

    .line 277
    .line 278
    .line 279
    sget-object v6, Lcom/transsion/memberapi/MemberSource;->SOURCE_LANDSCAPE_PLAY:Lcom/transsion/memberapi/MemberSource;

    .line 280
    .line 281
    iget-object v8, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->l:Ljava/lang/String;

    .line 282
    .line 283
    iget-object v3, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->d:Lgo/a;

    .line 284
    .line 285
    if-eqz v3, :cond_b

    .line 286
    .line 287
    invoke-virtual {v3}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    if-eqz v3, :cond_b

    .line 292
    .line 293
    invoke-virtual {v3}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectId()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    move-object v11, v3

    .line 298
    goto :goto_4

    .line 299
    :cond_b
    move-object/from16 v11, v16

    .line 300
    .line 301
    :goto_4
    const/16 v12, 0x20

    .line 302
    .line 303
    const/16 v17, 0x0

    .line 304
    .line 305
    const/4 v3, 0x1

    .line 306
    const/4 v7, 0x0

    .line 307
    move-object/from16 v9, p3

    .line 308
    .line 309
    move-object/from16 v10, p2

    .line 310
    .line 311
    move v14, v13

    .line 312
    move-object/from16 v13, v17

    .line 313
    .line 314
    invoke-static/range {v1 .. v13}, Lcom/transsion/memberapi/IPremiumApi$a;->a(Lcom/transsion/memberapi/IPremiumApi;Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/MemberSource;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Landroid/view/View;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    goto :goto_5

    .line 319
    :cond_c
    move v14, v13

    .line 320
    move-object/from16 v1, v16

    .line 321
    .line 322
    :goto_5
    if-eqz v1, :cond_11

    .line 323
    .line 324
    iget-object v2, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 325
    .line 326
    if-eqz v2, :cond_11

    .line 327
    .line 328
    iget-object v2, v2, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 329
    .line 330
    if-eqz v2, :cond_11

    .line 331
    .line 332
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    if-eq v2, v15, :cond_d

    .line 337
    .line 338
    goto :goto_6

    .line 339
    :cond_d
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 344
    .line 345
    if-eqz v3, :cond_e

    .line 346
    .line 347
    move-object/from16 v16, v2

    .line 348
    .line 349
    check-cast v16, Landroid/view/ViewGroup;

    .line 350
    .line 351
    :cond_e
    move-object/from16 v2, v16

    .line 352
    .line 353
    if-eqz v2, :cond_f

    .line 354
    .line 355
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 356
    .line 357
    .line 358
    :cond_f
    iget-object v2, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 359
    .line 360
    if-eqz v2, :cond_11

    .line 361
    .line 362
    iget-object v2, v2, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 363
    .line 364
    if-eqz v2, :cond_11

    .line 365
    .line 366
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 367
    .line 368
    .line 369
    goto :goto_6

    .line 370
    :cond_10
    move v14, v13

    .line 371
    :cond_11
    :goto_6
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 372
    .line 373
    if-eqz v1, :cond_12

    .line 374
    .line 375
    iget-object v1, v1, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 376
    .line 377
    if-eqz v1, :cond_12

    .line 378
    .line 379
    invoke-virtual {v1, v14}, Landroid/view/View;->setVisibility(I)V

    .line 380
    .line 381
    .line 382
    :cond_12
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 383
    .line 384
    if-eqz v1, :cond_15

    .line 385
    .line 386
    const/16 v2, 0x8

    .line 387
    .line 388
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 389
    .line 390
    .line 391
    goto :goto_7

    .line 392
    :cond_13
    move v2, v14

    .line 393
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 394
    .line 395
    if-eqz v1, :cond_14

    .line 396
    .line 397
    iget-object v1, v1, Lho/j;->c:Landroid/widget/FrameLayout;

    .line 398
    .line 399
    if-eqz v1, :cond_14

    .line 400
    .line 401
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 402
    .line 403
    .line 404
    :cond_14
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->e:Landroid/widget/FrameLayout;

    .line 405
    .line 406
    if-eqz v1, :cond_15

    .line 407
    .line 408
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 409
    .line 410
    .line 411
    :cond_15
    :goto_7
    return-void
.end method

.method public final w()V
    .locals 6

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " --> destroy()"

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v4, 0x4

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "premium_p"

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-object v0, v0, Lho/j;->p:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->destroy()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->c:Lho/j;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, v0, Lho/j;->o:Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;->destroy()V

    .line 52
    .line 53
    .line 54
    :cond_1
    const/4 v0, 0x0

    .line 55
    iput-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->o:Lkotlin/jvm/functions/Function0;

    .line 56
    .line 57
    return-void
.end method

.method public final y(Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/ui/LongVodUiType;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 9

    .line 1
    const-string v0, "uiType"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, " --> handlePause(\u52a0\u8f7d\u6682\u505c\u5e7f\u544a)"

    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v5, 0x4

    .line 30
    const/4 v6, 0x0

    .line 31
    const-string v2, "premium_p"

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    move-object v1, v0

    .line 35
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object v1, Lcom/transsion/player/longvideo/intercept/h0;->a:Lcom/transsion/player/longvideo/intercept/h0;

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v2, 0x0

    .line 48
    :goto_0
    invoke-virtual {v1, v2}, Lcom/transsion/player/longvideo/intercept/h0;->d(Lcom/transsion/moviedetailapi/bean/Subject;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_1

    .line 53
    .line 54
    const/4 v5, 0x4

    .line 55
    const/4 v6, 0x0

    .line 56
    const-string v2, "premium_p"

    .line 57
    .line 58
    const-string v3, "PlaybackInterceptionManager --> onRenderFirstFrame() --> \u975e\u7535\u5f71\u7535\u89c6\u5267 -- \u6682\u505c\u5e7f\u544a"

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    move-object v1, v0

    .line 62
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    const-wide/16 v7, 0xc8

    .line 67
    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->x()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance p3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p1, " --> handlePause() --> bean ==null"

    .line 83
    .line 84
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const/4 v5, 0x4

    .line 92
    const/4 v6, 0x0

    .line 93
    const-string v2, "premium_p"

    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    move-object v1, v0

    .line 97
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    if-eqz p2, :cond_2

    .line 101
    .line 102
    new-instance p1, Lcom/transsion/player/longvideo/intercept/l;

    .line 103
    .line 104
    invoke-direct {p1, p4}, Lcom/transsion/player/longvideo/intercept/l;-><init>(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p1, v7, v8}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 108
    .line 109
    .line 110
    :cond_2
    return-void

    .line 111
    :cond_3
    if-eqz p2, :cond_4

    .line 112
    .line 113
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_4

    .line 118
    .line 119
    new-instance p1, Lcom/transsion/player/longvideo/intercept/q;

    .line 120
    .line 121
    invoke-direct {p1, p4}, Lcom/transsion/player/longvideo/intercept/q;-><init>(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, p1, v7, v8}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_4
    sget-object v0, Lak/o;->a:Lak/o;

    .line 129
    .line 130
    invoke-virtual {v0}, Lak/o;->g()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_7

    .line 135
    .line 136
    sget-object v0, Lak/g;->a:Lak/g;

    .line 137
    .line 138
    invoke-virtual {v0}, Lak/g;->b()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_5

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_5
    sget-object v0, Lcom/transsion/player/longvideo/ui/LongVodUiType;->LAND:Lcom/transsion/player/longvideo/ui/LongVodUiType;

    .line 146
    .line 147
    if-ne p3, v0, :cond_6

    .line 148
    .line 149
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->B(Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/ui/LongVodUiType;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_6
    if-eqz p2, :cond_7

    .line 154
    .line 155
    new-instance p3, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$b;

    .line 156
    .line 157
    invoke-direct {p3, p0, p2, p4}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$b;-><init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 158
    .line 159
    .line 160
    const-string p4, "VerticalPauseScene"

    .line 161
    .line 162
    invoke-virtual {p2, p4, p0, p1, p3}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->loadNativeAd(Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 163
    .line 164
    .line 165
    :cond_7
    :goto_1
    return-void
.end method
