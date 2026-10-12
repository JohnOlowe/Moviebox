.class public final synthetic Lcom/transsion/player/longvideo/intercept/g0;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lgo/a;

.field public final synthetic d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/g0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/g0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/g0;->c:Lgo/a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/transsion/player/longvideo/intercept/g0;->d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/g0;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/g0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/transsion/player/longvideo/intercept/g0;->c:Lgo/a;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/g0;->d:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;->d(Ljava/lang/String;Ljava/lang/String;Lgo/a;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
