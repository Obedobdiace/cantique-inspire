package com.wintwop.cantiquesinspires;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class MainActivity extends Activity {
    WebView web;
    FrameLayout cadre;
    /** Texte reçu d'une autre application, en attente de lecture par la page. */
    volatile String recu = "";

    @Override
    protected void onCreate(Bundle etat) {
        super.onCreate(etat);
        if (etat == null) lire(getIntent());
        cadre = new FrameLayout(this);
        cadre.setFitsSystemWindows(true);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.setBackgroundColor(0);
        web.addJavascriptInterface(new Pont(this), "Android");
        cadre.addView(web);
        setContentView(cadre);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("window.retour&&window.retour()", null);
    }

    @Override
    protected void onNewIntent(Intent i) {
        super.onNewIntent(i);
        lire(i);
        web.evaluateJavascript("window.recu&&window.recu()", null);
    }

    /** Récupère le texte partagé ou le petit fichier ouvert depuis WhatsApp. */
    private void lire(Intent i) {
        if (i == null || i.getAction() == null) return;
        // relancée depuis les applications récentes : le fichier a déjà été proposé
        if ((i.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0) return;
        try {
            Uri u = null;
            if (i.getAction().equals(Intent.ACTION_VIEW)) {
                u = i.getData();
            } else if (i.getAction().equals(Intent.ACTION_SEND)) {
                u = (Uri) i.getParcelableExtra(Intent.EXTRA_STREAM);
                CharSequence t = i.getCharSequenceExtra(Intent.EXTRA_TEXT);
                if (u == null && t != null) recu = t.toString();
            }
            if (u == null || !"content".equals(u.getScheme())) return;
            InputStream f = getContentResolver().openInputStream(u);
            try {
                ByteArrayOutputStream o = new ByteArrayOutputStream();
                byte[] b = new byte[8192];
                int n;
                while ((n = f.read(b)) > 0 && o.size() < 900000) o.write(b, 0, n);
                recu = o.toString("UTF-8");
            } finally {
                f.close();
            }
        } catch (Exception e) {
            recu = "illisible";
        }
    }
}
