.class public final synthetic LX/2046;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnShowListener;


# instance fields
.field public final synthetic f$0:Landroid/widget/LinearLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x25

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/widget/LinearLayout;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2046;->f$0:Landroid/widget/LinearLayout;

    return-void
.end method

.method public static native ssoo(Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native onShow(Landroid/content/DialogInterface;)V
.end method
