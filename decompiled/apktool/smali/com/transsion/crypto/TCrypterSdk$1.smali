.class final Lcom/transsion/crypto/TCrypterSdk$1;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/crypto/TCrypterSdk;->b(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/crypto/TCrypterSdk$1;->val$context:Landroid/content/Context;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lsk/e;->b()Lsk/e;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/transsion/crypto/TCrypterSdk$1;->val$context:Landroid/content/Context;

    .line 7
    invoke-virtual {v0, v1}, Lsk/e;->a(Landroid/content/Context;)Z

    .line 10
    return-void
.end method
