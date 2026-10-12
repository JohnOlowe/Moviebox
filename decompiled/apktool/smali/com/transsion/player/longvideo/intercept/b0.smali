.class public final synthetic Lcom/transsion/player/longvideo/intercept/b0;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;

.field public final synthetic b:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

.field public final synthetic c:Lcom/transsion/player/longvideo/intercept/d;

.field public final synthetic d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;


# direct methods
.method public synthetic constructor <init>(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/b0;->a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/b0;->b:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/b0;->c:Lcom/transsion/player/longvideo/intercept/d;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/transsion/player/longvideo/intercept/b0;->d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/b0;->a:Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/b0;->b:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/transsion/player/longvideo/intercept/b0;->c:Lcom/transsion/player/longvideo/intercept/d;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/b0;->d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$e;->g(Lcom/transsion/player/longvideo/intercept/VideoContentInterceptView;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
