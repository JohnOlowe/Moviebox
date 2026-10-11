.class public final Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;
.super Ldi/a;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Landroid/content/Context;

.field final synthetic e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->d:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 4
    .line 5
    invoke-direct {p0}, Ldi/a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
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
.end method


# virtual methods
.method public i(Lcom/hisavana/common/bean/TAdErrorCode;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$destroy(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getCallback$p(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Lcom/transsion/player/longvideo/intercept/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/transsion/player/longvideo/intercept/d;->a()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
.end method

.method public j(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->d:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v1, v0, Landroidx/appcompat/app/AppCompatActivity;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Landroidx/appcompat/app/AppCompatActivity;

    .line 8
    .line 9
    :goto_0
    move-object v2, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :goto_1
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getRewardedAdManager$p(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Lcom/transsion/ad/bidding/video/BiddingVideoManager;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const/4 v5, 0x4

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v3, p1

    .line 27
    invoke-static/range {v1 .. v6}, Lcom/transsion/ad/bidding/base/AbsAdBidding;->R0(Lcom/transsion/ad/bidding/base/AbsAdBidding;Landroid/app/Activity;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;ZILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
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
.end method

.method public m(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$destroy(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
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
.end method

.method public n(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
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
.end method

.method public o(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getVideoDetailPlayBean$p(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Lcom/transsion/baselib/db/video/PlaybackRecordTable;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object v2, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->d:Landroid/content/Context;

    .line 12
    .line 13
    iget-object v3, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 14
    .line 15
    instance-of v4, v2, Landroidx/appcompat/app/AppCompatActivity;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    check-cast v2, Landroidx/appcompat/app/AppCompatActivity;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v2, v5

    .line 24
    :goto_0
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-static {v2}, Landroidx/lifecycle/v;->a(Landroidx/lifecycle/u;)Landroidx/lifecycle/LifecycleCoroutineScope;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    if-eqz v6, :cond_1

    .line 31
    .line 32
    new-instance v9, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1;

    .line 33
    .line 34
    invoke-direct {v9, v3, v1, v5}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1;-><init>(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;Lcom/transsion/baselib/db/video/PlaybackRecordTable;Lkotlin/coroutines/Continuation;)V

    .line 35
    .line 36
    .line 37
    const/4 v10, 0x3

    .line 38
    const/4 v11, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/i;->d(Lkotlinx/coroutines/n0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/t1;

    .line 42
    .line 43
    .line 44
    :cond_1
    sget-object v12, Llg/a;->a:Llg/a$a;

    .line 45
    .line 46
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getClassTag(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, " --> onBiddingWrapperAdRewarded() --> \u83b7\u53d6\u6fc0\u52b1 --> \u56de\u8c03\u51fa\u53bb"

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v14

    .line 69
    const/16 v16, 0x4

    .line 70
    .line 71
    const/16 v17, 0x0

    .line 72
    .line 73
    const-string v13, "premium_p"

    .line 74
    .line 75
    const/4 v15, 0x0

    .line 76
    invoke-static/range {v12 .. v17}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 80
    .line 81
    const/16 v2, 0x8

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 87
    .line 88
    invoke-static {v1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getCallback$p(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Lcom/transsion/player/longvideo/intercept/d;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-eqz v1, :cond_2

    .line 93
    .line 94
    invoke-interface {v1}, Lcom/transsion/player/longvideo/intercept/d;->d()V

    .line 95
    .line 96
    .line 97
    :cond_2
    return-void
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
.end method

.method public p(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$destroy(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView$rewardInterceptListener$1;->e:Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;->access$getCallback$p(Lcom/transsion/player/longvideo/intercept/VideoResolutionRatioInterceptView;)Lcom/transsion/player/longvideo/intercept/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Lcom/transsion/player/longvideo/intercept/d;->a()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
    .line 19
    .line 20
.end method
