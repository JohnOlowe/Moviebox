.class public final synthetic Lcom/transsion/player/longvideo/intercept/j0;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

.field public final synthetic b:I

.field public final synthetic c:Lcom/transsion/baselib/db/video/PlaybackRecordTable;

.field public final synthetic d:Lho/j;

.field public final synthetic e:Lcom/transsion/player/longvideo/intercept/d;

.field public final synthetic f:Lcom/transsion/player/ui/longvideo/a;


# direct methods
.method public synthetic constructor <init>(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;ILcom/transsion/baselib/db/video/PlaybackRecordTable;Lho/j;Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/ui/longvideo/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/j0;->a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 5
    .line 6
    iput p2, p0, Lcom/transsion/player/longvideo/intercept/j0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/j0;->c:Lcom/transsion/baselib/db/video/PlaybackRecordTable;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/transsion/player/longvideo/intercept/j0;->d:Lho/j;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/transsion/player/longvideo/intercept/j0;->e:Lcom/transsion/player/longvideo/intercept/d;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/transsion/player/longvideo/intercept/j0;->f:Lcom/transsion/player/ui/longvideo/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/j0;->a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;

    .line 2
    .line 3
    iget v1, p0, Lcom/transsion/player/longvideo/intercept/j0;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/transsion/player/longvideo/intercept/j0;->c:Lcom/transsion/baselib/db/video/PlaybackRecordTable;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/j0;->d:Lho/j;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/transsion/player/longvideo/intercept/j0;->e:Lcom/transsion/player/longvideo/intercept/d;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/transsion/player/longvideo/intercept/j0;->f:Lcom/transsion/player/ui/longvideo/a;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;->c(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptManager;ILcom/transsion/baselib/db/video/PlaybackRecordTable;Lho/j;Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/ui/longvideo/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
