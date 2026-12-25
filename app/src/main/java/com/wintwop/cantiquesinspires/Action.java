package com.wintwop.cantiquesinspires;

/** Actions à exécuter sur le fil d'interface. */
class Action implements Runnable {
    final MainActivity a;
    final int type;
    final boolean oui;

    Action(MainActivity a, int type, boolean oui) {
        this.a = a;
        this.type = type;
        this.oui = oui;
    }

    @Override
    public void run() {
        if (type == 0) {
            a.web.setKeepScreenOn(oui);
        } else if (type == 1) {
            int fond = oui ? 0xFF0F1215 : 0xFFF4F5F7;
            a.cadre.setBackgroundColor(fond);
            // avant Android 8, les icônes système restent blanches : barres noires
            int barre = android.os.Build.VERSION.SDK_INT >= 26 ? fond : 0xFF000000;
            a.getWindow().setStatusBarColor(barre);
            a.getWindow().setNavigationBarColor(barre);
            // 8192 = barre d'état claire, 16 = barre de navigation claire
            a.cadre.setSystemUiVisibility(oui ? 0 : 8208);
        } else if (type == 3) {
            // 6 = paysage selon le capteur, -1 = orientation libre
            a.setRequestedOrientation(oui ? 6 : -1);
            a.web.setKeepScreenOn(true);
            if (oui) {
                a.cadre.setBackgroundColor(0xFF000000);
                // plein écran : barres système masquées
                a.cadre.setSystemUiVisibility(4 | 2 | 4096);
            }
        } else {
            a.finish();
        }
    }
}
