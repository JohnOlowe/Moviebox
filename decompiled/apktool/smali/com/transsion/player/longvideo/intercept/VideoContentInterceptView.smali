.class public final Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;
.super Landroid/widget/FrameLayout;
.source "source.java"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u001d\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J=\u0010\u0017\u001a\u00020\u000f2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;",
        "Landroid/widget/FrameLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;)V",
        "",
        "getClassTag",
        "()Ljava/lang/String;",
        "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;",
        "interceptionManager",
        "Lgo/a;",
        "bean",
        "",
        "onShowPremium",
        "(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;)V",
        "Lcom/transsion/baselib/db/video/PlaybackRecordTable;",
        "playbackRecord",
        "genre",
        "Lcom/transsion/player/longvideo/intercept/d;",
        "callback",
        "onShowResolutionRatio",
        "(Lcom/transsion/baselib/db/video/PlaybackRecordTable;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V",
        "Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;",
        "a",
        "Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;",
        "premiumView",
        "Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;",
        "b",
        "Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;",
        "resolutionView",
        "LongVideo_psRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

.field private b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-direct {p0, p1, v0, v1, v0}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    new-instance p1, Lcom/transsion/player/longvideo/intercept/m0;

    invoke-direct {p1}, Lcom/transsion/player/longvideo/intercept/m0;-><init>()V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic a(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final b(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final getClassTag()Ljava/lang/String;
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


# virtual methods
.method public final onShowPremium(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;)V
    .locals 12

    .line 1
    const-string v0, "interceptionManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 14
    .line 15
    const-string v2, "getContext(...)"

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x2

    .line 29
    const/4 v5, 0x0

    .line 30
    invoke-direct {v1, v3, v5, v4, v5}, Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 34
    .line 35
    :cond_0
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1, p1}, Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;->setInterceptionManager(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;->setLongVdPlayerBean(Lgo/a;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->a:Lcom/transsion/player/longvideo/intercept/VideoPremiumInterceptView;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    const-class p1, Lcom/transsion/memberapi/IPremiumApi;

    .line 55
    .line 56
    new-array p2, v0, [Ljava/lang/Object;

    .line 57
    .line 58
    invoke-static {p1, p2}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    move-object v3, p1

    .line 63
    check-cast v3, Lcom/transsion/memberapi/IPremiumApi;

    .line 64
    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/16 v10, 0x3c

    .line 75
    .line 76
    const/4 v11, 0x0

    .line 77
    const-string v5, "MainDialogInterstitialScene"

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    const/4 v8, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    invoke-static/range {v3 .. v11}, Lcom/transsion/memberapi/IPremiumApi$a;->c(Lcom/transsion/memberapi/IPremiumApi;Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method

.method public final onShowResolutionRatio(Lcom/transsion/baselib/db/video/PlaybackRecordTable;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 7

    .line 1
    const-string v0, "interceptionManager"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Llg/a;->a:Llg/a$a;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->getClassTag()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " --> onShowResolutionRatio() --> \u5c55\u793a\u5206\u8fa8\u7387\u62e6\u622a"

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v5, 0x4

    .line 37
    const/4 v6, 0x0

    .line 38
    const-string v2, "premium_p"

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 45
    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    new-instance v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 49
    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v2, "getContext(...)"

    .line 55
    .line 56
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-direct {v0, v1, v3, v2, v3}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 65
    .line 66
    :cond_0
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0, p2}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->setGenre(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object p2, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 74
    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->setVideoDetailPlayBean(Lcom/transsion/baselib/db/video/PlaybackRecordTable;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 81
    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    invoke-virtual {p1, p4}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->setVideoDetailPlayBean(Lgo/a;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 88
    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1, p3}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->setPlaybackManager(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 95
    .line 96
    if-eqz p1, :cond_5

    .line 97
    .line 98
    new-instance p2, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView$a;

    .line 99
    .line 100
    invoke-direct {p2, p0, p5}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView$a;-><init>(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->setPlaybackCallback(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;->b:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 109
    .line 110
    .line 111
    return-void
.end method
