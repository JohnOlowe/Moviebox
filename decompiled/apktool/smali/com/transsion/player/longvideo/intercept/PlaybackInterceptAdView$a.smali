.class public final Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;
.super Landroid/os/CountDownTimer;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->h(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

.field final synthetic b:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method constructor <init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lkotlin/jvm/internal/Ref$IntRef;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 4
    .line 5
    const-wide/16 p1, 0x3e8

    .line 6
    .line 7
    invoke-direct {p0, p3, p4, p1, p2}, Landroid/os/CountDownTimer;-><init>(JJ)V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public onFinish()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->access$setRemainCountdownTime$p(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->access$destroyAdShowCountdownTimer(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Llg/a;->a:Llg/a$a;

    .line 13
    .line 14
    const/4 v5, 0x4

    .line 15
    const/4 v6, 0x0

    .line 16
    const-string v2, "premium_p"

    .line 17
    .line 18
    const-string v3, "StartInterceptView --> adShowCountDown() --> \u5e7f\u544a\u5c55\u793a\u7ed3\u675f\uff0c\u5173\u95ed\u542f\u64ad\u5e7f\u544a"

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-static/range {v1 .. v6}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->access$onComplete(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;)V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
.end method

.method public onTick(J)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 4
    .line 5
    iget v0, p2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 6
    .line 7
    add-int/lit8 v1, v0, -0x1

    .line 8
    .line 9
    iput v1, p2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->access$setRemainCountdownTime$p(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;I)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->getBinding()Lho/m;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p1, p1, Lho/m;->c:Lcom/transsion/postdetail/ui/view/AdCountDownView;

    .line 21
    .line 22
    iget-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView$a;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 23
    .line 24
    invoke-static {p2}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;->access$getRemainCountdownTime$p(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-virtual {p1, p2}, Lcom/transsion/postdetail/ui/view/AdCountDownView;->refreshCountDown(I)V

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method
