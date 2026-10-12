.class public final Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Lcom/transsion/player/longvideo/intercept/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->G(JLgo/a;Lcom/transsion/player/ui/longvideo/a;Lho/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

.field final synthetic b:Lho/j;

.field final synthetic c:Lgo/a;


# direct methods
.method constructor <init>(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lho/j;Lgo/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->b:Lho/j;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->c:Lgo/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->d(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->b(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c()Lgo/b;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->a(Lcom/transsion/player/longvideo/intercept/d;)Lgo/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->e(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v0, v1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->t(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e()V
    .locals 6

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->g(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->p(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Ljava/lang/String;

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
    const-string v1, " --> onProgress() --> \u5f00\u542f\u5206\u8fa8\u7387\u964d\u7ea7 --> \u9700\u8981\u5224\u65ad\u662f\u5426\u6709\u4f4e\u5206\u8fa8\u7387"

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
    move-result-object v2

    .line 29
    const/4 v4, 0x4

    .line 30
    const/4 v5, 0x0

    .line 31
    const-string v1, "premium_p"

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-static/range {v0 .. v5}, Llg/a$a;->f(Llg/a$a;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->b:Lho/j;

    .line 38
    .line 39
    iget-object v0, v0, Lho/j;->o:Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->c:Lgo/a;

    .line 42
    .line 43
    iget-object v2, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 44
    .line 45
    invoke-static {v2}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->r(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object v3, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 50
    .line 51
    iget-object v4, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->b:Lho/j;

    .line 52
    .line 53
    iget-object v4, v4, Lho/j;->j:Lho/i;

    .line 54
    .line 55
    iget-object v4, v4, Lho/i;->g:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/transsion/player/longvideo/intercept/PlaybackPremiumTipView;->setPreviewingEnded(Lgo/a;Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Landroid/widget/TextView;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager$d;->a:Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;->o(Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;)Lcom/transsion/player/longvideo/intercept/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    invoke-interface {v0}, Lcom/transsion/player/longvideo/intercept/d;->e()V

    .line 69
    .line 70
    .line 71
    :cond_0
    return-void
.end method

.method public f()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->f(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onComplete()V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsion/player/longvideo/intercept/d$a;->c(Lcom/transsion/player/longvideo/intercept/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
