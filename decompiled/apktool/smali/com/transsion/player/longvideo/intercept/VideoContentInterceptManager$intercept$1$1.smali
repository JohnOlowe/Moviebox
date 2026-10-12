.class final Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "source.java"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->n(Lgo/a;Lho/j;Lcom/transsion/player/ui/longvideo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/n0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/n0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/n0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.transsion.player.longvideo.intercept.VideoContentInterceptManager$intercept$1$1"
    f = "VideoContentInterceptManager.kt"
    l = {
        0x35
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $bean:Lgo/a;

.field final synthetic $callback:Lcom/transsion/player/longvideo/intercept/d;

.field final synthetic $interceptionManager:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

.field final synthetic $longVdPlayerBean:Lgo/a;

.field final synthetic $playerControl:Lcom/transsion/player/ui/longvideo/a;

.field final synthetic $viewBinding:Lho/j;

.field label:I

.field final synthetic this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;


# direct methods
.method constructor <init>(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;Lgo/a;Lgo/a;Lho/j;Lcom/transsion/player/ui/longvideo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;",
            "Lgo/a;",
            "Lgo/a;",
            "Lho/j;",
            "Lcom/transsion/player/ui/longvideo/a;",
            "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;",
            "Lcom/transsion/player/longvideo/intercept/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$bean:Lgo/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$viewBinding:Lho/j;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$playerControl:Lcom/transsion/player/ui/longvideo/a;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$interceptionManager:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$callback:Lcom/transsion/player/longvideo/intercept/d;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$bean:Lgo/a;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$viewBinding:Lho/j;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$playerControl:Lcom/transsion/player/ui/longvideo/a;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$interceptionManager:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$callback:Lcom/transsion/player/longvideo/intercept/d;

    .line 16
    .line 17
    move-object v0, p1

    .line 18
    move-object v8, p2

    .line 19
    invoke-direct/range {v0 .. v8}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;-><init>(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;Lgo/a;Lgo/a;Lho/j;Lcom/transsion/player/ui/longvideo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/d;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlinx/coroutines/n0;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->invoke(Lkotlinx/coroutines/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lkotlinx/coroutines/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;

    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p1, p2}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->f()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->label:I

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->f(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;)Lcom/transsion/baselib/db/video/PlaybackRecordDao;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$bean:Lgo/a;

    .line 36
    .line 37
    invoke-virtual {v1}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    :cond_2
    move-object v1, v2

    .line 50
    :cond_3
    iget-object v4, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 51
    .line 52
    invoke-virtual {v4}, Lgo/a;->l()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    iget-object v5, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 57
    .line 58
    invoke-virtual {v5}, Lgo/a;->e()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    iput v3, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->label:I

    .line 63
    .line 64
    invoke-interface {p1, v1, v4, v5, p0}, Lcom/transsion/baselib/db/video/PlaybackRecordDao;->a(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_4

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_4
    :goto_0
    move-object v5, p1

    .line 72
    check-cast v5, Lcom/transsion/baselib/db/video/PlaybackRecordTable;

    .line 73
    .line 74
    sget-object v6, Llg/a;->a:Llg/a$a;

    .line 75
    .line 76
    iget-object p1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->e(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$bean:Lgo/a;

    .line 83
    .line 84
    invoke-virtual {v0}, Lgo/a;->m()Lcom/transsion/moviedetailapi/bean/Subject;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_6

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/transsion/moviedetailapi/bean/Subject;->getSubjectId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-nez v0, :cond_5

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    move-object v2, v0

    .line 98
    :cond_6
    :goto_1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 99
    .line 100
    invoke-virtual {v0}, Lgo/a;->l()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$longVdPlayerBean:Lgo/a;

    .line 105
    .line 106
    invoke-virtual {v1}, Lgo/a;->e()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    new-instance v3, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string p1, " --> intercept() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a --> subjectId = "

    .line 119
    .line 120
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string p1, " --> se = "

    .line 127
    .line 128
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string p1, " --> ep = "

    .line 135
    .line 136
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string p1, " --> playbackRecord = "

    .line 143
    .line 144
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    const/4 v10, 0x4

    .line 155
    const/4 v11, 0x0

    .line 156
    const-string v7, "premium_p"

    .line 157
    .line 158
    const/4 v9, 0x0

    .line 159
    invoke-static/range {v6 .. v11}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->this$0:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 163
    .line 164
    iget-object v4, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$bean:Lgo/a;

    .line 165
    .line 166
    iget-object v6, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$viewBinding:Lho/j;

    .line 167
    .line 168
    iget-object v7, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$playerControl:Lcom/transsion/player/ui/longvideo/a;

    .line 169
    .line 170
    iget-object v8, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$interceptionManager:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 171
    .line 172
    iget-object v9, p0, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager$intercept$1$1;->$callback:Lcom/transsion/player/longvideo/intercept/d;

    .line 173
    .line 174
    invoke-static/range {v3 .. v9}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->g(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;Lgo/a;Lcom/transsion/baselib/db/video/PlaybackRecordTable;Lho/j;Lcom/transsion/player/ui/longvideo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 175
    .line 176
    .line 177
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p1
.end method
