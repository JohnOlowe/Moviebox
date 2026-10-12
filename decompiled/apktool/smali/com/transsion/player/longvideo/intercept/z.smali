.class public final synthetic Lcom/transsion/player/longvideo/intercept/z;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

.field public final synthetic b:Lcom/transsion/player/longvideo/intercept/d;


# direct methods
.method public synthetic constructor <init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/z;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/z;->b:Lcom/transsion/player/longvideo/intercept/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/z;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/z;->b:Lcom/transsion/player/longvideo/intercept/d;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$b;->g(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;Lcom/transsion/player/longvideo/intercept/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
